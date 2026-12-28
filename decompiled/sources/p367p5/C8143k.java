package p367p5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: p5.k */
/* JADX INFO: loaded from: classes.dex */
public final class C8143k extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public boolean f34421a = false;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8145l f34422b;

    public C8143k(C8145l c8145l) {
        this.f34422b = c8145l;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f34421a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f34421a) {
            this.f34421a = false;
            return;
        }
        C8145l c8145l = this.f34422b;
        if (((Float) c8145l.f34452z.getAnimatedValue()).floatValue() == 0.0f) {
            c8145l.f34425A = 0;
            c8145l.m17270g(0);
        } else {
            c8145l.f34425A = 2;
            c8145l.f34445s.invalidate();
        }
    }
}
