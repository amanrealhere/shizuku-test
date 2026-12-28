package p546xa;

import android.animation.Animator;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xa.l */
/* JADX INFO: loaded from: classes.dex */
public final class C11986l implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45600a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12006v f45601b;

    public /* synthetic */ C11986l(C12006v c12006v, int i11) {
        this.f45600a = i11;
        this.f45601b = c12006v;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        switch (this.f45600a) {
            case 0:
                AbstractC6405j.m14278f(animation, "animation");
                break;
            default:
                AbstractC6405j.m14278f(animation, "animation");
                Iterator it = this.f45601b.f45735Z2.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationCancel(animation);
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        switch (this.f45600a) {
            case 0:
                AbstractC6405j.m14278f(animation, "animation");
                break;
            default:
                AbstractC6405j.m14278f(animation, "animation");
                Iterator it = this.f45601b.f45735Z2.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationEnd(animation);
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        switch (this.f45600a) {
            case 0:
                AbstractC6405j.m14278f(animation, "animation");
                break;
            default:
                AbstractC6405j.m14278f(animation, "animation");
                Iterator it = this.f45601b.f45735Z2.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationRepeat(animation);
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        switch (this.f45600a) {
            case 0:
                AbstractC6405j.m14278f(animation, "animation");
                C12006v c12006v = this.f45601b;
                c12006v.m21436D(c12006v.f45745h2 == 1.0f ? 1 : 2, false);
                break;
            default:
                AbstractC6405j.m14278f(animation, "animation");
                Iterator it = this.f45601b.f45735Z2.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationStart(animation);
                }
                break;
        }
    }
}
