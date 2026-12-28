package p083d4;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: d4.n */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC3897n implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final View f20459a;

    /* JADX INFO: renamed from: b */
    public ViewTreeObserver f20460b;

    /* JADX INFO: renamed from: c */
    public final Runnable f20461c;

    public ViewTreeObserverOnPreDrawListenerC3897n(View view, Runnable runnable) {
        this.f20459a = view;
        this.f20460b = view.getViewTreeObserver();
        this.f20461c = runnable;
    }

    /* JADX INFO: renamed from: a */
    public static void m11314a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        ViewTreeObserverOnPreDrawListenerC3897n viewTreeObserverOnPreDrawListenerC3897n = new ViewTreeObserverOnPreDrawListenerC3897n(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC3897n);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC3897n);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean zIsAlive = this.f20460b.isAlive();
        View view = this.f20459a;
        if (zIsAlive) {
            this.f20460b.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f20461c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f20460b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean zIsAlive = this.f20460b.isAlive();
        View view2 = this.f20459a;
        if (zIsAlive) {
            this.f20460b.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
