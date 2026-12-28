package p527wj;

import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureManager;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.ComposeResult;

/* JADX INFO: renamed from: wj.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC11456a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44379a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ScrollCaptureManager f44380b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ScrollCaptureManager.OnScrollFinishListener f44381c;

    public /* synthetic */ RunnableC11456a(ScrollCaptureManager scrollCaptureManager, ScrollCaptureManager.OnScrollFinishListener onScrollFinishListener, int i11) {
        this.f44379a = i11;
        this.f44380b = scrollCaptureManager;
        this.f44381c = onScrollFinishListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f44379a;
        ScrollCaptureManager.OnScrollFinishListener onScrollFinishListener = this.f44381c;
        ScrollCaptureManager scrollCaptureManager = this.f44380b;
        switch (i11) {
            case 0:
                ScrollCaptureManager.Companion companion = ScrollCaptureManager.f14940G;
                if (!scrollCaptureManager.m7399l() && onScrollFinishListener != null) {
                    onScrollFinishListener.mo7342a(ComposeResult.SAME_IMAGE);
                    break;
                }
                break;
            default:
                ScrollCaptureManager.Companion companion2 = ScrollCaptureManager.f14940G;
                if (!scrollCaptureManager.m7399l() && onScrollFinishListener != null) {
                    onScrollFinishListener.mo7342a(ComposeResult.CAPTURE_FAILED);
                    break;
                }
                break;
        }
    }
}
