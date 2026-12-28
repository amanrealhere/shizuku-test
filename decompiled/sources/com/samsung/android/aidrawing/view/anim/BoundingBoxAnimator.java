package com.samsung.android.aidrawing.view.anim;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/anim/BoundingBoxAnimator;", "Lcom/samsung/android/aidrawing/view/anim/AiDrawingAnimator;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BoundingBoxAnimator extends AiDrawingAnimator {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f9564j = 0;

    /* JADX INFO: renamed from: d */
    public final LoggerBase f9565d;

    /* JADX INFO: renamed from: e */
    public final long f9566e;

    /* JADX INFO: renamed from: f */
    public final long f9567f;

    /* JADX INFO: renamed from: g */
    public final long f9568g;

    /* JADX INFO: renamed from: h */
    public final long f9569h;

    /* JADX INFO: renamed from: i */
    public final PathInterpolator f9570i;

    public BoundingBoxAnimator() {
        Logger.f8663a.getClass();
        this.f9565d = Logger.Companion.m4849a("BoundingBoxAnimator");
        this.f9566e = 400L;
        this.f9567f = 300L;
        this.f9568g = 400L;
        this.f9569h = 300L;
        this.f9570i = new PathInterpolator(0.17f, 0.17f, 0.2f, 1.0f);
    }

    /* JADX INFO: renamed from: f */
    public final void m5055f(final View boundingBox) {
        AbstractC6405j.m14278f(boundingBox, "boundingBox");
        this.f9565d.m4853d("startBoundingBoxAppearAnim", new Object[0]);
        Property SCALE_X = View.SCALE_X;
        AbstractC6405j.m14277e(SCALE_X, "SCALE_X");
        long j11 = this.f9566e;
        PathInterpolator pathInterpolator = this.f9570i;
        ObjectAnimator objectAnimatorM5054e = AiDrawingAnimator.m5054e(boundingBox, SCALE_X, 0.92f, 1.0f, pathInterpolator, j11);
        Property SCALE_Y = View.SCALE_Y;
        AbstractC6405j.m14277e(SCALE_Y, "SCALE_Y");
        ObjectAnimator objectAnimatorM5054e2 = AiDrawingAnimator.m5054e(boundingBox, SCALE_Y, 0.92f, 1.0f, pathInterpolator, this.f9566e);
        ObjectAnimator objectAnimatorM5051b = AiDrawingAnimator.m5051b(this, boundingBox, 0.0f, 1.0f, 0, this.f9562b, this.f9567f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorM5054e, objectAnimatorM5054e2, objectAnimatorM5051b);
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.BoundingBoxAnimator$startBoundingBoxAppearAnim$lambda$0$$inlined$doOnStart$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                View view = boundingBox;
                view.setAlpha(0.0f);
                view.setVisibility(0);
            }
        });
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.BoundingBoxAnimator$startBoundingBoxAppearAnim$lambda$0$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                boundingBox.setAlpha(1.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        animatorSet.start();
    }
}
