package net.bible.android.view.activity.page;

import net.bible.android.activity.R;
import net.bible.android.view.activity.base.ActivityBase;
import android.os.Bundle;
import android.util.Log;
import android.webkit.WebSettings;
import android.webkit.WebView;

/**
 * Full-screen visual effects demo using HTML5 canvas.
 * Displays an animated aurora / sacred-geometry / particle scene
 * with cycling Bible verses.
 *
 * @author Claude
 * @see gnu.lgpl.License for license details.
 */
public class VisualEffectsDemo extends ActivityBase {

    private static final String TAG = "VisualEffectsDemo";

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.i(TAG, "Displaying Visual Effects Demo");
        setContentView(R.layout.visual_effects_demo);

        WebView webView = (WebView) findViewById(R.id.visual_effects_webview);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        // Allow hardware-accelerated canvas on capable devices
        settings.setBuiltInZoomControls(false);

        webView.loadUrl("file:///android_asset/visual_effects_demo.html");
    }
}
