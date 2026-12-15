
package com.myhealthai.app;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.view.*;
import android.widget.*;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;

public class MainActivity extends Activity {

    LinearLayout mainLayout;

    int bgColor = Color.rgb(12, 18, 32);
    int cardColor = Color.rgb(25, 35, 55);
    int accentColor = Color.rgb(0, 200, 170);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);

        mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setPadding(22, 30, 22, 30);
        mainLayout.setBackgroundColor(bgColor);

        scroll.addView(mainLayout);
        setContentView(scroll);

        addText("MY HEALTH AI", 27, accentColor, true);
        addText("Your Personal AI Health Assistant", 14, Color.LTGRAY, false);

        addSpace(30);

        addText("Welcome back,", 17, Color.WHITE, false);
        addText("Phyo Min Thu 👋", 25, Color.WHITE, true);

        addSpace(25);

        addCard("❤️  Health Dashboard",
                "Monitor your health and wellness.");

        addCard("🤖  AI Health Assistant",
                "Ask questions about your health.");

        addCard("📄  AI Report Analyzer",
                "Analyze your health reports.");

        addCard("🔔  Health Reminders",
                "Stay on track with your health routine.");

        addSpace(25);

        addText("Your Health Matters ❤️", 18,
                accentColor, true);

        addText("Powered by My Health AI",
                13, Color.LTGRAY, false);
    }

    void addText(String text, int size,
                 int color, boolean bold) {

        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextSize(size);
        tv.setTextColor(color);
        tv.setPadding(0, 5, 0, 5);

        if (bold) {
            tv.setTypeface(null, Typeface.BOLD);
        }

        mainLayout.addView(tv);
    }

    void addSpace(int height) {
        View space = new View(this);
        mainLayout.addView(space,
                new LinearLayout.LayoutParams(
                        1, height));
    }

    void addCard(String title, String description) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(20, 20, 20, 20);

        GradientDrawable shape = new GradientDrawable();
        shape.setColor(cardColor);
        shape.setCornerRadius(24);
        card.setBackground(shape);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        -1, -2);

        params.setMargins(0, 0, 0, 16);

        card.setLayoutParams(params);

        TextView heading = new TextView(this);
        heading.setText(title);
        heading.setTextSize(19);
        heading.setTextColor(Color.WHITE);
        heading.setTypeface(null, Typeface.BOLD);

        TextView detail = new TextView(this);
        detail.setText(description);
        detail.setTextSize(14);
        detail.setTextColor(Color.LTGRAY);
        detail.setPadding(0, 10, 0, 0);

        card.addView(heading);
        card.addView(detail);

        mainLayout.addView(card);
    }
}
