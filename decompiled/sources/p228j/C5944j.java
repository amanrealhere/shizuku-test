package p228j;

import android.widget.FrameLayout;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.picker.widget.C0581a;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.widget.AiDrawingDialog;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.AddToMyCollectionFtuTooltip;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity;
import p083d4.C3899n1;
import p191hb.C5374f;

/* JADX INFO: renamed from: j.j */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5944j implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26715a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f26716b;

    public /* synthetic */ C5944j(int i11, Object obj) {
        this.f26715a = i11;
        this.f26716b = obj;
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        OnBackInvokedDispatcher onBackInvokedDispatcherM1596G;
        FrameLayout frameLayout;
        int i11 = this.f26715a;
        boolean zM5796b = false;
        Object obj = this.f26716b;
        switch (i11) {
            case 0:
                ((Runnable) obj).run();
                break;
            case 1:
                ((LayoutInflaterFactory2C5937f0) obj).m13581D();
                break;
            case 2:
                int i12 = DrawingActivity.f8378B2;
                AiDrawingDialog.f9872h.getClass();
                AiDrawingDialog.m5171b(2L, (DrawingActivity) obj, AiDrawingDialog.Companion.m5175a());
                break;
            case 3:
                int i13 = GifPreviewActivity.f15862C3;
                Log.m6501a("GifPreviewActivity", "onBackInvokedCallback()");
                ((GifPreviewActivity) obj).mo7671f();
                break;
            case 4:
                C0581a c0581a = (C0581a) obj;
                if (!c0581a.f2489j0 || !c0581a.f2491k0) {
                    c0581a.f2506s = false;
                    if (c0581a.f2473d1 != null && (onBackInvokedDispatcherM1596G = c0581a.m1596G()) != null) {
                        onBackInvokedDispatcherM1596G.unregisterOnBackInvokedCallback(c0581a.f2473d1);
                        break;
                    }
                } else {
                    c0581a.f2506s = true;
                    c0581a.m1599J();
                    c0581a.m1609V(false);
                    break;
                }
                break;
            case 5:
                ((LiveScrollWindow) obj).f11431b.invoke();
                break;
            default:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity = (AiAssistSmartSelectActivity) obj;
                AiAssistSmartSelectActivity.Companion companion = AiAssistSmartSelectActivity.f10317q4;
                CapsuleController capsuleController = aiAssistSmartSelectActivity.m5591I().f10823d;
                if (capsuleController != null && (frameLayout = capsuleController.f10780k.f10726l.f11083c) != null) {
                    AddToMyCollectionFtuTooltip.f11233a.getClass();
                    zM5796b = AddToMyCollectionFtuTooltip.m5796b(frameLayout);
                }
                if (!zM5796b) {
                    SALoggingHelper.f11980a.getClass();
                    SALoggingHelper.f11982c = "Back key";
                    if (DeviceUtils.m6307c0(aiAssistSmartSelectActivity.getApplicationContext()) && !DeviceUtils.m6309d0(aiAssistSmartSelectActivity.getApplicationContext())) {
                        new C3899n1(aiAssistSmartSelectActivity.getWindow(), new C5374f(aiAssistSmartSelectActivity.getWindow().getDecorView())).f20465a.hide(1 & (-9));
                    }
                    aiAssistSmartSelectActivity.finish();
                    break;
                }
                break;
        }
    }
}
