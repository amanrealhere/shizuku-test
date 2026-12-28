package com.samsung.android.app.smartcapture.screenshot.toolbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import gi.C5136a;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6412q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"com/samsung/android/app/smartcapture/screenshot/toolbar/ToolbarAnimator$showCapsule$1", "Landroid/animation/AnimatorListenerAdapter;", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarAnimator$showCapsule$1 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f15211f = 0;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f15212a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f15213b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f15214c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C6412q f15215d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ TextView f15216e;

    public ToolbarAnimator$showCapsule$1(View view, View view2, int i11, C6412q c6412q, TextView textView) {
        this.f15212a = view;
        this.f15213b = view2;
        this.f15214c = i11;
        this.f15215d = c6412q;
        this.f15216e = textView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        AbstractC6405j.m14278f(animation, "animation");
        super.onAnimationStart(animation);
        View view = this.f15212a;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f15213b.getY() + view.getY(), view.getY());
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.addUpdateListener(new C5136a(view, 5));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f15214c, (int) this.f15215d.f28152a);
        valueAnimatorOfInt.setDuration(400L);
        valueAnimatorOfInt.addUpdateListener(new C5136a(view, 6));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(ToolbarAnimator.f15208a);
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfInt);
        animatorSet.start();
        this.f15216e.animate().alpha(1.0f).setInterpolator(new LinearInterpolator()).setDuration(200L).setStartDelay(350L).start();
    }
}
