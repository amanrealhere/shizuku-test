package p615zj;

import android.view.View;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarOperateListener;
import com.samsung.android.app.smartcapture.screenshot.toolbar.controller.ScreenshotToolbarContainerController;
import java.util.HashMap;

/* JADX INFO: renamed from: zj.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC13142a implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48365a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ScreenshotToolbarContainerController f48366b;

    public /* synthetic */ ViewOnClickListenerC13142a(ScreenshotToolbarContainerController screenshotToolbarContainerController, int i11) {
        this.f48365a = i11;
        this.f48366b = screenshotToolbarContainerController;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i11 = this.f48365a;
        ScreenshotToolbarContainerController screenshotToolbarContainerController = this.f48366b;
        switch (i11) {
            case 0:
                screenshotToolbarContainerController.f15251o.mo7318h();
                HashMap map = SamsungAnalyticsUtils.f13370a;
                SmartCaptureSamsungAnalyticsUtils.m6196b("340", "3406", "Tap");
                Log.m6504d("ScreenshotToolbarContainerController", "mWindowCueClickListener: onClickEditButton");
                screenshotToolbarContainerController.f15232C.mo7320b(null, screenshotToolbarContainerController.f15257u.mo7272c(view));
                break;
            case 1:
                screenshotToolbarContainerController.f15251o.mo7318h();
                screenshotToolbarContainerController.m7451a();
                view.setOnClickListener(null);
                screenshotToolbarContainerController.f15231B = view.getId();
                if (screenshotToolbarContainerController.f15230A.booleanValue()) {
                    screenshotToolbarContainerController.m7453c(screenshotToolbarContainerController.f15231B);
                    screenshotToolbarContainerController.f15231B = -1;
                }
                break;
            default:
                OnToolbarOperateListener onToolbarOperateListener = screenshotToolbarContainerController.f15251o;
                onToolbarOperateListener.mo7316f();
                screenshotToolbarContainerController.m7457g(false, screenshotToolbarContainerController.f15252p);
                screenshotToolbarContainerController.m7455e();
                screenshotToolbarContainerController.m7451a();
                onToolbarOperateListener.mo7318h();
                onToolbarOperateListener.mo7312b();
                break;
        }
    }
}
