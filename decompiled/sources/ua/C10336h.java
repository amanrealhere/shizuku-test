package ua;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.LinearInterpolator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p052cj.C1704a;
import p083d4.C3908s;

/* JADX INFO: renamed from: ua.h */
/* JADX INFO: loaded from: classes.dex */
public final class C10336h {

    /* JADX INFO: renamed from: a */
    public final long f41469a;

    /* JADX INFO: renamed from: b */
    public final TimeInterpolator f41470b;

    /* JADX INFO: renamed from: c */
    public final long f41471c;

    /* JADX INFO: renamed from: d */
    public ValueAnimator f41472d;

    /* JADX INFO: renamed from: e */
    public final Handler f41473e;

    /* JADX INFO: renamed from: f */
    public RunnableC10335g f41474f;

    public C10336h(long j11, TimeInterpolator interpolator, long j12) {
        AbstractC6405j.m14278f(interpolator, "interpolator");
        this.f41469a = j11;
        this.f41470b = interpolator;
        this.f41471c = j12;
        this.f41473e = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: a */
    public final void m19598a() {
        RunnableC10335g runnableC10335g = this.f41474f;
        if (runnableC10335g != null) {
            this.f41473e.removeCallbacks(runnableC10335g);
        }
        this.f41474f = null;
        ValueAnimator valueAnimator = this.f41472d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f41472d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Runnable, ua.g] */
    /* JADX INFO: renamed from: b */
    public final void m19599b(final float f11, final float f12, boolean z9, final Function1 function1, final Function0 function0) {
        m19598a();
        if (z9 || Math.abs(f11 - f12) < 0.01f) {
            function1.invoke(Float.valueOf(f12));
            function0.invoke();
            return;
        }
        ?? r1 = new Runnable() { // from class: ua.g
            @Override // java.lang.Runnable
            public final void run() {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                C10336h c10336h = this.f41464a;
                valueAnimatorOfFloat.setDuration(c10336h.f41469a);
                valueAnimatorOfFloat.setInterpolator(c10336h.f41470b);
                valueAnimatorOfFloat.addUpdateListener(new C1704a(f11, f12, function1));
                valueAnimatorOfFloat.addListener(new C3908s(3, c10336h, function0));
                c10336h.f41472d = valueAnimatorOfFloat;
                valueAnimatorOfFloat.start();
            }
        };
        long j11 = this.f41471c;
        if (j11 <= 0) {
            r1.run();
        } else {
            this.f41474f = r1;
            this.f41473e.postDelayed(r1, j11);
        }
    }

    public /* synthetic */ C10336h(TimeInterpolator timeInterpolator, int i11) {
        this((i11 & 1) != 0 ? 150L : 30L, (i11 & 2) != 0 ? new LinearInterpolator() : timeInterpolator, 0L);
    }
}
