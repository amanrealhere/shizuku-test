package com.samsung.android.app.smartcapture.screenshot.singlescreenshot;

import android.content.Intent;
import android.os.IBinder;
import com.samsung.android.app.SemUiSupportService;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenshot.ScreenshotUiService;

/* JADX INFO: loaded from: classes.dex */
public class SingleScreenshotService extends SemUiSupportService {

    /* JADX INFO: renamed from: a */
    public GlobalScreenshotInvoker f15094a;

    public final void onAttachedToWindow() {
        Log.m6501a("SingleScreenshotService", "onAttachedToWindow");
        super.onAttachedToWindow();
    }

    public final IBinder onBind(Intent intent) {
        return null;
    }

    public final void onCreate() {
        super.onCreate();
        Log.m6501a("SingleScreenshotService", "onCreate");
        this.f15094a = new GlobalScreenshotInvoker(this);
    }

    public final void onDestroy() {
        Log.m6502b("SingleScreenshotService", "onDestroy()");
        if (this.f15094a != null) {
            Log.m6501a("GlobalScreenshotInvoker", "onDestroy");
        }
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int onStartCommand(Intent intent, int i11, int i12) {
        if (intent == null || !"screenWrite".equals(intent.getStringExtra("origin"))) {
            GlobalScreenshotInvoker globalScreenshotInvoker = this.f15094a;
            if (globalScreenshotInvoker == null) {
                return super.onStartCommand(intent, i11, i12);
            }
            globalScreenshotInvoker.m7435c(intent);
            return 2;
        }
        Log.m6501a("SingleScreenshotService", "onStartCommand : Origin is screen write");
        Intent intent2 = new Intent();
        intent2.setClass(this, ScreenshotUiService.class);
        intent2.putExtras(intent.getExtras());
        startService(intent2);
        stopUiSupportService();
        return 2;
    }
}
