package p144fa;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.jvm.internal.AbstractC6405j;
import p143f9.C4679l;

/* JADX INFO: renamed from: fa.v */
/* JADX INFO: loaded from: classes.dex */
public final class C4715v implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ObjectAnimator f23024a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4679l f23025b;

    public C4715v(ObjectAnimator objectAnimator, C4679l c4679l) {
        this.f23024a = objectAnimator;
        this.f23025b = c4679l;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        AbstractC6405j.m14278f(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        AbstractC6405j.m14278f(animation, "animation");
        Object target = this.f23024a.getTarget();
        View view = target instanceof View ? (View) target : null;
        if (view != null) {
            ((FrameLayout) this.f23025b.f22897b).removeView(view);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        AbstractC6405j.m14278f(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        AbstractC6405j.m14278f(animation, "animation");
    }
}
