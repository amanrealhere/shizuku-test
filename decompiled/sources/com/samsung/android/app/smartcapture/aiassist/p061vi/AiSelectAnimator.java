package com.samsung.android.app.smartcapture.aiassist.p061vi;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.view.GuideTextView;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.CustomMaxHeightScrollView;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.app.smartcapture.baseutil.log.TraceUtils;
import gi.C5136a;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/AiSelectAnimator;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiSelectAnimator {

    /* JADX INFO: renamed from: b */
    public static ObjectAnimator f12477b;

    /* JADX INFO: renamed from: e */
    public static boolean f12480e;

    /* JADX INFO: renamed from: a */
    public static final AiSelectAnimator f12476a = new AiSelectAnimator();

    /* JADX INFO: renamed from: c */
    public static final PathInterpolator f12478c = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: d */
    public static final PathInterpolator f12479d = new PathInterpolator(0.2f, 0.2f, 0.0f, 1.2f);

    private AiSelectAnimator() {
    }

    /* JADX INFO: renamed from: a */
    public static AnimatorSet m6108a(View view, PathInterpolator pathInterpolator) {
        AbstractC6405j.m14278f(pathInterpolator, "pathInterpolator");
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 0.8f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(pathInterpolator);
        objectAnimatorOfFloat.setDuration(400L);
        animatorSet.play(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.8f, 1.0f);
        objectAnimatorOfFloat2.setInterpolator(pathInterpolator);
        objectAnimatorOfFloat2.setDuration(400L);
        animatorSet.play(objectAnimatorOfFloat2);
        return animatorSet;
    }

    /* JADX INFO: renamed from: b */
    public static void m6109b(final FrameLayout layout) {
        AbstractC6405j.m14278f(layout, "layout");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(layout, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(150L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.app.smartcapture.aiassist.vi.AiSelectAnimator$hideFloatingBtnAnimation$1$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation, boolean z9) {
                AbstractC6405j.m14278f(animation, "animation");
                super.onAnimationEnd(animation, z9);
                layout.setVisibility(8);
            }
        });
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: c */
    public static void m6110c(final LottieAnimationView icon, long j11) {
        AbstractC6405j.m14278f(icon, "icon");
        ObjectAnimator objectAnimator = f12477b;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            objectAnimator.cancel();
        }
        f12477b = null;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(icon, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setStartDelay(j11);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.vi.AiSelectAnimator$hideGuideIconAnimation$lambda$0$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                LottieAnimationView lottieAnimationView = icon;
                lottieAnimationView.setVisibility(8);
                lottieAnimationView.m3555a();
                AiSelectAnimator.f12477b = null;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        objectAnimatorOfFloat.start();
        f12477b = objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: d */
    public static void m6111d(final CustomMaxHeightScrollView customMaxHeightScrollView, boolean z9, final Function0 function0) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(customMaxHeightScrollView.getContext(), z9 ? R.anim.more_button_hide_scale_down : R.anim.more_button_hide_scale_up);
        animationLoadAnimation.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        customMaxHeightScrollView.startAnimation(animationLoadAnimation);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(customMaxHeightScrollView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.app.smartcapture.aiassist.vi.AiSelectAnimator$hideMoreLayoutAnimation$2$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation, boolean z11) {
                AbstractC6405j.m14278f(animation, "animation");
                super.onAnimationEnd(animation, z11);
                CustomMaxHeightScrollView customMaxHeightScrollView2 = customMaxHeightScrollView;
                customMaxHeightScrollView2.setVisibility(8);
                customMaxHeightScrollView2.removeAllViews();
                function0.invoke();
            }
        });
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: e */
    public static void m6112e(AiSelectAnimator aiSelectAnimator, final GuideTextView guideTextView, LottieAnimationView lottieAnimationView) {
        aiSelectAnimator.getClass();
        if (lottieAnimationView != null) {
            f12476a.getClass();
            m6110c(lottieAnimationView, 4000L);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(guideTextView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setStartDelay(4000L);
        objectAnimatorOfFloat.setDuration(150L);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.vi.AiSelectAnimator$hideTextViewAnimation$lambda$1$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                guideTextView.setVisibility(8);
                TraceUtils.m6517b("showGuideTextView");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: f */
    public static AnimatorSet m6113f(final View view) {
        AbstractC6405j.m14278f(view, "view");
        AnimatorSet animatorSet = new AnimatorSet();
        view.setVisibility(0);
        final int dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(R.dimen.ai_select_handler_dimen_size);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, dimensionPixelSize);
        valueAnimatorOfInt.addUpdateListener(new C5136a(view, 0));
        animatorSet.play(valueAnimatorOfInt);
        final int dimensionPixelSize2 = view.getContext().getResources().getDimensionPixelSize(R.dimen.ai_select_handler_dimen_size);
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, dimensionPixelSize2);
        valueAnimatorOfInt2.addUpdateListener(new C5136a(view, 1));
        animatorSet.play(valueAnimatorOfInt2);
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.vi.AiSelectAnimator$showCropHandlerWithScaleAnimation$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                AbstractC6405j.m14278f(animator, "animator");
                View view2 = view;
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.height = dimensionPixelSize;
                layoutParams2.width = dimensionPixelSize2;
                view2.setLayoutParams(layoutParams2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                AbstractC6405j.m14278f(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                AbstractC6405j.m14278f(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                AbstractC6405j.m14278f(animator, "animator");
            }
        });
        return animatorSet;
    }

    /* JADX INFO: renamed from: g */
    public static void m6114g(final LottieAnimationView lottieAnimationView, final GuideTextView view, final boolean z9) {
        AbstractC6405j.m14278f(view, "view");
        if (!DeviceUtils.m6325l0(view.getContext())) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(150L);
            objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.4f, 1.0f));
            objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.vi.AiSelectAnimator$showTextViewAnimation$lambda$0$$inlined$doOnEnd$1
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    if (z9) {
                        TraceUtils.m6517b("showGuideTextView");
                    } else {
                        AiSelectAnimator.m6112e(AiSelectAnimator.f12476a, view, lottieAnimationView);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }
            });
            objectAnimatorOfFloat.start();
            return;
        }
        view.setAlpha(1.0f);
        view.setVisibility(0);
        if (z9) {
            TraceUtils.m6517b("showGuideTextView");
        } else {
            CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6490b(new AiSelectAnimator$showTextViewAnimation$1(2, null)).m6492d(new AiSelectAnimator$showTextViewAnimation$2(view, lottieAnimationView, null)), null, null, 15);
        }
    }
}
