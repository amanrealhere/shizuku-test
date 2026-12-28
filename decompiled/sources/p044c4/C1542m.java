package p044c4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: renamed from: c4.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1542m extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6253a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1538i f6254b;

    public C1542m(C1538i c1538i, int i11) {
        this.f6254b = c1538i;
        this.f6253a = i11;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i11 = this.f6253a;
        C1538i c1538i = this.f6254b;
        c1538i.f6239b = i11;
        c1538i.getClass();
        View view = c1538i.f6240c.f6281m;
        if (view != null) {
            view.invalidate();
        }
    }
}
