package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

/* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.objectcapture.ui.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2156d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9911a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ObjectCapturePopup f9912b;

    public /* synthetic */ RunnableC2156d(ObjectCapturePopup objectCapturePopup, int i11) {
        this.f9911a = i11;
        this.f9912b = objectCapturePopup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f9911a;
        ObjectCapturePopup objectCapturePopup = this.f9912b;
        switch (i11) {
            case 0:
                ObjectCapturePopup._init_$lambda$1(objectCapturePopup);
                break;
            default:
                ObjectCapturePopup$createOverflowAnimationListener$listener$1.onAnimationEnd$lambda$0(objectCapturePopup);
                break;
        }
    }
}
