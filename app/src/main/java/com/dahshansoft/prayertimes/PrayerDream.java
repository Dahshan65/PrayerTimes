package com.dahshansoft.prayertimes;

import android.graphics.Color;
import android.service.dreams.DreamService;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/**
 * شاشة التوقف (Screen saver): تعرض ساعة مواقيت الصلاة
 * عندما يكون الهاتف أو التلفزيون خاملاً أو على الشاحن.
 */
public class PrayerDream extends DreamService {

    private WebView web;

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setInteractive(false);   // أي لمسة أو زر تُنهي شاشة التوقف
        setFullscreen(true);
        setScreenBright(true);

        web = new WebView(this);
        web.setBackgroundColor(Color.parseColor("#0a2c34"));
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setAllowFileAccess(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setLoadWithOverviewMode(true);
        s.setUseWideViewPort(true);
        web.setWebViewClient(new WebViewClient());
        setContentView(web);
        // saver=1 يخفي أزرار الإعدادات داخل شاشة التوقف
        web.loadUrl("file:///android_asset/index.html?saver=1");
    }

    @Override
    public void onDetachedFromWindow() {
        if (web != null) {
            web.destroy();
            web = null;
        }
        super.onDetachedFromWindow();
    }
}
