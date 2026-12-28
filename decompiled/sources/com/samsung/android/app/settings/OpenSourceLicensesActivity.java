package com.samsung.android.app.settings;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MenuItem;
import android.webkit.WebView;
import com.samsung.android.app.settings.widget.RoundedCornerLinearLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.toolbar.view.SystemBarsPaddingLayout;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.data.result.CustomCodeBase;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.WeakHashMap;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p265kk.ViewOnLongClickListenerC6367c;
import p312n1.C7441d;

/* JADX INFO: loaded from: classes.dex */
public class OpenSourceLicensesActivity extends BaseScreenshotSettingsActivity {

    /* JADX INFO: renamed from: w2 */
    public static final /* synthetic */ int f9966w2 = 0;

    @Override // com.samsung.android.app.settings.BaseScreenshotSettingsActivity, p228j.AbstractActivityC5956p, p039c.AbstractActivityC1250l, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!DeviceUtils.m6309d0(this)) {
            m5475H(getResources().getConfiguration().orientation);
        }
        SystemBarsPaddingLayout systemBarsPaddingLayout = (SystemBarsPaddingLayout) findViewById(R.id.system_bars_padding);
        C7441d c7441d = new C7441d(4);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3880h0.m11279i(systemBarsPaddingLayout, c7441d);
    }

    @Override // com.samsung.android.app.settings.BaseScreenshotSettingsActivity, androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        setContentView(R.layout.aboutpage_open_source_license);
        m5476I(this, getString(R.string.about_page_link_open_source_license));
        if (!DeviceUtils.m6309d0(this)) {
            m5475H(getResources().getConfiguration().orientation);
        }
        getWindow().setFlags(512, 512);
        RoundedCornerLinearLayout roundedCornerLinearLayout = (RoundedCornerLinearLayout) findViewById(R.id.open_source_container);
        roundedCornerLinearLayout.f10117a.m18526b(15, getResources().getColor(R.color.settings_default_bg_color));
        roundedCornerLinearLayout.setRoundedCorners(15);
        WebView webView = (WebView) findViewById(R.id.open_source_license_view);
        if (webView == null) {
            return;
        }
        String strM8493j = AbstractC2834b.m8493j("<html><head></head><meta name='viewport' content='width=device-width, user-scalable=yes'/><body style='color:", "#" + Integer.toHexString(getResources().getColor(R.color.about_page_open_source_text_color) & CustomCodeBase.CUSTOM_CODE_VALUE_MASK), ";text-align:center;'><div style='display: inline-block; text-align:left;'><br></br><pre>%s</pre><br></br></div></body></html>");
        try {
            InputStream inputStreamOpen = getAssets().open("aboutpage_open_source_license_smartcapture.html");
            try {
                int iAvailable = inputStreamOpen.available();
                byte[] bArr = new byte[iAvailable];
                if (inputStreamOpen.read(bArr, 0, iAvailable) > 0) {
                    str = new String(bArr, StandardCharsets.UTF_8);
                    inputStreamOpen.close();
                } else {
                    inputStreamOpen.close();
                    str = "";
                }
            } catch (Throwable th2) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (IOException e2) {
            Log.m6502b("OpenSourceLicensesActivity", "readTextFromAsset : " + e2.getMessage());
        }
        webView.loadData(URLEncoder.encode(String.format(strM8493j, str), StandardCharsets.UTF_8).replaceAll("\\+", "%20"), "text/html", "utf-8");
        webView.setBackgroundColor(getResources().getColor(R.color.about_page_background_color, null));
        webView.getSettings().setDefaultTextEncodingName("UTF-8");
        webView.getSettings().setDefaultFontSize(13);
        webView.getSettings().setUseWideViewPort(true);
        webView.getSettings().setLoadWithOverviewMode(true);
        webView.getSettings().setSupportZoom(true);
        webView.getSettings().setBuiltInZoomControls(true);
        webView.getSettings().setDisplayZoomControls(false);
        webView.setOnLongClickListener(new ViewOnLongClickListenerC6367c(1));
        webView.setHapticFeedbackEnabled(false);
        webView.setLongClickable(false);
        SystemBarsPaddingLayout systemBarsPaddingLayout = (SystemBarsPaddingLayout) findViewById(R.id.system_bars_padding);
        C7441d c7441d = new C7441d(4);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3880h0.m11279i(systemBarsPaddingLayout, c7441d);
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
