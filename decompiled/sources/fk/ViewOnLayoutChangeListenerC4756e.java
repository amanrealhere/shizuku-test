package fk;

import android.view.View;
import android.view.Window;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.state.ModeStateManager;
import com.samsung.android.aidrawing.common.utils.DeviceUtils;
import com.samsung.android.aidrawing.common.utils.DisplayUtils;
import com.samsung.android.aidrawing.view.rootview.RootViewController;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.ViewTableResultViewDialog;
import com.samsung.android.app.smartcapture.screenwriter.toolbar.ToolbarController;
import fj.RunnableC4750h;
import p491v.C10499b0;
import p491v.C10618y1;
import p545x9.AbstractC11782k8;
import p579ya.C12760a;

/* JADX INFO: renamed from: fk.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnLayoutChangeListenerC4756e implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23132a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f23133b;

    public /* synthetic */ ViewOnLayoutChangeListenerC4756e(int i11, Object obj) {
        this.f23132a = i11;
        this.f23133b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        switch (this.f23132a) {
            case 0:
                ((ToolbarController) this.f23133b).m7577t(false);
                break;
            case 1:
                RootViewController rootViewController = (RootViewController) this.f23133b;
                DeviceUtils.f8709a.getClass();
                if ((!DeviceUtils.m4882a() || DeviceUtils.m4884c()) && !DeviceUtils.m4887f()) {
                    DisplayUtils.f8715a.getClass();
                    if (DisplayUtils.m4896h()) {
                        Window window = rootViewController.f9757a.getWindow();
                        window.setStatusBarColor(0);
                        window.setNavigationBarColor(0);
                        window.setFlags(512, 512);
                        window.setDecorFitsSystemWindows(false);
                        rootViewController.m5102d();
                        ModeStateManager.f8683a.getClass();
                        if (ModeStateManager.m4863c() && i14 != i18) {
                            FlowFactory.f8474a.getClass();
                            FlowFactory.f8476c.f8552d.m4809a(FlowEvent.UpdateDrawableArea.f8538a, "");
                            break;
                        }
                    }
                }
                break;
            case 2:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) this.f23133b;
                if (i13 - i11 != i17 - i15 || i14 - i12 != i18 - i16) {
                    view.post(new RunnableC4750h(27, carouselLayoutManager));
                }
                break;
            case 3:
                C10618y1 c10618y1 = (C10618y1) this.f23133b;
                C10499b0 c10499b0 = c10618y1.f42406r2;
                if (view == c10499b0.getContentView() && !c10499b0.f42004e) {
                    if (i13 - i11 != i17 - i15 || i14 - i12 != i18 - i16) {
                        c10618y1.m19922q(view, AbstractC11782k8.m21089a(c10618y1.f42390a));
                    }
                    break;
                }
                break;
            case 4:
                C12760a c12760a = (C12760a) this.f23133b;
                int i19 = i13 - i11;
                int i21 = i14 - i12;
                int i22 = i18 - i16;
                if (i19 != i17 - i15 || i21 != i22) {
                    c12760a.m22261e(false);
                }
                break;
            default:
                ((ViewTableResultViewDialog) this.f23133b).updateStickyTableSelectionIcons();
                break;
        }
    }
}
