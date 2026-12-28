package com.samsung.android.app.sdk.deepsky.textextraction.util;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import com.samsung.android.app.sdk.deepsky.textextraction.util.AnimationUtil;
import com.samsung.android.sesl.visualeffect.utils.DeviceSettingsUtil;
import gi.C5136a;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p127eq.C4291c;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010JC\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010Jc\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aJA\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u001c2\u0006\u0010\b\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fJQ\u0010 \u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u001c2\u0006\u0010\b\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b \u0010!J;\u0010&\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u001c2\b\b\u0002\u0010$\u001a\u00020\t2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b&\u0010'J\u0015\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b+\u0010,R\u001a\u0010.\u001a\u00020-8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00062"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/util/AnimationUtil;", "", "<init>", "()V", "Landroid/view/View;", "targetView", "", "startValue", "endValue", "", "animationDuration", "delay", "Landroid/view/animation/Interpolator;", "interpolatorType", "Landroid/animation/ValueAnimator;", "getValueAnimatorAlongWidth", "(Landroid/view/View;IIJJLandroid/view/animation/Interpolator;)Landroid/animation/ValueAnimator;", "getValueAnimatorAlongHeight", "startWidth", "startHeight", "endWidth", "endHeight", "Lkotlin/Function0;", "", "doOnEnd", "getValueAnimatorAlongWidthAndHeight", "(Landroid/view/View;IIIIJJLandroid/view/animation/Interpolator;Lkotlin/jvm/functions/Function0;)Landroid/animation/ValueAnimator;", "Landroid/widget/TextView;", "", "Landroid/animation/ObjectAnimator;", "getTextViewAlphaAnimator", "(Landroid/widget/TextView;FFJJLandroid/view/animation/Interpolator;)Landroid/animation/ObjectAnimator;", "getViewAlphaAnimator", "(Landroid/view/View;FFJJLandroid/view/animation/Interpolator;Lkotlin/jvm/functions/Function0;)Landroid/animation/ObjectAnimator;", "startTranslation", "endTranslation", "duration", "interpolator", "getMoveXByAnimator", "(Landroid/view/View;FFJLandroid/view/animation/Interpolator;)Landroid/animation/ObjectAnimator;", "Landroid/content/Context;", "context", "", "isRemoveAnimationOn", "(Landroid/content/Context;)Z", "Landroid/view/animation/PathInterpolator;", "pathInterpolator", "Landroid/view/animation/PathInterpolator;", "getPathInterpolator", "()Landroid/view/animation/PathInterpolator;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public abstract class AnimationUtil {
    private final PathInterpolator pathInterpolator = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);

    public static /* synthetic */ ObjectAnimator getMoveXByAnimator$default(AnimationUtil animationUtil, View view, float f11, float f12, long j11, Interpolator interpolator, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMoveXByAnimator");
        }
        if ((i11 & 8) != 0) {
            j11 = 0;
        }
        long j12 = j11;
        if ((i11 & 16) != 0) {
            interpolator = null;
        }
        return animationUtil.getMoveXByAnimator(view, f11, f12, j12, interpolator);
    }

    public static /* synthetic */ ObjectAnimator getTextViewAlphaAnimator$default(AnimationUtil animationUtil, TextView textView, float f11, float f12, long j11, long j12, Interpolator interpolator, int i11, Object obj) {
        if (obj == null) {
            return animationUtil.getTextViewAlphaAnimator(textView, f11, f12, j11, (i11 & 16) != 0 ? 0L : j12, (i11 & 32) != 0 ? new LinearInterpolator() : interpolator);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTextViewAlphaAnimator");
    }

    public static /* synthetic */ ValueAnimator getValueAnimatorAlongHeight$default(AnimationUtil animationUtil, View view, int i11, int i12, long j11, long j12, Interpolator interpolator, int i13, Object obj) {
        if (obj == null) {
            return animationUtil.getValueAnimatorAlongHeight(view, i11, i12, j11, (i13 & 16) != 0 ? 0L : j12, (i13 & 32) != 0 ? animationUtil.pathInterpolator : interpolator);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getValueAnimatorAlongHeight");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getValueAnimatorAlongHeight$lambda$3$lambda$2(View view, ValueAnimator valueAnimator) {
        view.getLayoutParams().height = ((Integer) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Int")).intValue();
        view.requestLayout();
    }

    public static /* synthetic */ ValueAnimator getValueAnimatorAlongWidth$default(AnimationUtil animationUtil, View view, int i11, int i12, long j11, long j12, Interpolator interpolator, int i13, Object obj) {
        if (obj == null) {
            return animationUtil.getValueAnimatorAlongWidth(view, i11, i12, j11, (i13 & 16) != 0 ? 0L : j12, (i13 & 32) != 0 ? animationUtil.pathInterpolator : interpolator);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getValueAnimatorAlongWidth");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getValueAnimatorAlongWidth$lambda$1$lambda$0(View view, ValueAnimator valueAnimator) {
        view.getLayoutParams().width = ((Integer) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Int")).intValue();
        view.requestLayout();
    }

    public static /* synthetic */ ValueAnimator getValueAnimatorAlongWidthAndHeight$default(AnimationUtil animationUtil, View view, int i11, int i12, int i13, int i14, long j11, long j12, Interpolator interpolator, Function0 function0, int i15, Object obj) {
        if (obj == null) {
            return animationUtil.getValueAnimatorAlongWidthAndHeight(view, i11, i12, i13, i14, j11, (i15 & 64) != 0 ? 0L : j12, (i15 & 128) != 0 ? animationUtil.pathInterpolator : interpolator, (i15 & 256) != 0 ? new C4291c(28) : function0);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getValueAnimatorAlongWidthAndHeight");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getValueAnimatorAlongWidthAndHeight$lambda$8$lambda$6(int i11, int i12, int i13, int i14, View view, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
        int i15 = i11 + ((int) ((i12 - i11) * fFloatValue));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = i15;
        layoutParams.height = i13 + ((int) ((i14 - i13) * fFloatValue));
        view.requestLayout();
    }

    public static /* synthetic */ ObjectAnimator getViewAlphaAnimator$default(AnimationUtil animationUtil, View view, float f11, float f12, long j11, long j12, Interpolator interpolator, Function0 function0, int i11, Object obj) {
        if (obj == null) {
            return animationUtil.getViewAlphaAnimator(view, f11, f12, j11, (i11 & 16) != 0 ? 0L : j12, (i11 & 32) != 0 ? new LinearInterpolator() : interpolator, (i11 & 64) != 0 ? new C4291c(27) : function0);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getViewAlphaAnimator");
    }

    public final ObjectAnimator getMoveXByAnimator(View targetView, float startTranslation, float endTranslation, long duration, Interpolator interpolator) {
        AbstractC6405j.m14278f(targetView, "targetView");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(targetView, "translationX", startTranslation, endTranslation);
        objectAnimatorOfFloat.setDuration(duration);
        objectAnimatorOfFloat.setInterpolator(interpolator);
        return objectAnimatorOfFloat;
    }

    public final PathInterpolator getPathInterpolator() {
        return this.pathInterpolator;
    }

    public final ObjectAnimator getTextViewAlphaAnimator(TextView targetView, float startValue, float endValue, long animationDuration, long delay, Interpolator interpolatorType) {
        AbstractC6405j.m14278f(targetView, "targetView");
        AbstractC6405j.m14278f(interpolatorType, "interpolatorType");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(targetView, "alpha", startValue, endValue);
        objectAnimatorOfFloat.setDuration(animationDuration);
        objectAnimatorOfFloat.setInterpolator(interpolatorType);
        objectAnimatorOfFloat.setStartDelay(delay);
        return objectAnimatorOfFloat;
    }

    public final ValueAnimator getValueAnimatorAlongHeight(View targetView, int startValue, int endValue, long animationDuration, long delay, Interpolator interpolatorType) {
        AbstractC6405j.m14278f(targetView, "targetView");
        AbstractC6405j.m14278f(interpolatorType, "interpolatorType");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(startValue, endValue);
        valueAnimatorOfInt.setDuration(animationDuration);
        valueAnimatorOfInt.setInterpolator(interpolatorType);
        valueAnimatorOfInt.setStartDelay(delay);
        valueAnimatorOfInt.addUpdateListener(new C5136a(targetView, 3));
        return valueAnimatorOfInt;
    }

    public final ValueAnimator getValueAnimatorAlongWidth(View targetView, int startValue, int endValue, long animationDuration, long delay, Interpolator interpolatorType) {
        AbstractC6405j.m14278f(targetView, "targetView");
        AbstractC6405j.m14278f(interpolatorType, "interpolatorType");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(startValue, endValue);
        valueAnimatorOfInt.setDuration(animationDuration);
        valueAnimatorOfInt.setInterpolator(interpolatorType);
        valueAnimatorOfInt.setStartDelay(delay);
        valueAnimatorOfInt.addUpdateListener(new C5136a(targetView, 2));
        return valueAnimatorOfInt;
    }

    public final ValueAnimator getValueAnimatorAlongWidthAndHeight(final View targetView, final int startWidth, final int startHeight, final int endWidth, final int endHeight, long animationDuration, long delay, Interpolator interpolatorType, final Function0 doOnEnd) {
        AbstractC6405j.m14278f(targetView, "targetView");
        AbstractC6405j.m14278f(interpolatorType, "interpolatorType");
        AbstractC6405j.m14278f(doOnEnd, "doOnEnd");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(animationDuration);
        valueAnimatorOfFloat.setInterpolator(interpolatorType);
        valueAnimatorOfFloat.setStartDelay(delay);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: og.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AnimationUtil.getValueAnimatorAlongWidthAndHeight$lambda$8$lambda$6(startWidth, endWidth, startHeight, endHeight, targetView, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.util.AnimationUtil$getValueAnimatorAlongWidthAndHeight$lambda$8$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                doOnEnd.invoke();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        return valueAnimatorOfFloat;
    }

    public final ObjectAnimator getViewAlphaAnimator(View targetView, float startValue, float endValue, long animationDuration, long delay, Interpolator interpolatorType, final Function0 doOnEnd) {
        AbstractC6405j.m14278f(targetView, "targetView");
        AbstractC6405j.m14278f(interpolatorType, "interpolatorType");
        AbstractC6405j.m14278f(doOnEnd, "doOnEnd");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(targetView, "alpha", startValue, endValue);
        objectAnimatorOfFloat.setDuration(animationDuration);
        objectAnimatorOfFloat.setInterpolator(interpolatorType);
        objectAnimatorOfFloat.setStartDelay(delay);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.util.AnimationUtil$getViewAlphaAnimator$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                doOnEnd.invoke();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        return objectAnimatorOfFloat;
    }

    public final boolean isRemoveAnimationOn(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return Settings.Global.getInt(context.getContentResolver(), DeviceSettingsUtil.REDUCE_ANIMATION, 0) == 1;
    }
}
