package com.samsung.android.app.smartcapture.aiassist.controller;

import android.graphics.Rect;
import android.view.MotionEvent;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionHandler;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.baseutil.image.RectUtils;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.SemanticText;
import com.samsung.android.livetranslation.text.RunnableC2794a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/HeroHighlighter;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class HeroHighlighter {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f10469d = 0;

    /* JADX INFO: renamed from: a */
    public final SelectionHandler f10470a;

    /* JADX INFO: renamed from: b */
    public OverlayViewController f10471b;

    /* JADX INFO: renamed from: c */
    public Runnable f10472c;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/HeroHighlighter$Companion;", "", "<init>", "()V", "DEFAULT_SELECTION_DURATION", "", "DRAWING_SIMULATION_STEPS", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public HeroHighlighter(SelectionHandler selectionHandler) {
        AbstractC6405j.m14278f(selectionHandler, "selectionHandler");
        this.f10470a = selectionHandler;
        this.f10472c = new RunnableC2794a(14);
    }

    /* JADX INFO: renamed from: a */
    public final void m5618a(OnScreenEntity targetEntity, boolean z9) {
        AbstractC6405j.m14278f(targetEntity, "targetEntity");
        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new HeroHighlighter$highlightEntity$1(this, MotionEvent.obtain(System.currentTimeMillis(), System.currentTimeMillis(), 1, targetEntity.getF16738a().centerX(), targetEntity.getF16738a().centerY(), 0), z9, targetEntity, null)), null, null, 15);
    }

    /* JADX INFO: renamed from: b */
    public final void m5619b(Rect rect) {
        AbstractC6405j.m14278f(rect, "rect");
        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new HeroHighlighter$highlightRect$1(this, MotionEvent.obtain(System.currentTimeMillis(), System.currentTimeMillis(), 1, rect.centerX(), rect.centerY(), 0), rect, null)), null, null, 15);
    }

    /* JADX INFO: renamed from: c */
    public final void m5620c(SemanticText semanticText) {
        AbstractC6405j.m14278f(semanticText, "semanticText");
        RectUtils rectUtils = RectUtils.f13146a;
        List list = semanticText.f16727a;
        rectUtils.getClass();
        Rect rectM6482b = RectUtils.m6482b(list);
        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new HeroHighlighter$highlightText$1(this, MotionEvent.obtain(System.currentTimeMillis(), System.currentTimeMillis(), 1, rectM6482b.centerX(), rectM6482b.centerY(), 0), rectM6482b, null)), null, null, 15);
    }
}
