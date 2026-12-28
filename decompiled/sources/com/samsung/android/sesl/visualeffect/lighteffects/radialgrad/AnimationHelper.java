package com.samsung.android.sesl.visualeffect.lighteffects.radialgrad;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JV\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011J^\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\r2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00190\u001c¨\u0006\u001f"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/AnimationHelper;", "", "<init>", "()V", "buildColorAnimation", "", "Landroid/animation/ValueAnimator;", "fromColors", "", "toColors", "effect", "Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/RadialGradRenderEffect;", "duration", "", "interpolator", "Landroid/view/animation/Interpolator;", "onStateChangeComplete", "Lkotlin/Function0;", "", "buildSpotConfigs", "Ljava/util/ArrayList;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/SpotConfig;", "Lkotlin/collections/ArrayList;", "colors", "fps", "", "wiggleInterval", "currentSpotPositions", "", "Landroid/graphics/PointF;", "currentSpotScales", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class AnimationHelper {
    public static final AnimationHelper INSTANCE = new AnimationHelper();

    private AnimationHelper() {
    }

    public static /* synthetic */ List buildColorAnimation$default(AnimationHelper animationHelper, List list, List list2, RadialGradRenderEffect radialGradRenderEffect, long j11, Interpolator interpolator, Function0 function0, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            j11 = 1200;
        }
        return animationHelper.buildColorAnimation(list, list2, radialGradRenderEffect, j11, (i11 & 16) != 0 ? Constants.INSTANCE.getSTATE_CHANGE_INTERPOLATOR() : interpolator, (i11 & 32) != 0 ? null : function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildColorAnimation$lambda$1$lambda$0(RadialGradRenderEffect radialGradRenderEffect, int i11, ValueAnimator valueAnimator, ValueAnimator it) {
        AbstractC6405j.m14278f(it, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        radialGradRenderEffect.setSpotColor(i11, ((Integer) animatedValue).intValue());
    }

    public static /* synthetic */ ArrayList buildSpotConfigs$default(AnimationHelper animationHelper, List list, float f11, long j11, Map map, Map map2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            j11 = Constants.WGL_INTERVAL;
        }
        return animationHelper.buildSpotConfigs(list, f11, j11, map, map2);
    }

    public final List<ValueAnimator> buildColorAnimation(List<Integer> fromColors, List<Integer> toColors, final RadialGradRenderEffect effect, long duration, Interpolator interpolator, final Function0 onStateChangeComplete) {
        AbstractC6405j.m14278f(fromColors, "fromColors");
        AbstractC6405j.m14278f(toColors, "toColors");
        AbstractC6405j.m14278f(effect, "effect");
        AbstractC6405j.m14278f(interpolator, "interpolator");
        ArrayList arrayList = new ArrayList();
        for (final int i11 = 0; i11 < 4; i11++) {
            final ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(fromColors.get(i11).intValue(), toColors.get(i11).intValue());
            valueAnimatorOfArgb.setDuration(duration);
            valueAnimatorOfArgb.setInterpolator(interpolator);
            valueAnimatorOfArgb.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    AnimationHelper.buildColorAnimation$lambda$1$lambda$0(effect, i11, valueAnimatorOfArgb, valueAnimator);
                }
            });
            arrayList.add(valueAnimatorOfArgb);
        }
        if (onStateChangeComplete != null) {
            ((ValueAnimator) arrayList.get(0)).addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.AnimationHelper$buildColorAnimation$1$1
                private boolean isCancelled;

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                    AbstractC6405j.m14278f(animation, "animation");
                    this.isCancelled = true;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    AbstractC6405j.m14278f(animation, "animation");
                    if (this.isCancelled) {
                        return;
                    }
                    onStateChangeComplete.invoke();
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
        }
        return arrayList;
    }

    public final ArrayList<SpotConfig> buildSpotConfigs(List<Integer> colors, float fps, long wiggleInterval, Map<Integer, ? extends PointF> currentSpotPositions, Map<Integer, Float> currentSpotScales) {
        AbstractC6405j.m14278f(colors, "colors");
        AbstractC6405j.m14278f(currentSpotPositions, "currentSpotPositions");
        AbstractC6405j.m14278f(currentSpotScales, "currentSpotScales");
        ArrayList<SpotConfig> arrayList = new ArrayList<>();
        int i11 = 0;
        while (i11 < 4) {
            int iIntValue = colors.get(i11).intValue();
            PointF pointF = currentSpotPositions.get(Integer.valueOf(i11));
            if (pointF == null) {
                pointF = new PointF(0.0f, 0.0f);
            }
            PointF pointF2 = pointF;
            Float f11 = currentSpotScales.get(Integer.valueOf(i11));
            arrayList.add(new SpotConfig(false, iIntValue, pointF2, f11 != null ? f11.floatValue() : 0.0f, (i11 == 0 || i11 == 3) ? new WiggleAnimationConfig(wiggleInterval, Constants.INSTANCE.getCUBIC_BEZIER_INTERPOLATOR(), Float.valueOf(0.35f), Float.valueOf(0.5f), null, fps, 16, null) : null, 1, null));
            i11++;
        }
        return arrayList;
    }
}
