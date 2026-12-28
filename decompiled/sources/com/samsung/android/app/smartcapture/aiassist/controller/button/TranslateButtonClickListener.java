package com.samsung.android.app.smartcapture.aiassist.controller.button;

import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureState;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureStateManager;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p345oh.RunnableC7880a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/button/TranslateButtonClickListener;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TranslateButtonClickListener {

    /* JADX INFO: renamed from: a */
    public final GestureStateManager f10701a;

    /* JADX INFO: renamed from: b */
    public final SelectionHandler f10702b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f10703c;

    /* JADX INFO: renamed from: d */
    public TextExtractionViewModel f10704d;

    /* JADX INFO: renamed from: e */
    public CropHandlerViewModel f10705e;

    public TranslateButtonClickListener(GestureStateManager gestureStateManager, SelectionHandler selectionHandler) {
        AbstractC6405j.m14278f(gestureStateManager, "gestureStateManager");
        AbstractC6405j.m14278f(selectionHandler, "selectionHandler");
        this.f10701a = gestureStateManager;
        this.f10702b = selectionHandler;
        Logger.f13199a.getClass();
        this.f10703c = Logger.Companion.m6513b("TranslateButtonClickListener");
    }

    /* JADX INFO: renamed from: a */
    public final void m5655a() {
        this.f10703c.mo6511c("TranslateButton toggle off", new Object[0]);
        this.f10702b.f11632t = 0;
        TextExtractionViewModel textExtractionViewModel = this.f10704d;
        if (textExtractionViewModel == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        textExtractionViewModel.f11888h2 = false;
        textExtractionViewModel.f11889i2 = false;
        if (!textExtractionViewModel.f11890j2) {
            CropHandlerViewModel cropHandlerViewModel = this.f10705e;
            if (cropHandlerViewModel == null) {
                AbstractC6405j.m14283k("cropHandlerViewModel");
                throw null;
            }
            cropHandlerViewModel.m5910i();
        }
        GestureStateManager gestureStateManager = this.f10701a;
        gestureStateManager.getClass();
        gestureStateManager.f11341b = GestureState.SelectedState.f11339a;
    }

    /* JADX INFO: renamed from: b */
    public final void m5656b() {
        this.f10703c.mo6511c("TranslateButton toggle On", new Object[0]);
        TextExtractionViewModel textExtractionViewModel = this.f10704d;
        if (textExtractionViewModel == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        textExtractionViewModel.f11888h2 = true;
        textExtractionViewModel.m5948s(true);
        CropHandlerViewModel cropHandlerViewModel = this.f10705e;
        if (cropHandlerViewModel == null) {
            AbstractC6405j.m14283k("cropHandlerViewModel");
            throw null;
        }
        cropHandlerViewModel.m5907f();
        GestureStateManager gestureStateManager = this.f10701a;
        gestureStateManager.getClass();
        gestureStateManager.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
    }

    /* JADX INFO: renamed from: c */
    public final void m5657c() {
        this.f10703c.mo6511c("TranslateButton bitmap is translated", new Object[0]);
        TextExtractionViewModel textExtractionViewModel = this.f10704d;
        if (textExtractionViewModel == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        textExtractionViewModel.f11888h2 = false;
        RunnableC7880a runnableC7880a = textExtractionViewModel.f11894n2;
        if (runnableC7880a != null) {
            runnableC7880a.run();
        }
    }
}
