package com.samsung.android.app.smartcapture.aiassist.controller;

import androidx.lifecycle.C0561s;
import aq.C0731e;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.TextButtonManager;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureStateManager;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessor;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p434ry.C9275a1;
import p526wg.C11449a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/LazyTextExtractionController;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class LazyTextExtractionController {

    /* JADX INFO: renamed from: a */
    public final TextButtonManager f10488a;

    /* JADX INFO: renamed from: b */
    public final ScreenEntityProcessor f10489b;

    /* JADX INFO: renamed from: c */
    public final DataCollector f10490c;

    /* JADX INFO: renamed from: d */
    public final GestureStateManager f10491d;

    /* JADX INFO: renamed from: e */
    public final SelectionHandler f10492e;

    /* JADX INFO: renamed from: f */
    public final LoggerBase f10493f;

    /* JADX INFO: renamed from: g */
    public CropBoundaryHolder f10494g;

    /* JADX INFO: renamed from: h */
    public TextExtractionViewModel f10495h;

    /* JADX INFO: renamed from: i */
    public CapsuleUiViewModel f10496i;

    /* JADX INFO: renamed from: j */
    public ScreenAiViewModel f10497j;

    /* JADX INFO: renamed from: k */
    public CropHandlerViewModel f10498k;

    /* JADX INFO: renamed from: l */
    public C0561s f10499l;

    /* JADX INFO: renamed from: m */
    public C11449a f10500m;

    /* JADX INFO: renamed from: n */
    public C9275a1 f10501n;

    /* JADX INFO: renamed from: o */
    public C0731e f10502o;

    public LazyTextExtractionController(TextButtonManager textButtonManager, ScreenEntityProcessor screenEntityProcessor, DataCollector dataCollector, GestureStateManager gestureStateManager, SelectionHandler selectionHandler) {
        AbstractC6405j.m14278f(textButtonManager, "textButtonManager");
        AbstractC6405j.m14278f(screenEntityProcessor, "screenEntityProcessor");
        AbstractC6405j.m14278f(dataCollector, "dataCollector");
        AbstractC6405j.m14278f(gestureStateManager, "gestureStateManager");
        AbstractC6405j.m14278f(selectionHandler, "selectionHandler");
        this.f10488a = textButtonManager;
        this.f10489b = screenEntityProcessor;
        this.f10490c = dataCollector;
        this.f10491d = gestureStateManager;
        this.f10492e = selectionHandler;
        Logger.f13199a.getClass();
        this.f10493f = Logger.Companion.m6513b("LazyTextExtractionController");
    }
}
