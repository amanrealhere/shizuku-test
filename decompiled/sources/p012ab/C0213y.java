package p012ab;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Rect;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ab.y */
/* JADX INFO: loaded from: classes.dex */
public final class C0213y extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0214z f605a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Rect f606b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Rect f607c;

    public C0213y(C0214z c0214z, Rect rect, Rect rect2) {
        this.f605a = c0214z;
        this.f606b = rect;
        this.f607c = rect2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        AbstractC6405j.m14278f(animation, "animation");
        C0214z c0214z = this.f605a;
        c0214z.f633V1 = null;
        if (c0214z.m493i()) {
            c0214z.f642j2.mo460j(this.f607c);
            c0214z.f647o2.mo2727G(c0214z);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        AbstractC6405j.m14278f(animation, "animation");
        C0214z c0214z = this.f605a;
        if (c0214z.m493i()) {
            c0214z.f642j2.onPreInsert(this.f606b);
        }
    }
}
