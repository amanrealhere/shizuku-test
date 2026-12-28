package com.samsung.android.app.sdk.deepsky.objectcapture.impl;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.GlobalScreenshotFileManager;
import com.samsung.android.app.smartcapture.screenshot.ScreenshotUiService;

/* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.objectcapture.impl.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2142b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9899a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f9900b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9901c;

    public /* synthetic */ RunnableC2142b(Object obj, long j11, int i11) {
        this.f9899a = i11;
        this.f9901c = obj;
        this.f9900b = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9899a) {
            case 0:
                ReusableSession.use$lambda$14$lambda$13((ReusableSession) this.f9901c, this.f9900b);
                break;
            default:
                ScreenshotUiService screenshotUiService = (ScreenshotUiService) this.f9901c;
                Context context = screenshotUiService.f14767b;
                if (context == null) {
                    context = screenshotUiService;
                }
                GlobalScreenshotFileManager.ScreenshotFileState screenshotFileStateM6608b = GlobalScreenshotFileManager.m6606d(context).m6608b(this.f9900b);
                if (screenshotFileStateM6608b != null && !screenshotFileStateM6608b.f13369e) {
                    screenshotUiService.f14771f.m7368f();
                    break;
                }
                break;
        }
    }
}
