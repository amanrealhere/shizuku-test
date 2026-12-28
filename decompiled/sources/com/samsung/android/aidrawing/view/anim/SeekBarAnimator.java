package com.samsung.android.aidrawing.view.anim;

import android.view.View;
import android.view.animation.PathInterpolator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/anim/SeekBarAnimator;", "Lcom/samsung/android/aidrawing/view/anim/AiDrawingAnimator;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SeekBarAnimator extends AiDrawingAnimator {

    /* JADX INFO: renamed from: d */
    public final View f9645d;

    /* JADX INFO: renamed from: e */
    public final long f9646e;

    /* JADX INFO: renamed from: f */
    public final long f9647f;

    /* JADX INFO: renamed from: g */
    public final long f9648g;

    /* JADX INFO: renamed from: h */
    public final PathInterpolator f9649h;

    /* JADX INFO: renamed from: i */
    public final PathInterpolator f9650i;

    public SeekBarAnimator(View seekbarWrapper) {
        AbstractC6405j.m14278f(seekbarWrapper, "seekbarWrapper");
        this.f9645d = seekbarWrapper;
        this.f9646e = 250L;
        this.f9647f = 350L;
        this.f9648g = 100L;
        this.f9649h = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);
        this.f9650i = new PathInterpolator(0.17f, 0.17f, 0.4f, 0.1f);
    }
}
