package p279l6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: renamed from: l6.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6639j0 extends AnimatorListenerAdapter implements InterfaceC6649s {

    /* JADX INFO: renamed from: a */
    public final ViewGroup f28963a;

    /* JADX INFO: renamed from: b */
    public final View f28964b;

    /* JADX INFO: renamed from: c */
    public final View f28965c;

    /* JADX INFO: renamed from: d */
    public boolean f28966d = true;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C6634h f28967e;

    public C6639j0(C6634h c6634h, ViewGroup viewGroup, View view, View view2) {
        this.f28967e = c6634h;
        this.f28963a = viewGroup;
        this.f28964b = view;
        this.f28965c = view2;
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
    }

    /* JADX INFO: renamed from: e */
    public final void m14720e() {
        this.f28965c.setTag(R.id.save_overlay_view, null);
        this.f28963a.getOverlay().remove(this.f28964b);
        this.f28966d = false;
    }

    @Override // p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: f */
    public final void mo5669f(AbstractC6651u abstractC6651u) {
    }

    @Override // p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: g */
    public final void mo5670g(AbstractC6651u abstractC6651u) {
        if (this.f28966d) {
            m14720e();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        m14720e();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        this.f28963a.getOverlay().remove(this.f28964b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        View view = this.f28964b;
        if (view.getParent() == null) {
            this.f28963a.getOverlay().add(view);
        } else {
            this.f28967e.cancel();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z9) {
        if (z9) {
            View view = this.f28965c;
            View view2 = this.f28964b;
            view.setTag(R.id.save_overlay_view, view2);
            this.f28963a.getOverlay().add(view2);
            this.f28966d = true;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z9) {
        if (z9) {
            return;
        }
        m14720e();
    }
}
