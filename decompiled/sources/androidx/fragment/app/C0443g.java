package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: androidx.fragment.app.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0443g extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1897a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewGroup f1898b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f1899c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f1900d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C0470m2 f1901e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0447h f1902f;

    public /* synthetic */ C0443g(ViewGroup viewGroup, View view, boolean z9, C0470m2 c0470m2, C0447h c0447h, int i11) {
        this.f1897a = i11;
        this.f1898b = viewGroup;
        this.f1899c = view;
        this.f1900d = z9;
        this.f1901e = c0470m2;
        this.f1902f = c0447h;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator anim) {
        switch (this.f1897a) {
            case 0:
                AbstractC6405j.m14278f(anim, "anim");
                ViewGroup viewGroup = this.f1898b;
                View view = this.f1899c;
                viewGroup.endViewTransition(view);
                boolean z9 = this.f1900d;
                C0470m2 c0470m2 = this.f1901e;
                if (z9) {
                    EnumC0486q2 enumC0486q2 = c0470m2.f1985a;
                    AbstractC6405j.m14275c(view);
                    enumC0486q2.m1429a(view, viewGroup);
                }
                C0447h c0447h = this.f1902f;
                c0447h.f1903c.f1916a.m1381c(c0447h);
                if (AbstractC0441f1.m1276J(2)) {
                    Log.v("FragmentManager", "Animator from operation " + c0470m2 + " has ended.");
                }
                break;
            default:
                AbstractC6405j.m14278f(anim, "anim");
                ViewGroup viewGroup2 = this.f1898b;
                View view2 = this.f1899c;
                viewGroup2.endViewTransition(view2);
                boolean z11 = this.f1900d;
                C0470m2 c0470m3 = this.f1901e;
                if (z11) {
                    EnumC0486q2 enumC0486q3 = c0470m3.f1985a;
                    AbstractC6405j.m14275c(view2);
                    enumC0486q3.m1429a(view2, viewGroup2);
                }
                C0447h c0447h2 = this.f1902f;
                c0447h2.f1903c.f1916a.m1381c(c0447h2);
                if (AbstractC0441f1.m1276J(2)) {
                    Log.v("FragmentManager", "Animator from operation " + c0470m3 + " has ended.");
                }
                break;
        }
    }
}
