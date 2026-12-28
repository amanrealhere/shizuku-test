package com.samsung.android.aidrawing.view.anim;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.logging.Logger;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/anim/PanelAnimator;", "Lcom/samsung/android/aidrawing/view/anim/AiDrawingAnimator;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PanelAnimator extends AiDrawingAnimator {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f9613j = 0;

    /* JADX INFO: renamed from: d */
    public final DrawingActivity f9614d;

    /* JADX INFO: renamed from: e */
    public final long f9615e;

    /* JADX INFO: renamed from: f */
    public final long f9616f;

    /* JADX INFO: renamed from: g */
    public final long f9617g;

    /* JADX INFO: renamed from: h */
    public final long f9618h;

    /* JADX INFO: renamed from: i */
    public final float f9619i;

    public PanelAnimator(DrawingActivity drawingActivity) {
        this.f9614d = drawingActivity;
        Logger.f8663a.getClass();
        Logger.Companion companion = Logger.Companion.f8664a;
        this.f9615e = 300L;
        this.f9616f = 200L;
        this.f9617g = 400L;
        this.f9618h = 200L;
        this.f9619i = 0.98f;
    }
}
