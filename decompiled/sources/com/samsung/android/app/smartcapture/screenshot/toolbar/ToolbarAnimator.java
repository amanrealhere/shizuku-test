package com.samsung.android.app.smartcapture.screenshot.toolbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.BaseInterpolator;
import android.view.animation.PathInterpolator;
import androidx.core.widget.C0332s;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/toolbar/ToolbarAnimator;", "", "<init>", "()V", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarAnimator {

    /* JADX INFO: renamed from: a */
    public static final PathInterpolator f15208a;

    static {
        new ToolbarAnimator();
        f15208a = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);
    }

    private ToolbarAnimator() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m7448a(View[] viewArr, long j11, long j12, BaseInterpolator baseInterpolator, final Function0 function0, final Function0 function1) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j11);
        valueAnimatorOfFloat.setStartDelay(j12);
        valueAnimatorOfFloat.setInterpolator(baseInterpolator);
        valueAnimatorOfFloat.addUpdateListener(new C0332s(22, viewArr));
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.app.smartcapture.screenshot.toolbar.ToolbarAnimator$fadeInOut$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                super.onAnimationEnd(animation);
                function1.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                super.onAnimationStart(animation);
                function0.invoke();
            }
        });
        valueAnimatorOfFloat.start();
    }
}
