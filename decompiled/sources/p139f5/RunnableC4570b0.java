package p139f5;

import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.model.view.BasicViewPagerAppBarView;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectResult;
import com.samsung.android.app.settings.SettingsFragment;
import com.samsung.android.app.smartcapture.pinscreen.controller.FloatingMenuController;
import com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView;
import com.samsung.android.app.smartcapture.screenshot.CueAnimationLayout;
import com.samsung.android.app.smartcapture.screenshot.ScrollCaptureUiAnimation;
import com.samsung.android.app.smartcapture.screenwriter.toolbar.ToolbarController;
import com.samsung.android.app.smartcapture.toolbar.view.objectdetection.ObjectCaptureHandler;
import com.samsung.android.app.smartcapture.toolbar.view.objectdetection.ObjectCaptureHandler.CheckForLongPress;
import com.samsung.android.sesl.token.SeslTokenTypography;
import kotlin.jvm.internal.AbstractC6405j;
import p276l3.AbstractC6550b;
import p474u9.AbstractC10177l0;
import p546xa.C12006v;

/* JADX INFO: renamed from: f5.b0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4570b0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22502a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f22503b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f22504c;

    public /* synthetic */ RunnableC4570b0(int i11, int i12, Object obj) {
        this.f22502a = i12;
        this.f22504c = obj;
        this.f22503b = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView;
        int i11;
        ObjectResult objectResultM8327d;
        boolean z9;
        switch (this.f22502a) {
            case 0:
                ((C4610v) this.f22504c).f22703j.remove(Integer.valueOf(this.f22503b));
                return;
            case 1:
                FloatingMenuController floatingMenuController = (FloatingMenuController) this.f22504c;
                View view = floatingMenuController.f13527g;
                AbstractC6405j.m14275c(view);
                int visibility = view.getVisibility();
                int i12 = this.f22503b;
                if (visibility != i12) {
                    floatingMenuController.m6944g(i12, true);
                    return;
                }
                return;
            case 2:
                ToolbarController toolbarController = (ToolbarController) this.f22504c;
                if (this.f22503b == 2) {
                    toolbarController.f15625n2.setY(toolbarController.f15630s);
                    return;
                } else {
                    toolbarController.f15625n2.setY(toolbarController.f15605H);
                    return;
                }
            case 3:
                BasicViewPagerAppBarView.moveNextAndRemove$lambda$11$lambda$10((BasicViewPagerAppBarView) this.f22504c, this.f22503b);
                return;
            case 4:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f22504c;
                View view2 = (View) sideSheetBehavior.f7159h2.get();
                if (view2 != null) {
                    sideSheetBehavior.m3726v(view2, this.f22503b, false);
                    return;
                }
                return;
            case 5:
                ((AbstractC6550b) this.f22504c).mo12206h(this.f22503b);
                return;
            case 6:
                SettingsFragment settingsFragment = (SettingsFragment) this.f22504c;
                if (!settingsFragment.isAdded() || (recyclerView = settingsFragment.f30531c) == null || recyclerView.getAdapter() == null || (i11 = this.f22503b) < 0) {
                    return;
                }
                if (settingsFragment.f10022O2) {
                    i11 += 2;
                }
                settingsFragment.f30531c.m1790L0(i11);
                return;
            case 7:
                final ObjectCaptureHandler objectCaptureHandler = (ObjectCaptureHandler) this.f22504c;
                final int i13 = this.f22503b;
                Uri uriM8324e = null;
                try {
                    try {
                        objectResultM8327d = objectCaptureHandler.m8327d();
                        try {
                            uriM8324e = ObjectCaptureHandler.m8324e(objectCaptureHandler.f17745h, objectResultM8327d.getOutput().getObjBitmap());
                            objectCaptureHandler.m8333k();
                            z9 = true;
                        } catch (Exception e2) {
                            e = e2;
                            Log.e("ObjectCaptureHandler", "runObjectCaptureRequest : object capture failed, requestId = " + i13, e);
                            objectCaptureHandler.m8333k();
                            z9 = false;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        objectResultM8327d = null;
                    }
                    final Uri uri = uriM8324e;
                    final ObjectResult objectResult = objectResultM8327d;
                    final boolean z11 = z9;
                    objectCaptureHandler.f17760w.post(new Runnable() { // from class: com.samsung.android.app.smartcapture.toolbar.view.objectdetection.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            ObjectCaptureHandler objectCaptureHandler2 = objectCaptureHandler;
                            int i14 = objectCaptureHandler2.f17762y;
                            int i15 = i13;
                            if (i15 != i14) {
                                StringBuilder sbM19444j = AbstractC10177l0.m19444j(i15, "onObjectCaptureFinished : ignore stale request ", ", current = ");
                                sbM19444j.append(objectCaptureHandler2.f17762y);
                                Log.i("ObjectCaptureHandler", sbM19444j.toString());
                                return;
                            }
                            boolean z12 = z11;
                            objectCaptureHandler2.f17750m = z12 ? objectResult : null;
                            objectCaptureHandler2.f17752o = z12 ? uri : null;
                            if (!z12) {
                                objectCaptureHandler2.f17729I = null;
                                objectCaptureHandler2.f17730J = -1.0f;
                            }
                            if (objectCaptureHandler2.f17759v == null) {
                                objectCaptureHandler2.f17759v = objectCaptureHandler2.new CheckForLongPress();
                            }
                            Log.i("ObjectCaptureHandler", "onObjectCaptureFinished : requestId = " + i15 + ", isSucceeded = " + z12);
                            objectCaptureHandler2.f17759v.run();
                        }
                    });
                    return;
                } catch (Throwable th2) {
                    objectCaptureHandler.m8333k();
                    throw th2;
                }
            case 8:
                FloatingButtonView floatingButtonView = (FloatingButtonView) this.f22504c;
                WindowManager.LayoutParams layoutParams = floatingButtonView.f14540b;
                layoutParams.x = this.f22503b;
                floatingButtonView.f14531W2.updateViewLayout(floatingButtonView.f14542c, layoutParams);
                return;
            case 9:
                ((CueAnimationLayout) this.f22504c).m7275g(this.f22503b, 450, SeslTokenTypography.FontWeight.basic_token_sys_font_weight_600_semibold, ScrollCaptureUiAnimation.f14824b, false);
                return;
            default:
                ((C12006v) this.f22504c).m21436D(this.f22503b, false);
                return;
        }
    }

    public /* synthetic */ RunnableC4570b0(C12006v c12006v, int i11, boolean z9) {
        this.f22502a = 10;
        this.f22504c = c12006v;
        this.f22503b = i11;
    }
}
