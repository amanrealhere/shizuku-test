package p546xa;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xa.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12007v0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public boolean f45765a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12009w0 f45766b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function0 f45767c;

    public C12007v0(C12009w0 c12009w0, Function0 function0) {
        this.f45766b = c12009w0;
        this.f45767c = function0;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        AbstractC6405j.m14278f(animation, "animation");
        this.f45765a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        AbstractC6405j.m14278f(animation, "animation");
        C12009w0 c12009w0 = this.f45766b;
        if (c12009w0.f45770H == animation) {
            c12009w0.f45770H = null;
        }
        if (this.f45765a) {
            return;
        }
        this.f45767c.invoke();
    }
}
