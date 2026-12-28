package mx;

import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC7022x;
import p295lx.C6984e;
import p295lx.C6999l0;
import p565xw.C12148o;

/* JADX INFO: renamed from: mx.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C7404l implements InterfaceC7403k {

    /* JADX INFO: renamed from: c */
    public final C7397e f31034c = C7397e.f31017a;

    /* JADX INFO: renamed from: d */
    public final C12148o f31035d = new C12148o(C12148o.f46086d);

    /* JADX INFO: renamed from: a */
    public final boolean m15937a(AbstractC7022x a11, AbstractC7022x b9) {
        AbstractC6405j.m14278f(a11, "a");
        AbstractC6405j.m14278f(b9, "b");
        return C6984e.m15175h(AbstractC7399g.m15920l(false, null, this.f31034c, 6), a11.mo15131s0(), b9.mo15131s0());
    }

    /* JADX INFO: renamed from: b */
    public final boolean m15938b(AbstractC7022x subtype, AbstractC7022x supertype) {
        AbstractC6405j.m14278f(subtype, "subtype");
        AbstractC6405j.m14278f(supertype, "supertype");
        C6999l0 c6999l0M15920l = AbstractC7399g.m15920l(true, null, this.f31034c, 6);
        AbstractC6978b1 abstractC6978b1Mo15131s0 = subtype.mo15131s0();
        AbstractC6978b1 abstractC6978b1Mo15131s1 = supertype.mo15131s0();
        if (abstractC6978b1Mo15131s0 == abstractC6978b1Mo15131s1) {
            return true;
        }
        c6999l0M15920l.m15205b(abstractC6978b1Mo15131s0, abstractC6978b1Mo15131s1);
        return C6984e.f30058a.m15183f(c6999l0M15920l, c6999l0M15920l.f30086c, abstractC6978b1Mo15131s0, abstractC6978b1Mo15131s1);
    }
}
