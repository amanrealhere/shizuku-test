package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0594g extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView.ViewHolder f2956a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewPropertyAnimator f2957b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f2958c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0610o f2959d;

    public C0594g(View view, ViewPropertyAnimator viewPropertyAnimator, C0610o c0610o, RecyclerView.ViewHolder viewHolder) {
        this.f2959d = c0610o;
        this.f2956a = viewHolder;
        this.f2957b = viewPropertyAnimator;
        this.f2958c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f2957b.setListener(null);
        this.f2958c.setAlpha(1.0f);
        C0610o c0610o = this.f2959d;
        RecyclerView.ViewHolder viewHolder = this.f2956a;
        c0610o.m1931c(viewHolder);
        c0610o.f3037n.remove(viewHolder);
        c0610o.m2017i();
        int i11 = c0610o.f3039p;
        if ((i11 & 1) != 0) {
            c0610o.f3039p = i11 & (-2);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f2959d.getClass();
    }
}
