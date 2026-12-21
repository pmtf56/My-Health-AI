package com.myhealthai.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class AlarmReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        int id = intent.getIntExtra("id", 0);
        String title = intent.getStringExtra("title");
        if (title == null || title.isEmpty()) title = "Reminder";
        Notifier.show(context, id, title);
        Scheduler.rescheduleAll(context); // sets tomorrow's alarm for daily reminders
    }
}
