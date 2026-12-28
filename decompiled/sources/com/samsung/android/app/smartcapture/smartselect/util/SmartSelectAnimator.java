package com.samsung.android.app.smartcapture.smartselect.util;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/smartselect/util/SmartSelectAnimator;", "", "<init>", "()V", "smartselect_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SmartSelectAnimator {

    /* JADX INFO: renamed from: a */
    public static final SmartSelectAnimator f16135a = new SmartSelectAnimator();

    /* JADX INFO: renamed from: b */
    public static final LinearInterpolator f16136b = new LinearInterpolator();

    /* JADX INFO: renamed from: c */
    public static final PathInterpolator f16137c = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: d */
    public static final PathInterpolator f16138d = new PathInterpolator(0.2f, 0.2f, 0.0f, 1.2f);

    /* JADX INFO: renamed from: e */
    public static final long f16139e = 400;

    private SmartSelectAnimator() {
    }

    /* JADX INFO: renamed from: a */
    public static ObjectAnimator m7748a(LinearLayout linearLayout, float f11) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, "x", 0.0f, f11);
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.setInterpolator(f16137c);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: b */
    public static int m7749b(int i11) {
        return ((i11 - 1) * 2) + 1;
    }

    /* JADX INFO: renamed from: c */
    public static final void m7750c(final View view, long j11, float f11, float f12) {
        if (view != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", f11, f12);
            objectAnimatorOfFloat.setInterpolator(f16136b);
            objectAnimatorOfFloat.setDuration(j11);
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.app.smartcapture.smartselect.util.SmartSelectAnimator$setAlphaAnimation$1$1$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    AbstractC6405j.m14278f(animation, "animation");
                    super.onAnimationStart(animation);
                    view.setVisibility(0);
                }
            });
            objectAnimatorOfFloat.start();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m7751d(final View targetView) {
        AbstractC6405j.m14278f(targetView, "targetView");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(targetView, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(targetView, "scaleY", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(f16138d);
        animatorSet.setDuration(f16139e);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.app.smartcapture.smartselect.util.SmartSelectAnimator$setResizeAnimation$animators$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                super.onAnimationStart(animation);
                targetView.setVisibility(0);
            }
        });
        animatorSet.start();
    }
}
