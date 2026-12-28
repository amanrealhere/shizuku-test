package androidx.fragment.app;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: androidx.fragment.app.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0435e extends AbstractC0466l2 {

    /* JADX INFO: renamed from: c */
    public final C0439f f1846c;

    public C0435e(C0439f c0439f) {
        this.f1846c = c0439f;
    }

    @Override // androidx.fragment.app.AbstractC0466l2
    /* JADX INFO: renamed from: b */
    public final void mo1272b(ViewGroup container) {
        AbstractC6405j.m14278f(container, "container");
        C0439f c0439f = this.f1846c;
        C0470m2 c0470m2 = c0439f.f1916a;
        View view = c0470m2.f1987c.mView;
        view.clearAnimation();
        container.endViewTransition(view);
        c0439f.f1916a.m1381c(this);
        if (AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "Animation from operation " + c0470m2 + " has been cancelled.");
        }
    }

    @Override // androidx.fragment.app.AbstractC0466l2
    /* JADX INFO: renamed from: c */
    public final void mo1273c(ViewGroup container) {
        AbstractC6405j.m14278f(container, "container");
        C0439f c0439f = this.f1846c;
        C0470m2 c0470m2 = c0439f.f1916a;
        if (c0439f.m1336a()) {
            c0470m2.m1381c(this);
            return;
        }
        Context context = container.getContext();
        View view = c0470m2.f1987c.mView;
        AbstractC6405j.m14275c(context);
        C0468m0 c0468m0M1274b = c0439f.m1274b(context);
        if (c0468m0M1274b == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Animation animation = (Animation) c0468m0M1274b.f1981c;
        if (animation == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (c0470m2.f1985a != EnumC0486q2.REMOVED) {
            view.startAnimation(animation);
            c0470m2.m1381c(this);
            return;
        }
        container.startViewTransition(view);
        RunnableC0472n0 runnableC0472n0 = new RunnableC0472n0(animation, container, view);
        runnableC0472n0.setAnimationListener(new AnimationAnimationListenerC0431d(c0470m2, container, view, this));
        view.startAnimation(runnableC0472n0);
        if (AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "Animation from operation " + c0470m2 + " has started.");
        }
    }
}
