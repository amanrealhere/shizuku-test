package p279l6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: l6.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6637i0 extends AnimatorListenerAdapter implements InterfaceC6649s {

    /* JADX INFO: renamed from: a */
    public final View f28955a;

    /* JADX INFO: renamed from: b */
    public final int f28956b;

    /* JADX INFO: renamed from: c */
    public final ViewGroup f28957c;

    /* JADX INFO: renamed from: e */
    public boolean f28959e;

    /* JADX INFO: renamed from: f */
    public boolean f28960f = false;

    /* JADX INFO: renamed from: d */
    public final boolean f28958d = true;

    public C6637i0(View view, int i11) {
        this.f28955a = view;
        this.f28956b = i11;
        this.f28957c = (ViewGroup) view.getParent();
        m14719e(true);
    }

    @Override // p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: a */
    public final void mo5666a(AbstractC6651u abstractC6651u) {
    }

    @Override // p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: b */
    public final void mo5667b(AbstractC6651u abstractC6651u) {
        abstractC6651u.mo14687J(this);
    }

    @Override // p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: c */
    public final void mo5668c(AbstractC6651u abstractC6651u) {
        m14719e(true);
        if (this.f28960f) {
            return;
        }
        C6622b c6622b = AbstractC6631f0.f28950a;
        this.f28955a.setTransitionVisibility(0);
    }

    /* JADX INFO: renamed from: e */
    public final void m14719e(boolean z9) {
        ViewGroup viewGroup;
        if (!this.f28958d || this.f28959e == z9 || (viewGroup = this.f28957c) == null) {
            return;
        }
        this.f28959e = z9;
        AbstractC6629e0.m14709b(viewGroup, z9);
    }

    @Override // p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: f */
    public final void mo5669f(AbstractC6651u abstractC6651u) {
        m14719e(false);
        if (this.f28960f) {
            return;
        }
        C6622b c6622b = AbstractC6631f0.f28950a;
        this.f28955a.setTransitionVisibility(this.f28956b);
    }

    @Override // p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: g */
    public final void mo5670g(AbstractC6651u abstractC6651u) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f28960f = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f28960f) {
            C6622b c6622b = AbstractC6631f0.f28950a;
            this.f28955a.setTransitionVisibility(this.f28956b);
            ViewGroup viewGroup = this.f28957c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        m14719e(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z9) {
        if (z9) {
            C6622b c6622b = AbstractC6631f0.f28950a;
            this.f28955a.setTransitionVisibility(0);
            ViewGroup viewGroup = this.f28957c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z9) {
        if (z9) {
            return;
        }
        if (!this.f28960f) {
            C6622b c6622b = AbstractC6631f0.f28950a;
            this.f28955a.setTransitionVisibility(this.f28956b);
            ViewGroup viewGroup = this.f28957c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        m14719e(false);
    }
}
