package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import p083d4.ViewTreeObserverOnPreDrawListenerC3897n;

/* JADX INFO: renamed from: androidx.fragment.app.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0472n0 extends AnimationSet implements Runnable {

    /* JADX INFO: renamed from: a */
    public final ViewGroup f2013a;

    /* JADX INFO: renamed from: b */
    public final View f2014b;

    /* JADX INFO: renamed from: c */
    public boolean f2015c;

    /* JADX INFO: renamed from: d */
    public boolean f2016d;

    /* JADX INFO: renamed from: e */
    public boolean f2017e;

    public RunnableC0472n0(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f2017e = true;
        this.f2013a = viewGroup;
        this.f2014b = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j11, Transformation transformation) {
        this.f2017e = true;
        if (this.f2015c) {
            return !this.f2016d;
        }
        if (!super.getTransformation(j11, transformation)) {
            this.f2015c = true;
            ViewTreeObserverOnPreDrawListenerC3897n.m11314a(this.f2013a, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z9 = this.f2015c;
        ViewGroup viewGroup = this.f2013a;
        if (z9 || !this.f2017e) {
            viewGroup.endViewTransition(this.f2014b);
            this.f2016d = true;
        } else {
            this.f2017e = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j11, Transformation transformation, float f11) {
        this.f2017e = true;
        if (this.f2015c) {
            return !this.f2016d;
        }
        if (!super.getTransformation(j11, transformation, f11)) {
            this.f2015c = true;
            ViewTreeObserverOnPreDrawListenerC3897n.m11314a(this.f2013a, this);
        }
        return true;
    }
}
