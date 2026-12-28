package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0604l extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0606m f3001a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewPropertyAnimator f3002b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f3003c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0610o f3004d;

    public C0604l(C0610o c0610o, C0606m c0606m, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f3004d = c0610o;
        this.f3001a = c0606m;
        this.f3002b = viewPropertyAnimator;
        this.f3003c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f3002b.setListener(null);
        View view = this.f3003c;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        C0606m c0606m = this.f3001a;
        RecyclerView.ViewHolder viewHolder = c0606m.f3013b;
        C0610o c0610o = this.f3004d;
        c0610o.m1931c(viewHolder);
        c0610o.f3038o.remove(c0606m.f3013b);
        c0610o.m2017i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        RecyclerView.ViewHolder viewHolder = this.f3001a.f3013b;
        this.f3004d.getClass();
    }
}
