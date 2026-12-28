package com.samsung.android.app.smartcapture.screenshot.singlescreenshot;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public class GlobalScreenshotInterface {

    /* JADX INFO: renamed from: d */
    public static final Object[][] f15080d = {new Object[]{"hardKeyCapture", 1}, new Object[]{"palmSweep", 2}, new Object[]{"quickPanel", 3}, new Object[]{"knoxDesktop", 4}, new Object[]{"bixby", 5}};

    /* JADX INFO: renamed from: a */
    public final Context f15081a;

    /* JADX INFO: renamed from: b */
    public ServiceConnection f15082b;

    /* JADX INFO: renamed from: c */
    public IBinder f15083c;

    /* JADX WARN: Multi-variable type inference failed */
    public GlobalScreenshotInterface(SingleScreenshotService singleScreenshotService) {
        this.f15081a = singleScreenshotService.getApplicationContext();
    }
}
