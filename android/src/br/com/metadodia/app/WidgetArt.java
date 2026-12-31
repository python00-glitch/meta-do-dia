package br.com.metadodia.app;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/** Desenha o widget em pixel art. Não depende do Android, para poder ser conferido fora do celular. */
public class WidgetArt {
    static final int BG = 0xFF2B1146, PANEL = 0xFF3B1B61, DEEP = 0xFF1E0B35, LINE = 0xFF0E0520, INK = 0xFFF6EDFF, MUTE = 0xFFB9A0D9,
        GOLD = 0xFFE8B923, GOLD_HI = 0xFFF9DC5C, GOLD_LO = 0xFFA87A10, GOOD = 0xFF62F2A4, GOOD_HI = 0xFFB6FFD6, GOOD_LO = 0xFF2FA56A, BAD = 0xFFFF6B8A, DARK = 0xFF2A1A00;
    static final int HEAD = 0, HERO = 1, BAR = 2, BTN = 3, TILES = 4, PROFIT = 5, NEXT = 6, CAL = 7, TIP = 8;
    static final String[] BILL = {"kkkkkkkkkkkkkkkk", "kLLLLLLLLLLLLLLk", "kLGGGGLkkkGGGGLk", "kLGDGLkkLLLGDGLk", "kLGGGLLkkLLGGGLk",
        "kLGGGLLLkkLGGGLk", "kLGDGGkkkLGGDGLk", "kLGGGGGGGGGGGGLk", "kLLLLLLLLLLLLLLk", "kkkkkkkkkkkkkkkk"};

    /** Áreas de toque em px: {esquerda, topo, direita, base}; null = não existe neste tamanho. */
    public int[] btn, next, cal;
    public String speech = "";

    private Pen p;
    private float u, w, h;
    private boolean rtl;
    private JSONObject L, day;

    public static JSONObject dayOf(JSONObject m, String iso) {
        JSONArray a = m.optJSONArray("days");
        for (int i = 0; a != null && i < a.length(); i++) {
            JSONObject d = a.optJSONObject(i);
            if (d != null && iso.equals(d.optString("d"))) return d;
        }
        return null;
    }

    /** m pode ser null (app nunca aberto). iso = data de hoje, aaaa-mm-dd. */
    public void draw(Pen pen, JSONObject m, String iso, int wpx, int hpx, float unit) {
        p = pen; u = unit; w = wpx / unit; h = hpx / unit;
        btn = null; next = null; cal = null;
        rtl = m != null && m.optInt("rtl") == 1;
        frame();
        if (m == null || m.optInt("off") == 1 || (day = dayOf(m, iso)) == null) {
            String s = m == null ? "ABRA O APP PARA COMEÇAR" : m.optString(m.optInt("off") == 1 ? "start" : "open");
            float sz = 9, lh = 14, cw = w - 28;
            List<String> ls = wrap(s, sz, cw, 4);
            float y = (h - ls.size() * lh - 18) / 2;
            bill(w / 2 - 12, y, 1.5f);
            y += 22;
            for (String l : ls) { text(l, w / 2, y, sz, INK, 1, cw); y += lh; }
            speech = "Meta do Dia. " + s;
            return;
        }
        L = m.optJSONObject("l");
        JSONObject mon = null;
        JSONArray cs = m.optJSONArray("cal");
        for (int i = 0; cs != null && i < cs.length(); i++)
            if (iso.startsWith(cs.optJSONObject(i).optString("m"))) mon = cs.optJSONObject(i);
        boolean v = "v".equals(m.optString("kind"));
        speech = "Meta do Dia. " + day.optString("lab") + " " + day.optString("big") + ". " + day.optString("sub") + ", " + day.optInt("pct") + "%. "
            + L.optString("a") + " " + day.optString("a") + ". " + L.optString("b") + " " + day.optString("b") + ". "
            + (day.has("n") ? L.optString("c") + " " + day.optString("n") + " " + day.optString("nv") + " " + day.optString("nw") + ". " : "") + day.optString("tip");
        if (h < 112) { strip(m, v); return; }

        boolean wide = w >= 250;
        float pad = w < 200 || h < 200 ? 12 : 16, g0 = h < 200 ? 5 : 8, x = pad, cw = w - 2 * pad, room = h - 2 * pad;
        List<String> tip = wrap(day.optString("tip"), 8, cw - 20, 9);
        int rows = mon == null ? 0 : (mon.optInt("o") + mon.optString("c").length() + 6) / 7;
        float[] need = new float[9];
        need[HEAD] = 11; need[HERO] = wide ? 44 : 40; need[BAR] = 20; need[BTN] = 36;
        need[TILES] = 60; need[PROFIT] = 50; need[NEXT] = 60;
        need[CAL] = 30 + rows * 15; need[TIP] = 26 + tip.size() * 11;
        int[] order = w >= 310 ? new int[]{HERO, BAR, TILES, HEAD, CAL, TIP} : wide ? new int[]{HERO, BAR, HEAD, NEXT, PROFIT, CAL, TIP} : new int[]{HERO, BAR, HEAD, BTN, NEXT, PROFIT, CAL, TIP};
        boolean[] on = new boolean[9];
        float used = 0; int n = 0;
        for (int b : order) {
            if (b == CAL && (rows == 0 || cw < 126)) continue;
            float add = need[b] + (n > 0 ? g0 : 0);
            if (used + add <= room + .5f) { on[b] = true; used += add; n++; }
        }
        float slack = Math.max(0, room - used), rh = 15;
        if (on[CAL]) { float g = Math.min(9, slack / rows); rh += g; slack -= g * rows; need[CAL] += g * rows; }
        if (slack > 0 && !on[CAL]) { float g = Math.min(8, slack * .3f); need[BAR] += g; slack -= g; }
        float gap = g0 + (n > 1 ? Math.min(12, slack / (n - 1)) : 0);
        float y = pad + Math.max(0, (slack - (gap - g0) * (n - 1)) / 2);
        for (int b = 0; b < 9; b++) {
            if (!on[b]) continue;
            if (b == HEAD) head(m, x, y, cw);
            if (b == HERO) hero(m, x, y, cw, wide);
            if (b == BAR) bar(x, y, cw, need[b], v);
            if (b == BTN) button(m, x, y, cw, 36);
            if (b == TILES) {
                float s = (cw - 12) * (cw < 320 ? .3f : .28f), nx = cw - 12 - 2 * s;
                tile(x, y, s, 60, L.optString("a"), day.optString("a"), v);
                tile(x + s + 6, y, s, 60, L.optString("b"), day.optString("b"), v);
                bill(x + 2 * s + 12, y, nx, 60);
            }
            if (b == PROFIT) profit(x, y, cw, v);
            if (b == NEXT) bill(x, y, cw, 60);
            if (b == CAL) calendar(m, mon, iso, x, y, cw, rh, rows);
            if (b == TIP) {
                panel(x, y, cw, need[b], DEEP);
                text(L.optString("tip"), x + 10, y + 8, 8, GOLD_HI, 0, cw - 20);
                float ty = y + 21;
                for (String l : tip) { text(l, x + 10, ty, 8, INK, 0, cw - 20); ty += 11; }
            }
            y += need[b] + gap;
        }
    }

    /* ---------- blocos ---------- */
    private void strip(JSONObject m, boolean v) {
        float pad = h < 70 ? 8 : 12, b = w >= 200 ? Math.min(56, h - 2 * pad) : 0, cw = w - 2 * pad - (b > 0 ? b + 10 : 0);
        float in = h - 2 * pad, bh = Math.min(20, in * .34f), big = Math.min(18, in - bh - 18), gap = Math.max(3, (in - 8 - big - bh) / 2);
        text(day.optString("lab"), pad, pad, 8, MUTE, 0, cw - 40);
        text(day.optInt("pct") + "%", pad + cw, pad, 8, GOLD_HI, 2, 38);
        text(day.optString("big"), pad, pad + 8 + gap, big, day.optInt("ok") == 1 ? GOOD : GOLD_HI, 0, cw);
        bar(pad, pad + in - bh, cw, bh, v);
        if (b > 0) {
            float bx = w - pad - b;
            box(bx, (h - b) / 2, b, b);
            float c = b / 2, t = Math.max(4, b / 10), a = b * .2f;
            r(bx + c - t / 2, h / 2 - a - 1, t, 2 * a, DARK); r(bx + c - a, h / 2 - t / 2 - 1, 2 * a, t, DARK);
            btn = area(bx - 4, (h - b) / 2 - 4, b + 8, b + 8);
        }
    }

    private void head(JSONObject m, float x, float y, float cw) {
        float ic = cw < 150 ? 0 : 22;
        if (ic > 0) bill(x, y, 1);
        text(m.optString("app"), x + ic, y + 1, 9, GOLD_HI, 0, cw - ic - 40);
        text(day.optInt("pct") + "%", x + cw, y + 1, 9, day.optInt("ok") == 1 ? GOOD : INK, 2, 40);
    }

    private void hero(JSONObject m, float x, float y, float cw, boolean wide) {
        float bw = wide ? Math.min(124, cw * .36f) : 0, tw = cw - (wide ? bw + 12 : 0);
        text(day.optString("lab"), x, y, 8, MUTE, 0, tw);
        text(day.optString("big"), x, y + 12, wide ? 20 : 17, day.optInt("ok") == 1 ? GOOD : INK, 0, tw);
        text(day.optString("sub"), x, y + (wide ? 36 : 33), 8, MUTE, 0, tw);
        if (wide) button(m, x + cw - bw, y + 2, bw, 40);
    }

    private void button(JSONObject m, float x, float y, float bw, float bh) {
        box(x, y, bw, bh);
        text("+ " + m.optString("btn"), x + bw / 2, y + bh / 2 - 6, 10, DARK, 1, bw - 14);
        btn = area(x, y - 4, bw, bh + 8);
    }

    private void box(float x, float y, float bw, float bh) {
        panel(x, y, bw, bh, GOLD);
        r(x + 3, y + 3, bw - 6, 2, GOLD_HI);
        r(x + 3, y + bh - 7, bw - 6, 4, GOLD_LO);
    }

    private void bar(float x, float y, float bw, float bh, boolean v) {
        r(x, y, bw, bh, LINE);
        float ix = x + 3, iy = y + 3, iw = bw - 6, ih = bh - 6;
        r(ix, iy, iw, ih, DEEP);
        int pct = day.optInt("pct");
        float max = Math.max(100, pct), g = Math.min(pct, 100) / max * iw, o = Math.max(0, pct - 100) / max * iw;
        if (pct > 0) g = Math.max(g, 3);
        band(ix, iy, g, ih, GOLD_HI, GOLD, GOLD_LO);
        if (o > 0) {
            if (v) band(ix + g, iy, o, ih, GOOD_HI, GOOD, GOOD_LO); else band(ix + g, iy, o, ih, 0xFFFFB3C3, BAD, 0xFFA83A55);
            r(ix + g - 1, iy, 2, ih, 0xFFFFFFFF);
        }
        for (float k = 12; k < iw - 2; k += 14) r(ix + k, iy, 2, ih, 0x591E0B35);
    }

    private void band(float x, float y, float bw, float bh, int a, int b, int c) {
        if (bw <= 0) return;
        float t = bh * .22f;
        r(x, y, bw, bh, b); r(x, y, bw, t, a); r(x, y + bh - t, bw, t, c);
    }

    private void tile(float x, float y, float tw, float th, String lab, String val, boolean good) {
        panel(x, y, tw, th, DEEP);
        text(lab, x + 8, y + 17, 8, MUTE, 0, tw - 14);
        text(val, x + 8, y + 33, 10, good ? GOOD : val.startsWith("-") ? BAD : INK, 0, tw - 14);
    }

    private void bill(float x, float y, float tw, float th) {
        panel(x, y, tw, th, DEEP);
        next = area(x, y, tw, th);
        if (!day.has("n")) {
            text(L.optString("c"), x + 9, y + 17, 8, MUTE, 0, tw - 16);
            text(L.optString("none"), x + 9, y + 33, 9, INK, 0, tw - 16);
            return;
        }
        int late = day.optInt("nl"), c = late == 2 ? BAD : late == 1 ? GOLD_HI : MUTE;
        r(x + 3, y + 3, 4, th - 6, color(day.optString("nc")));
        text(L.optString("c"), x + 13, y + 8, 7.5f, MUTE, 0, tw - 20);
        text(day.optString("n"), x + 13, y + 20, 8, INK, 0, tw - 20);
        text(day.optString("nv"), x + 13, y + 32, 8, INK, 0, tw - 20);
        text(day.optString("nw"), x + 13, y + 44, 8, c, 0, tw - 20);
    }

    private void profit(float x, float y, float tw, boolean v) {
        panel(x, y, tw, 50, DEEP);
        String[] k = {L.optString("a"), L.optString("b")}, val = {day.optString("a"), day.optString("b")};
        for (int i = 0; i < 2; i++) {
            float ty = y + 10 + i * 20;
            text(k[i], x + 8, ty + 1, 8, MUTE, 0, tw - 22 - Math.min((tw - 16) * .6f, ms(val[i], 9)));
            text(val[i], x + tw - 8, ty, 9, v ? GOOD : val[i].startsWith("-") ? BAD : INK, 2, (tw - 16) * .6f);
        }
    }

    private void calendar(JSONObject m, JSONObject mon, String iso, float x, float y, float cw, float rh, int rows) {
        text(mon.optString("t"), x, y, 8, GOLD_HI, 0, cw);
        float c = cw / 7, gy = y + 28;
        JSONArray dw = m.optJSONArray("dw");
        for (int i = 0; i < 7; i++) text(dw.optString(i), x + c * (i + .5f), y + 15, 7.5f, MUTE, 1, c);
        String st = mon.optString("c"), mk = mon.optString("k");
        int o = mon.optInt("o"), today = Integer.parseInt(iso.substring(8));
        for (int i = 0; i < st.length(); i++) {
            float dx = x + c * ((o + i) % 7), dy = gy + rh * ((o + i) / 7), bw = c - 2, bh = rh - 2;
            char s = st.charAt(i);
            boolean now = i + 1 == today;
            if (now) r(dx, dy, bw, bh, GOLD_HI);
            float q = now ? 1.5f : 0;
            r(dx + q, dy + q, bw - 2 * q, bh - 2 * q, s == 'g' ? 0xFF2A5A50 : s == 'b' ? 0xFF6A2850 : DEEP);
            int k = Character.digit(mk.charAt(i), 16);
            text(String.valueOf(i + 1), dx + bw / 2, dy + (bh - (bh >= 19 && k > 0 ? 12 : 8)) / 2, 8, now ? GOLD_HI : INK, 1, bw);
            int[] cs = {BAD, GOOD, GOLD_HI, 0xFFFFFFFF};
            int nn = Integer.bitCount(k);
            float mw = bh >= 19 ? 3 : 2, sx = bh >= 19 ? dx + bw / 2 - (nn * (mw + 1) - 1) / 2 : dx + bw - nn * (mw + 1) - 1, sy = dy + bh - mw - 2;
            for (int j = 0; j < 4; j++) if ((k >> j & 1) == 1) { r(sx, sy, mw, mw, cs[j]); sx += mw + 1; }
        }
        cal = area(x, y - 4, cw, 32 + rows * rh);
    }

    /* ---------- base ---------- */
    private void frame() {
        float c = 3;
        int[] in = {6, 4, 3, 2, 1, 1};
        for (int i = 0; i < in.length; i++) {
            raw(in[i] * c, i * c, w - 2 * in[i] * c, c, LINE);
            raw(in[i] * c, h - (i + 1) * c, w - 2 * in[i] * c, c, LINE);
        }
        raw(0, 6 * c, w, h - 12 * c, LINE);
        for (int i = 1; i < in.length; i++) {
            float q = Math.max(in[i], in[i - 1]) * c + (i > 3 ? c : 0);
            raw(q, i * c, w - 2 * q, c, i == 1 ? PANEL : BG);
            raw(q, h - (i + 1) * c, w - 2 * q, c, BG);
        }
        raw(c, 6 * c, w - 2 * c, h - 12 * c, BG);
    }

    private void panel(float x, float y, float pw, float ph, int c) {
        r(x + 3, y, pw - 6, ph, LINE); r(x, y + 3, pw, ph - 6, LINE);
        r(x + 3, y + 3, pw - 6, ph - 6, c);
    }

    private void bill(float x, float y, float c) {
        float bx = rtl ? w - x - 16 * c : x;
        for (int j = 0; j < BILL.length; j++) for (int i = 0; i < 16; i++) {
            char k = BILL[j].charAt(i);
            raw(bx + i * c, y + j * c, c, c, k == 'k' ? 0xFF123D27 : k == 'L' ? 0xFF9BE8B8 : k == 'G' ? 0xFF2FA86A : 0xFF1C6E44);
        }
    }

    private void raw(float x, float y, float rw, float rh, int c) {
        float a = Math.round(x * u), b = Math.round(y * u);
        p.rect(a, b, Math.round((x + rw) * u) - a, Math.round((y + rh) * u) - b, c);
    }

    private void r(float x, float y, float rw, float rh, int c) { raw(rtl ? w - x - rw : x, y, rw, rh, c); }

    private int[] area(float x, float y, float aw, float ah) {
        float ax = rtl ? w - x - aw : x;
        return new int[]{Math.max(0, Math.round(ax * u)), Math.max(0, Math.round(y * u)), Math.min(Math.round(w * u), Math.round((ax + aw) * u)), Math.min(Math.round(h * u), Math.round((y + ah) * u))};
    }

    private float ms(String s, float sz) { return p.measure(s, sz * u) / u; }

    /** al: 0 início, 1 centro, 2 fim. Reduz até 75% e só então corta com reticências. */
    private void text(String s, float x, float y, float sz, int c, int al, float max) {
        if (s.length() == 0 || max <= 0) return;
        float z = sz, tw = ms(s, z);
        if (tw > max) { z = Math.max(sz * (sz > 12 ? .5f : sz >= 10 ? .6f : .75f), z * max / tw); tw = ms(s, z); }
        float px = z * u, snap = (float) Math.floor(px / 8) * 8;
        if (snap >= px * .9f) { z = snap / u; tw = ms(s, z); }
        if (tw > max + .5f) {
            int n = s.length();
            while (n > 1 && ms(s.substring(0, n).trim() + "…", z) > max) n--;
            s = s.substring(0, n).trim() + "…"; tw = ms(s, z);
        }
        float tx = al == 0 ? x : al == 1 ? x - tw / 2 : x - tw;
        if (rtl) tx = w - tx - tw;
        p.text(s, Math.round(tx * u), Math.round((y + (sz - z) / 2 + z) * u), z * u, c);
    }

    private List<String> wrap(String s, float sz, float max, int lim) {
        List<String> o = new ArrayList<String>();
        boolean sp = s.indexOf(' ') > 0;
        String cur = "";
        String[] ws = sp ? s.split(" ") : s.split("(?!^)");
        for (String t : ws) {
            String c = cur.length() == 0 ? t : cur + (sp ? " " : "") + t;
            if (cur.length() > 0 && ms(c, sz) > max) { o.add(cur); cur = t; } else cur = c;
        }
        if (cur.length() > 0) o.add(cur);
        while (o.size() > lim) o.remove(o.size() - 1);
        return o;
    }

    static int color(String s) {
        try { return 0xFF000000 | Integer.parseInt(s.substring(1), 16); } catch (Exception e) { return GOLD; }
    }
}
