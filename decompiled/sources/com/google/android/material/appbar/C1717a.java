package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: renamed from: com.google.android.material.appbar.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1717a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CoordinatorLayout f6974a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AppBarLayout f6975b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AppBarLayout.BaseBehavior f6976c;

    public C1717a(CoordinatorLayout coordinatorLayout, AppBarLayout.BaseBehavior baseBehavior, AppBarLayout appBarLayout) {
        this.f6976c = baseBehavior;
        this.f6974a = coordinatorLayout;
        this.f6975b = appBarLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f6976c.m12184y(this.f6974a, this.f6975b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
