package br.com.metadodia.app;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.json.JSONObject;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.view.inputmethod.InputMethodManager;
import android.webkit.JavascriptInterface;
import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;

public class MainActivity extends Activity {
    private WebView wv;
    private PermissionRequest pending;
    private String go;
    private boolean ready;

    public class Bridge {
        @JavascriptInterface
        public void schedule(String json) {
            Sched.save(MainActivity.this, json);
        }

        @JavascriptInterface
        public void openUrl(final String url) {
            if (url == null || !(url.startsWith("https://") || url.startsWith("http://"))) return;
            runOnUiThread(new Runnable() {
                public void run() {
                    try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url))); } catch (Exception e) { }
                }
            });
        }

        @JavascriptInterface
        public void getText(final String url, final String cb) {
            if (url == null || !url.startsWith("https://") || cb == null || !cb.matches("[A-Za-z_$][A-Za-z0-9_$.]*")) return;
            new Thread(new Runnable() {
                public void run() {
                    String txt = null;
                    HttpURLConnection c = null;
                    try {
                        c = (HttpURLConnection) new URL(url).openConnection();
                        c.setConnectTimeout(8000); c.setReadTimeout(8000); c.setUseCaches(false);
                        if (c.getResponseCode() == 200) {
                            InputStream in = c.getInputStream();
                            ByteArrayOutputStream bo = new ByteArrayOutputStream();
                            byte[] b = new byte[8192]; int n, tot = 0;
                            while ((n = in.read(b)) > 0 && tot < 300000) { bo.write(b, 0, n); tot += n; }
                            in.close();
                            txt = bo.toString("UTF-8");
                        }
                    } catch (Exception e) {
                    } finally { if (c != null) c.disconnect(); }
                    final String js = cb + "(" + (txt == null ? "null" : JSONObject.quote(txt)) + ")";
                    runOnUiThread(new Runnable() {
                        public void run() { if (wv != null) wv.evaluateJavascript(js, null); }
                    });
                }
            }).start();
        }

        @JavascriptInterface
        public void widget(String json) {
            MetaWidget.save(getApplicationContext(), json);
        }

        @JavascriptInterface
        public void askNotif() {
            runOnUiThread(new Runnable() {
                public void run() {
                    if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission("android.permission.POST_NOTIFICATIONS") != PackageManager.PERMISSION_GRANTED) {
                        requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 8);
                    }
                }
            });
        }
    }

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(0xFF2B1146);
        wv = new WebView(this);
        wv.setBackgroundColor(0xFF2B1146);
        root.addView(wv, new FrameLayout.LayoutParams(-1, -1));
        setContentView(root);
        root.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
            public WindowInsets onApplyWindowInsets(View v, WindowInsets in) {
                v.setPadding(in.getSystemWindowInsetLeft(), in.getSystemWindowInsetTop(), in.getSystemWindowInsetRight(), in.getSystemWindowInsetBottom());
                return in.consumeSystemWindowInsets();
            }
        });
        WebSettings s = wv.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setAllowFileAccess(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        wv.addJavascriptInterface(new Bridge(), "AndroidApp");
        if (state == null) take(getIntent());
        wv.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView v, String url) {
                ready = true;
                open();
            }
        });
        wv.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onPermissionRequest(final PermissionRequest request) {
                runOnUiThread(new Runnable() {
                    public void run() {
                        if (checkSelfPermission(Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                            pending = request;
                            requestPermissions(new String[]{Manifest.permission.CAMERA}, 7);
                        } else {
                            request.grant(request.getResources());
                        }
                    }
                });
            }
        });
        wv.loadUrl("file:///android_asset/index.html");
    }

    @Override
    protected void onNewIntent(Intent in) {
        super.onNewIntent(in);
        take(in);
        if (ready) open();
    }

    /** Toque no widget: só aceita os destinos conhecidos. */
    private void take(Intent in) {
        go = null;
        if (in == null || (in.getFlags() & Intent.FLAG_ACTIVITY_LAUNCHED_FROM_HISTORY) != 0) return;
        String k = in.getStringExtra("go");
        if ("venda".equals(k) || "contas".equals(k) || "agenda".equals(k) || "hoje".equals(k)) go = k;
    }

    private void open() {
        if (go == null) return;
        final boolean kb = "venda".equals(go);
        if (kb) wv.requestFocus();
        wv.evaluateJavascript("window.wgGo&&wgGo('" + go + "')", null);
        go = null;
        if (kb) wv.postDelayed(new Runnable() {
            public void run() {
                wv.evaluateJavascript("document.activeElement&&document.activeElement.tagName==='INPUT'", new android.webkit.ValueCallback<String>() {
                    public void onReceiveValue(String v) {
                        if ("true".equals(v)) ((InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE)).showSoftInput(wv, 0);
                    }
                });
            }
        }, 400);
    }

    @Override
    public void onRequestPermissionsResult(int code, String[] perms, int[] res) {
        if (code == 7 && pending != null) {
            if (res.length > 0 && res[0] == PackageManager.PERMISSION_GRANTED) {
                pending.grant(pending.getResources());
            } else {
                pending.deny();
            }
            pending = null;
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (wv != null) {
            wv.evaluateJavascript("window.wgNow&&wgNow()", null);
            wv.onPause();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (wv != null) wv.onResume();
    }
}
