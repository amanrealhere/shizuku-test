package p279l6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: renamed from: l6.g */
/* JADX INFO: loaded from: classes.dex */
public final class C6632g extends AnimatorListenerAdapter implements InterfaceC6649s {

    /* JADX INFO: renamed from: a */
    public final View f28951a;

    /* JADX INFO: renamed from: b */
    public boolean f28952b = false;

    public C6632g(View view) {
        this.f28951a = view;
    }

    @Override // p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: a */
    public final void mo5666a(AbstractC6651u abstractC6651u) {
    }

    @Override // p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: b */
    public final void mo5667b(AbstractC6651u abstractC6651u) {
    }

    @Override // p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: c */
    public final void mo5668c(AbstractC6651u abstractC6651u) {
        this.f28951a.setTag(R.id.transition_pause_alpha, null);
    }

    @Override // p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: d */
    public final void mo14713d(AbstractC6651u abstractC6651u) {
    }

    @Override // p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: f */
    public final void mo5669f(AbstractC6651u abstractC6651u) {
        float transitionAlpha;
        View view = this.f28951a;
        if (view.getVisibility() == 0) {
            C6622b c6622b = AbstractC6631f0.f28950a;
            transitionAlpha = view.getTransitionAlpha();
        } else {
            transitionAlpha = 0.0f;
        }
        view.setTag(R.id.transition_pause_alpha, Float.valueOf(transitionAlpha));
    }

    @Override // p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: g */
    public final void mo5670g(AbstractC6651u abstractC6651u) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        C6622b c6622b = AbstractC6631f0.f28950a;
        this.f28951a.setTransitionAlpha(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view = this.f28951a;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.f28952b = true;
            view.setLayerType(2, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z9) {
        boolean z11 = this.f28952b;
        View view = this.f28951a;
        if (z11) {
            view.setLayerType(0, null);
        }
        if (z9) {
            return;
        }
        C6622b c6622b = AbstractC6631f0.f28950a;
        view.setTransitionAlpha(1.0f);
    }
}
