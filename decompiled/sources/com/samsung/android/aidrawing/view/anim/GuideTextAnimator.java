package com.samsung.android.aidrawing.view.anim;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/anim/GuideTextAnimator;", "Lcom/samsung/android/aidrawing/view/anim/AiDrawingAnimator;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class GuideTextAnimator extends AiDrawingAnimator {
    /* JADX INFO: renamed from: f */
    public final void m5060f(final View view) {
        if (view.getVisibility() == 8) {
            return;
        }
        ObjectAnimator objectAnimatorM5051b = AiDrawingAnimator.m5051b(this, view, 1.0f, 0.0f, 0, this.f9562b, 100L);
        objectAnimatorM5051b.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.GuideTextAnimator$hideGuideText$lambda$0$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                view.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        objectAnimatorM5051b.start();
    }
}
