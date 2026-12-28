package p012ab;

import android.animation.Animator;

/* JADX INFO: renamed from: ab.t */
/* JADX INFO: loaded from: classes.dex */
public final class C0208t implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f596a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0214z f597b;

    public /* synthetic */ C0208t(C0214z c0214z, int i11) {
        this.f596a = i11;
        this.f597b = c0214z;
    }

    /* JADX INFO: renamed from: a */
    private final void m472a(Animator animator) {
    }

    /* JADX INFO: renamed from: b */
    private final void m473b(Animator animator) {
    }

    /* JADX INFO: renamed from: c */
    private final void m474c(Animator animator) {
    }

    /* JADX INFO: renamed from: d */
    private final void m475d(Animator animator) {
    }

    /* JADX INFO: renamed from: e */
    private final void m476e(Animator animator) {
    }

    /* JADX INFO: renamed from: f */
    private final void m477f(Animator animator) {
    }

    /* JADX INFO: renamed from: g */
    private final void m478g(Animator animator) {
    }

    /* JADX INFO: renamed from: h */
    private final void m479h(Animator animator) {
    }

    /* JADX INFO: renamed from: i */
    private final void m480i(Animator animator) {
    }

    /* JADX INFO: renamed from: j */
    private final void m481j(Animator animator) {
    }

    /* JADX INFO: renamed from: k */
    private final void m482k(Animator animator) {
    }

    /* JADX INFO: renamed from: l */
    private final void m483l(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i11 = this.f596a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f596a) {
            case 0:
                this.f597b.m495k();
                break;
            case 2:
                this.f597b.m497m();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i11 = this.f596a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f596a) {
            case 0:
                break;
            case 1:
                this.f597b.m496l();
                break;
            case 2:
                break;
            default:
                this.f597b.m498n();
                break;
        }
    }
}
