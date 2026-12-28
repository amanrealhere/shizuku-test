package com.samsung.android.aidrawing.view.anim;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6413r;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/anim/PenColorHelpAnimator;", "Lcom/samsung/android/aidrawing/view/anim/AiDrawingAnimator;", "<init>", "()V", "Companion", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PenColorHelpAnimator extends AiDrawingAnimator {

    /* JADX INFO: renamed from: d */
    public final LoggerBase f9631d;

    /* JADX INFO: renamed from: e */
    public final PathInterpolator f9632e;

    /* JADX INFO: renamed from: f */
    public AnimatorSet f9633f;

    /* JADX INFO: renamed from: g */
    public LottieAnimationView f9634g;

    /* JADX INFO: renamed from: h */
    public boolean f9635h;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/anim/PenColorHelpAnimator$Companion;", "", "<init>", "()V", "CHANGE_PEN_COLOR_ANIM_START_DELAY", "", "CHANGE_BACK_PEN_COLOR_ANIM_START_DELAY", "CHANGE_PEN_COLOR_ANIM_DURATION", "PEN_BLACK_COLOR", "", "PEN_WHITE_COLOR", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public PenColorHelpAnimator() {
        Logger.f8663a.getClass();
        this.f9631d = Logger.Companion.m4849a("PenColorHelpAnimator");
        this.f9632e = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);
    }

    /* JADX INFO: renamed from: f */
    public final void m5061f(final int i11, final View view, final ImageView imageView, final boolean z9) {
        this.f9631d.m4853d("changeBackgroundPenColor penColor=" + i11 + ", needRevert=" + z9, new Object[0]);
        final C6413r c6413r = new C6413r();
        c6413r.f28153a = -1;
        ObjectAnimator objectAnimatorM5051b = AiDrawingAnimator.m5051b(this, view, 0.0f, 1.0f, 0, this.f9632e, 400L);
        objectAnimatorM5051b.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.PenColorHelpAnimator$changeBackgroundPenColor$lambda$0$$inlined$doOnStart$1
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
                View view2 = view;
                view2.setAlpha(0.0f);
                int i12 = 1;
                if (i11 == 1) {
                    view2.setBackgroundResource(R.drawable.ai_drawing_toolbar_black_pen_button_bg);
                    i12 = 2;
                } else {
                    view2.setBackgroundResource(R.drawable.ai_drawing_toolbar_white_pen_button_bg);
                }
                c6413r.f28153a = i12;
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.f9633f = animatorSet;
        animatorSet.playTogether(objectAnimatorM5051b);
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.PenColorHelpAnimator$changeBackgroundPenColor$lambda$1$$inlined$doOnCancel$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.f9639a.f9635h = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.PenColorHelpAnimator$changeBackgroundPenColor$lambda$1$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                View view2 = view;
                view2.setAlpha(1.0f);
                PenColorHelpAnimator penColorHelpAnimator = this;
                boolean z11 = penColorHelpAnimator.f9635h;
                ImageView imageView2 = imageView;
                if (z11 && z9) {
                    penColorHelpAnimator.m5061f(c6413r.f28153a, view2, imageView2, false);
                    return;
                }
                LottieAnimationView lottieAnimationView = penColorHelpAnimator.f9634g;
                if (lottieAnimationView == null) {
                    AbstractC6405j.m14283k("penColorHelpAnimation");
                    throw null;
                }
                lottieAnimationView.setVisibility(4);
                LottieAnimationView lottieAnimationView2 = penColorHelpAnimator.f9634g;
                if (lottieAnimationView2 == null) {
                    AbstractC6405j.m14283k("penColorHelpAnimation");
                    throw null;
                }
                lottieAnimationView2.m3555a();
                LottieAnimationView lottieAnimationView3 = penColorHelpAnimator.f9634g;
                if (lottieAnimationView3 == null) {
                    AbstractC6405j.m14283k("penColorHelpAnimation");
                    throw null;
                }
                lottieAnimationView3.clearAnimation();
                imageView2.setVisibility(0);
                penColorHelpAnimator.f9635h = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        animatorSet.setStartDelay(z9 ? 500L : 750L);
        animatorSet.start();
    }
}
