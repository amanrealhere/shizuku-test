package com.samsung.android.aidrawing.view.body.controller;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.C0436e0;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.flow.share.Views;
import com.samsung.android.aidrawing.common.flow.state.StateFlow;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.state.ModeStateManager;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding;
import com.samsung.android.aidrawing.view.ViewComponent$toolbarStatusCallback$1;
import com.samsung.android.aidrawing.view.aidl.ToolbarStatusCallback;
import com.samsung.android.aidrawing.view.body.BodyLayout;
import com.samsung.android.aidrawing.view.body.BodyLayoutAnimDelegate;
import com.samsung.android.aidrawing.view.body.viewmodel.BodyLayoutViewModel;
import com.samsung.android.aidrawing.view.boundingbox.BoundingBoxController;
import com.samsung.android.aidrawing.view.guidetext.GuideTextController;
import com.samsung.android.aidrawing.view.size.PageImageParams;
import com.samsung.android.aidrawing.view.spen.DrawingViewSizeController;
import com.samsung.android.aidrawing.view.spen.SpenDrawingView;
import com.samsung.android.aidrawing.view.spen.UndoRedoHelper;
import com.samsung.android.aidrawing.view.spen.data.PenInputMode;
import com.samsung.android.aidrawing.view.stylepopup.StylePopupDelegate;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.spen.pen.SpenSettingPenInfo;
import com.samsung.android.spen.pen.document.SpenPageDoc;
import com.samsung.android.spen.pen.pen.SpenPenManager;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/body/controller/BodyLayoutController;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BodyLayoutController {

    /* JADX INFO: renamed from: a */
    public final DrawingActivity f9689a;

    /* JADX INFO: renamed from: b */
    public final AiDrawingBodyLayoutBinding f9690b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f9691c;

    /* JADX INFO: renamed from: d */
    public final StateFlow f9692d;

    /* JADX INFO: renamed from: e */
    public final BodyLayout f9693e;

    /* JADX INFO: renamed from: f */
    public final BodyLayoutViewModel f9694f;

    /* JADX INFO: renamed from: g */
    public final StylePopupDelegate f9695g;

    /* JADX INFO: renamed from: h */
    public final GuideTextController f9696h;

    /* JADX INFO: renamed from: i */
    public final BoundingBoxController f9697i;

    /* JADX INFO: renamed from: j */
    public final BodyLayoutAnimDelegate f9698j;

    /* JADX INFO: renamed from: k */
    public UndoRedoHelper f9699k;

    /* JADX INFO: renamed from: l */
    public final BodyLayoutController$historyListener$1 f9700l;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9701a;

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
            f9701a = iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.samsung.android.aidrawing.view.body.controller.BodyLayoutController$historyListener$1] */
    public BodyLayoutController(DrawingActivity drawingActivity, AiDrawingBodyLayoutBinding binding) {
        AbstractC6405j.m14278f(binding, "binding");
        this.f9689a = drawingActivity;
        this.f9690b = binding;
        Logger.f8663a.getClass();
        this.f9691c = Logger.Companion.m4849a("BodyLayoutController");
        FlowFactory.f8474a.getClass();
        this.f9692d = FlowFactory.f8475b.f8632Q;
        View view = binding.f25716e;
        AbstractC6405j.m14276d(view, "null cannot be cast to non-null type com.samsung.android.aidrawing.view.body.BodyLayout");
        this.f9693e = (BodyLayout) view;
        this.f9694f = new BodyLayoutViewModel(drawingActivity);
        this.f9695g = new StylePopupDelegate(drawingActivity, binding);
        this.f9696h = new GuideTextController(binding);
        this.f9697i = new BoundingBoxController(drawingActivity, binding);
        this.f9698j = new BodyLayoutAnimDelegate(drawingActivity, binding);
        this.f9700l = new SpenPageDoc.HistoryListener() { // from class: com.samsung.android.aidrawing.view.body.controller.BodyLayoutController$historyListener$1
            @Override // com.samsung.android.spen.pen.document.SpenPageDoc.HistoryListener
            public final void onCommit(SpenPageDoc spenPageDoc) throws IOException {
                UndoRedoHelper undoRedoHelper;
                BodyLayoutController bodyLayoutController = this.f9702a;
                bodyLayoutController.f9691c.m4850a("historyListener - onCommit", new Object[0]);
                FlowFactory.f8474a.getClass();
                SharedFlowDelegate sharedFlowDelegate = FlowFactory.f8476c;
                sharedFlowDelegate.f8552d.m4809a(FlowEvent.UpdateFooterViewVisibility.f8540a, "");
                sharedFlowDelegate.f8552d.m4809a(FlowEvent.SendMessageWhenDrawingChange.f8517a, "");
                if (!bodyLayoutController.f9690b.f8783x2.m5143m() || (undoRedoHelper = bodyLayoutController.f9699k) == null) {
                    return;
                }
                undoRedoHelper.m5148a(3, 5);
            }

            @Override // com.samsung.android.spen.pen.document.SpenPageDoc.HistoryListener
            public final void onRedoable(SpenPageDoc spenPageDoc, boolean z9) {
            }

            @Override // com.samsung.android.spen.pen.document.SpenPageDoc.HistoryListener
            public final void onUndoable(SpenPageDoc spenPageDoc, boolean z9) {
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public final View m5074a(Views views) {
        boolean zM14274b = AbstractC6405j.m14274b(views, Views.DrawingView.f8572a);
        BodyLayout bodyLayout = this.f9693e;
        if (zM14274b) {
            return bodyLayout.getBinding().f8783x2;
        }
        if (AbstractC6405j.m14274b(views, Views.MaskView.f8575a)) {
            return bodyLayout.getBinding().f8778s2;
        }
        if (AbstractC6405j.m14274b(views, Views.ResultView.f8576a)) {
            return bodyLayout.getBinding().f8779t2;
        }
        if (AbstractC6405j.m14274b(views, Views.StyleSpinner.f8578a)) {
            return bodyLayout.getBinding().f8764B2;
        }
        if (AbstractC6405j.m14274b(views, Views.GenerateView.f8573a)) {
            return bodyLayout.getBinding().f8775p2;
        }
        if (AbstractC6405j.m14274b(views, Views.RevealResultView.f8577a)) {
            return this.f9690b.f8779t2;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m5075b() {
        DrawingViewSizeController drawingViewSizeController = this.f9690b.f8783x2.f9825f;
        PageImageParams pageImageParams = drawingViewSizeController.f9801c;
        SpenDrawingView spenDrawingView = drawingViewSizeController.f9799a;
        ModeStateManager.f8683a.getClass();
        if (!ModeStateManager.m4863c() || spenDrawingView.getHeight() == pageImageParams.mo5115d()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = spenDrawingView.getLayoutParams();
        layoutParams.height = pageImageParams.mo5115d();
        spenDrawingView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: c */
    public final void m5076c(PenInputMode mode) {
        AbstractC6405j.m14278f(mode, "mode");
        AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding = this.f9690b;
        PenInputMode inputMode = aiDrawingBodyLayoutBinding.f8783x2.getInputMode();
        SpenDrawingView spenDrawingView = aiDrawingBodyLayoutBinding.f8783x2;
        spenDrawingView.setInputMode(mode);
        int i11 = WhenMappings.f9701a[mode.ordinal()];
        if (i11 == 1) {
            m5077d(false);
            this.f9693e.m5068j();
            return;
        }
        if (i11 == 2) {
            m5077d(true);
            return;
        }
        if (i11 != 3) {
            throw new C0436e0(7);
        }
        ModeStateManager.f8683a.getClass();
        if (ModeStateManager.m4861a() && ModeStateManager.m4863c() && inputMode == mode) {
            SpenSettingPenInfo penSettingInfo = spenDrawingView.getPenSettingInfo();
            if (penSettingInfo == null || penSettingInfo.getColor() != spenDrawingView.getResources().getColor(R.color.pen_color_black, null)) {
                SpenSettingPenInfo spenSettingPenInfo = new SpenSettingPenInfo();
                spenSettingPenInfo.setColor(spenDrawingView.getResources().getColor(R.color.pen_color_black, null));
                spenSettingPenInfo.setName(SpenPenManager.SPEN_FOUNTAIN_PEN);
                spenSettingPenInfo.setSize(spenDrawingView.getContext().getResources().getDimension(R.dimen.pen_thickness_form_filling));
                spenSettingPenInfo.setPenSizeCanvasMode(SpenSettingPenInfo.PenSizeCanvasMode.AREA_BASED);
                spenDrawingView.setPenSettingInfo(spenSettingPenInfo);
            } else {
                SpenSettingPenInfo spenSettingPenInfo2 = new SpenSettingPenInfo();
                spenSettingPenInfo2.setColor(spenDrawingView.getResources().getColor(R.color.pen_color_white, null));
                spenSettingPenInfo2.setName(SpenPenManager.SPEN_FOUNTAIN_PEN);
                spenSettingPenInfo2.setSize(spenDrawingView.getContext().getResources().getDimension(R.dimen.pen_thickness_form_filling));
                spenSettingPenInfo2.setPenSizeCanvasMode(SpenSettingPenInfo.PenSizeCanvasMode.AREA_BASED);
                spenDrawingView.setPenSettingInfo(spenSettingPenInfo2);
            }
            FlowFactory.f8474a.getClass();
            StateFlowDelegate.Emitter emitter = FlowFactory.f8475b.f8631P;
            SpenSettingPenInfo penSettingInfo2 = spenDrawingView.getPenSettingInfo();
            emitter.m4825f(penSettingInfo2 != null ? penSettingInfo2.getColor() : -1);
            LoggerBase loggerBase = spenDrawingView.f9820a;
            SpenSettingPenInfo penSettingInfo3 = spenDrawingView.getPenSettingInfo();
            loggerBase.m4853d("change pen color " + (penSettingInfo3 != null ? Integer.valueOf(penSettingInfo3.getColor()) : null), new Object[0]);
        }
        UndoRedoHelper undoRedoHelper = this.f9699k;
        if (undoRedoHelper != null) {
            ToolbarStatusCallback toolbarStatusCallback = undoRedoHelper.f9831d;
            if (toolbarStatusCallback != null) {
                ((ViewComponent$toolbarStatusCallback$1) toolbarStatusCallback).m5049b(!undoRedoHelper.f9829b.isEmpty());
            }
            ToolbarStatusCallback toolbarStatusCallback2 = undoRedoHelper.f9831d;
            if (toolbarStatusCallback2 != null) {
                ((ViewComponent$toolbarStatusCallback$1) toolbarStatusCallback2).m5048a(!undoRedoHelper.f9830c.isEmpty());
            }
        }
        FlowFactory.f8474a.getClass();
        if (FlowFactory.f8475b.f8632Q.f8594e.f21943a.getValue() == null) {
            m5077d(true);
        } else {
            CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6491c(new BodyLayoutController$updateInputMode$1(2, null)).m6492d(new BodyLayoutController$updateInputMode$2(this, null)), null, null, 15);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m5077d(boolean z9) {
        this.f9691c.m4853d(AbstractC0073a.m164p("updateSpenDrawingViewVisibility ", z9), new Object[0]);
        AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding = this.f9690b;
        if (z9) {
            ViewPager2 viewPager2 = aiDrawingBodyLayoutBinding.f8779t2;
            SpenDrawingView spenDrawingView = aiDrawingBodyLayoutBinding.f8783x2;
            viewPager2.setVisibility(4);
            aiDrawingBodyLayoutBinding.f8780u2.setVisibility(4);
            spenDrawingView.setElevation(2.0f);
            spenDrawingView.setVisibility(0);
            aiDrawingBodyLayoutBinding.f8770k2.setElevation(3.0f);
            return;
        }
        SpenDrawingView spenDrawingView2 = aiDrawingBodyLayoutBinding.f8783x2;
        TabLayout tabLayout = aiDrawingBodyLayoutBinding.f8780u2;
        spenDrawingView2.setElevation(0.0f);
        aiDrawingBodyLayoutBinding.f8783x2.setVisibility(this.f9693e.getDrawingViewVisibility());
        aiDrawingBodyLayoutBinding.f8779t2.setElevation(1.0f);
        tabLayout.setVisibility(0);
        tabLayout.bringToFront();
    }

    /* JADX INFO: renamed from: e */
    public final void m5078e() {
        FlowFactory.f8474a.getClass();
        FlowFactory.f8475b.f8631P.m4830k(this.f9690b.f8783x2.m5139h());
        this.f9693e.m5068j();
        this.f9696h.m5091c();
        this.f9697i.m5082d();
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.UpdateToolbarSaveShareButtons.f8546a, "");
    }
}
