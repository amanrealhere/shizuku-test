package tj;

import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureManager;

/* JADX INFO: renamed from: tj.k */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC9806k implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40227a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ScrollCaptureAbstractMainUiView f40228b;

    public /* synthetic */ RunnableC9806k(ScrollCaptureAbstractMainUiView scrollCaptureAbstractMainUiView, int i11) {
        this.f40227a = i11;
        this.f40228b = scrollCaptureAbstractMainUiView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f40227a;
        ScrollCaptureAbstractMainUiView scrollCaptureAbstractMainUiView = this.f40228b;
        switch (i11) {
            case 0:
                String str = ScrollCaptureAbstractMainUiView.f14775F2;
                if (ScrollCaptureManager.m7388c(scrollCaptureAbstractMainUiView.getContext(), scrollCaptureAbstractMainUiView.getWindowToken())) {
                    scrollCaptureAbstractMainUiView.f14793h2 = true;
                    scrollCaptureAbstractMainUiView.setScrollButtonEnabled(true);
                }
                break;
            default:
                if (!scrollCaptureAbstractMainUiView.f14809w2) {
                    Log.m6502b("ScrollCaptureAbstractMainUiView", "Could not fetch long screenshot from remote scroll capture request.");
                    scrollCaptureAbstractMainUiView.m7331f();
                }
                break;
        }
    }
}
