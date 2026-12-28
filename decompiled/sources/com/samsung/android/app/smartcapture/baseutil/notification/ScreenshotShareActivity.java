package com.samsung.android.app.smartcapture.baseutil.notification;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.pkg.ShareUtils;
import java.io.File;
import java.util.HashMap;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class ScreenshotShareActivity extends BaseActivity {

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ int f13304s = 0;

    @Override // com.samsung.android.app.smartcapture.baseutil.notification.BaseActivity
    /* JADX INFO: renamed from: a */
    public final void mo6541a() {
        Log.m6501a("ScreenshotShareActivity", "doAction()");
        String str = this.f13275c;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getFilesDir().getAbsolutePath());
        File file = new File(AbstractC10177l0.m19441g(AbstractC0073a.m167s(sb2, File.separator, "Temp_Share"), "/"));
        FileUtils.m6406h(file);
        if (!file.exists() && !file.mkdirs()) {
            Log.m6502b("FileUtils", "Failed to create temporary folder for sharing");
        }
        File file2 = new File(file, new File(str).getName());
        FileUtils.m6400b(str, file2.getPath());
        this.f13274b = MediaUtils.m6435e(this, file2);
        if (DeviceUtils.m6301Z(this)) {
            new Handler().postDelayed(new Runnable() { // from class: com.samsung.android.app.smartcapture.baseutil.notification.ScreenshotShareActivity.1
                @Override // java.lang.Runnable
                public final void run() {
                    int i11 = ScreenshotShareActivity.f13304s;
                    ScreenshotShareActivity.this.m6552e();
                }
            }, 500L);
        } else {
            m6552e();
        }
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.notification.BaseActivity
    /* JADX INFO: renamed from: c */
    public final String mo6543c() {
        return "ScreenshotShareActivity";
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.notification.BaseActivity
    /* JADX INFO: renamed from: d */
    public final void mo6544d() {
        switch (this.f13273a) {
            case 5756:
                HashMap map = SamsungAnalyticsUtils.f12841a;
                SmartCaptureSamsungAnalyticsUtils.m6200f("342");
                SmartCaptureSamsungAnalyticsUtils.m6196b("342", "3422", "Smart select");
                break;
            case 5757:
                HashMap map2 = SamsungAnalyticsUtils.f12841a;
                SmartCaptureSamsungAnalyticsUtils.m6200f("342");
                SmartCaptureSamsungAnalyticsUtils.m6196b("342", "3422", "Screen write");
                break;
            case 5758:
                HashMap map3 = SamsungAnalyticsUtils.f12841a;
                SmartCaptureSamsungAnalyticsUtils.m6200f("342");
                SmartCaptureSamsungAnalyticsUtils.m6196b("342", "3422", "Screen capture");
                break;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m6552e() {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(this.f13276d);
        intent.putExtra("android.intent.extra.STREAM", this.f13274b);
        intent.setFlags(1);
        if (!DeviceUtils.m6303a0(getBaseContext())) {
            intent.putExtra("more_actions_quick_connect", 1);
        }
        Bundle bundle = new Bundle();
        bundle.putString("originalImageFilePath", this.f13275c);
        bundle.putBoolean("isSharingFromNotification", true);
        String string = getString(R.string.share_title);
        String strM6411m = FileUtils.m6411m(this, this.f13274b);
        ShareUtils.f13322a.getClass();
        try {
            startActivity(ShareUtils.Companion.m6561a(intent, string, "scroll_capture", bundle, strM6411m));
        } catch (ActivityNotFoundException e2) {
            Log.m6502b("ScreenshotShareActivity", e2.toString());
        }
        finish();
    }
}
