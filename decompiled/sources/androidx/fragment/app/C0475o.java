package androidx.fragment.app;

import android.transition.Transition;

/* JADX INFO: renamed from: androidx.fragment.app.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0475o extends AbstractC0451i {

    /* JADX INFO: renamed from: b */
    public final Object f2019b;

    /* JADX INFO: renamed from: c */
    public final boolean f2020c;

    /* JADX INFO: renamed from: d */
    public final Object f2021d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0475o(C0470m2 c0470m2, boolean z9, boolean z11) {
        super(c0470m2);
        Fragment fragment = c0470m2.f1987c;
        EnumC0486q2 enumC0486q2 = c0470m2.f1985a;
        EnumC0486q2 enumC0486q3 = EnumC0486q2.VISIBLE;
        this.f2019b = enumC0486q2 == enumC0486q3 ? z9 ? fragment.getReenterTransition() : fragment.getEnterTransition() : z9 ? fragment.getReturnTransition() : fragment.getExitTransition();
        this.f2020c = c0470m2.f1985a == enumC0486q3 ? z9 ? fragment.getAllowReturnTransitionOverlap() : fragment.getAllowEnterTransitionOverlap() : true;
        this.f2021d = z11 ? z9 ? fragment.getSharedElementReturnTransition() : fragment.getSharedElementEnterTransition() : null;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC0513y1 m1387b() {
        Object obj = this.f2019b;
        AbstractC0513y1 abstractC0513y1M1388c = m1388c(obj);
        Object obj2 = this.f2021d;
        AbstractC0513y1 abstractC0513y1M1388c2 = m1388c(obj2);
        if (abstractC0513y1M1388c == null || abstractC0513y1M1388c2 == null || abstractC0513y1M1388c == abstractC0513y1M1388c2) {
            return abstractC0513y1M1388c == null ? abstractC0513y1M1388c2 : abstractC0513y1M1388c;
        }
        throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + this.f1916a.f1987c + " returned Transition " + obj + " which uses a different Transition  type than its shared element transition " + obj2).toString());
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC0513y1 m1388c(Object obj) {
        if (obj == null) {
            return null;
        }
        C0507w1 c0507w1 = AbstractC0489r1.f2061a;
        if (obj instanceof Transition) {
            return c0507w1;
        }
        AbstractC0513y1 abstractC0513y1 = AbstractC0489r1.f2062b;
        if (abstractC0513y1 != null && abstractC0513y1.mo1455g(obj)) {
            return abstractC0513y1;
        }
        throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f1916a.f1987c + " is not a valid framework Transition or AndroidX Transition");
    }
}
