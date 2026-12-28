package com.samsung.android.aidrawing.view;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.Component;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.utils.HardwareKeyWatcher;
import com.samsung.android.aidrawing.databinding.ActivityDrawingBinding;
import com.samsung.android.aidrawing.databinding.AiDrawingToolbarLayoutBinding;
import com.samsung.android.aidrawing.view.ViewComponent;
import com.samsung.android.aidrawing.view.body.controller.BodyLayoutController;
import com.samsung.android.aidrawing.view.rootview.RootViewController;
import com.samsung.android.aidrawing.view.spen.SpenDrawingView;
import com.samsung.android.aidrawing.view.spen.data.PenInputMode;
import com.samsung.android.aidrawing.view.toolbar.ToolbarController;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.GuidingLightEffect;
import com.samsung.android.spen.pen.document.SpenPageDoc;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.C0915p1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/ViewComponent;", "Lcom/samsung/android/aidrawing/base/Component;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ViewComponent extends Component {

    /* JADX INFO: renamed from: d */
    public final LoggerBase f9532d;

    /* JADX INFO: renamed from: e */
    public C0915p1 f9533e;

    /* JADX INFO: renamed from: f */
    public C0915p1 f9534f;

    /* JADX INFO: renamed from: g */
    public final RootViewController f9535g;

    /* JADX INFO: renamed from: h */
    public final ToolbarController f9536h;

    /* JADX INFO: renamed from: i */
    public final ViewComponent$toolbarStatusCallback$1 f9537i;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9538a;

        static {
            int[] iArr = new int[PenInputMode.values().length];
            try {
                iArr[PenInputMode.MODE_ERASER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PenInputMode.MODE_WRITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f9538a = iArr;
        }
    }

    public ViewComponent(DrawingActivity drawingActivity, ActivityDrawingBinding activityDrawingBinding) {
        super(drawingActivity);
        RootLayout rootLayout = activityDrawingBinding.f8760l2;
        AbstractC6405j.m14277e(rootLayout, "rootLayout");
        Logger.f8663a.getClass();
        this.f9532d = Logger.Companion.m4849a("ViewComponent");
        this.f9535g = new RootViewController(drawingActivity, activityDrawingBinding);
        AiDrawingToolbarLayoutBinding toolBar = rootLayout.getBinding().f8892m2;
        AbstractC6405j.m14277e(toolBar, "toolBar");
        this.f9536h = new ToolbarController(drawingActivity, toolBar);
        this.f9537i = new ViewComponent$toolbarStatusCallback$1(this);
    }

    @Override // com.samsung.android.aidrawing.base.Component
    /* JADX INFO: renamed from: a */
    public final void mo4789a() {
        SpenPageDoc spenPageDoc;
        RootViewController rootViewController = this.f9535g;
        if (rootViewController != null) {
            BodyLayoutController bodyLayoutController = rootViewController.f9766j;
            SpenDrawingView spenDrawingView = bodyLayoutController.f9693e.getBinding().f8783x2;
            spenDrawingView.f9820a.m4853d("destroy", new Object[0]);
            SpenPageDoc.HistoryListener historyListener = spenDrawingView.f9824e;
            if (historyListener != null && (spenPageDoc = spenDrawingView.f9823d) != null) {
                spenPageDoc.removeHistoryListener(historyListener);
            }
            spenDrawingView.f9824e = null;
            spenDrawingView.m5137f();
            spenDrawingView.setDocument(null);
            spenDrawingView.close();
            GuidingLightEffect guidingLightEffect = bodyLayoutController.f9698j.f9684i;
            if (guidingLightEffect != null) {
                guidingLightEffect.hide(GuidingLightEffect.HideAnimationType.NONE);
            }
            HardwareKeyWatcher hardwareKeyWatcher = rootViewController.f9760d.f9769b;
            hardwareKeyWatcher.getClass();
            try {
                HardwareKeyWatcher.InnerReceiver innerReceiver = hardwareKeyWatcher.f8731e;
                if (innerReceiver != null && hardwareKeyWatcher.f8732f) {
                    hardwareKeyWatcher.f8727a.unregisterReceiver(innerReceiver);
                    hardwareKeyWatcher.f8732f = false;
                }
            } catch (IllegalArgumentException e2) {
                hardwareKeyWatcher.f8728b.m4851b(e2, "unregisterReceiver failed " + e2, new Object[0]);
            }
            hardwareKeyWatcher.f8730d = null;
        }
        C0915p1 c0915p1 = this.f9533e;
        if (c0915p1 != null) {
            c0915p1.mo2419e(null);
        }
        C0915p1 c0915p2 = this.f9534f;
        if (c0915p2 != null) {
            c0915p2.mo2419e(null);
        }
        this.f9534f = null;
        this.f9533e = null;
    }

    @Override // com.samsung.android.aidrawing.base.Component
    /* JADX INFO: renamed from: b */
    public final void mo4790b() {
        CoroutineSwitcher coroutineSwitcher = CoroutineSwitcher.f13150a;
        final int i11 = 1;
        this.f9533e = CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(coroutineSwitcher).m6492d(new ViewComponent$loadEventFlow$1(this, null)), null, new Function1(this) { // from class: cf.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ViewComponent f6721b;

            {
                this.f6721b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws IOException {
                Throwable it = (Throwable) obj;
                switch (i11) {
                    case 0:
                        AbstractC6405j.m14278f(it, "it");
                        LoggerBase loggerBase = this.f6721b.f9532d;
                        it.printStackTrace();
                        StringBuilder sb2 = new StringBuilder("handleViewEvent error : ");
                        Unit unit = Unit.f28134a;
                        sb2.append(unit);
                        loggerBase.m4852c(sb2.toString(), new Object[0]);
                        return unit;
                    default:
                        AbstractC6405j.m14278f(it, "it");
                        LoggerBase loggerBase2 = this.f6721b.f9532d;
                        it.printStackTrace();
                        StringBuilder sb3 = new StringBuilder("handleEvent error : ");
                        Unit unit2 = Unit.f28134a;
                        sb3.append(unit2);
                        loggerBase2.m4852c(sb3.toString(), new Object[0]);
                        return unit2;
                }
            }
        }, 7);
        final int i12 = 0;
        this.f9534f = CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(coroutineSwitcher).m6492d(new ViewComponent$loadViewEventFlow$1(this, null)), null, new Function1(this) { // from class: cf.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ViewComponent f6721b;

            {
                this.f6721b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws IOException {
                Throwable it = (Throwable) obj;
                switch (i12) {
                    case 0:
                        AbstractC6405j.m14278f(it, "it");
                        LoggerBase loggerBase = this.f6721b.f9532d;
                        it.printStackTrace();
                        StringBuilder sb2 = new StringBuilder("handleViewEvent error : ");
                        Unit unit = Unit.f28134a;
                        sb2.append(unit);
                        loggerBase.m4852c(sb2.toString(), new Object[0]);
                        return unit;
                    default:
                        AbstractC6405j.m14278f(it, "it");
                        LoggerBase loggerBase2 = this.f6721b.f9532d;
                        it.printStackTrace();
                        StringBuilder sb3 = new StringBuilder("handleEvent error : ");
                        Unit unit2 = Unit.f28134a;
                        sb3.append(unit2);
                        loggerBase2.m4852c(sb3.toString(), new Object[0]);
                        return unit2;
                }
            }
        }, 7);
    }

    /* JADX INFO: renamed from: c */
    public final void m5047c(PenInputMode mode) {
        RootViewController rootViewController = this.f9535g;
        rootViewController.getClass();
        AbstractC6405j.m14278f(mode, "mode");
        rootViewController.f9766j.m5076c(mode);
        FlowFactory.f8474a.getClass();
        FlowFactory.f8475b.f8631P.m4821b(mode);
        int i11 = WhenMappings.f9538a[mode.ordinal()];
        ToolbarController toolbarController = this.f9536h;
        if (i11 == 1) {
            toolbarController.m5150a();
        } else {
            if (i11 != 2) {
                return;
            }
            toolbarController.m5150a();
        }
    }
}
