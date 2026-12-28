package lb;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: lb.c */
/* JADX INFO: loaded from: classes.dex */
public final class C6670c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29115a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6671d f29116b;

    public /* synthetic */ C6670c(C6671d c6671d, int i11) {
        this.f29115a = i11;
        this.f29116b = c6671d;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f29115a) {
            case 1:
                this.f29116b.f29170b.m14790g(false);
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f29115a) {
            case 0:
                this.f29116b.f29170b.m14790g(true);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
