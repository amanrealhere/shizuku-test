package com.samsung.android.aidrawing.view.ftu;

import android.view.View;
import android.widget.FrameLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.utils.DeviceUtils;
import com.samsung.android.aidrawing.databinding.ActivityDrawingBinding;
import com.samsung.android.aidrawing.view.anim.FtuAnimator;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/ftu/FtuController;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FtuController {

    /* JADX INFO: renamed from: a */
    public final DrawingActivity f9725a;

    /* JADX INFO: renamed from: b */
    public final ActivityDrawingBinding f9726b;

    /* JADX INFO: renamed from: c */
    public final FtuParams f9727c;

    /* JADX INFO: renamed from: d */
    public FtuAnimator f9728d;

    /* JADX INFO: renamed from: e */
    public View f9729e;

    /* JADX INFO: renamed from: f */
    public LottieAnimationView f9730f;

    /* JADX INFO: renamed from: g */
    public LottieAnimationView f9731g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f9732h;

    /* JADX INFO: renamed from: i */
    public FrameLayout f9733i;

    public FtuController(DrawingActivity drawingActivity, ActivityDrawingBinding activityDrawingBinding) {
        this.f9725a = drawingActivity;
        this.f9726b = activityDrawingBinding;
        new FtuParamsFactory();
        DeviceUtils.f8709a.getClass();
        this.f9727c = ((!DeviceUtils.m4882a() || DeviceUtils.m4884c()) && !DeviceUtils.m4887f()) ? new BarTypeFtuParams(drawingActivity) : new FoldFtuParams(drawingActivity);
        this.f9732h = new ArrayList();
    }
}
