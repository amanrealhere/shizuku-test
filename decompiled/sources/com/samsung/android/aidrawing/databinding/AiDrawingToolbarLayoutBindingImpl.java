package com.samsung.android.aidrawing.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.base.p054sa.Event;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.generated.callback.OnClickListener;
import com.samsung.android.aidrawing.generated.callback.OnLongClickListener;
import com.samsung.android.aidrawing.view.toolbar.ToolbarView;
import com.samsung.android.aidrawing.view.toolbar.ToolbarViewModel;
import com.samsung.android.aidrawing.widget.AiDrawingDialog;
import com.samsung.android.app.smartcapture.R;
import p210i4.AbstractC5638l;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
public class AiDrawingToolbarLayoutBindingImpl extends AiDrawingToolbarLayoutBinding implements OnClickListener.Listener, OnLongClickListener.Listener {

    /* JADX INFO: renamed from: U2 */
    public static final SparseIntArray f8858U2;

    /* JADX INFO: renamed from: F2 */
    public final OnClickListener f8859F2;

    /* JADX INFO: renamed from: G2 */
    public final OnClickListener f8860G2;

    /* JADX INFO: renamed from: H2 */
    public final OnClickListener f8861H2;

    /* JADX INFO: renamed from: I2 */
    public final OnClickListener f8862I2;

    /* JADX INFO: renamed from: J2 */
    public final OnClickListener f8863J2;

    /* JADX INFO: renamed from: K2 */
    public final OnLongClickListener f8864K2;

    /* JADX INFO: renamed from: L2 */
    public final OnClickListener f8865L2;

    /* JADX INFO: renamed from: M2 */
    public final OnClickListener f8866M2;

    /* JADX INFO: renamed from: N2 */
    public final OnClickListener f8867N2;

    /* JADX INFO: renamed from: O2 */
    public final OnClickListener f8868O2;

    /* JADX INFO: renamed from: P2 */
    public final OnClickListener f8869P2;

    /* JADX INFO: renamed from: Q2 */
    public final OnClickListener f8870Q2;

    /* JADX INFO: renamed from: R2 */
    public final OnClickListener f8871R2;

    /* JADX INFO: renamed from: S2 */
    public final OnClickListener f8872S2;

    /* JADX INFO: renamed from: T2 */
    public long f8873T2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8858U2 = sparseIntArray;
        sparseIntArray.put(R.id.pen_btn, 14);
        sparseIntArray.put(R.id.pen_color_view, 15);
        sparseIntArray.put(R.id.pen_icon, 16);
        sparseIntArray.put(R.id.pen_color_help_animation, 17);
        sparseIntArray.put(R.id.eraser_btn, 18);
        sparseIntArray.put(R.id.erase_icon, 19);
        sparseIntArray.put(R.id.undoBtn, 20);
        sparseIntArray.put(R.id.undo_icon, 21);
        sparseIntArray.put(R.id.redoBtn, 22);
        sparseIntArray.put(R.id.redo_icon, 23);
        sparseIntArray.put(R.id.clear_button, 24);
        sparseIntArray.put(R.id.clear_icon, 25);
        sparseIntArray.put(R.id.add_photo_icon, 26);
        sparseIntArray.put(R.id.reset_button, 27);
        sparseIntArray.put(R.id.reset_icon, 28);
        sparseIntArray.put(R.id.save_button, 29);
        sparseIntArray.put(R.id.save_icon, 30);
        sparseIntArray.put(R.id.share_button, 31);
        sparseIntArray.put(R.id.share_icon, 32);
        sparseIntArray.put(R.id.transparency_button, 33);
        sparseIntArray.put(R.id.transparency_icon, 34);
        sparseIntArray.put(R.id.more_menu, 35);
        sparseIntArray.put(R.id.option_icon, 36);
        sparseIntArray.put(R.id.close_button, 37);
        sparseIntArray.put(R.id.close_icon, 38);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AiDrawingToolbarLayoutBindingImpl(View view) {
        Object[] objArrM13162j = AbstractC5638l.m13162j(view, 39, null, f8858U2);
        FrameLayout frameLayout = (FrameLayout) objArrM13162j[7];
        FrameLayout frameLayout2 = (FrameLayout) objArrM13162j[6];
        FrameLayout frameLayout3 = (FrameLayout) objArrM13162j[13];
        FrameLayout frameLayout4 = (FrameLayout) objArrM13162j[5];
        ToolbarView toolbarView = (ToolbarView) objArrM13162j[0];
        ImageView imageView = (ImageView) objArrM13162j[19];
        FrameLayout frameLayout5 = (FrameLayout) objArrM13162j[18];
        FrameLayout frameLayout6 = (FrameLayout) objArrM13162j[2];
        FrameLayout frameLayout7 = (FrameLayout) objArrM13162j[35];
        FrameLayout frameLayout8 = (FrameLayout) objArrM13162j[12];
        FrameLayout frameLayout9 = (FrameLayout) objArrM13162j[14];
        FrameLayout frameLayout10 = (FrameLayout) objArrM13162j[1];
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrM13162j[17];
        ImageView imageView2 = (ImageView) objArrM13162j[16];
        FrameLayout frameLayout11 = (FrameLayout) objArrM13162j[22];
        FrameLayout frameLayout12 = (FrameLayout) objArrM13162j[4];
        FrameLayout frameLayout13 = (FrameLayout) objArrM13162j[8];
        FrameLayout frameLayout14 = (FrameLayout) objArrM13162j[9];
        FrameLayout frameLayout15 = (FrameLayout) objArrM13162j[10];
        FrameLayout frameLayout16 = (FrameLayout) objArrM13162j[11];
        FrameLayout frameLayout17 = (FrameLayout) objArrM13162j[20];
        FrameLayout frameLayout18 = (FrameLayout) objArrM13162j[3];
        super(null, view, frameLayout, frameLayout2, frameLayout3, frameLayout4, toolbarView, imageView, frameLayout5, frameLayout6, frameLayout7, frameLayout8, frameLayout9, frameLayout10, lottieAnimationView, imageView2, frameLayout11, frameLayout12, frameLayout13, frameLayout14, frameLayout15, frameLayout16, frameLayout17, frameLayout18);
        this.f8873T2 = -1L;
        this.f8840i2.setTag(null);
        this.f8841j2.setTag(null);
        this.f8842k2.setTag(null);
        this.f8843l2.setTag(null);
        this.f8844m2.setTag(null);
        this.f8847p2.setTag(null);
        this.f8849r2.setTag(null);
        this.f8851t2.setTag(null);
        this.f8855x2.setTag(null);
        this.f8856y2.setTag(null);
        this.f8857z2.setTag(null);
        this.f8835A2.setTag(null);
        this.f8836B2.setTag(null);
        this.f8838D2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f8859F2 = new OnClickListener(this, 6);
        this.f8860G2 = new OnClickListener(this, 2);
        this.f8861H2 = new OnClickListener(this, 14);
        this.f8862I2 = new OnClickListener(this, 9);
        this.f8863J2 = new OnClickListener(this, 7);
        this.f8864K2 = new OnLongClickListener(this, 3);
        this.f8865L2 = new OnClickListener(this, 11);
        this.f8866M2 = new OnClickListener(this, 10);
        this.f8867N2 = new OnClickListener(this, 4);
        this.f8868O2 = new OnClickListener(this, 12);
        this.f8869P2 = new OnClickListener(this, 8);
        this.f8870Q2 = new OnClickListener(this, 5);
        this.f8871R2 = new OnClickListener(this, 13);
        this.f8872S2 = new OnClickListener(this, 1);
        mo4924h();
    }

    @Override // com.samsung.android.aidrawing.generated.callback.OnClickListener.Listener
    /* JADX INFO: renamed from: a */
    public final void mo4927a(View view, int i11) {
        AiDrawingToolbarLayoutBinding aiDrawingToolbarLayoutBinding;
        FrameLayout frameLayout;
        switch (i11) {
            case 1:
                ToolbarViewModel toolbarViewModel = this.f8839E2;
                if (toolbarViewModel != null) {
                    toolbarViewModel.m5160m();
                    FlowFactory.f8474a.getClass();
                    FlowFactory.f8476c.f8552d.m4809a(FlowEvent.SelectPenMode.f8515a, "");
                }
                break;
            case 2:
                ToolbarViewModel toolbarViewModel2 = this.f8839E2;
                if (toolbarViewModel2 != null) {
                    AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                    Event.f8423a.getClass();
                    AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(Event.f8425c.f8449a, AiDrawingSamsungAnalyticsUtils.m4793c()));
                    toolbarViewModel2.m5160m();
                    FlowFactory.f8474a.getClass();
                    if (((Boolean) FlowFactory.f8475b.f8632Q.f8587H.f21943a.getValue()).booleanValue()) {
                        int i12 = toolbarViewModel2.f9862f + 1;
                        toolbarViewModel2.f9862f = i12;
                        toolbarViewModel2.f9859c.m4853d(AbstractC8471a.m17545f(i12, "debugTrigger="), new Object[0]);
                        if (toolbarViewModel2.f9862f == 6 && (aiDrawingToolbarLayoutBinding = toolbarViewModel2.f9863s) != null && (frameLayout = aiDrawingToolbarLayoutBinding.f8843l2) != null) {
                            frameLayout.setVisibility(0);
                        }
                    }
                    FlowFactory.f8476c.f8552d.m4809a(FlowEvent.SelectEraserMode.f8514a, "");
                }
                break;
            case 4:
                ToolbarViewModel toolbarViewModel3 = this.f8839E2;
                if (toolbarViewModel3 != null) {
                    toolbarViewModel3.m5158j();
                }
                break;
            case 5:
                ToolbarViewModel toolbarViewModel4 = this.f8839E2;
                if (toolbarViewModel4 != null) {
                    toolbarViewModel4.m5154f();
                }
                break;
            case 6:
                if (this.f8839E2 != null) {
                    FlowFactory.f8474a.getClass();
                    FlowFactory.f8476c.f8552d.m4809a(FlowEvent.ChangeDebugMode.f8478a, "");
                }
                break;
            case 7:
                ToolbarViewModel toolbarViewModel5 = this.f8839E2;
                if (toolbarViewModel5 != null) {
                    toolbarViewModel5.m5156h();
                }
                break;
            case 8:
                ToolbarViewModel toolbarViewModel6 = this.f8839E2;
                if (toolbarViewModel6 != null) {
                    toolbarViewModel6.m5161n();
                }
                break;
            case 9:
                ToolbarViewModel toolbarViewModel7 = this.f8839E2;
                if (toolbarViewModel7 != null) {
                    toolbarViewModel7.m5155g();
                }
                break;
            case 10:
                ToolbarViewModel toolbarViewModel8 = this.f8839E2;
                if (toolbarViewModel8 != null) {
                    toolbarViewModel8.m5160m();
                    FlowFactory.f8474a.getClass();
                    FlowFactory.f8476c.f8552d.m4809a(FlowEvent.SaveResult.f8509a, "");
                }
                break;
            case 11:
                ToolbarViewModel toolbarViewModel9 = this.f8839E2;
                if (toolbarViewModel9 != null) {
                    toolbarViewModel9.m5160m();
                    FlowFactory.f8474a.getClass();
                    FlowFactory.f8476c.f8552d.m4809a(FlowEvent.ShareResult.f8522a, "");
                }
                break;
            case 12:
                ToolbarViewModel toolbarViewModel10 = this.f8839E2;
                if (toolbarViewModel10 != null) {
                    toolbarViewModel10.m5157i();
                }
                break;
            case 13:
                ToolbarViewModel toolbarViewModel11 = this.f8839E2;
                if (toolbarViewModel11 != null) {
                    AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                    Event.f8423a.getClass();
                    AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(Event.f8431i.f8449a, AiDrawingSamsungAnalyticsUtils.m4793c()));
                    toolbarViewModel11.m5160m();
                    FlowFactory.f8474a.getClass();
                    FlowFactory.f8476c.f8552d.m4809a(FlowEvent.ShowOptionMenu.f8525a, "");
                }
                break;
            case 14:
                ToolbarViewModel toolbarViewModel12 = this.f8839E2;
                if (toolbarViewModel12 != null) {
                    AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                    Event.f8423a.getClass();
                    AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(Event.f8432j.f8449a, AiDrawingSamsungAnalyticsUtils.m4793c()));
                    AiDrawingDialog.f9872h.getClass();
                    AiDrawingDialog.m5171b(1L, toolbarViewModel12.f9858b, AiDrawingDialog.Companion.m5175a());
                }
                break;
        }
    }

    @Override // com.samsung.android.aidrawing.generated.callback.OnLongClickListener.Listener
    /* JADX INFO: renamed from: b */
    public final boolean mo4928b() {
        ToolbarViewModel toolbarViewModel = this.f8839E2;
        if (toolbarViewModel == null) {
            return false;
        }
        toolbarViewModel.m5160m();
        FlowFactory.f8474a.getClass();
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.ShowEraseAllMenu.f8523a, "");
        return true;
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: d */
    public final void mo4922d() {
        long j11;
        synchronized (this) {
            j11 = this.f8873T2;
            this.f8873T2 = 0L;
        }
        if ((j11 & 2) != 0) {
            this.f8840i2.setOnClickListener(this.f8869P2);
            this.f8841j2.setOnClickListener(this.f8863J2);
            this.f8842k2.setOnClickListener(this.f8861H2);
            this.f8843l2.setOnClickListener(this.f8859F2);
            this.f8847p2.setOnClickListener(this.f8860G2);
            this.f8847p2.setOnLongClickListener(this.f8864K2);
            this.f8849r2.setOnClickListener(this.f8871R2);
            this.f8851t2.setOnClickListener(this.f8872S2);
            this.f8855x2.setOnClickListener(this.f8870Q2);
            this.f8856y2.setOnClickListener(this.f8862I2);
            this.f8857z2.setOnClickListener(this.f8866M2);
            this.f8835A2.setOnClickListener(this.f8865L2);
            this.f8836B2.setOnClickListener(this.f8868O2);
            this.f8838D2.setOnClickListener(this.f8867N2);
        }
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: g */
    public final boolean mo4923g() {
        synchronized (this) {
            try {
                return this.f8873T2 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: h */
    public final void mo4924h() {
        synchronized (this) {
            this.f8873T2 = 2L;
        }
        m13166n();
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: k */
    public final boolean mo4925k(int i11, Object obj) {
        return false;
    }
}
