package p012ab;

import android.animation.Animator;
import com.google.android.material.oneui.floatingdock.FloatingPaneLayout;

/* JADX INFO: renamed from: ab.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0194f implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f566a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FloatingPaneLayout f567b;

    public /* synthetic */ C0194f(FloatingPaneLayout floatingPaneLayout, int i11) {
        this.f566a = i11;
        this.f567b = floatingPaneLayout;
    }

    /* JADX INFO: renamed from: a */
    private final void m465a(Animator animator) {
    }

    /* JADX INFO: renamed from: b */
    private final void m466b(Animator animator) {
    }

    /* JADX INFO: renamed from: c */
    private final void m467c(Animator animator) {
    }

    /* JADX INFO: renamed from: d */
    private final void m468d(Animator animator) {
    }

    /* JADX INFO: renamed from: e */
    private final void m469e(Animator animator) {
    }

    /* JADX INFO: renamed from: f */
    private final void m470f(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i11 = this.f566a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f566a) {
            case 0:
                this.f567b.f7122V1.setVisibility(8);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i11 = this.f566a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f566a) {
            case 0:
                break;
            default:
                this.f567b.f7122V1.setVisibility(0);
                break;
        }
    }
}
