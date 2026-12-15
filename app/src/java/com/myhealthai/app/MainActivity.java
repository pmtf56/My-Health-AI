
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
import java.util.*;

public class MainActivity extends Activity {

    LinearLayout messages;
    EditText input;
    ScrollView scroll;
    TextView loading;

    int bg = Color.rgb(12, 18, 32);
    int card = Color.rgb(28, 39, 58);
    int green = Color.rgb(0, 200, 170);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(bg);

        LinearLayout header = new LinearLayout(this);
        header.setPadding(20, 20, 20, 20);
        header.setOrientation(LinearLayout.VERTICAL);
        header.setBackgroundColor(card);

        TextView title = new TextView(this);
        title.setText("🤖 My Health AI");
        title.setTextSize(23);
        title.setTextColor(green);
        title.setTypeface(null, Typeface.BOLD);

        TextView subtitle = new TextView(this);
        subtitle.setText("Your Personal Health Assistant");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(13);

        header.addView(title);
        header.addView(subtitle);
        root.addView(header);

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
        bottom.setPadding(10, 10, 10, 10);
        bottom.setGravity(Gravity.CENTER_VERTICAL);
        bottom.setBackgroundColor(card);

        input = new EditText(this);
        input.setHint("Ask about your health...");
        input.setTextColor(Color.WHITE);
        input.setHintTextColor(Color.GRAY);
        input.setTextSize(15);
        input.setSingleLine(true);
        input.setPadding(15, 12, 15, 12);

        GradientDrawable inputBg = new GradientDrawable();
        inputBg.setColor(bg);
        inputBg.setCornerRadius(35);
        input.setBackground(inputBg);

        bottom.addView(input,
            new LinearLayout.LayoutParams(0, -2, 1)
        );

        Button send = new Button(this);
        send.setText("Send");
        send.setTextColor(Color.WHITE);
        send.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(green)
        );

        bottom.addView(send);

        root.addView(bottom);

        setContentView(root);

        addMessage("Hello Phyo Min Thu! 👋\n\nI'm your My Health AI assistant. How can I help you today?", false);

        send.setOnClickListener(v -> sendMessage());
    }

    void sendMessage() {
        String message = input.getText().toString().trim();

        if (message.isEmpty()) return;

        addMessage(message, true);
        input.setText("");

        InputMethodManager imm =
            (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);

        imm.hideSoftInputFromWindow(input.getWindowToken(), 0);

        addMessage("Your message has been received. AI connection is not configured yet. OpenAI API integration will be added in the next step.", false);
    }

    void addMessage(String text, boolean user) {

        TextView bubble = new TextView(this);
        bubble.setText(text);
        bubble.setTextSize(15);
        bubble.setTextColor(Color.WHITE);
        bubble.setPadding(16, 13, 16, 13);

        GradientDrawable shape = new GradientDrawable();
        shape.setColor(user ? Color.rgb(0, 130, 115) : card);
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

        params.gravity = user ? Gravity.RIGHT : Gravity.LEFT;

        bubble.setLayoutParams(params);

        messages.addView(bubble);

        scroll.post(() -> scroll.fullScroll(View.FOCUS_DOWN));
    }
}
