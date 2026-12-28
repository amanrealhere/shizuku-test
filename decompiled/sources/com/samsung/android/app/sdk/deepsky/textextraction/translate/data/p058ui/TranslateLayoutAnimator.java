package com.samsung.android.app.sdk.deepsky.textextraction.translate.data.p058ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.util.AnimationUtil;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0130f0;
import p015ak.C0270e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\u0003JO\u0010\u0015\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016JO\u0010\u0017\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ui/TranslateLayoutAnimator;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/util/AnimationUtil;", "<init>", "()V", "Landroid/widget/FrameLayout;", "container", "", IParameterKey.SRC_WIDTH, "measureContainerHeight", "(Landroid/widget/FrameLayout;I)I", "", "cancelAnimator", "outerLayout", "layoutContainer", "Landroid/widget/LinearLayout;", "langChangeLayout", "langCodeButton", "langChangeLayoutWidth", "langCodeButtonSize", "", "buttonOffsetX", "playExpandLayoutAnimation", "(Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;IIF)V", "playCollapseLayoutAnimation", "Landroid/animation/AnimatorSet;", "currentAnimator", "Landroid/animation/AnimatorSet;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TranslateLayoutAnimator extends AnimationUtil {
    public static final TranslateLayoutAnimator INSTANCE = new TranslateLayoutAnimator();
    private static AnimatorSet currentAnimator;

    private TranslateLayoutAnimator() {
    }

    private final void cancelAnimator() {
        AnimatorSet animatorSet = currentAnimator;
        if (animatorSet == null) {
            return;
        }
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
            if (childAnimations != null) {
                for (Animator animator : childAnimations) {
                    animator.removeAllListeners();
                    animator.cancel();
                }
            }
            animatorSet.cancel();
        }
        currentAnimator = null;
    }

    private final int measureContainerHeight(FrameLayout container, int width) {
        if (container == null) {
            return 0;
        }
        container.measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        return container.getMeasuredHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit playCollapseLayoutAnimation$lambda$3(FrameLayout frameLayout, LinearLayout linearLayout) {
        frameLayout.setVisibility(4);
        frameLayout.setTranslationX(0.0f);
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit playExpandLayoutAnimation$lambda$1(FrameLayout frameLayout, LinearLayout linearLayout, FrameLayout frameLayout2) {
        ViewGroup.LayoutParams layoutParams;
        frameLayout.setTranslationX(0.0f);
        if (linearLayout != null) {
            linearLayout.setAlpha(1.0f);
        }
        if (frameLayout2 != null && (layoutParams = frameLayout2.getLayoutParams()) != null) {
            layoutParams.height = -2;
        }
        if (frameLayout2 != null) {
            frameLayout2.requestLayout();
        }
        return Unit.f28134a;
    }

    public final void playCollapseLayoutAnimation(FrameLayout outerLayout, FrameLayout layoutContainer, LinearLayout langChangeLayout, LinearLayout langCodeButton, int langChangeLayoutWidth, int langCodeButtonSize, float buttonOffsetX) {
        ViewGroup.LayoutParams layoutParams;
        LibLogger.m5341d("TranslateLayoutAnimator", "playCollapseLayoutAnimation");
        cancelAnimator();
        int height = layoutContainer != null ? layoutContainer.getHeight() : 0;
        if (outerLayout != null && (layoutParams = outerLayout.getLayoutParams()) != null) {
            layoutParams.height = height;
        }
        if (outerLayout != null) {
            outerLayout.requestLayout();
        }
        if (langChangeLayout != null) {
            langChangeLayout.setAlpha(0.0f);
        }
        AbstractC6405j.m14276d(layoutContainer, "null cannot be cast to non-null type android.view.View");
        ValueAnimator valueAnimatorAlongWidthAndHeight$default = AnimationUtil.getValueAnimatorAlongWidthAndHeight$default(this, layoutContainer, langChangeLayoutWidth, height, langCodeButtonSize, langCodeButtonSize, 450L, 0L, null, new C0270e(16, layoutContainer, langCodeButton), 192, null);
        ObjectAnimator moveXByAnimator = getMoveXByAnimator(layoutContainer, 0.0f, buttonOffsetX, 450L, getPathInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorAlongWidthAndHeight$default, moveXByAnimator);
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.translate.data.ui.TranslateLayoutAnimator$playCollapseLayoutAnimation$1$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                TranslateLayoutAnimator.currentAnimator = null;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                TranslateLayoutAnimator.currentAnimator = null;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
            }
        });
        currentAnimator = animatorSet;
        animatorSet.start();
    }

    public final void playExpandLayoutAnimation(FrameLayout outerLayout, FrameLayout layoutContainer, LinearLayout langChangeLayout, LinearLayout langCodeButton, int langChangeLayoutWidth, int langCodeButtonSize, float buttonOffsetX) {
        float f11;
        ViewGroup.LayoutParams layoutParams;
        LibLogger.m5341d("TranslateLayoutAnimator", "playExpandLayoutAnimation");
        cancelAnimator();
        int iMeasureContainerHeight = measureContainerHeight(layoutContainer, langChangeLayoutWidth);
        if (outerLayout != null && (layoutParams = outerLayout.getLayoutParams()) != null) {
            layoutParams.height = iMeasureContainerHeight;
        }
        if (outerLayout != null) {
            outerLayout.requestLayout();
        }
        if (layoutContainer != null) {
            ViewGroup.LayoutParams layoutParams2 = layoutContainer.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = langCodeButtonSize;
            }
            ViewGroup.LayoutParams layoutParams3 = layoutContainer.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.height = langCodeButtonSize;
            }
            f11 = buttonOffsetX;
            layoutContainer.setTranslationX(f11);
            layoutContainer.requestLayout();
        } else {
            f11 = buttonOffsetX;
        }
        if (langChangeLayout != null) {
            langChangeLayout.setAlpha(0.0f);
        }
        if (layoutContainer != null) {
            layoutContainer.setVisibility(0);
        }
        if (langCodeButton != null) {
            langCodeButton.setVisibility(4);
        }
        AbstractC6405j.m14276d(layoutContainer, "null cannot be cast to non-null type android.view.View");
        ValueAnimator valueAnimatorAlongWidthAndHeight$default = AnimationUtil.getValueAnimatorAlongWidthAndHeight$default(this, layoutContainer, langCodeButtonSize, langCodeButtonSize, langChangeLayoutWidth, iMeasureContainerHeight, 450L, 0L, null, new C0130f0(layoutContainer, langChangeLayout, outerLayout, 5), 192, null);
        ObjectAnimator moveXByAnimator = getMoveXByAnimator(layoutContainer, f11, 0.0f, 450L, getPathInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorAlongWidthAndHeight$default, moveXByAnimator);
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.translate.data.ui.TranslateLayoutAnimator$playExpandLayoutAnimation$2$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                TranslateLayoutAnimator.currentAnimator = null;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                TranslateLayoutAnimator.currentAnimator = null;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
            }
        });
        currentAnimator = animatorSet;
        animatorSet.start();
    }
}
