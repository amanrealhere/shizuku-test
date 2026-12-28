package p012ab;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ab.r */
/* JADX INFO: loaded from: classes.dex */
public final class C0206r extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f594a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0214z f595b;

    public /* synthetic */ C0206r(C0214z c0214z, int i11) {
        this.f594a = i11;
        this.f595b = c0214z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        switch (this.f594a) {
            case 0:
                AbstractC6405j.m14278f(animation, "animation");
                this.f595b.f610A2.setVisibility(8);
                break;
            default:
                AbstractC6405j.m14278f(animation, "animation");
                this.f595b.f611B2.setVisibility(8);
                break;
        }
    }
}
