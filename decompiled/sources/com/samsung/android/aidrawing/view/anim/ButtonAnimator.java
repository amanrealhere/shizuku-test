package com.samsung.android.aidrawing.view.anim;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0153r;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/anim/ButtonAnimator;", "Lcom/samsung/android/aidrawing/view/anim/AiDrawingAnimator;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ButtonAnimator extends AiDrawingAnimator {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f9575e = 0;

    /* JADX INFO: renamed from: d */
    public boolean f9576d;

    public ButtonAnimator() {
        Logger.f8663a.getClass();
        Logger.Companion companion = Logger.Companion.f8664a;
        this.f9576d = true;
    }

    /* JADX INFO: renamed from: f */
    public final void m5056f(final LinearLayout targetView) {
        AbstractC6405j.m14278f(targetView, "targetView");
        if (targetView.getVisibility() == 8) {
            return;
        }
        ObjectAnimator objectAnimatorM5051b = AiDrawingAnimator.m5051b(this, targetView, 1.0f, 0.0f, 0, this.f9562b, 100L);
        objectAnimatorM5051b.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.ButtonAnimator$hideButton$lambda$0$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                targetView.setVisibility(8);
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

    /* JADX INFO: renamed from: g */
    public final void m5057g(final View targetView, boolean z9, final C0153r c0153r) {
        AbstractC6405j.m14278f(targetView, "targetView");
        if (z9 || targetView.getVisibility() != 0) {
            Property SCALE_X = View.SCALE_X;
            AbstractC6405j.m14277e(SCALE_X, "SCALE_X");
            PathInterpolator pathInterpolator = this.f9561a;
            ObjectAnimator objectAnimatorM5054e = AiDrawingAnimator.m5054e(targetView, SCALE_X, 0.9f, 1.0f, pathInterpolator, 400L);
            Property SCALE_Y = View.SCALE_Y;
            AbstractC6405j.m14277e(SCALE_Y, "SCALE_Y");
            ObjectAnimator objectAnimatorM5054e2 = AiDrawingAnimator.m5054e(targetView, SCALE_Y, 0.9f, 1.0f, pathInterpolator, 400L);
            ObjectAnimator objectAnimatorM5051b = AiDrawingAnimator.m5051b(this, targetView, 0.0f, 1.0f, 0, this.f9562b, 200L);
            targetView.setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            if (z9) {
                FlowFactory.f8474a.getClass();
                FlowFactory.f8475b.f8631P.m4831l(false);
                animatorSet.playTogether(objectAnimatorM5051b);
                animatorSet.setStartDelay(100L);
            } else {
                animatorSet.playTogether(objectAnimatorM5054e, objectAnimatorM5054e2, objectAnimatorM5051b);
            }
            animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.ButtonAnimator$showButton$lambda$0$$inlined$doOnEnd$1
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    targetView.setVisibility(0);
                    ButtonAnimator buttonAnimator = this;
                    if (buttonAnimator.f9576d) {
                        Function0 function0 = c0153r;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        buttonAnimator.f9576d = false;
                    }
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
}
