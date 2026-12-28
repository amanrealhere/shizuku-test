package com.samsung.android.aidrawing.view.toolbar;

import android.view.animation.LinearInterpolator;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.databinding.AiDrawingToolbarLayoutBinding;
import com.samsung.android.aidrawing.view.anim.AiDrawingAnimator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/toolbar/ToolbarAnimDelegate;", "Lcom/samsung/android/aidrawing/view/anim/AiDrawingAnimator;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarAnimDelegate extends AiDrawingAnimator {

    /* JADX INFO: renamed from: d */
    public final AiDrawingToolbarLayoutBinding f9840d;

    /* JADX INFO: renamed from: e */
    public final LinearInterpolator f9841e;

    public ToolbarAnimDelegate(DrawingActivity drawingActivity, AiDrawingToolbarLayoutBinding binding) {
        AbstractC6405j.m14278f(binding, "binding");
        this.f9840d = binding;
        this.f9841e = new LinearInterpolator();
    }
}
