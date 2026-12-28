package p526wg;

import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;
import com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.util.InitializeUtils;
import com.samsung.android.app.smartcapture.aiassist.controller.window.AiSelectWindowManager;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: wg.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC11451c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44368a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AiAssistSmartSelectActivity f44369b;

    public /* synthetic */ RunnableC11451c(int i11, AiAssistSmartSelectActivity aiAssistSmartSelectActivity) {
        this.f44368a = i11;
        this.f44369b = aiAssistSmartSelectActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageView imageView;
        LiveScrollWindow liveScrollWindow;
        LiveScrollWindow liveScrollWindow2;
        int i11 = this.f44368a;
        AiAssistSmartSelectActivity aiAssistSmartSelectActivity = this.f44369b;
        switch (i11) {
            case 0:
                OverlayViewController overlayViewController = aiAssistSmartSelectActivity.f10391k3;
                if (overlayViewController != null) {
                    OverlayViewController.m6144c(overlayViewController, 0L, 3);
                    return;
                }
                return;
            case 1:
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding != null) {
                    PreInteractionView preInteractionView = aiSelectMainLayoutBinding.f11951r2;
                    if (preInteractionView.getVisibility() == 4) {
                        preInteractionView.m6160g();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                AiAssistSmartSelectActivity.Companion companion = AiAssistSmartSelectActivity.f10317q4;
                if (aiAssistSmartSelectActivity.isFinishing() || aiAssistSmartSelectActivity.isDestroyed()) {
                    return;
                }
                InitializeUtils initializeUtils = InitializeUtils.f11908a;
                Window window = aiAssistSmartSelectActivity.getWindow();
                AbstractC6405j.m14277e(window, "getWindow(...)");
                initializeUtils.getClass();
                InitializeUtils.m5951b(window, true);
                return;
            case 3:
                if (aiAssistSmartSelectActivity.f10369Z2 == aiAssistSmartSelectActivity.f10349P2) {
                    OverlayViewController overlayViewController2 = aiAssistSmartSelectActivity.f10391k3;
                    if (overlayViewController2 != null) {
                        OverlayView overlayView = overlayViewController2.f12735a;
                        overlayView.setLiveScrollMode(true);
                        overlayView.setBackgroundColor(0);
                        overlayView.invalidate();
                    }
                    AiSelectWindowManager aiSelectWindowManager = aiAssistSmartSelectActivity.f10342L3;
                    if (aiSelectWindowManager == null) {
                        AbstractC6405j.m14283k("aiSelectWindowManager");
                        throw null;
                    }
                    FrameLayout frameLayout = aiAssistSmartSelectActivity.f10331G2;
                    aiSelectWindowManager.f11932e.getClass();
                    if (frameLayout == null || (imageView = (ImageView) frameLayout.findViewById(R.id.background_view)) == null) {
                        return;
                    }
                    imageView.setImageDrawable(null);
                    return;
                }
                return;
            case 4:
                AiAssistSmartSelectActivity.Companion companion2 = AiAssistSmartSelectActivity.f10317q4;
                if (aiAssistSmartSelectActivity.isFinishing() || aiAssistSmartSelectActivity.isDestroyed()) {
                    return;
                }
                AiAssistSmartSelectActivity.m5583G(aiAssistSmartSelectActivity, true, null, false, 6);
                return;
            case 5:
                AiAssistSmartSelectActivity.Companion companion3 = AiAssistSmartSelectActivity.f10317q4;
                aiAssistSmartSelectActivity.m5590H().m5614f(true);
                return;
            case 6:
                AiAssistSmartSelectActivity.Companion companion4 = AiAssistSmartSelectActivity.f10317q4;
                aiAssistSmartSelectActivity.m5603U().f11876L = true;
                aiAssistSmartSelectActivity.f10332G3 = false;
                if (aiAssistSmartSelectActivity.f10367Y2 && (((liveScrollWindow = aiAssistSmartSelectActivity.f10335I2) == null || !liveScrollWindow.m5843m()) && ((liveScrollWindow2 = aiAssistSmartSelectActivity.f10335I2) == null || !liveScrollWindow2.f11452w))) {
                    AiSelectMainLayoutBinding aiSelectMainLayoutBinding2 = aiAssistSmartSelectActivity.f10377d3;
                    if (aiSelectMainLayoutBinding2 == null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    aiSelectMainLayoutBinding2.f25716e.removeCallbacks(aiAssistSmartSelectActivity.f10365X2);
                    AiSelectMainLayoutBinding aiSelectMainLayoutBinding3 = aiAssistSmartSelectActivity.f10377d3;
                    if (aiSelectMainLayoutBinding3 == null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    aiSelectMainLayoutBinding3.f25716e.postDelayed(aiAssistSmartSelectActivity.f10365X2, 100L);
                }
                if (aiAssistSmartSelectActivity.f10334H3) {
                    aiAssistSmartSelectActivity.f10334H3 = false;
                    if (aiAssistSmartSelectActivity.isFinishing() || aiAssistSmartSelectActivity.isDestroyed()) {
                        return;
                    }
                    aiAssistSmartSelectActivity.f10412x2.mo6511c("recapture done, show the deferred already open toast", new Object[0]);
                    aiAssistSmartSelectActivity.m5605W();
                    int i12 = Rune.f13062g0 ? R.string.ai_select_already_open : R.string.smart_select_already_open;
                    Toast toast = aiAssistSmartSelectActivity.f10330F3;
                    if (toast != null) {
                        toast.cancel();
                    }
                    Toast toastMakeText = Toast.makeText(aiAssistSmartSelectActivity, i12, 1);
                    toastMakeText.show();
                    aiAssistSmartSelectActivity.f10330F3 = toastMakeText;
                    return;
                }
                return;
            case 7:
                AiAssistSmartSelectActivity.Companion companion5 = AiAssistSmartSelectActivity.f10317q4;
                aiAssistSmartSelectActivity.m5591I().m5693k();
                return;
            case 8:
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding4 = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding4 != null) {
                    aiSelectMainLayoutBinding4.f25716e.setVisibility(4);
                    return;
                } else {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
            case 9:
                AiAssistSmartSelectActivity.m5584z(aiAssistSmartSelectActivity);
                return;
            default:
                aiAssistSmartSelectActivity.f10336I3 = false;
                AiSelectStateHandler aiSelectStateHandler = aiAssistSmartSelectActivity.f10404r3;
                if (aiSelectStateHandler != null) {
                    aiSelectStateHandler.f11771m = false;
                    return;
                } else {
                    AbstractC6405j.m14283k("aiSelectStateHandler");
                    throw null;
                }
        }
    }
}
