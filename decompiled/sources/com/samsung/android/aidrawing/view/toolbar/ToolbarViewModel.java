package com.samsung.android.aidrawing.view.toolbar;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.C0436e0;
import androidx.lifecycle.AbstractC0522b1;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.base.p054sa.Event;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.flow.state.StateFlow;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.state.ModeStateManager;
import com.samsung.android.aidrawing.common.utils.DisplayUtils;
import com.samsung.android.aidrawing.common.utils.RtlUtils;
import com.samsung.android.aidrawing.databinding.AiDrawingToolbarLayoutBinding;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import com.samsung.android.aidrawing.view.ImagePicker;
import com.samsung.android.aidrawing.view.anim.ToolbarItemAnimator;
import com.samsung.android.aidrawing.view.spen.data.PenInputMode;
import com.samsung.android.aidrawing.widget.AiDrawingDialog;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p233j4.C6078q0;
import p285lf.ViewOnClickListenerC6733a;
import p522w9.AbstractC11227oc;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/toolbar/ToolbarViewModel;", "Landroidx/lifecycle/b1;", "Companion", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarViewModel extends AbstractC0522b1 {

    /* JADX INFO: renamed from: V1 */
    public static final /* synthetic */ int f9850V1 = 0;

    /* JADX INFO: renamed from: H */
    public PenInputMode f9851H;

    /* JADX INFO: renamed from: L */
    public PopupWindow f9852L;

    /* JADX INFO: renamed from: M */
    public PopupWindow f9853M;

    /* JADX INFO: renamed from: Q */
    public int f9854Q;

    /* JADX INFO: renamed from: X */
    public final ArrayList f9855X;

    /* JADX INFO: renamed from: Y */
    public int f9856Y;

    /* JADX INFO: renamed from: Z */
    public final ArrayList f9857Z;

    /* JADX INFO: renamed from: b */
    public final DrawingActivity f9858b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f9859c;

    /* JADX INFO: renamed from: d */
    public final ImagePicker f9860d;

    /* JADX INFO: renamed from: e */
    public final ToolbarItemAnimator f9861e;

    /* JADX INFO: renamed from: f */
    public int f9862f;

    /* JADX INFO: renamed from: s */
    public AiDrawingToolbarLayoutBinding f9863s;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/toolbar/ToolbarViewModel$Companion;", "", "<init>", "()V", "MIN_LEFT_TOOLBAR_ITEM_COUNT", "", "MAX_LEFT_TOOLBAR_ITEM_COUNT", "MIN_RIGHT_TOOLBAR_ITEM_COUNT", "MAX_RIGHT_TOOLBAR_ITEM_COUNT", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9864a;

        static {
            int[] iArr = new int[PenInputMode.values().length];
            try {
                iArr[PenInputMode.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PenInputMode.MODE_ERASER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PenInputMode.MODE_WRITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9864a = iArr;
        }
    }

    static {
        new Companion(0);
    }

    public ToolbarViewModel(DrawingActivity drawingActivity) {
        this.f9858b = drawingActivity;
        Logger.f8663a.getClass();
        this.f9859c = Logger.Companion.m4849a("ToolbarViewModel");
        this.f9860d = new ImagePicker(drawingActivity);
        this.f9861e = new ToolbarItemAnimator();
        this.f9851H = PenInputMode.MODE_WRITE;
        this.f9854Q = 4;
        this.f9855X = new ArrayList();
        this.f9856Y = 6;
        this.f9857Z = new ArrayList();
        new AiDrawingSettingsProvider(drawingActivity);
    }

    /* JADX INFO: renamed from: l */
    public static int m5153l() {
        ModeStateManager.f8683a.getClass();
        if (ModeStateManager.m4863c()) {
            FlowFactory.f8474a.getClass();
            if (!((Boolean) FlowFactory.f8475b.f8632Q.f8606q.f21943a.getValue()).booleanValue()) {
                return 8;
            }
        }
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
        return (((Boolean) stateFlowDelegate.f8632Q.f8606q.f21943a.getValue()).booleanValue() || stateFlowDelegate.f8632Q.f8594e.f21943a.getValue() != null) ? 0 : 8;
    }

    /* JADX INFO: renamed from: f */
    public final void m5154f() {
        AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
        Event.f8423a.getClass();
        AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(Event.f8427e.f8449a, AiDrawingSamsungAnalyticsUtils.m4793c()));
        m5160m();
        FlowFactory.f8474a.getClass();
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.RedoSketch.f8503a, "");
    }

    /* JADX INFO: renamed from: g */
    public final void m5155g() {
        AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
        Event.f8423a.getClass();
        AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(Event.f8403A.f8449a, AiDrawingSamsungAnalyticsUtils.m4793c()));
        AiDrawingDialog.f9872h.getClass();
        AiDrawingDialog.Companion.m5175a().m5174e(this.f9858b, new C6078q0(3, this));
        PopupWindow popupWindow = this.f9852L;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m5156h() {
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
        StateFlow stateFlow = stateFlowDelegate.f8632Q;
        StateFlowDelegate.Emitter emitter = stateFlowDelegate.f8631P;
        if (stateFlow.f8593d.f21943a.getValue() == null) {
            emitter.m4815E(null);
        }
        SharedFlowDelegate sharedFlowDelegate = FlowFactory.f8476c;
        SharedFlowDelegate.Emitter emitter2 = sharedFlowDelegate.f8552d;
        SharedFlowDelegate.Emitter emitter3 = sharedFlowDelegate.f8552d;
        emitter2.m4809a(FlowEvent.HideGenerateOptionsView.f8491a, "");
        emitter3.m4809a(FlowEvent.ResetComponents.f8505a, "");
        emitter3.m4809a(FlowEvent.UpdateFooterViewVisibility.f8540a, "");
        emitter3.m4809a(FlowEvent.UpdateGuideTextVisibility.f8541a, "");
        emitter3.m4809a(FlowEvent.ShowToolbarPenButtons.f8531a, "");
        if (stateFlowDelegate.f8632Q.f8607r.f21943a.getValue() != PenInputMode.MODE_WRITE) {
            emitter3.m4809a(FlowEvent.SelectPenMode.f8515a, "");
        }
        emitter.m4822c(0);
        emitter.m4841v(null);
        emitter.m4813C(C7339v.f30921a);
        emitter.m4830k(false);
        emitter.m4844y(null);
        emitter.m4845z(null);
        emitter.m4842w(null);
        emitter.m4843x(null);
        emitter3.m4809a(FlowEvent.InitSpenDoc.f8497a, "");
    }

    /* JADX INFO: renamed from: i */
    public final void m5157i() {
        AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
        Event.f8423a.getClass();
        AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(Event.f8430h.f8449a, AiDrawingSamsungAnalyticsUtils.m4793c()));
        m5160m();
        FlowFactory.f8474a.getClass();
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.ShowSeekBar.f8528a, "");
    }

    /* JADX INFO: renamed from: j */
    public final void m5158j() {
        AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
        Event.f8423a.getClass();
        AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(Event.f8426d.f8449a, AiDrawingSamsungAnalyticsUtils.m4793c()));
        m5160m();
        FlowFactory.f8474a.getClass();
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.UndoSketch.f8536a, "");
    }

    /* JADX INFO: renamed from: k */
    public final Drawable m5159k(boolean z9) {
        DrawingActivity drawingActivity = this.f9858b;
        return z9 ? AbstractC11227oc.m20516a(drawingActivity, R.drawable.ai_drawing_popup_ripple_top) : AbstractC11227oc.m20516a(drawingActivity, R.drawable.ai_drawing_popup_ripple_default);
    }

    /* JADX INFO: renamed from: m */
    public final void m5160m() {
        PopupWindow popupWindow = this.f9852L;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m5161n() {
        ImagePicker imagePicker = this.f9860d;
        imagePicker.getClass();
        Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.INTERNAL_CONTENT_URI);
        intent.setClassName("com.sec.android.gallery3d", "com.samsung.android.gallery.app.activity.external.GalleryExternalActivity");
        intent.setType("image/png");
        imagePicker.f9524a.startActivityForResult(intent, 0);
    }

    /* JADX INFO: renamed from: o */
    public final void m5162o() {
        boolean z9;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        AiDrawingToolbarLayoutBinding aiDrawingToolbarLayoutBinding = this.f9863s;
        if (aiDrawingToolbarLayoutBinding != null) {
            FrameLayout frameLayout4 = aiDrawingToolbarLayoutBinding.f8848q2;
            DrawingActivity drawingActivity = this.f9858b;
            drawingActivity.setTheme(R.style.AiDrawingThemeBase);
            Object systemService = drawingActivity.getSystemService("layout_inflater");
            AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            View view = null;
            View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.ai_drawing_option_popup_layout, (ViewGroup) null);
            AbstractC6405j.m14275c(viewInflate);
            int iM5153l = m5153l();
            TextView textView = (TextView) viewInflate.findViewById(R.id.copy);
            int i11 = 0;
            textView.setOnClickListener(new ViewOnClickListenerC6733a(this, i11));
            textView.setVisibility(iM5153l);
            ((TextView) viewInflate.findViewById(R.id.settings)).setOnClickListener(new ViewOnClickListenerC6733a(this, 1));
            AiDrawingToolbarLayoutBinding aiDrawingToolbarLayoutBinding2 = this.f9863s;
            int i12 = (aiDrawingToolbarLayoutBinding2 == null || (frameLayout3 = aiDrawingToolbarLayoutBinding2.f8847p2) == null || frameLayout3.getVisibility() != 0) ? 8 : 0;
            int i13 = 3;
            int i14 = 4;
            if (this.f9854Q <= 2) {
                int color = drawingActivity.getResources().getColor(R.color.ai_drawing_more_options_text_color);
                int color2 = drawingActivity.getResources().getColor(R.color.ai_drawing_more_options_text_color_dim);
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.undo);
                textView2.setOnClickListener(new ViewOnClickListenerC6733a(this, i13));
                textView2.setVisibility(i12);
                AiDrawingToolbarLayoutBinding aiDrawingToolbarLayoutBinding3 = this.f9863s;
                if (aiDrawingToolbarLayoutBinding3 == null || (frameLayout2 = aiDrawingToolbarLayoutBinding3.f8837C2) == null || !frameLayout2.isActivated()) {
                    textView2.setClickable(false);
                    textView2.setTextColor(color2);
                    textView2.setBackground(null);
                } else {
                    textView2.setClickable(true);
                    textView2.setTextColor(color);
                    textView2.setBackground(m5159k(true));
                }
                TextView textView3 = (TextView) viewInflate.findViewById(R.id.redo);
                textView3.setOnClickListener(new ViewOnClickListenerC6733a(this, i14));
                textView3.setVisibility(i12);
                AiDrawingToolbarLayoutBinding aiDrawingToolbarLayoutBinding4 = this.f9863s;
                if (aiDrawingToolbarLayoutBinding4 == null || (frameLayout = aiDrawingToolbarLayoutBinding4.f8854w2) == null || !frameLayout.isActivated()) {
                    textView3.setClickable(false);
                    textView3.setTextColor(color2);
                    textView3.setBackground(null);
                } else {
                    textView3.setClickable(true);
                    textView3.setTextColor(color);
                    textView3.setBackground(m5159k(false));
                }
                z9 = false;
            } else {
                z9 = true;
            }
            int i15 = 5;
            if (this.f9856Y <= 2) {
                TextView textView4 = (TextView) viewInflate.findViewById(R.id.start_over);
                textView4.setOnClickListener(new ViewOnClickListenerC6733a(this, i15));
                textView4.setVisibility(iM5153l);
                textView4.setBackground(m5159k(z9));
                z9 = false;
            }
            if (this.f9856Y <= 3) {
                TextView textView5 = (TextView) viewInflate.findViewById(R.id.save);
                textView5.setOnClickListener(new ViewOnClickListenerC6733a(this, 6));
                textView5.setVisibility(iM5153l);
                textView5.setBackground(m5159k(z9));
                z9 = false;
            }
            if (this.f9856Y <= 4) {
                TextView textView6 = (TextView) viewInflate.findViewById(R.id.share);
                textView6.setOnClickListener(new ViewOnClickListenerC6733a(this, 7));
                textView6.setVisibility(iM5153l);
                textView6.setBackground(m5159k(z9));
                z9 = false;
            }
            if (this.f9856Y <= 5) {
                DisplayUtils.f8715a.getClass();
                if (!DisplayUtils.m4896h()) {
                    TextView textView7 = (TextView) viewInflate.findViewById(R.id.transparency);
                    textView7.setOnClickListener(new ViewOnClickListenerC6733a(this, 8));
                    textView7.setVisibility(0);
                    textView7.setBackground(m5159k(z9));
                }
            }
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.popup_layout);
            if (linearLayout != null) {
                int i16 = 0;
                while (i16 < linearLayout.getChildCount()) {
                    int i17 = i16 + 1;
                    View childAt = linearLayout.getChildAt(i16);
                    if (childAt == null) {
                        throw new IndexOutOfBoundsException();
                    }
                    if (childAt.getVisibility() == 0) {
                        if (view == null) {
                            view = childAt;
                        }
                        i11++;
                    }
                    i16 = i17;
                }
                if (i11 == 1) {
                    if (view != null) {
                        view.setBackground(linearLayout.getContext().getResources().getDrawable(R.drawable.ai_drawing_popup_ripple_all_rounded));
                    }
                } else if (view != null) {
                    view.setBackground(m5159k(true));
                }
            }
            this.f9852L = new PopupWindow(viewInflate, -2, -2);
            int width = frameLayout4.getWidth();
            int i18 = width * (-4);
            RtlUtils.f8739a.getClass();
            if (RtlUtils.m4900a(drawingActivity)) {
                i18 = width * 4;
            }
            int height = aiDrawingToolbarLayoutBinding.f8849r2.getHeight() * (-1);
            PopupWindow popupWindow = this.f9852L;
            if (popupWindow != null) {
                popupWindow.setContentView(viewInflate);
                popupWindow.setOutsideTouchable(true);
                popupWindow.setFocusable(true);
                popupWindow.setTouchable(true);
                popupWindow.showAsDropDown(frameLayout4, i18, height);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m5163p(View view, View view2) {
        int i11 = WhenMappings.f9864a[this.f9851H.ordinal()];
        DrawingActivity drawingActivity = this.f9858b;
        if (i11 == 1) {
            if (view != null) {
                view.setBackground(AbstractC11227oc.m20516a(drawingActivity, R.drawable.flash_annotate_ai_drawing_toolbar_button_ripple_effect));
            }
            if (view2 != null) {
                view2.setBackground(AbstractC11227oc.m20516a(drawingActivity, R.drawable.flash_annotate_ai_drawing_toolbar_button_ripple_effect));
                return;
            }
            return;
        }
        if (i11 == 2) {
            if (view != null) {
                view.setBackground(AbstractC11227oc.m20516a(drawingActivity, R.drawable.flash_annotate_ai_drawing_toolbar_button_ripple_effect));
            }
            if (view2 != null) {
                view2.setBackground(AbstractC11227oc.m20516a(drawingActivity, R.drawable.ai_drawing_toolbar_eraser_button_bg));
                return;
            }
            return;
        }
        if (i11 != 3) {
            throw new C0436e0(7);
        }
        if (view != null) {
            view.setBackground(AbstractC11227oc.m20516a(drawingActivity, R.drawable.ai_drawing_toolbar_pen_button_bg));
        }
        if (view2 != null) {
            view2.setBackground(AbstractC11227oc.m20516a(drawingActivity, R.drawable.flash_annotate_ai_drawing_toolbar_button_ripple_effect));
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m5164q() {
        AiDrawingToolbarLayoutBinding aiDrawingToolbarLayoutBinding = this.f9863s;
        if (aiDrawingToolbarLayoutBinding != null) {
            int visibility = aiDrawingToolbarLayoutBinding.f8847p2.getVisibility();
            ArrayList arrayList = this.f9855X;
            ToolbarItemAnimator toolbarItemAnimator = this.f9861e;
            if (visibility == 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    toolbarItemAnimator.m5063g((View) it.next());
                }
            } else {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    toolbarItemAnimator.m5062f((View) it2.next());
                }
            }
            int iM5153l = m5153l();
            ArrayList arrayList2 = this.f9857Z;
            if (iM5153l == 0) {
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    toolbarItemAnimator.m5063g((View) it3.next());
                }
            } else {
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    toolbarItemAnimator.m5062f((View) it4.next());
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m5165r() {
        DisplayUtils.f8715a.getClass();
        DrawingActivity drawingActivity = this.f9858b;
        int iM4892d = DisplayUtils.m4892d(drawingActivity);
        int dimensionPixelSize = drawingActivity.getResources().getDimensionPixelSize(R.dimen.ai_drawing_button_layout_size);
        int dimensionPixelSize2 = drawingActivity.getResources().getDimensionPixelSize(R.dimen.ai_drawing_toolbar_horizontal_padding);
        int i11 = (dimensionPixelSize * 4) + dimensionPixelSize2;
        int i12 = 2;
        for (int i13 = 2; i13 < 7 && i11 <= iM4892d - ((dimensionPixelSize * i13) + dimensionPixelSize2); i13++) {
            i12 = i13;
        }
        this.f9854Q = (i12 != 2 || i11 <= iM4892d - ((dimensionPixelSize * i12) + dimensionPixelSize2)) ? 4 : 2;
        this.f9856Y = i12;
        ArrayList arrayList = this.f9855X;
        arrayList.clear();
        AiDrawingToolbarLayoutBinding aiDrawingToolbarLayoutBinding = this.f9863s;
        if (aiDrawingToolbarLayoutBinding != null) {
            FrameLayout redoBtnLayout = aiDrawingToolbarLayoutBinding.f8855x2;
            FrameLayout undoBtnLayout = aiDrawingToolbarLayoutBinding.f8838D2;
            if (this.f9854Q >= 4) {
                AbstractC6405j.m14277e(undoBtnLayout, "undoBtnLayout");
                arrayList.add(undoBtnLayout);
                AbstractC6405j.m14277e(redoBtnLayout, "redoBtnLayout");
                arrayList.add(redoBtnLayout);
            } else {
                undoBtnLayout.setVisibility(8);
                redoBtnLayout.setVisibility(8);
            }
        }
        ArrayList arrayList2 = this.f9857Z;
        arrayList2.clear();
        AiDrawingToolbarLayoutBinding aiDrawingToolbarLayoutBinding2 = this.f9863s;
        if (aiDrawingToolbarLayoutBinding2 != null) {
            FrameLayout resetButtonLayout = aiDrawingToolbarLayoutBinding2.f8856y2;
            FrameLayout saveButtonLayout = aiDrawingToolbarLayoutBinding2.f8857z2;
            FrameLayout shareButtonLayout = aiDrawingToolbarLayoutBinding2.f8835A2;
            FrameLayout frameLayout = aiDrawingToolbarLayoutBinding2.f8836B2;
            DisplayUtils.f8715a.getClass();
            if (!DisplayUtils.m4896h() && this.f9856Y >= 6) {
                frameLayout.setVisibility(0);
            } else {
                frameLayout.setVisibility(8);
            }
            if (this.f9856Y >= 5) {
                AbstractC6405j.m14277e(shareButtonLayout, "shareButtonLayout");
                arrayList2.add(shareButtonLayout);
            } else {
                shareButtonLayout.setVisibility(8);
            }
            if (this.f9856Y >= 4) {
                AbstractC6405j.m14277e(saveButtonLayout, "saveButtonLayout");
                arrayList2.add(saveButtonLayout);
            } else {
                saveButtonLayout.setVisibility(8);
            }
            if (this.f9856Y >= 3) {
                AbstractC6405j.m14277e(resetButtonLayout, "resetButtonLayout");
                arrayList2.add(resetButtonLayout);
            } else {
                resetButtonLayout.setVisibility(8);
            }
            aiDrawingToolbarLayoutBinding2.f8842k2.setVisibility(DisplayUtils.m4895g() ? 8 : 0);
        }
    }
}
