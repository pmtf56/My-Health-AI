package com.myhealthai.app;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.Calendar;

/**
 * Reminder JSON (from the web UI): [{id:int, title:str, h:0-23, m:0-59, on:bool, date:"YYYY-MM-DD" or ""}]
 * Daily reminders repeat every day; reminders with a date fire once.
 * Inexact alarms (setAndAllowWhileIdle) are used so no special exact-alarm permission is needed;
 * they can arrive a few minutes late when the phone is in Doze mode.
 */
final class Scheduler {
    private static final String PREFS = "mhai_native";
    private static final String KEY_REMINDERS = "reminders";
    private static final String KEY_IDS = "scheduled_ids";

    private Scheduler() {}

    static void saveAndSchedule(Context c, String json) {
        c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString(KEY_REMINDERS, json).apply();
        rescheduleAll(c);
    }

    private static PendingIntent pending(Context c, int id, String title) {
        Intent i = new Intent(c, AlarmReceiver.class);
        i.putExtra("id", id);
        i.putExtra("title", title);
        return PendingIntent.getBroadcast(c, id, i, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    static void rescheduleAll(Context c) {
        SharedPreferences sp = c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
        if (am == null) return;

        try {
            JSONArray old = new JSONArray(sp.getString(KEY_IDS, "[]"));
            for (int i = 0; i < old.length(); i++) am.cancel(pending(c, old.getInt(i), ""));
        } catch (JSONException ignored) { }

        JSONArray ids = new JSONArray();
        try {
            JSONArray arr = new JSONArray(sp.getString(KEY_REMINDERS, "[]"));
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.getJSONObject(i);
                if (!o.optBoolean("on", true)) continue;
                long at = nextTrigger(o);
                if (at <= 0) continue;
                int id = o.getInt("id");
                String title = o.optString("title", "Reminder");
                PendingIntent p = pending(c, id, title);
                if (Build.VERSION.SDK_INT >= 23) am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, p);
                else am.set(AlarmManager.RTC_WAKEUP, at, p);
                ids.put(id);
            }
        } catch (JSONException ignored) { }
        sp.edit().putString(KEY_IDS, ids.toString()).apply();
    }

    private static long nextTrigger(JSONObject o) {
        int h = o.optInt("h", 9), m = o.optInt("m", 0);
        String date = o.optString("date", "");
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        if (date.length() == 10) {
            try {
                String[] p = date.split("-");
                cal.set(Integer.parseInt(p[0]), Integer.parseInt(p[1]) - 1, Integer.parseInt(p[2]), h, m, 0);
            } catch (Exception e) {
                return -1;
            }
            return cal.getTimeInMillis() > System.currentTimeMillis() ? cal.getTimeInMillis() : -1;
        }
        cal.set(Calendar.HOUR_OF_DAY, h);
        cal.set(Calendar.MINUTE, m);
        if (cal.getTimeInMillis() <= System.currentTimeMillis() + 1000) cal.add(Calendar.DAY_OF_YEAR, 1);
        return cal.getTimeInMillis();
    }
}
