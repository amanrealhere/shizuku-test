package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0596h extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView.ViewHolder f2963a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f2964b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ViewPropertyAnimator f2965c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0610o f2966d;

    public C0596h(View view, ViewPropertyAnimator viewPropertyAnimator, C0610o c0610o, RecyclerView.ViewHolder viewHolder) {
        this.f2966d = c0610o;
        this.f2963a = viewHolder;
        this.f2964b = view;
        this.f2965c = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f2964b.setAlpha(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f2965c.setListener(null);
        C0610o c0610o = this.f2966d;
        RecyclerView.ViewHolder viewHolder = this.f2963a;
        c0610o.m1931c(viewHolder);
        c0610o.f3035l.remove(viewHolder);
        c0610o.m2017i();
        int i11 = c0610o.f3039p;
        if ((i11 & 8) != 0) {
            c0610o.f3039p = i11 & (-9);
        }
        int i12 = c0610o.f3039p;
        if ((i12 & 16) != 0) {
            c0610o.f3039p = i12 & (-17);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f2966d.getClass();
    }
}
