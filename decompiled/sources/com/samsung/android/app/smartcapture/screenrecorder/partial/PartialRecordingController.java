package com.samsung.android.app.smartcapture.screenrecorder.partial;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import aq.C0731e;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionContainer;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionViewContainer;
import com.samsung.android.app.smartcapture.baseutil.reflections.ViewTreeObserverOnComputeInternalInsetsListenerReflection;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper$WindowManager$LayoutParams;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.screenrecorder.RecorderStatusManager;
import com.samsung.android.app.smartcapture.screenrecorder.partial.PartialRecordingController;
import com.samsung.android.app.smartcapture.screenrecorder.partial.PartialResizableCropView;
import com.samsung.android.app.smartcapture.screenrecorder.util.ContextUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import ng.C7548a;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0915p1;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p264kj.ViewOnApplyWindowInsetsListenerC6364b;
import p449t.C9606d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenrecorder/partial/PartialRecordingController;", "", "PartialAreaButtonClickListener", "Companion", "screenrecorder_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PartialRecordingController {

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ int f14001p = 0;

    /* JADX INFO: renamed from: a */
    public Context f14002a;

    /* JADX INFO: renamed from: b */
    public PartialAreaButtonClickListener f14003b;

    /* JADX INFO: renamed from: c */
    public Rect f14004c;

    /* JADX INFO: renamed from: d */
    public WindowManager f14005d;

    /* JADX INFO: renamed from: e */
    public PartialResizableCropView f14006e;

    /* JADX INFO: renamed from: f */
    public WindowManager.LayoutParams f14007f;

    /* JADX INFO: renamed from: g */
    public PartialAspectRatioTextController f14008g;

    /* JADX INFO: renamed from: h */
    public PartialMagnifierViewController f14009h;

    /* JADX INFO: renamed from: i */
    public boolean f14010i;

    /* JADX INFO: renamed from: j */
    public boolean f14011j;

    /* JADX INFO: renamed from: k */
    public boolean f14012k;

    /* JADX INFO: renamed from: l */
    public C0915p1 f14013l;

    /* JADX INFO: renamed from: m */
    public C0915p1 f14014m;

    /* JADX INFO: renamed from: n */
    public int f14015n;

    /* JADX INFO: renamed from: o */
    public final C2395x6b76a613 f14016o;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenrecorder/partial/PartialRecordingController$Companion;", "", "<init>", "()V", "TAG", "", "BLINK_START_DELAY", "", "BLINK_MID_DELAY", "screenrecorder_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenrecorder/partial/PartialRecordingController$PartialAreaButtonClickListener;", "", "screenrecorder_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public interface PartialAreaButtonClickListener {
        /* JADX INFO: renamed from: a */
        void mo7043a();

        /* JADX INFO: renamed from: b */
        void mo7044b(boolean z9);
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.samsung.android.app.smartcapture.screenrecorder.partial.PartialRecordingController$computeTouchableAreaListenerReflection$1] */
    public PartialRecordingController(ContextThemeWrapper context) {
        AbstractC6405j.m14278f(context, "context");
        this.f14002a = context;
        this.f14016o = new ViewTreeObserverOnComputeInternalInsetsListenerReflection() { // from class: com.samsung.android.app.smartcapture.screenrecorder.partial.PartialRecordingController$computeTouchableAreaListenerReflection$1
            @Override // com.samsung.android.app.smartcapture.baseutil.reflections.ViewTreeObserverOnComputeInternalInsetsListenerReflection
            /* JADX INFO: renamed from: a */
            public final void mo6601a(Object info) {
                AbstractC6405j.m14278f(info, "info");
                ReflectionContainer.m6591a().m6597h(info);
                ReflectionContainer.m6591a().m6600k(info);
                Region regionM6598i = ReflectionContainer.m6591a().m6598i(info);
                if (regionM6598i != null) {
                    PartialRecordingController partialRecordingController = this.f14017d;
                    regionM6598i.union(partialRecordingController.m7053b().getRecordCloseContainerBoundRect());
                    if (partialRecordingController.f14012k) {
                        regionM6598i.union(partialRecordingController.m7053b().getTimerTextBoundRect());
                    } else {
                        regionM6598i.union(partialRecordingController.m7053b().getMoveHandlerBoundRect());
                        regionM6598i.union(partialRecordingController.m7053b().getLeftTopHandlerBoundRect());
                        regionM6598i.union(partialRecordingController.m7053b().getRightTopHandlerBoundRect());
                        regionM6598i.union(partialRecordingController.m7053b().getLeftBottomHandlerBoundRect());
                        regionM6598i.union(partialRecordingController.m7053b().getRightBottomHandlerBoundRect());
                    }
                }
                ReflectionContainer.m6591a().m6599j(info, ReflectionContainer.m6591a().f13344e);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public final Rect m7052a() {
        Rect rect = this.f14004c;
        if (rect != null) {
            return rect;
        }
        AbstractC6405j.m14283k("fullScreenBounds");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final PartialResizableCropView m7053b() {
        PartialResizableCropView partialResizableCropView = this.f14006e;
        if (partialResizableCropView != null) {
            return partialResizableCropView;
        }
        AbstractC6405j.m14283k("mPartialView");
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public final RectF m7054c() {
        RectF cropRect = m7053b().getF14037H2();
        Rect rectM6336r = DeviceUtils.m6336r(this.f14002a);
        if (DeviceUtils.m6323k0(this.f14002a)) {
            Context context = this.f14002a;
            Rect rect = new Rect();
            cropRect.roundOut(rect);
            cropRect = new RectF(CaptureUtils.m6721f(context, rect));
            Log.m7178d("PartialRecordingController", "OneHand mode, modified rect: " + cropRect);
        }
        RectF rectF = new RectF();
        rectF.left = cropRect.left / rectM6336r.width();
        rectF.top = cropRect.top / rectM6336r.height();
        rectF.right = cropRect.right / rectM6336r.width();
        rectF.bottom = cropRect.bottom / rectM6336r.height();
        return rectF;
    }

    /* JADX INFO: renamed from: d */
    public final void m7055d() {
        Log.m7178d("PartialRecordingController", "init partial recording");
        if (ScreenRecorderUtils.m7200f()) {
            this.f14002a = new C9606d(ContextUtil.m7172a(this.f14002a, DeviceUtils.m6286K("TYPE_SCREENSHOT")), R.style.AppTheme);
        }
        Rect rectM6336r = DeviceUtils.m6336r(this.f14002a);
        AbstractC6405j.m14277e(rectM6336r, "getMaximumWindowBounds(...)");
        this.f14004c = rectM6336r;
        this.f14006e = new PartialResizableCropView(this.f14002a);
        m7056e();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(m7052a().width(), m7052a().height(), DeviceUtils.m6286K("TYPE_SCREENSHOT"), 520, -3);
        this.f14007f = layoutParams;
        SepWrapper$WindowManager$LayoutParams.m6677a(layoutParams, ScreenRecorderUtils.m7200f() ? SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH : -2147352576);
        WindowManager.LayoutParams layoutParams2 = this.f14007f;
        if (layoutParams2 == null) {
            AbstractC6405j.m14283k("partialViewParams");
            throw null;
        }
        layoutParams2.layoutInDisplayCutoutMode = 1;
        layoutParams2.gravity = 8388659;
        layoutParams2.x = 0;
        layoutParams2.y = 0;
        Object systemService = this.f14002a.getSystemService("window");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        this.f14005d = windowManager;
        PartialResizableCropView partialResizableCropViewM7053b = m7053b();
        WindowManager.LayoutParams layoutParams3 = this.f14007f;
        if (layoutParams3 == null) {
            AbstractC6405j.m14283k("partialViewParams");
            throw null;
        }
        windowManager.addView(partialResizableCropViewM7053b, layoutParams3);
        m7059h();
        m7058g();
        m7053b().setVisibility(4);
        this.f14010i = true;
        PartialAspectRatioTextController partialAspectRatioTextController = new PartialAspectRatioTextController(this.f14002a);
        this.f14008g = partialAspectRatioTextController;
        partialAspectRatioTextController.mo6213c(m7053b());
        m7053b().setAspectRatioTextController(this.f14008g);
        PartialMagnifierViewController partialMagnifierViewController = new PartialMagnifierViewController(this.f14002a);
        this.f14009h = partialMagnifierViewController;
        partialMagnifierViewController.m6521b();
        m7053b().setMagnifierController(this.f14009h);
        PartialResizableCropView partialResizableCropViewM7053b2 = m7053b();
        Object obj = this.f14016o.f13334c;
        AbstractC6405j.m14277e(obj, "getProxyInstance(...)");
        ReflectionViewContainer.m6594a().m6602h(partialResizableCropViewM7053b2.getViewTreeObserver(), obj);
        int i11 = 2;
        m7053b().setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC6364b(2, this));
        m7053b().setPointerIconResolver(new C0731e(4, this));
        Rune.f13043a.getClass();
        if (Rune.m6389h()) {
            C0915p1 c0915p1 = this.f14013l;
            if (c0915p1 != null) {
                c0915p1.mo2419e(null);
            }
            C6415t c6415t = new C6415t();
            ScreenAiOption screenAiOption = new ScreenAiOption(ScreenAiFeature.BOUNDARY_DETECTION);
            C6237f c6237f = AbstractC0899k0.f3948a;
            C0915p1 c0915p1M2345C = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new PartialRecordingController$extractHeroRect$1(this, c6415t, screenAiOption, null), 3);
            c0915p1M2345C.mo2405J(new C7548a(i11, c6415t, screenAiOption));
            this.f14013l = c0915p1M2345C;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7056e() {
        PartialResizableCropView partialResizableCropViewM7053b = m7053b();
        final int i11 = 0;
        View viewInflate = LayoutInflater.from(partialResizableCropViewM7053b.getContext()).inflate(R.layout.partial_recording_toolbar, (ViewGroup) null, false);
        AbstractC6405j.m14276d(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        partialResizableCropViewM7053b.f14044V1 = (LinearLayout) viewInflate;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        FrameLayout frameLayout = partialResizableCropViewM7053b.f14043Q;
        LinearLayout linearLayout = partialResizableCropViewM7053b.f14044V1;
        if (linearLayout == null) {
            AbstractC6405j.m14283k("recordCloseContainer");
            throw null;
        }
        frameLayout.addView(linearLayout, layoutParams);
        LinearLayout linearLayout2 = partialResizableCropViewM7053b.f14044V1;
        if (linearLayout2 == null) {
            AbstractC6405j.m14283k("recordCloseContainer");
            throw null;
        }
        View viewFindViewById = linearLayout2.findViewById(R.id.record_area_close_button);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        partialResizableCropViewM7053b.f14051h2 = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = linearLayout2.findViewById(R.id.partial_toolbar_record_container_view);
        AbstractC6405j.m14277e(viewFindViewById2, "findViewById(...)");
        partialResizableCropViewM7053b.f14052i2 = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = linearLayout2.findViewById(R.id.partial_toolbar_operation_container_view);
        AbstractC6405j.m14277e(viewFindViewById3, "findViewById(...)");
        partialResizableCropViewM7053b.f14053j2 = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = linearLayout2.findViewById(R.id.partial_toolbar_stop_button);
        AbstractC6405j.m14277e(viewFindViewById4, "findViewById(...)");
        partialResizableCropViewM7053b.f14054k2 = (ImageView) viewFindViewById4;
        View viewFindViewById5 = linearLayout2.findViewById(R.id.partial_toolbar_pause_button);
        AbstractC6405j.m14277e(viewFindViewById5, "findViewById(...)");
        partialResizableCropViewM7053b.f14055l2 = (ImageView) viewFindViewById5;
        m7053b().setStopRunnable(new Function0(this) { // from class: nj.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ PartialRecordingController f31637b;

            {
                this.f31637b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i12 = i11;
                Unit unit = Unit.f28134a;
                PartialRecordingController partialRecordingController = this.f31637b;
                switch (i12) {
                    case 0:
                        int i13 = PartialRecordingController.f14001p;
                        Log.m7178d("PartialRecordingController", "Stop button clicked");
                        partialRecordingController.m7057f();
                        ScreenRecorderUtils.m7207m(partialRecordingController.f14002a);
                        return unit;
                    case 1:
                        int i14 = PartialRecordingController.f14001p;
                        Log.m7178d("PartialRecordingController", "Start button clicked");
                        partialRecordingController.f14012k = true;
                        WindowManager.LayoutParams layoutParams2 = partialRecordingController.f14007f;
                        if (layoutParams2 == null) {
                            AbstractC6405j.m14283k("partialViewParams");
                            throw null;
                        }
                        layoutParams2.flags = 648;
                        WindowManager windowManager = partialRecordingController.f14005d;
                        if (windowManager == null) {
                            AbstractC6405j.m14283k("windowManager");
                            throw null;
                        }
                        PartialResizableCropView partialResizableCropViewM7053b2 = partialRecordingController.m7053b();
                        WindowManager.LayoutParams layoutParams3 = partialRecordingController.f14007f;
                        if (layoutParams3 == null) {
                            AbstractC6405j.m14283k("partialViewParams");
                            throw null;
                        }
                        windowManager.updateViewLayout(partialResizableCropViewM7053b2, layoutParams3);
                        PartialResizableCropView partialResizableCropViewM7053b3 = partialRecordingController.m7053b();
                        FrameLayout frameLayout2 = partialResizableCropViewM7053b3.f14052i2;
                        if (frameLayout2 == null) {
                            AbstractC6405j.m14283k("startCountdownButton");
                            throw null;
                        }
                        frameLayout2.setVisibility(8);
                        FrameLayout frameLayout3 = partialResizableCropViewM7053b3.f14051h2;
                        if (frameLayout3 == null) {
                            AbstractC6405j.m14283k("closeButton");
                            throw null;
                        }
                        frameLayout3.setVisibility(8);
                        partialRecordingController.m7053b().f14049e.setVisibility(8);
                        partialRecordingController.m7053b().f14050f.setVisibility(8);
                        PartialRecordingController.PartialAreaButtonClickListener partialAreaButtonClickListener = partialRecordingController.f14003b;
                        if (partialAreaButtonClickListener == null) {
                            AbstractC6405j.m14283k("clickListener");
                            throw null;
                        }
                        partialAreaButtonClickListener.mo7043a();
                        WindowManager.LayoutParams layoutParams4 = partialRecordingController.f14007f;
                        if (layoutParams4 == null) {
                            AbstractC6405j.m14283k("partialViewParams");
                            throw null;
                        }
                        layoutParams4.screenOrientation = 14;
                        WindowManager windowManager2 = partialRecordingController.f14005d;
                        if (windowManager2 == null) {
                            AbstractC6405j.m14283k("windowManager");
                            throw null;
                        }
                        PartialResizableCropView partialResizableCropViewM7053b4 = partialRecordingController.m7053b();
                        WindowManager.LayoutParams layoutParams5 = partialRecordingController.f14007f;
                        if (layoutParams5 != null) {
                            windowManager2.updateViewLayout(partialResizableCropViewM7053b4, layoutParams5);
                            return unit;
                        }
                        AbstractC6405j.m14283k("partialViewParams");
                        throw null;
                    default:
                        int i15 = PartialRecordingController.f14001p;
                        Log.m7178d("PartialRecordingController", "Pause button clicked");
                        boolean z9 = partialRecordingController.f14011j;
                        boolean z11 = !z9;
                        partialRecordingController.m7053b().m7064b(z11);
                        partialRecordingController.m7053b().f14041L.setVisibility(!z9 ? 4 : 0);
                        PartialRecordingController.PartialAreaButtonClickListener partialAreaButtonClickListener2 = partialRecordingController.f14003b;
                        if (partialAreaButtonClickListener2 == null) {
                            AbstractC6405j.m14283k("clickListener");
                            throw null;
                        }
                        partialAreaButtonClickListener2.mo7044b(z11);
                        partialRecordingController.f14011j = z11;
                        if (z9) {
                            partialRecordingController.m7061j();
                        } else {
                            C0915p1 c0915p1 = partialRecordingController.f14014m;
                            if (c0915p1 != null) {
                                c0915p1.mo2419e(null);
                            }
                            partialRecordingController.f14014m = null;
                            partialRecordingController.m7053b().setRecordingIndicatorAlpha(1.0f);
                        }
                        return unit;
                }
            }
        });
        final int i12 = 1;
        m7053b().setStartRunnable(new Function0(this) { // from class: nj.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ PartialRecordingController f31637b;

            {
                this.f31637b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i13 = i12;
                Unit unit = Unit.f28134a;
                PartialRecordingController partialRecordingController = this.f31637b;
                switch (i13) {
                    case 0:
                        int i14 = PartialRecordingController.f14001p;
                        Log.m7178d("PartialRecordingController", "Stop button clicked");
                        partialRecordingController.m7057f();
                        ScreenRecorderUtils.m7207m(partialRecordingController.f14002a);
                        return unit;
                    case 1:
                        int i15 = PartialRecordingController.f14001p;
                        Log.m7178d("PartialRecordingController", "Start button clicked");
                        partialRecordingController.f14012k = true;
                        WindowManager.LayoutParams layoutParams2 = partialRecordingController.f14007f;
                        if (layoutParams2 == null) {
                            AbstractC6405j.m14283k("partialViewParams");
                            throw null;
                        }
                        layoutParams2.flags = 648;
                        WindowManager windowManager = partialRecordingController.f14005d;
                        if (windowManager == null) {
                            AbstractC6405j.m14283k("windowManager");
                            throw null;
                        }
                        PartialResizableCropView partialResizableCropViewM7053b2 = partialRecordingController.m7053b();
                        WindowManager.LayoutParams layoutParams3 = partialRecordingController.f14007f;
                        if (layoutParams3 == null) {
                            AbstractC6405j.m14283k("partialViewParams");
                            throw null;
                        }
                        windowManager.updateViewLayout(partialResizableCropViewM7053b2, layoutParams3);
                        PartialResizableCropView partialResizableCropViewM7053b3 = partialRecordingController.m7053b();
                        FrameLayout frameLayout2 = partialResizableCropViewM7053b3.f14052i2;
                        if (frameLayout2 == null) {
                            AbstractC6405j.m14283k("startCountdownButton");
                            throw null;
                        }
                        frameLayout2.setVisibility(8);
                        FrameLayout frameLayout3 = partialResizableCropViewM7053b3.f14051h2;
                        if (frameLayout3 == null) {
                            AbstractC6405j.m14283k("closeButton");
                            throw null;
                        }
                        frameLayout3.setVisibility(8);
                        partialRecordingController.m7053b().f14049e.setVisibility(8);
                        partialRecordingController.m7053b().f14050f.setVisibility(8);
                        PartialRecordingController.PartialAreaButtonClickListener partialAreaButtonClickListener = partialRecordingController.f14003b;
                        if (partialAreaButtonClickListener == null) {
                            AbstractC6405j.m14283k("clickListener");
                            throw null;
                        }
                        partialAreaButtonClickListener.mo7043a();
                        WindowManager.LayoutParams layoutParams4 = partialRecordingController.f14007f;
                        if (layoutParams4 == null) {
                            AbstractC6405j.m14283k("partialViewParams");
                            throw null;
                        }
                        layoutParams4.screenOrientation = 14;
                        WindowManager windowManager2 = partialRecordingController.f14005d;
                        if (windowManager2 == null) {
                            AbstractC6405j.m14283k("windowManager");
                            throw null;
                        }
                        PartialResizableCropView partialResizableCropViewM7053b4 = partialRecordingController.m7053b();
                        WindowManager.LayoutParams layoutParams5 = partialRecordingController.f14007f;
                        if (layoutParams5 != null) {
                            windowManager2.updateViewLayout(partialResizableCropViewM7053b4, layoutParams5);
                            return unit;
                        }
                        AbstractC6405j.m14283k("partialViewParams");
                        throw null;
                    default:
                        int i16 = PartialRecordingController.f14001p;
                        Log.m7178d("PartialRecordingController", "Pause button clicked");
                        boolean z9 = partialRecordingController.f14011j;
                        boolean z11 = !z9;
                        partialRecordingController.m7053b().m7064b(z11);
                        partialRecordingController.m7053b().f14041L.setVisibility(!z9 ? 4 : 0);
                        PartialRecordingController.PartialAreaButtonClickListener partialAreaButtonClickListener2 = partialRecordingController.f14003b;
                        if (partialAreaButtonClickListener2 == null) {
                            AbstractC6405j.m14283k("clickListener");
                            throw null;
                        }
                        partialAreaButtonClickListener2.mo7044b(z11);
                        partialRecordingController.f14011j = z11;
                        if (z9) {
                            partialRecordingController.m7061j();
                        } else {
                            C0915p1 c0915p1 = partialRecordingController.f14014m;
                            if (c0915p1 != null) {
                                c0915p1.mo2419e(null);
                            }
                            partialRecordingController.f14014m = null;
                            partialRecordingController.m7053b().setRecordingIndicatorAlpha(1.0f);
                        }
                        return unit;
                }
            }
        });
        final int i13 = 2;
        m7053b().setPauseRunnable(new Function0(this) { // from class: nj.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ PartialRecordingController f31637b;

            {
                this.f31637b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i14 = i13;
                Unit unit = Unit.f28134a;
                PartialRecordingController partialRecordingController = this.f31637b;
                switch (i14) {
                    case 0:
                        int i15 = PartialRecordingController.f14001p;
                        Log.m7178d("PartialRecordingController", "Stop button clicked");
                        partialRecordingController.m7057f();
                        ScreenRecorderUtils.m7207m(partialRecordingController.f14002a);
                        return unit;
                    case 1:
                        int i16 = PartialRecordingController.f14001p;
                        Log.m7178d("PartialRecordingController", "Start button clicked");
                        partialRecordingController.f14012k = true;
                        WindowManager.LayoutParams layoutParams2 = partialRecordingController.f14007f;
                        if (layoutParams2 == null) {
                            AbstractC6405j.m14283k("partialViewParams");
                            throw null;
                        }
                        layoutParams2.flags = 648;
                        WindowManager windowManager = partialRecordingController.f14005d;
                        if (windowManager == null) {
                            AbstractC6405j.m14283k("windowManager");
                            throw null;
                        }
                        PartialResizableCropView partialResizableCropViewM7053b2 = partialRecordingController.m7053b();
                        WindowManager.LayoutParams layoutParams3 = partialRecordingController.f14007f;
                        if (layoutParams3 == null) {
                            AbstractC6405j.m14283k("partialViewParams");
                            throw null;
                        }
                        windowManager.updateViewLayout(partialResizableCropViewM7053b2, layoutParams3);
                        PartialResizableCropView partialResizableCropViewM7053b3 = partialRecordingController.m7053b();
                        FrameLayout frameLayout2 = partialResizableCropViewM7053b3.f14052i2;
                        if (frameLayout2 == null) {
                            AbstractC6405j.m14283k("startCountdownButton");
                            throw null;
                        }
                        frameLayout2.setVisibility(8);
                        FrameLayout frameLayout3 = partialResizableCropViewM7053b3.f14051h2;
                        if (frameLayout3 == null) {
                            AbstractC6405j.m14283k("closeButton");
                            throw null;
                        }
                        frameLayout3.setVisibility(8);
                        partialRecordingController.m7053b().f14049e.setVisibility(8);
                        partialRecordingController.m7053b().f14050f.setVisibility(8);
                        PartialRecordingController.PartialAreaButtonClickListener partialAreaButtonClickListener = partialRecordingController.f14003b;
                        if (partialAreaButtonClickListener == null) {
                            AbstractC6405j.m14283k("clickListener");
                            throw null;
                        }
                        partialAreaButtonClickListener.mo7043a();
                        WindowManager.LayoutParams layoutParams4 = partialRecordingController.f14007f;
                        if (layoutParams4 == null) {
                            AbstractC6405j.m14283k("partialViewParams");
                            throw null;
                        }
                        layoutParams4.screenOrientation = 14;
                        WindowManager windowManager2 = partialRecordingController.f14005d;
                        if (windowManager2 == null) {
                            AbstractC6405j.m14283k("windowManager");
                            throw null;
                        }
                        PartialResizableCropView partialResizableCropViewM7053b4 = partialRecordingController.m7053b();
                        WindowManager.LayoutParams layoutParams5 = partialRecordingController.f14007f;
                        if (layoutParams5 != null) {
                            windowManager2.updateViewLayout(partialResizableCropViewM7053b4, layoutParams5);
                            return unit;
                        }
                        AbstractC6405j.m14283k("partialViewParams");
                        throw null;
                    default:
                        int i17 = PartialRecordingController.f14001p;
                        Log.m7178d("PartialRecordingController", "Pause button clicked");
                        boolean z9 = partialRecordingController.f14011j;
                        boolean z11 = !z9;
                        partialRecordingController.m7053b().m7064b(z11);
                        partialRecordingController.m7053b().f14041L.setVisibility(!z9 ? 4 : 0);
                        PartialRecordingController.PartialAreaButtonClickListener partialAreaButtonClickListener2 = partialRecordingController.f14003b;
                        if (partialAreaButtonClickListener2 == null) {
                            AbstractC6405j.m14283k("clickListener");
                            throw null;
                        }
                        partialAreaButtonClickListener2.mo7044b(z11);
                        partialRecordingController.f14011j = z11;
                        if (z9) {
                            partialRecordingController.m7061j();
                        } else {
                            C0915p1 c0915p1 = partialRecordingController.f14014m;
                            if (c0915p1 != null) {
                                c0915p1.mo2419e(null);
                            }
                            partialRecordingController.f14014m = null;
                            partialRecordingController.m7053b().setRecordingIndicatorAlpha(1.0f);
                        }
                        return unit;
                }
            }
        });
        RecorderStatusManager recorderStatusManager = RecorderStatusManager.f13877f;
        if (this.f14012k) {
            PartialResizableCropView partialResizableCropViewM7053b2 = m7053b();
            FrameLayout frameLayout2 = partialResizableCropViewM7053b2.f14052i2;
            if (frameLayout2 == null) {
                AbstractC6405j.m14283k("startCountdownButton");
                throw null;
            }
            frameLayout2.setVisibility(8);
            FrameLayout frameLayout3 = partialResizableCropViewM7053b2.f14051h2;
            if (frameLayout3 == null) {
                AbstractC6405j.m14283k("closeButton");
                throw null;
            }
            frameLayout3.setVisibility(8);
        }
        if (recorderStatusManager.m7006a() == 2) {
            FrameLayout frameLayout4 = m7053b().f14053j2;
            if (frameLayout4 != null) {
                frameLayout4.setVisibility(0);
                return;
            } else {
                AbstractC6405j.m14283k("recordingToolbarContainer");
                throw null;
            }
        }
        if (recorderStatusManager.m7006a() == 3) {
            FrameLayout frameLayout5 = m7053b().f14053j2;
            if (frameLayout5 == null) {
                AbstractC6405j.m14283k("recordingToolbarContainer");
                throw null;
            }
            frameLayout5.setVisibility(0);
            m7053b().m7064b(true);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7057f() {
        if (this.f14006e == null || !this.f14010i) {
            return;
        }
        C0915p1 c0915p1 = this.f14014m;
        if (c0915p1 != null) {
            c0915p1.mo2419e(null);
        }
        this.f14014m = null;
        m7053b().setRecordingIndicatorAlpha(1.0f);
        WindowManager windowManager = this.f14005d;
        if (windowManager == null) {
            AbstractC6405j.m14283k("windowManager");
            throw null;
        }
        windowManager.removeView(m7053b());
        this.f14010i = false;
    }

    /* JADX INFO: renamed from: g */
    public final void m7058g() {
        boolean zM6588q = new MultiWindowManagerReflection().m6588q();
        int i11 = zM6588q ? R.dimen.default_crop_ratio_width_flex : R.dimen.default_crop_ratio_width;
        int i12 = zM6588q ? R.dimen.default_crop_ratio_height_flex : R.dimen.default_crop_ratio_height;
        TypedValue typedValue = new TypedValue();
        this.f14002a.getResources().getValue(i11, typedValue, true);
        TypedValue typedValue2 = new TypedValue();
        this.f14002a.getResources().getValue(i12, typedValue2, true);
        float f11 = typedValue.getFloat();
        float f12 = typedValue2.getFloat();
        float fWidth = m7052a().width() * f11;
        float fHeight = m7052a().height() * f12;
        float f13 = 2;
        float fWidth2 = (m7052a().width() / 2) - (fWidth / f13);
        float fHeight2 = zM6588q ? (m7052a().height() / 4) - (fHeight / f13) : this.f14002a.getResources().getDimensionPixelSize(R.dimen.default_pos_y);
        m7053b().setCropRect(new RectF(fWidth2, fHeight2, fWidth + fWidth2, fHeight + fHeight2));
    }

    /* JADX INFO: renamed from: h */
    public final void m7059h() {
        m7053b().setLimitRect(new RectF(DeviceUtils.m6326m(this.f14002a, Boolean.TRUE)));
    }

    /* JADX INFO: renamed from: i */
    public final void m7060i() {
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new PartialRecordingController$show$1(this, null), 3);
    }

    /* JADX INFO: renamed from: j */
    public final void m7061j() {
        C0915p1 c0915p1 = this.f14014m;
        if (c0915p1 != null) {
            c0915p1.mo2419e(null);
        }
        C6237f c6237f = AbstractC0899k0.f3948a;
        this.f14014m = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new PartialRecordingController$startRecordingIndicatorBlink$1(this, null), 3);
    }

    /* JADX INFO: renamed from: k */
    public final void m7062k(int i11) {
        String strM7197c = ScreenRecorderUtils.m7197c(i11);
        Log.m7178d("PartialRecordingController", "PartialRecording: ".concat(strM7197c));
        m7053b().f14042M.setText(strM7197c);
    }
}
