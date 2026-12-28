package com.samsung.android.aidrawing.view.spen;

import android.graphics.RectF;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.view.ImageLocationInfo;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/spen/DrawingViewTouchController;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DrawingViewTouchController {

    /* JADX INFO: renamed from: a */
    public final SpenDrawingView f9803a;

    /* JADX INFO: renamed from: b */
    public RectF f9804b;

    /* JADX INFO: renamed from: c */
    public int f9805c;

    /* JADX INFO: renamed from: d */
    public int f9806d;

    /* JADX INFO: renamed from: i */
    public boolean f9811i;

    /* JADX INFO: renamed from: j */
    public boolean f9812j;

    /* JADX INFO: renamed from: k */
    public boolean f9813k;

    /* JADX INFO: renamed from: e */
    public float f9807e = -1.0f;

    /* JADX INFO: renamed from: f */
    public float f9808f = -1.0f;

    /* JADX INFO: renamed from: g */
    public float f9809g = -1.0f;

    /* JADX INFO: renamed from: h */
    public float f9810h = -1.0f;

    /* JADX INFO: renamed from: l */
    public final MotionEventGenerator f9814l = new MotionEventGenerator();

    public DrawingViewTouchController(SpenDrawingView spenDrawingView) {
        this.f9803a = spenDrawingView;
    }

    /* JADX INFO: renamed from: a */
    public final void m5129a() {
        FlowFactory.f8474a.getClass();
        ImageLocationInfo imageLocationInfo = (ImageLocationInfo) FlowFactory.f8475b.f8632Q.f8605p.f21943a.getValue();
        int[] iArr = new int[2];
        this.f9803a.getLocationOnScreen(iArr);
        this.f9805c = iArr[0];
        this.f9806d = iArr[1];
        float f11 = imageLocationInfo.f9522c;
        float f12 = this.f9805c;
        float f13 = imageLocationInfo.f9523d;
        float f14 = this.f9806d;
        this.f9804b = new RectF(f11 + f12, f13 + f14, f11 + imageLocationInfo.f9520a + f12, f13 + imageLocationInfo.f9521b + f14);
    }
}
