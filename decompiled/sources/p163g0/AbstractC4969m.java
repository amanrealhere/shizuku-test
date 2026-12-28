package p163g0;

import java.util.HashMap;
import p003a2.AbstractC0053r0;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0035i0;
import p135f1.C4508a;
import p135f1.C4511d;
import p494v2.EnumC10649j;
import p578y9.AbstractC12396fa;

/* JADX INFO: renamed from: g0.m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4969m {

    /* JADX INFO: renamed from: a */
    public static final HashMap f23510a = m12396b(true);

    /* JADX INFO: renamed from: b */
    public static final HashMap f23511b = m12396b(false);

    /* JADX INFO: renamed from: a */
    public static final void m12395a(AbstractC0053r0 abstractC0053r0, AbstractC0055s0 abstractC0055s0, InterfaceC0032h0 interfaceC0032h0, EnumC10649j enumC10649j, int i11, int i12, C4511d c4511d) {
        C4511d c4511d2;
        Object objMo89B = interfaceC0032h0.mo89B();
        C4963j c4963j = objMo89B instanceof C4963j ? (C4963j) objMo89B : null;
        AbstractC0053r0.m128e(abstractC0053r0, abstractC0055s0, ((c4963j == null || (c4511d2 = c4963j.f23493Z) == null) ? c4511d : c4511d2).m11929a(AbstractC12396fa.m21909a(abstractC0055s0.f104a, abstractC0055s0.f105b), AbstractC12396fa.m21909a(i11, i12), enumC10649j));
    }

    /* JADX INFO: renamed from: b */
    public static final HashMap m12396b(boolean z9) {
        HashMap map = new HashMap(9);
        m12397c(map, z9, C4508a.f22151a);
        m12397c(map, z9, C4508a.f22152b);
        m12397c(map, z9, C4508a.f22153c);
        m12397c(map, z9, C4508a.f22154d);
        m12397c(map, z9, C4508a.f22155e);
        m12397c(map, z9, C4508a.f22156f);
        m12397c(map, z9, C4508a.f22157s);
        m12397c(map, z9, C4508a.f22143H);
        m12397c(map, z9, C4508a.f22144L);
        return map;
    }

    /* JADX INFO: renamed from: c */
    public static final void m12397c(HashMap map, boolean z9, C4511d c4511d) {
        map.put(c4511d, new C4975p(c4511d, z9));
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC0035i0 m12398d(C4511d c4511d, boolean z9) {
        InterfaceC0035i0 interfaceC0035i0 = (InterfaceC0035i0) (z9 ? f23510a : f23511b).get(c4511d);
        return interfaceC0035i0 == null ? new C4975p(c4511d, z9) : interfaceC0035i0;
    }
}
