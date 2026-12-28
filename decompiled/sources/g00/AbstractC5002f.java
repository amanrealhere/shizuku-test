package g00;

import a00.C0003a;
import c50.AbstractC1559c;
import j20.AbstractC5996a0;
import j20.AbstractC6005h;
import java.math.BigInteger;
import java.util.Hashtable;
import p410qz.C8783q;

/* JADX INFO: renamed from: g00.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5002f {

    /* JADX INFO: renamed from: a */
    public static final Hashtable f23582a;

    /* JADX INFO: renamed from: b */
    public static final Hashtable f23583b;

    /* JADX INFO: renamed from: c */
    public static final Hashtable f23584c;

    static {
        C0003a c0003a = new C0003a(24);
        C0003a c0003a2 = new C0003a(29);
        C5001e c5001e = new C5001e(0);
        C5001e c5001e2 = new C5001e(1);
        C5001e c5001e3 = new C5001e(2);
        C5001e c5001e4 = new C5001e(3);
        C5001e c5001e5 = new C5001e(4);
        C5001e c5001e6 = new C5001e(5);
        C5001e c5001e7 = new C5001e(6);
        C0003a c0003a3 = new C0003a(14);
        C0003a c0003a4 = new C0003a(15);
        C0003a c0003a5 = new C0003a(16);
        C0003a c0003a6 = new C0003a(17);
        C0003a c0003a7 = new C0003a(18);
        C0003a c0003a8 = new C0003a(19);
        C0003a c0003a9 = new C0003a(20);
        C0003a c0003a10 = new C0003a(21);
        C0003a c0003a11 = new C0003a(22);
        C0003a c0003a12 = new C0003a(23);
        C0003a c0003a13 = new C0003a(25);
        C0003a c0003a14 = new C0003a(26);
        C0003a c0003a15 = new C0003a(27);
        C0003a c0003a16 = new C0003a(28);
        f23582a = new Hashtable();
        f23583b = new Hashtable();
        f23584c = new Hashtable();
        m12417c("prime192v1", InterfaceC5009m.f23628h0, c0003a);
        m12417c("prime192v2", InterfaceC5009m.f23629i0, c0003a2);
        m12417c("prime192v3", InterfaceC5009m.f23630j0, c5001e);
        m12417c("prime239v1", InterfaceC5009m.f23631k0, c5001e2);
        m12417c("prime239v2", InterfaceC5009m.f23632l0, c5001e3);
        m12417c("prime239v3", InterfaceC5009m.f23633m0, c5001e4);
        m12417c("prime256v1", InterfaceC5009m.f23634n0, c5001e5);
        m12417c("c2pnb163v1", InterfaceC5009m.f23611K, c5001e6);
        m12417c("c2pnb163v2", InterfaceC5009m.f23612N, c5001e7);
        m12417c("c2pnb163v3", InterfaceC5009m.f23613O, c0003a3);
        m12417c("c2pnb176w1", InterfaceC5009m.f23614P, c0003a4);
        m12417c("c2tnb191v1", InterfaceC5009m.f23615R, c0003a5);
        m12417c("c2tnb191v2", InterfaceC5009m.f23616S, c0003a6);
        m12417c("c2tnb191v3", InterfaceC5009m.f23617T, c0003a7);
        m12417c("c2pnb208w1", InterfaceC5009m.f23618U, c0003a8);
        m12417c("c2tnb239v1", InterfaceC5009m.f23619V, c0003a9);
        m12417c("c2tnb239v2", InterfaceC5009m.f23620W, c0003a10);
        m12417c("c2tnb239v3", InterfaceC5009m.f23621a0, c0003a11);
        m12417c("c2pnb272w1", InterfaceC5009m.f23622b0, c0003a12);
        m12417c("c2pnb304w1", InterfaceC5009m.f23623c0, c0003a13);
        m12417c("c2tnb359v1", InterfaceC5009m.f23624d0, c0003a14);
        m12417c("c2pnb368w1", InterfaceC5009m.f23625e0, c0003a15);
        m12417c("c2tnb431r1", InterfaceC5009m.f23626f0, c0003a16);
    }

    /* JADX INFO: renamed from: a */
    public static BigInteger m12415a(String str) {
        return new BigInteger(1, AbstractC1559c.m3438c(str));
    }

    /* JADX INFO: renamed from: b */
    public static C5007k m12416b(AbstractC6005h abstractC6005h, String str) {
        C5007k c5007k = new C5007k(abstractC6005h, AbstractC1559c.m3438c(str));
        AbstractC5996a0.m13713e(c5007k.m12423q());
        return c5007k;
    }

    /* JADX INFO: renamed from: c */
    public static void m12417c(String str, C8783q c8783q, AbstractC5006j abstractC5006j) {
        f23582a.put(str, c8783q);
        f23584c.put(c8783q, str);
        f23583b.put(c8783q, abstractC5006j);
    }
}
