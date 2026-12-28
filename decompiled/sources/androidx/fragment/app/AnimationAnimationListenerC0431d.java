package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.RunnableC0127e;

/* JADX INFO: renamed from: androidx.fragment.app.d */
/* JADX INFO: loaded from: classes.dex */
public final class AnimationAnimationListenerC0431d implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0470m2 f1826a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewGroup f1827b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f1828c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0435e f1829d;

    public AnimationAnimationListenerC0431d(C0470m2 c0470m2, ViewGroup viewGroup, View view, C0435e c0435e) {
        this.f1826a = c0470m2;
        this.f1827b = viewGroup;
        this.f1828c = view;
        this.f1829d = c0435e;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        AbstractC6405j.m14278f(animation, "animation");
        ViewGroup viewGroup = this.f1827b;
        viewGroup.post(new RunnableC0127e(viewGroup, this.f1828c, this.f1829d, 2));
        if (AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f1826a + " has ended.");
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        AbstractC6405j.m14278f(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        AbstractC6405j.m14278f(animation, "animation");
        if (AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f1826a + " has reached onAnimationStart.");
        }
    }
}
