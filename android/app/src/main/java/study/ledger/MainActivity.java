package study.ledger;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.webkit.WebViewAssetLoader;
import androidx.webkit.WebViewClientCompat;

/** Full-screen WebView that serves the bundled prototype from https://appassets.androidplatform.net/assets/www/. */
public class MainActivity extends Activity {
  private WebView web;

  @SuppressLint("SetJavaScriptEnabled")
  @Override protected void onCreate(Bundle saved) {
    super.onCreate(saved);
    Window w = getWindow();
    w.setStatusBarColor(Color.WHITE);
    w.setNavigationBarColor(Color.WHITE);
    w.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | (android.os.Build.VERSION.SDK_INT >= 26 ? View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR : 0));

    final WebViewAssetLoader loader = new WebViewAssetLoader.Builder()
        .addPathHandler("/assets/", new WebViewAssetLoader.AssetsPathHandler(this)).build();
    web = new WebView(this);
    web.setBackgroundColor(Color.WHITE);
    WebSettings s = web.getSettings();
    s.setJavaScriptEnabled(true);
    s.setDomStorageEnabled(true);           // the prototype keeps its sample data in localStorage
    s.setAllowFileAccess(false);
    s.setTextZoom(100);                      // keep dp-accurate layout regardless of system font size
    web.setWebViewClient(new WebViewClientCompat() {
      @Override public WebResourceResponse shouldInterceptRequest(WebView v, WebResourceRequest r) { return loader.shouldInterceptRequest(r.getUrl()); }
    });
    setContentView(web);
    if (saved != null) web.restoreState(saved);
    else web.loadUrl("https://appassets.androidplatform.net/assets/www/index.html");
  }

  @Override protected void onSaveInstanceState(Bundle out) { super.onSaveInstanceState(out); web.saveState(out); }

  /** Android Back drives the prototype's own back navigation; exits only from its root screen. */
  @SuppressWarnings("deprecation")
  @Override public void onBackPressed() {
    web.evaluateJavascript("(window.__ppBack && window.__ppBack()) ? 'y' : 'n'", v -> {
      if (v == null || !v.contains("y")) finish();
    });
  }
}
