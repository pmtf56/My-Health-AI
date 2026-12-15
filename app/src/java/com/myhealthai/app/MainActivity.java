
package com.myhealthai.app;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.*;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import com.google.firebase.ai.FirebaseAI;
import com.google.firebase.ai.GenerativeBackend;
import com.google.firebase.ai.GenerativeModel;
import com.google.firebase.ai.java.GenerativeModelFutures;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.GenerateContentResponse;
import com.google.common.util.concurrent.*;

public class MainActivity extends Activity {

    LinearLayout messages;
    EditText input;
    ScrollView scroll;
    Button send;

    GenerativeModelFutures model;
    Executor executor = Executors.newSingleThreadExecutor();

    int bg = Color.rgb(12, 18, 32);
    int card = Color.rgb(28, 39, 58);
    int green = Color.rgb(0, 200, 170);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        GenerativeModel ai = FirebaseAI
            .getInstance(GenerativeBackend.googleAI())
            .generativeModel("gemini-3.5-flash");

        model = GenerativeModelFutures.from(ai);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setBackgroundColor(bg);

        TextView title = new TextView(this);
        title.setText("🤖 My Health AI");
        title.setTextSize(24);
        title.setTextColor(green);
        title.setTypeface(null, Typeface.BOLD);
        title.setPadding(20, 20, 20, 15);
        root.addView(title);

        scroll = new ScrollView(this);
        messages = new LinearLayout(this);
        messages.setOrientation(1);
        messages.setPadding(15, 15, 15, 15);
        scroll.addView(messages);

        root.addView(scroll,
            new LinearLayout.LayoutParams(-1, 0, 1));

        LinearLayout bottom = new LinearLayout(this);
        bottom.setPadding(10, 10, 10, 10);
        bottom.setBackgroundColor(card);

        input = new EditText(this);
        input.setSingleLine(true);
        input.setHint("Ask about your health...");
        input.setTextColor(Color.WHITE);
        input.setHintTextColor(Color.GRAY);

        bottom.addView(input,
            new LinearLayout.LayoutParams(0, -2, 1));

        send = new Button(this);
        send.setText("Send");
        send.setTextColor(Color.WHITE);
        send.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(green));

        bottom.addView(send);
        root.addView(bottom);

        setContentView(root);

        addMessage(
            "Hello Phyo Min Thu! 👋\nI'm your My Health AI assistant. How can I help you?",
            false
        );

        send.setOnClickListener(v -> sendMessage());
    }

    void sendMessage() {
        String question = input.getText().toString().trim();

        if (question.isEmpty()) return;

        addMessage(question, true);
        input.setText("");
        send.setEnabled(false);

        InputMethodManager imm =
            (InputMethodManager) getSystemService(
                Context.INPUT_METHOD_SERVICE);

        imm.hideSoftInputFromWindow(input.getWindowToken(), 0);

        TextView waiting = addMessage("Thinking... ⏳", false);

        String prompt =
            "You are My Health AI, a helpful health information assistant. " +
            "The user's name is Phyo Min Thu. " +
            "Reply in the same language the user uses. " +
            "Give clear, careful health information. " +
            "Do not claim to diagnose or replace a doctor. " +
            "For emergencies, advise immediate medical care.\n\n" +
            "User: " + question;

        Content content = new Content.Builder()
            .addText(prompt)
            .build();

        ListenableFuture<GenerateContentResponse> future =
            model.generateContent(content);

        Futures.addCallback(future,
            new FutureCallback<GenerateContentResponse>() {

                @Override
                public void onSuccess(GenerateContentResponse result) {
                    runOnUiThread(() -> {
                        messages.removeView(waiting);
                        String answer = result.getText();

                        addMessage(
                            answer == null ? "No response received." : answer,
                            false
                        );

                        send.setEnabled(true);
                    });
                }

                @Override
                public void onFailure(Throwable error) {
                    runOnUiThread(() -> {
                        messages.removeView(waiting);
                        addMessage(
                            "Connection error: " + error.getMessage(),
                            false
                        );
                        send.setEnabled(true);
                    });
                }

            }, executor);
    }

    TextView addMessage(String text, boolean user) {
        TextView bubble = new TextView(this);
        bubble.setText(text);
        bubble.setTextSize(15);
        bubble.setTextColor(Color.WHITE);
        bubble.setPadding(16, 13, 16, 13);

        GradientDrawable shape = new GradientDrawable();
        shape.setColor(user ?
            Color.rgb(0, 130, 115) : card);
        shape.setCornerRadius(22);

        bubble.setBackground(shape);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-2, -2);

        params.setMargins(
            user ? 55 : 0, 7,
            user ? 0 : 55, 7
        );

        params.gravity = user ?
            Gravity.RIGHT : Gravity.LEFT;

        messages.addView(bubble, params);

        scroll.post(() -> scroll.fullScroll(View.FOCUS_DOWN));

        return bubble;
    }
}
