
package com.myhealthai.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.view.ViewGroup;
import android.text.TextUtils;

public class MainActivity extends Activity {

    LinearLayout messages;
    EditText input;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.rgb(12,18,32));

        TextView title = new TextView(this);
        title.setText("🤖 My Health AI");
        title.setTextSize(25);
        title.setTextColor(Color.rgb(0,220,180));
        title.setPadding(20,25,20,20);
        root.addView(title);

        ScrollView scroll = new ScrollView(this);

        messages = new LinearLayout(this);
        messages.setOrientation(LinearLayout.VERTICAL);
        messages.setPadding(15,15,15,15);

        scroll.addView(messages);

        root.addView(scroll,
            new LinearLayout.LayoutParams(
                -1,0,1
            )
        );

        LinearLayout bottom = new LinearLayout(this);
        bottom.setPadding(10,10,10,10);
        bottom.setGravity(Gravity.CENTER_VERTICAL);

        input = new EditText(this);
        input.setSingleLine(true);
        input.setHint("Ask about your health...");
        input.setTextColor(Color.WHITE);
        input.setHintTextColor(Color.GRAY);

        bottom.addView(input,
            new LinearLayout.LayoutParams(
                0,-2,1
            )
        );

        Button send = new Button(this);
        send.setText("Send");

        bottom.addView(send);
        root.addView(bottom);

        setContentView(root);

        addMessage(
            "မင်္ဂလာပါ Phyo Min Thu! 👋\nMy Health AI မှ ကြိုဆိုပါတယ်။",
            false
        );

        send.setOnClickListener(v -> {

            String question =
                input.getText().toString().trim();

            if (TextUtils.isEmpty(question)) return;

            addMessage(question,true);
            input.setText("");

            addMessage(
                "AI ချိတ်ဆက်မှုကို နောက်တစ်ဆင့်မှာ ထည့်သွင်းပါမယ်။",
                false
            );
        });
    }

    void addMessage(String text, boolean user) {

        TextView bubble = new TextView(this);

        bubble.setText(text);
        bubble.setTextColor(Color.WHITE);
        bubble.setTextSize(15);
        bubble.setPadding(16,14,16,14);

        bubble.setBackgroundColor(
            user ?
            Color.rgb(0,130,115) :
            Color.rgb(28,39,58)
        );

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                -2,-2
            );

        params.setMargins(5,8,5,8);

        params.gravity = user ?
            Gravity.RIGHT :
            Gravity.LEFT;

        messages.addView(bubble,params);
    }
}

