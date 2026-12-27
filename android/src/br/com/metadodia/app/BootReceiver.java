package br.com.metadodia.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context c, Intent in) {
        String json = c.getSharedPreferences(Sched.P, 0).getString("list", "[]");
        Sched.apply(c, json);
    }
}
