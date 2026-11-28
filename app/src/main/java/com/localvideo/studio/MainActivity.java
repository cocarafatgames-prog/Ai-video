package com.localvideo.studio;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputType;
import android.view.Menu;
import android.view.MenuItem;
import android.view.WindowManager;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;

/** Shows the Local AI Video Studio web page that runs on your PC. Works on Android 7.0+. */
public class MainActivity extends Activity {

    private static final String PREFS = "studio";
    private static final String KEY_URL = "server_url";
    private static final String DEFAULT_URL = "http://192.168.1.10:7860";
    private static final String ERROR_HTML =
            "<html><body style='font-family:sans-serif;padding:24px'>"
            + "<h2>Can't reach your PC</h2>"
            + "<p>1. Run <b>python app.py</b> on your PC.<br>"
            + "2. Phone and PC must be on the same Wi-Fi.<br>"
            + "3. Check the address: menu (top right) &gt; Change server address.</p>"
            + "</body></html>";

    private WebView web;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        web = new WebView(this);
        setContentView(web);

        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false);

        web.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                if (request.isForMainFrame()) {
                    view.loadDataWithBaseURL(null, ERROR_HTML, "text/html", "utf-8", null);
                }
            }
        });

        String url = prefs().getString(KEY_URL, null);
        if (url == null) {
            askForUrl(false);
        } else {
            web.loadUrl(url);
        }
    }

    private SharedPreferences prefs() {
        return getSharedPreferences(PREFS, MODE_PRIVATE);
    }

    private void askForUrl(boolean cancelable) {
        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_URI);
        input.setText(prefs().getString(KEY_URL, DEFAULT_URL));
        input.setSelectAllOnFocus(true);

        AlertDialog.Builder b = new AlertDialog.Builder(this)
                .setTitle("Your PC address")
                .setMessage("Type the link that app.py prints, e.g. http://192.168.1.10:7860")
                .setView(input)
                .setCancelable(cancelable)
                .setPositiveButton("OK", (d, which) -> {
                    String u = input.getText().toString().trim();
                    if (u.isEmpty()) {
                        return;
                    }
                    if (!u.startsWith("http://") && !u.startsWith("https://")) {
                        u = "http://" + u;
                    }
                    prefs().edit().putString(KEY_URL, u).apply();
                    web.loadUrl(u);
                });
        if (cancelable) {
            b.setNegativeButton("Cancel", null);
        }
        b.show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add(0, 1, 0, "Reload");
        menu.add(0, 2, 1, "Change server address");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == 1) {
            String url = prefs().getString(KEY_URL, null);
            if (url != null) {
                web.loadUrl(url);
            }
            return true;
        }
        if (item.getItemId() == 2) {
            askForUrl(true);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onBackPressed() {
        if (web.canGoBack()) {
            web.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
