package com.samsung.android.app.smartcapture.aiassist.p061vi;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.widget.C0332s;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/SingleStateValueAnimator;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public class SingleStateValueAnimator {

    /* JADX INFO: renamed from: a */
    public final long f12520a;

    /* JADX INFO: renamed from: b */
    public final Interpolator f12521b;

    /* JADX INFO: renamed from: c */
    public final Function1 f12522c;

    /* JADX INFO: renamed from: d */
    public float f12523d;

    /* JADX INFO: renamed from: e */
    public ValueAnimator f12524e;

    public SingleStateValueAnimator(float f11, long j11, Interpolator interpolator, Function1 function1) {
        this.f12520a = j11;
        this.f12521b = interpolator;
        this.f12522c = function1;
        this.f12523d = f11;
    }

    /* JADX INFO: renamed from: a */
    public void mo6115a(float f11) {
        ValueAnimator valueAnimator = this.f12524e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f12523d, f11);
        valueAnimatorOfFloat.setDuration(getF12520a());
        valueAnimatorOfFloat.setInterpolator(this.f12521b);
        valueAnimatorOfFloat.addUpdateListener(new C0332s(7, this));
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.vi.SingleStateValueAnimator$createAnimator$lambda$0$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                SingleStateValueAnimator singleStateValueAnimator = this.f12525a;
                singleStateValueAnimator.f12524e = null;
                singleStateValueAnimator.mo6117c();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        valueAnimatorOfFloat.start();
        this.f12524e = valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public long getF12520a() {
        return this.f12520a;
    }

    /* JADX INFO: renamed from: c */
    public void mo6117c() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SingleStateValueAnimator(float f11, Function1 function1) {
        this(f11, OverlayConfigs.f12518s, new DecelerateInterpolator(), function1);
        OverlayConfigs.f12500a.getClass();
    }
}
