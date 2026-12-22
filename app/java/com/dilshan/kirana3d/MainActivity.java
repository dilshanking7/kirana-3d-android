package com.dilshan.kirana3d;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {

    private static final String APP_URL = "https://kirana-3d-shop.vercel.app/";
    private static final String APP_HOST = "kirana-3d-shop.vercel.app";

    private WebView web;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        web = new WebView(this);
        WebSettings settings = web.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);

        web.setWebChromeClient(new android.webkit.WebChromeClient() {});
        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri uri = request.getUrl();
                String url = uri == null ? "" : uri.toString();
                String low = url.toLowerCase();
                String host = uri == null || uri.getHost() == null ? "" : uri.getHost();

                if (host.equals(APP_HOST) || host.endsWith("." + APP_HOST)) {
                    return false;
                }

                if (low.startsWith("http://") || low.startsWith("https://")) {
                    try {
                        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                        startActivity(intent);
                    } catch (Exception ignored) {
                    }
                    return true;
                }
                return true;
            }

            @Override
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                if (request.isForMainFrame()) {
                    String html = "<!doctype html><meta name='viewport' content='width=device-width,initial-scale=1'>"
                            + "<div style='font-family:sans-serif;padding:32px;text-align:center;color:#2b1a0e'>"
                            + "<h1 style='font-size:24px'>Internet lag gayi?</h1>"
                            + "<p>Shop load nahi ho paaya. Internet check karke dobara try karo.</p>"
                            + "<p><a href='https://kirana-3d-shop.vercel.app' style='display:inline-block;padding:12px 18px;background:#6a2a92;color:white;border-radius:12px;text-decoration:none'>Refresh</a></p>"
                            + "</div>";
                    view.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null);
                }
            }
        });

        web.loadUrl(APP_URL);
        setContentView(web);
    }

    @Override
    public void onBackPressed() {
        if (web != null && web.canGoBack()) {
            web.goBack();
        } else {
            finish();
        }
    }

    @Override
    protected void onDestroy() {
        if (web != null) {
            web.destroy();
            web = null;
        }
        super.onDestroy();
    }
}