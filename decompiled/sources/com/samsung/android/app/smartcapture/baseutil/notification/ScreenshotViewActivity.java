package com.samsung.android.app.smartcapture.baseutil.notification;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Handler;
import android.provider.Settings;
import android.widget.Toast;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.util.HashMap;
import p491v.RunnableC10523f1;

/* JADX INFO: loaded from: classes.dex */
public class ScreenshotViewActivity extends BaseActivity {

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ int f13306s = 0;

    @Override // com.samsung.android.app.smartcapture.baseutil.notification.BaseActivity
    /* JADX INFO: renamed from: a */
    public final void mo6541a() {
        Log.m6501a("ScreenshotViewActivity", "doAction()");
        if (DeviceUtils.m6301Z(this)) {
            new Handler().postDelayed(new RunnableC10523f1(12, this), 500L);
        } else {
            m6553e();
        }
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.notification.BaseActivity
    /* JADX INFO: renamed from: c */
    public final String mo6543c() {
        return "ScreenshotViewActivity";
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.notification.BaseActivity
    /* JADX INFO: renamed from: d */
    public final void mo6544d() {
        switch (this.f13273a) {
            case 5756:
                HashMap map = SamsungAnalyticsUtils.f12841a;
                SmartCaptureSamsungAnalyticsUtils.m6200f("342");
                SmartCaptureSamsungAnalyticsUtils.m6196b("342", "3421", "Smart select");
                break;
            case 5757:
                HashMap map2 = SamsungAnalyticsUtils.f12841a;
                SmartCaptureSamsungAnalyticsUtils.m6200f("342");
                SmartCaptureSamsungAnalyticsUtils.m6196b("342", "3421", "Screen write");
                break;
            case 5758:
                HashMap map3 = SamsungAnalyticsUtils.f12841a;
                SmartCaptureSamsungAnalyticsUtils.m6200f("342");
                SmartCaptureSamsungAnalyticsUtils.m6196b("342", "3421", "Screen capture");
                break;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m6553e() {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(this.f13274b, this.f13276d);
            intent.putExtra("AbsolutePath", this.f13275c);
            intent.setFlags(276856833);
            startActivity(intent);
        } catch (ActivityNotFoundException e2) {
            Log.m6502b("ScreenshotViewActivity", "ActivityNotFoundException occured. " + e2);
            HashMap map = DeviceUtils.f12964a;
            boolean z9 = true;
            if (Settings.System.getInt(getContentResolver(), "minimal_battery_use", 0) != 1) {
                z9 = false;
            }
            if (!z9) {
                Toast.makeText(this, getString(R.string.install_an_image_viewer_to_see_this_screenshot), 0).show();
            } else if (DeviceUtils.m6327m0(this)) {
                Toast.makeText(this, getString(R.string.cant_open_image_viewer_app_in_ps, getString(R.string.reserve_battery_mode)), 0).show();
            } else if (DeviceUtils.m6292Q()) {
                Toast.makeText(this, getString(R.string.cant_open_image_viewer_app_in_mpsm), 0).show();
            } else {
                Toast.makeText(this, getString(R.string.unable_to_open_ps_in_upsm, getString(R.string.image_viewer)), 0).show();
            }
        } finally {
            finish();
        }
    }
}
