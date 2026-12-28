package com.google.android.material.appbar;

import android.animation.Animator;

/* JADX INFO: renamed from: com.google.android.material.appbar.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1718b implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AppBarLayout f6977a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AppBarLayout.BaseBehavior f6978b;

    public C1718b(AppBarLayout.BaseBehavior baseBehavior, AppBarLayout appBarLayout) {
        this.f6978b = baseBehavior;
        this.f6977a = appBarLayout;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f6977a.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f6977a.getClass();
        this.f6978b.f6906h2 = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        this.f6977a.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f6977a.getClass();
    }
}
