package com.samsung.android.app.smartcapture.screenshot.singlescreenshot;

import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenshot.singlescreenshot.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2502a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15095a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ GlobalScreenshotInvoker f15096b;

    public /* synthetic */ RunnableC2502a(GlobalScreenshotInvoker globalScreenshotInvoker, int i11) {
        this.f15095a = i11;
        this.f15096b = globalScreenshotInvoker;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15095a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("onConnected : Pending count=");
                GlobalScreenshotInvoker globalScreenshotInvoker = this.f15096b;
                ArrayList arrayList = globalScreenshotInvoker.f15088c;
                sb2.append(arrayList.size());
                Log.m6501a("GlobalScreenshotInvoker", sb2.toString());
                while (!arrayList.isEmpty()) {
                    globalScreenshotInvoker.m7434b((GlobalScreenshotInvoker.RequestInfo) arrayList.remove(0));
                }
                break;
            default:
                GlobalScreenshotInvoker.m7433a(this.f15096b);
                break;
        }
    }
}
