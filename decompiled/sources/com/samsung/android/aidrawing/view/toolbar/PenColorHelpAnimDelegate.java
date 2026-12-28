package com.samsung.android.aidrawing.view.toolbar;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.databinding.ActivityDrawingBinding;
import com.samsung.android.aidrawing.view.anim.PenColorHelpAnimator;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/toolbar/PenColorHelpAnimDelegate;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PenColorHelpAnimDelegate {

    /* JADX INFO: renamed from: a */
    public final DrawingActivity f9837a;

    /* JADX INFO: renamed from: b */
    public final ActivityDrawingBinding f9838b;

    /* JADX INFO: renamed from: c */
    public final PenColorHelpAnimator f9839c = new PenColorHelpAnimator();

    public PenColorHelpAnimDelegate(DrawingActivity drawingActivity, ActivityDrawingBinding activityDrawingBinding) {
        this.f9837a = drawingActivity;
        this.f9838b = activityDrawingBinding;
    }
}
