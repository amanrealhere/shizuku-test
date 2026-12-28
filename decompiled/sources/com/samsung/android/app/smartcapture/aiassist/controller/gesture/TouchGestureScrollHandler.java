package com.samsung.android.app.smartcapture.aiassist.controller.gesture;

import android.content.Context;
import com.samsung.android.app.smartcapture.aiassist.controller.HeroHighlighter;
import com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectController;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p526wg.C11449a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/TouchGestureScrollHandler;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TouchGestureScrollHandler {

    /* JADX INFO: renamed from: a */
    public final GestureStateManager f11373a;

    /* JADX INFO: renamed from: b */
    public final DataCollector f11374b;

    /* JADX INFO: renamed from: c */
    public final HeroHighlighter f11375c;

    /* JADX INFO: renamed from: d */
    public final SelectionHandler f11376d;

    /* JADX INFO: renamed from: e */
    public final CropBoundaryHolder f11377e;

    /* JADX INFO: renamed from: f */
    public final LoggerBase f11378f;

    /* JADX INFO: renamed from: g */
    public Context f11379g;

    /* JADX INFO: renamed from: h */
    public CapsuleUiViewModel f11380h;

    /* JADX INFO: renamed from: i */
    public CropHandlerViewModel f11381i;

    /* JADX INFO: renamed from: j */
    public CropBoundaryRectController f11382j;

    /* JADX INFO: renamed from: k */
    public TextExtractionViewModel f11383k;

    /* JADX INFO: renamed from: l */
    public ObjectCaptureViewModel f11384l;

    /* JADX INFO: renamed from: m */
    public C11449a f11385m;

    /* JADX INFO: renamed from: n */
    public C11449a f11386n;

    /* JADX INFO: renamed from: o */
    public C11449a f11387o;

    /* JADX INFO: renamed from: p */
    public C11449a f11388p;

    /* JADX INFO: renamed from: q */
    public boolean f11389q;

    /* JADX INFO: renamed from: r */
    public boolean f11390r;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/TouchGestureScrollHandler$Companion;", "", "<init>", "()V", "INDICATOR_TIME_THRESHOLD", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public TouchGestureScrollHandler(GestureStateManager gestureStateManager, DataCollector dataCollector, HeroHighlighter heroHighlighter, SelectionHandler selectionHandler, CropBoundaryHolder cropBoundaryHolder) {
        AbstractC6405j.m14278f(gestureStateManager, "gestureStateManager");
        AbstractC6405j.m14278f(dataCollector, "dataCollector");
        AbstractC6405j.m14278f(heroHighlighter, "heroHighlighter");
        AbstractC6405j.m14278f(selectionHandler, "selectionHandler");
        this.f11373a = gestureStateManager;
        this.f11374b = dataCollector;
        this.f11375c = heroHighlighter;
        this.f11376d = selectionHandler;
        this.f11377e = cropBoundaryHolder;
        Logger.f13199a.getClass();
        this.f11378f = Logger.Companion.m6513b("TouchGestureScrollHandler");
    }
}
