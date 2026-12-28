package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0600j extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView.ViewHolder f2976a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f2977b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f2978c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f2979d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ViewPropertyAnimator f2980e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0610o f2981f;

    public C0600j(C0610o c0610o, RecyclerView.ViewHolder viewHolder, int i11, View view, int i12, ViewPropertyAnimator viewPropertyAnimator) {
        this.f2981f = c0610o;
        this.f2976a = viewHolder;
        this.f2977b = i11;
        this.f2978c = view;
        this.f2979d = i12;
        this.f2980e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i11 = this.f2977b;
        View view = this.f2978c;
        if (i11 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f2979d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f2980e.setListener(null);
        C0610o c0610o = this.f2981f;
        RecyclerView.ViewHolder viewHolder = this.f2976a;
        c0610o.m1931c(viewHolder);
        c0610o.f3036m.remove(viewHolder);
        c0610o.m2017i();
        int i11 = c0610o.f3039p;
        if ((i11 & 2) != 0) {
            c0610o.f3039p = i11 & (-3);
        }
        int i12 = c0610o.f3039p;
        if ((i12 & 8) != 0) {
            c0610o.f3039p = i12 | 16;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f2981f.getClass();
    }
}
