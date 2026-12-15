
package com.myhealthai.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.*;
import android.view.View;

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

        try {
            GenerativeModel ai = FirebaseAI
                .getInstance(GenerativeBackend.googleAI())
                .generativeModel("gemini-3.5-flash");

            model = GenerativeModelFutures.from(ai);

        } catch (Exception e) {
            Toast.makeText(this,
                "AI initialization failed",
                Toast.LENGTH_LONG).show();
        }

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(bg);

        TextView title = new TextView(this);
        title.setText("🤖 My Health AI");
        title.setTextColor(green);
        title.setTextSize(25);
        title.setTypeface(null, Typeface.BOLD);
        title.setPadding(20, 22, 20, 5);

        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Your Personal AI Health Assistant");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(13);
        subtitle.setPadding(20, 0, 20, 15);

        root.addView(subtitle);

        scroll = new ScrollView(this);

        messages = new LinearLayout(this);
        messages.setOrientation(LinearLayout.VERTICAL);
        messages.setPadding(15, 15, 15, 15);

        scroll.addView(messages);

        root.addView(scroll,
            new LinearLayout.LayoutParams(
                -1, 0, 1
            )
        );

        LinearLayout bottom = new LinearLayout(this);
        bottom.setOrientation(LinearLayout.HORIZONTAL);
        bottom.setPadding(10, 10, 10, 10);
        bottom.setGravity(Gravity.CENTER_VERTICAL);
        bottom.setBackgroundColor(card);

        input = new EditText(this);
        input.setHint("Ask about your health...");
        input.setTextColor(Color.WHITE);
        input.setHintTextColor(Color.GRAY);
        input.setTextSize(15);
        input.setSingleLine(true);
        input.setPadding(15, 10, 15, 10);

        GradientDrawable inputShape = new GradientDrawable();
        inputShape.setColor(bg);
        inputShape.setCornerRadius(30);
        input.setBackground(inputShape);

        bottom.addView(input,
            new LinearLayout.LayoutParams(
                0, -2, 1
            )
        );

        send = new Button(this);
        send.setText("Send");
        send.setTextColor(Color.WHITE);
        send.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(green)
        );

        bottom.addView(send);

        root.addView(bottom);

        setContentView(root);

        addMessage(
            "မင်္ဂလာပါ Phyo Min Thu! 👋\n\n" +
            "ကျွန်တော်က My Health AI ဖြစ်ပါတယ်။ " +
            "သင့်ကျန်းမာရေးနဲ့ပတ်သက်ပြီး ဘာမဆို မေးမြန်းနိုင်ပါတယ်။",
            false
        );

        send.setOnClickListener(v -> sendMessage());
    }

    void sendMessage() {

        String question = input.getText().toString().trim();

        if (question.isEmpty()) return;

        if (model == null) {
            addMessage("AI initialization မအောင်မြင်ပါ။ Firebase Setup ကို ပြန်စစ်ပါ။", false);
            return;
        }

        addMessage(question, true);
        input.setText("");

        send.setEnabled(false);

        InputMethodManager imm =
            (InputMethodManager) getSystemService(
                Context.INPUT_METHOD_SERVICE
            );

        imm.hideSoftInputFromWindow(
            input.getWindowToken(), 0
        );

        TextView waiting = addMessage(
            "AI စဉ်းစားနေပါတယ်... ⏳", false
        );

        String prompt =
            "You are My Health AI, a helpful personal health information assistant. " +
            "The user's name is Phyo Min Thu. " +
            "Always reply in the same language as the user. " +
            "If the user speaks Burmese, reply in Burmese. " +
            "Explain health information clearly and carefully. " +
            "Never claim to diagnose a disease. " +
            "Do not replace professional medical advice. " +
            "For emergencies, advise immediate medical care.\n\n" +
            "User message: " + question;

        Content content = new Content.Builder()
            .addText(prompt)
            .build();

        ListenableFuture<GenerateContentResponse> future =
            model.generateContent(content);

        Futures.addCallback(
            future,
            new FutureCallback<GenerateContentResponse>() {

                @Override
                public void onSuccess(
                    GenerateContentResponse result
                ) {
                    runOnUiThread(() -> {

                        messages.removeView(waiting);

                        String answer = result.getText();

                        if (answer == null || answer.isEmpty()) {
                            answer = "အဖြေမရရှိသေးပါ။ ထပ်မံကြိုးစားပါ။";
                        }

                        addMessage(answer, false);

                        send.setEnabled(true);
                    });
                }

                @Override
                public void onFailure(Throwable error) {

                    runOnUiThread(() -> {

                        messages.removeView(waiting);

                        addMessage(
                            "AI Connection Error:\n" +
                            error.getMessage(),
                            false
                        );

                        send.setEnabled(true);
                    });
                }

            },
            executor
        );
    }

    TextView addMessage(String text, boolean user) {

        TextView bubble = new TextView(this);

        bubble.setText(text);
        bubble.setTextSize(15);
        bubble.setTextColor(Color.WHITE);
        bubble.setPadding(16, 13, 16, 13);

        GradientDrawable shape = new GradientDrawable();

        shape.setColor(
            user ?
            Color.rgb(0, 130, 115) :
            card
        );

        shape.setCornerRadius(22);

        bubble.setBackground(shape);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                -2, -2
            );

        params.setMargins(
            user ? 55 : 0,
            7,
            user ? 0 : 55,
            7
        );

        params.gravity = user ?
            Gravity.RIGHT :
            Gravity.LEFT;

        messages.addView(bubble, params);

        scroll.post(() ->
            scroll.fullScroll(View.FOCUS_DOWN)
        );

        return bubble;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (executor instanceof java.util.concurrent.ExecutorService) {
            ((java.util.concurrent.ExecutorService) executor).shutdown();
        }
    }
            }
