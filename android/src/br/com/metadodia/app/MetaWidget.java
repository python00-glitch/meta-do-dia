package br.com.metadodia.app;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RemoteViews;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import org.json.JSONObject;

/** Widget da tela inicial. Os números vêm prontos do app (Bridge.widget), um conjunto por dia, para 14 dias. */
public class MetaWidget extends AppWidgetProvider {
    static final String P = "wg", TICK = "br.com.metadodia.app.WG_TICK";
    private static Typeface font;

    /** Cada tamanho é uma opção própria na lista de widgets; o desenho é o mesmo e se adapta. */
    public static class Faixa extends MetaWidget { }
    public static class Pequeno extends MetaWidget { }
    public static class Alto extends MetaWidget { }
    public static class Grande extends MetaWidget { }
    private static final Class<?>[] ALL = {MetaWidget.class, Faixa.class, Pequeno.class, Alto.class, Grande.class};

    static void save(Context c, String json) {
        c.getSharedPreferences(P, 0).edit().putString("j", json).apply();
        refresh(c);
    }

    static void refresh(Context c) {
        AppWidgetManager am = AppWidgetManager.getInstance(c);
        if (am == null) return;
        int n = 0;
        for (Class<?> k : ALL) {
            int[] ids = am.getAppWidgetIds(new ComponentName(c, k));
            if (ids == null) continue;
            for (int id : ids) paint(c, am, id);
            n += ids.length;
        }
        if (n > 0) midnight(c);
    }

    @Override
    public void onReceive(Context c, Intent in) {
        String a = in.getAction();
        if (TICK.equals(a) || Intent.ACTION_TIME_CHANGED.equals(a) || Intent.ACTION_TIMEZONE_CHANGED.equals(a)) refresh(c);
        else super.onReceive(c, in);
    }

    @Override
    public void onUpdate(Context c, AppWidgetManager am, int[] ids) {
        for (int id : ids) paint(c, am, id);
        midnight(c);
    }

    @Override
    public void onAppWidgetOptionsChanged(Context c, AppWidgetManager am, int id, Bundle o) { paint(c, am, id); }

    @Override
    public void onDisabled(Context c) {
        AppWidgetManager am = AppWidgetManager.getInstance(c);
        for (Class<?> k : ALL) {
            int[] ids = am.getAppWidgetIds(new ComponentName(c, k));
            if (ids != null && ids.length > 0) return;
        }
        ((AlarmManager) c.getSystemService(Context.ALARM_SERVICE)).cancel(tick(c));
    }

    private static PendingIntent tick(Context c) {
        Intent i = new Intent(c, MetaWidget.class).setAction(TICK);
        return PendingIntent.getBroadcast(c, 9001, i, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    /** Vira o dia sem precisar abrir o app. */
    private static void midnight(Context c) {
        Calendar k = Calendar.getInstance();
        k.add(Calendar.DAY_OF_MONTH, 1);
        k.set(Calendar.HOUR_OF_DAY, 0); k.set(Calendar.MINUTE, 0); k.set(Calendar.SECOND, 5); k.set(Calendar.MILLISECOND, 0);
        ((AlarmManager) c.getSystemService(Context.ALARM_SERVICE)).set(AlarmManager.RTC, k.getTimeInMillis(), tick(c));
    }

    private static void paint(Context c, AppWidgetManager am, int id) {
        JSONObject m = null;
        try { m = new JSONObject(c.getSharedPreferences(P, 0).getString("j", "")); } catch (Exception e) { m = null; }
        String iso = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
        Bundle o = am.getAppWidgetOptions(id);
        int w0 = o.getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_WIDTH), w1 = o.getInt(AppWidgetManager.OPTION_APPWIDGET_MAX_WIDTH),
            h0 = o.getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_HEIGHT), h1 = o.getInt(AppWidgetManager.OPTION_APPWIDGET_MAX_HEIGHT);
        AppWidgetProviderInfo in = am.getAppWidgetInfo(id);
        float den = c.getResources().getDisplayMetrics().density;
        if (w0 <= 0) w0 = in == null ? 320 : Math.round(in.minWidth / den);
        if (h1 <= 0) h1 = h0 > 0 ? h0 : in == null ? 180 : Math.round(in.minHeight / den);
        if (w1 <= 0) w1 = w0;
        if (h0 <= 0) h0 = h1;
        try {
            RemoteViews port = view(c, m, iso, w0, h1, id);
            am.updateAppWidget(id, w0 == w1 && h0 == h1 ? port : new RemoteViews(view(c, m, iso, w1, h0, id), port));
        } catch (RuntimeException e) {
            // mantém o desenho anterior se os dados vierem inválidos
        }
    }

    private static RemoteViews view(Context c, JSONObject m, String iso, int wd, int hd, int id) {
        DisplayMetrics dm = c.getResources().getDisplayMetrics();
        wd = Math.max(80, wd); hd = Math.max(40, hd);
        float den = dm.density, u = den, cap = .6f * dm.widthPixels * dm.heightPixels;
        if (wd * hd * u * u > cap) u = (float) Math.sqrt(cap / (wd * hd));
        int w = Math.round(wd * u), h = Math.round(hd * u);
        Bitmap b = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        if (font == null) font = Typeface.createFromAsset(c.getAssets(), "ps2p.ttf");
        WidgetArt art = new WidgetArt();
        art.draw(new CanvasPen(new Canvas(b)), m, iso, w, h, u);
        RemoteViews v = new RemoteViews(c.getPackageName(), id("layout", "widget", c));
        v.setImageViewBitmap(id("id", "wg_img", c), b);
        v.setContentDescription(id("id", "wg_img", c), art.speech);
        v.setOnClickPendingIntent(id("id", "wg_img", c), go(c, "hoje", 1));
        float k = den / u;
        hit(c, v, "wg_btn", art.btn, w, h, k, go(c, "venda", 2));
        hit(c, v, "wg_next", art.next, w, h, k, go(c, "contas", 3));
        hit(c, v, "wg_cal", art.cal, w, h, k, go(c, "agenda", 4));
        return v;
    }

    private static void hit(Context c, RemoteViews v, String n, int[] a, int w, int h, float k, PendingIntent pi) {
        int box = id("id", n + "_box", c);
        v.setViewVisibility(box, a == null ? View.GONE : View.VISIBLE);
        if (a == null) return;
        v.setViewPadding(box, Math.round(a[0] * k), Math.round(a[1] * k), Math.round((w - a[2]) * k), Math.round((h - a[3]) * k));
        v.setOnClickPendingIntent(id("id", n, c), pi);
    }

    private static PendingIntent go(Context c, String k, int code) {
        Intent i = new Intent(c, MainActivity.class).putExtra("go", k);
        i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        return PendingIntent.getActivity(c, 9100 + code, i, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    private static int id(String type, String name, Context c) { return c.getResources().getIdentifier(name, type, c.getPackageName()); }

    private static class CanvasPen implements Pen {
        private final Canvas c;
        private final Paint f = new Paint(), t = new Paint(Paint.ANTI_ALIAS_FLAG);
        CanvasPen(Canvas c) { this.c = c; t.setTypeface(font); }
        public void rect(float x, float y, float w, float h, int argb) { f.setColor(argb); c.drawRect(x, y, x + w, y + h, f); }
        public void text(String s, float x, float b, float size, int argb) { t.setColor(argb); t.setTextSize(size); c.drawText(s, x, b, t); }
        public float measure(String s, float size) { t.setTextSize(size); return t.measureText(s); }
    }
}
