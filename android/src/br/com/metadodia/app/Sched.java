package br.com.metadodia.app;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import org.json.JSONArray;
import org.json.JSONObject;

public class Sched {
    static final String P = "rem";

    static void save(Context c, String json) {
        c.getSharedPreferences(P, 0).edit().putString("list", json).apply();
        apply(c, json);
    }

    static void apply(Context c, String json) {
        AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
        SharedPreferences sp = c.getSharedPreferences(P, 0);
        int old = sp.getInt("n", 0);
        for (int i = 0; i < old; i++) {
            am.cancel(pi(c, i, "", ""));
        }
        int n = 0;
        try {
            JSONArray a = new JSONArray(json);
            long now = System.currentTimeMillis();
            for (int i = 0; i < a.length() && n < 60; i++) {
                JSONObject o = a.getJSONObject(i);
                long t = o.getLong("t");
                if (t <= now) continue;
                PendingIntent p = pi(c, n, o.optString("title"), o.optString("body"));
                am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, t, p);
                n++;
            }
        } catch (Exception e) {
            // ignora lista inválida
        }
        sp.edit().putInt("n", n).apply();
    }

    static PendingIntent pi(Context c, int i, String t, String b) {
        Intent in = new Intent(c, AlarmReceiver.class);
        in.putExtra("title", t);
        in.putExtra("body", b);
        in.putExtra("id", i);
        return PendingIntent.getBroadcast(c, i, in, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }
}
