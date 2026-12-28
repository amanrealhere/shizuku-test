package com.samsung.android.aidrawing.view.body;

import android.view.animation.LinearInterpolator;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding;
import com.samsung.android.aidrawing.view.AnimatedHelpTextView;
import com.samsung.android.aidrawing.view.anim.AiDrawingAnimator;
import com.samsung.android.aidrawing.view.anim.LoadingTextAnimator;
import com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.GuidingLightEffect;
import com.samsung.android.sesl.visualeffect.lighteffects.processinglight.ProcessingLightEffect;
import com.samsung.android.sesl.visualeffect.lighteffects.transitionlight.TransitionLightEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/body/BodyLayoutAnimDelegate;", "Lcom/samsung/android/aidrawing/view/anim/AiDrawingAnimator;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BodyLayoutAnimDelegate extends AiDrawingAnimator {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f9678k = 0;

    /* JADX INFO: renamed from: d */
    public final DrawingActivity f9679d;

    /* JADX INFO: renamed from: e */
    public final AiDrawingBodyLayoutBinding f9680e;

    /* JADX INFO: renamed from: f */
    public final LoadingTextAnimator f9681f;

    /* JADX INFO: renamed from: g */
    public ProcessingLightEffect f9682g;

    /* JADX INFO: renamed from: h */
    public TransitionLightEffect f9683h;

    /* JADX INFO: renamed from: i */
    public GuidingLightEffect f9684i;

    /* JADX INFO: renamed from: j */
    public final LinearInterpolator f9685j;

    public BodyLayoutAnimDelegate(DrawingActivity drawingActivity, AiDrawingBodyLayoutBinding binding) {
        AbstractC6405j.m14278f(binding, "binding");
        this.f9679d = drawingActivity;
        this.f9680e = binding;
        AnimatedHelpTextView loadingHelpText = binding.f8776q2;
        AbstractC6405j.m14277e(loadingHelpText, "loadingHelpText");
        this.f9681f = new LoadingTextAnimator(drawingActivity, loadingHelpText);
        this.f9685j = new LinearInterpolator();
    }
}
