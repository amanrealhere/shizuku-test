package com.samsung.android.aidrawing.view.anim;

import af.C0244b;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.Property;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.samsung.android.aidrawing.common.utils.DisplayUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p012ab.C0201m;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/anim/AiDrawingAnimator;", "", "<init>", "()V", "Companion", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class AiDrawingAnimator {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f9560c = 0;

    /* JADX INFO: renamed from: a */
    public final PathInterpolator f9561a = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: b */
    public final LinearInterpolator f9562b = new LinearInterpolator();

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/anim/AiDrawingAnimator$Companion;", "", "<init>", "()V", "DURATION_100", "", "DURATION_150", "DURATION_200", "DURATION_300", "DURATION_400", "DURATION_500", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    /* JADX INFO: renamed from: a */
    public static ObjectAnimator m5050a(View target, float f11, float f12, int i11, Interpolator interpolator, long j11, final Function0 function0) {
        AbstractC6405j.m14278f(target, "target");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(target, (Property<View, Float>) View.ALPHA, f11, f12);
        objectAnimatorOfFloat.setDuration(j11);
        objectAnimatorOfFloat.setStartDelay(i11);
        objectAnimatorOfFloat.setInterpolator(interpolator);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.AiDrawingAnimator$getAlphaAnimator$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                function0.invoke();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ObjectAnimator m5051b(AiDrawingAnimator aiDrawingAnimator, View view, float f11, float f12, int i11, Interpolator interpolator, long j11) {
        C0244b c0244b = new C0244b(24);
        aiDrawingAnimator.getClass();
        return m5050a(view, f11, f12, i11, interpolator, j11, c0244b);
    }

    /* JADX INFO: renamed from: c */
    public static ValueAnimator m5052c(Context context, View targetView, int i11, int i12, long j11) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(targetView, "targetView");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i11, i12);
        DisplayUtils.f8715a.getClass();
        if (DisplayUtils.m4896h()) {
            AbstractC6405j.m14275c(valueAnimatorOfInt);
            return valueAnimatorOfInt;
        }
        valueAnimatorOfInt.setDuration(j11);
        valueAnimatorOfInt.addUpdateListener(new C0201m(3, context, targetView));
        return valueAnimatorOfInt;
    }

    /* JADX INFO: renamed from: d */
    public static ObjectAnimator m5053d(AiDrawingAnimator aiDrawingAnimator, View targetView, float f11, float f12, String str, PathInterpolator pathInterpolator, long j11) {
        aiDrawingAnimator.getClass();
        AbstractC6405j.m14278f(targetView, "targetView");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(targetView, str, f11, f12);
        AbstractC6405j.m14276d(objectAnimatorOfFloat, "null cannot be cast to non-null type android.animation.ObjectAnimator");
        objectAnimatorOfFloat.setDuration(j11);
        objectAnimatorOfFloat.setInterpolator(pathInterpolator);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: e */
    public static ObjectAnimator m5054e(View target, Property property, float f11, float f12, Interpolator interpolator, long j11) {
        AbstractC6405j.m14278f(target, "target");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(target, (Property<View, Float>) property, f11, f12);
        objectAnimatorOfFloat.setDuration(j11);
        objectAnimatorOfFloat.setStartDelay(0);
        objectAnimatorOfFloat.setInterpolator(interpolator);
        return objectAnimatorOfFloat;
    }
}
