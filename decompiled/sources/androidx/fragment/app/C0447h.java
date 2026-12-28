package androidx.fragment.app;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.samsung.android.app.smartcapture.R;
import kotlin.jvm.internal.AbstractC6405j;
import p039c.C1235a;

/* JADX INFO: renamed from: androidx.fragment.app.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0447h extends AbstractC0466l2 {

    /* JADX INFO: renamed from: c */
    public final C0439f f1903c;

    /* JADX INFO: renamed from: d */
    public AnimatorSet f1904d;

    /* JADX INFO: renamed from: e */
    public AnimatorSet f1905e;

    public C0447h(C0439f c0439f) {
        this.f1903c = c0439f;
    }

    @Override // androidx.fragment.app.AbstractC0466l2
    /* JADX INFO: renamed from: b */
    public final void mo1272b(ViewGroup container) {
        EnumC0486q2 enumC0486q2;
        C0439f c0439f = this.f1903c;
        C0470m2 c0470m2 = c0439f.f1916a;
        AbstractC6405j.m14278f(container, "container");
        AnimatorSet animatorSet = this.f1904d;
        if (animatorSet == null) {
            c0470m2.m1381c(this);
            return;
        }
        boolean z9 = c0470m2.f1991g;
        Fragment fragment = c0470m2.f1987c;
        if (z9) {
            animatorSet.reverse();
        } else {
            animatorSet.end();
            AnimatorSet animatorSet2 = this.f1905e;
            if (animatorSet2 != null) {
                animatorSet2.end();
            }
        }
        Context context = container.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        C0468m0 c0468m0M1274b = c0439f.m1274b(context);
        if (c0468m0M1274b != null && c0468m0M1274b.f1980b) {
            View view = fragment.mView;
            if (view != null && (enumC0486q2 = c0470m2.f1985a) == EnumC0486q2.GONE) {
                enumC0486q2.m1429a(view, container);
            }
            if (c0439f.f1851b && c0470m2.f1985a == EnumC0486q2.VISIBLE) {
                fragment.initTransition();
            }
        }
        fragment.seslGetOnTransitionCallback();
        if (AbstractC0441f1.m1276J(2)) {
            StringBuilder sb2 = new StringBuilder("Animator from operation ");
            sb2.append(c0470m2);
            sb2.append(" has been canceled");
            sb2.append(c0470m2.f1991g ? " with seeking." : ".");
            sb2.append(' ');
            Log.v("FragmentManager", sb2.toString());
        }
    }

    @Override // androidx.fragment.app.AbstractC0466l2
    /* JADX INFO: renamed from: c */
    public final void mo1273c(ViewGroup container) {
        AnimatorSet animatorSet;
        AbstractC6405j.m14278f(container, "container");
        C0439f c0439f = this.f1903c;
        C0470m2 c0470m2 = c0439f.f1916a;
        AnimatorSet animatorSet2 = this.f1904d;
        if (animatorSet2 == null) {
            c0470m2.m1381c(this);
            return;
        }
        Fragment fragment = c0470m2.f1987c;
        View view = fragment.mView;
        boolean z9 = false;
        boolean z11 = animatorSet2.getCurrentPlayTime() != 0;
        fragment.seslGetOnTransitionCallback();
        Context context = view.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        C0468m0 c0468m0M1274b = c0439f.m1274b(context);
        if (c0468m0M1274b != null && c0468m0M1274b.f1980b && c0439f.f1851b) {
            EnumC0486q2 enumC0486q2 = c0470m2.f1985a;
            if (enumC0486q2 == EnumC0486q2.GONE) {
                z9 = true;
            }
            if (z11) {
                z9 = view.getContext().getResources().getConfiguration().getLayoutDirection() == 1;
                if (enumC0486q2 == EnumC0486q2.REMOVED) {
                    animatorSet = (AnimatorSet) fragment.onCreateAnimator(z9 ? R.animator.sesl_fragment_close_exit_rtl : R.animator.sesl_fragment_close_exit, true, true);
                } else {
                    animatorSet = (AnimatorSet) fragment.onCreateAnimator(z9 ? R.animator.sesl_fragment_close_enter_rtl : R.animator.sesl_fragment_close_enter, true, true);
                }
            } else {
                Context context2 = view.getContext();
                AbstractC6405j.m14277e(context2, "getContext(...)");
                C0468m0 c0468m0M1274b2 = c0439f.m1274b(context2);
                animatorSet = c0468m0M1274b2 != null ? (AnimatorSet) c0468m0M1274b2.f1983e : null;
            }
            this.f1905e = animatorSet;
            if (animatorSet != null) {
                animatorSet.addListener(new C0443g(container, view, z9, c0470m2, this, 0));
                animatorSet2.removeAllListeners();
                animatorSet2.cancel();
                animatorSet.setTarget(view);
                animatorSet.start();
                return;
            }
        }
        animatorSet2.start();
        if (AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "Animator from operation " + c0470m2 + " has started.");
        }
    }

    @Override // androidx.fragment.app.AbstractC0466l2
    /* JADX INFO: renamed from: d */
    public final void mo1333d(C1235a backEvent, ViewGroup container) {
        AbstractC6405j.m14278f(backEvent, "backEvent");
        float progress = backEvent.f5171c;
        AbstractC6405j.m14278f(container, "container");
        C0439f c0439f = this.f1903c;
        C0470m2 c0470m2 = c0439f.f1916a;
        AnimatorSet animatorSet = this.f1904d;
        if (animatorSet == null) {
            c0470m2.m1381c(this);
            return;
        }
        Fragment fragment = c0470m2.f1987c;
        if (fragment.mTransitioning && fragment.seslIsPredictiveBackEnabled()) {
            if (AbstractC0441f1.m1276J(2)) {
                Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + c0470m2);
            }
            long totalDuration = animatorSet.getTotalDuration();
            Context context = fragment.mView.getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            C0468m0 c0468m0M1274b = c0439f.m1274b(context);
            if (c0468m0M1274b != null && c0468m0M1274b.f1980b) {
                progress = fragment.getProgress(progress);
            }
            fragment.seslGetOnTransitionCallback();
            long j11 = (long) (progress * totalDuration);
            if (j11 == 0) {
                j11 = 1;
            }
            if (j11 == totalDuration) {
                j11 = totalDuration - 1;
            }
            if (AbstractC0441f1.m1276J(2)) {
                Log.v("FragmentManager", "Setting currentPlayTime to " + j11 + " for Animator " + animatorSet + " on operation " + c0470m2);
            }
            animatorSet.setCurrentPlayTime(j11);
        }
    }

    @Override // androidx.fragment.app.AbstractC0466l2
    /* JADX INFO: renamed from: e */
    public final void mo1334e(ViewGroup container) {
        boolean z9;
        boolean z11;
        C0447h c0447h;
        AbstractC6405j.m14278f(container, "container");
        C0439f c0439f = this.f1903c;
        if (c0439f.m1336a()) {
            return;
        }
        Context context = container.getContext();
        AbstractC6405j.m14275c(context);
        C0468m0 c0468m0M1274b = c0439f.m1274b(context);
        this.f1904d = c0468m0M1274b != null ? (AnimatorSet) c0468m0M1274b.f1982d : null;
        C0470m2 c0470m2 = c0439f.f1916a;
        Fragment fragment = c0470m2.f1987c;
        if (c0470m2.f1985a == EnumC0486q2.GONE) {
            z11 = true;
            z9 = true;
        } else {
            z9 = false;
            z11 = true;
        }
        View view = fragment.mView;
        Context context2 = view.getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        C0468m0 c0468m0M1274b2 = c0439f.m1274b(context2);
        if (c0468m0M1274b2 != null && c0468m0M1274b2.f1980b == z11 && c0470m2.f1985a == EnumC0486q2.VISIBLE) {
            view.setAlpha(1.0f);
        }
        fragment.seslGetOnTransitionCallback();
        container.startViewTransition(view);
        AnimatorSet animatorSet = this.f1904d;
        if (animatorSet != null) {
            c0447h = this;
            animatorSet.addListener(new C0443g(container, view, z9, c0470m2, c0447h, 1));
        } else {
            c0447h = this;
        }
        AnimatorSet animatorSet2 = c0447h.f1904d;
        if (animatorSet2 != null) {
            animatorSet2.setTarget(view);
        }
    }
}
