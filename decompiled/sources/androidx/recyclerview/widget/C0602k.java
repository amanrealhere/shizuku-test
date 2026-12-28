package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0602k extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0606m f2983a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewPropertyAnimator f2984b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f2985c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0610o f2986d;

    public C0602k(C0610o c0610o, C0606m c0606m, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f2986d = c0610o;
        this.f2983a = c0606m;
        this.f2984b = viewPropertyAnimator;
        this.f2985c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f2984b.setListener(null);
        View view = this.f2985c;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        C0606m c0606m = this.f2983a;
        RecyclerView.ViewHolder viewHolder = c0606m.f3012a;
        C0610o c0610o = this.f2986d;
        c0610o.m1931c(viewHolder);
        c0610o.f3038o.remove(c0606m.f3012a);
        c0610o.m2017i();
        int i11 = c0610o.f3039p;
        if ((i11 & 4) != 0) {
            c0610o.f3039p = i11 & (-5);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        RecyclerView.ViewHolder viewHolder = this.f2983a.f3012a;
        this.f2986d.getClass();
    }
}
