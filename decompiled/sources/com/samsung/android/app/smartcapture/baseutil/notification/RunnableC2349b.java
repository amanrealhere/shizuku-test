package com.samsung.android.app.smartcapture.baseutil.notification;

import android.content.DialogInterface;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.util.concurrent.atomic.AtomicReference;
import p527wj.RunnableC11458c;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.baseutil.notification.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2349b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13309a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f13310b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f13311c;

    public /* synthetic */ RunnableC2349b(int i11, Object obj, Object obj2) {
        this.f13309a = i11;
        this.f13310b = obj;
        this.f13311c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f13309a;
        Object obj = this.f13311c;
        Object obj2 = this.f13310b;
        switch (i11) {
            case 0:
                BaseNotification.DecodeImageTask decodeImageTask = (BaseNotification.DecodeImageTask) obj2;
                AtomicReference atomicReference = (AtomicReference) obj;
                try {
                    atomicReference.set(decodeImageTask.m6549a());
                    decodeImageTask.f13280b.post(new Runnable(atomicReference) { // from class: com.samsung.android.app.smartcapture.baseutil.notification.BaseNotification.DecodeImageTask.1

                        /* JADX INFO: renamed from: a */
                        public final DecodeResult f13289a;

                        /* JADX INFO: renamed from: b */
                        public boolean f13290b = false;

                        public RunnableC23411(AtomicReference atomicReference2) {
                            this.f13289a = (DecodeResult) atomicReference2.get();
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (this.f13290b) {
                                return;
                            }
                            DecodeImageTask decodeImageTask2 = DecodeImageTask.this;
                            if (decodeImageTask2.f13281c.isCancelled()) {
                                return;
                            }
                            this.f13290b = true;
                            DecodeResult decodeResult = this.f13289a;
                            if (decodeResult != null) {
                                try {
                                    BaseNotification.m6545a(BaseNotification.this, decodeResult.f13292a, decodeResult.f13293b, decodeImageTask2.f13284f, decodeImageTask2.f13283e, decodeImageTask2.f13285g, decodeImageTask2.f13286h, decodeImageTask2.f13287i);
                                } catch (Throwable th2) {
                                    DecodeImageTask.m6548b(decodeResult.f13292a, decodeResult.f13293b);
                                    throw th2;
                                }
                            }
                            if (decodeResult != null) {
                                DecodeImageTask.m6548b(decodeResult.f13292a, decodeResult.f13293b);
                            }
                        }
                    });
                } catch (Exception e2) {
                    Log.m6503c("DecodeImageTask", "Error in DecodeImageTask", e2);
                    BaseNotification.DecodeImageTask.DecodeResult decodeResult = (BaseNotification.DecodeImageTask.DecodeResult) atomicReference2.get();
                    if (decodeResult != null) {
                        BaseNotification.DecodeImageTask.m6548b(decodeResult.f13292a, decodeResult.f13293b);
                        return;
                    }
                    return;
                }
                break;
            default:
                ScreenshotDeleteActivity screenshotDeleteActivity = (ScreenshotDeleteActivity) obj2;
                DialogInterface dialogInterface = (DialogInterface) obj;
                int i12 = ScreenshotDeleteActivity.f13296H;
                if (MediaUtils.m6437g(screenshotDeleteActivity.getApplicationContext(), screenshotDeleteActivity.f13274b) > 0) {
                    Log.m6504d("ScreenshotDeleteActivity", "Move to bin!");
                    FileUtils.m6407i(screenshotDeleteActivity, screenshotDeleteActivity.f13275c);
                } else {
                    Log.m6502b("ScreenshotDeleteActivity", "there is no file : " + screenshotDeleteActivity.f13274b);
                }
                screenshotDeleteActivity.runOnUiThread(new RunnableC11458c(8, screenshotDeleteActivity, dialogInterface));
                break;
        }
    }
}
