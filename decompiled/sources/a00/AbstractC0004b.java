package a00;

import b50.AbstractC1071k;
import c50.AbstractC1559c;
import g00.AbstractC5006j;
import g00.C5007k;
import j20.AbstractC5996a0;
import j20.AbstractC6005h;
import java.math.BigInteger;
import java.util.Hashtable;
import p410qz.C8783q;

/* JADX INFO: renamed from: a00.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0004b {

    /* JADX INFO: renamed from: a */
    public static final Hashtable f5a;

    /* JADX INFO: renamed from: b */
    public static final Hashtable f6b;

    /* JADX INFO: renamed from: c */
    public static final Hashtable f7c;

    static {
        C0003a c0003a = new C0003a(5);
        C0003a c0003a2 = new C0003a(6);
        C0003a c0003a3 = new C0003a(7);
        C0003a c0003a4 = new C0003a(8);
        C0003a c0003a5 = new C0003a(9);
        C0003a c0003a6 = new C0003a(10);
        C0003a c0003a7 = new C0003a(11);
        C0003a c0003a8 = new C0003a(12);
        C0003a c0003a9 = new C0003a(13);
        C0003a c0003a10 = new C0003a(0);
        C0003a c0003a11 = new C0003a(1);
        C0003a c0003a12 = new C0003a(2);
        C0003a c0003a13 = new C0003a(3);
        C0003a c0003a14 = new C0003a(4);
        f5a = new Hashtable();
        f6b = new Hashtable();
        f7c = new Hashtable();
        m13c("brainpoolP160r1", InterfaceC0005c.f16i, c0003a);
        m13c("brainpoolP160t1", InterfaceC0005c.f17j, c0003a2);
        m13c("brainpoolP192r1", InterfaceC0005c.f18k, c0003a3);
        m13c("brainpoolP192t1", InterfaceC0005c.f19l, c0003a4);
        m13c("brainpoolP224r1", InterfaceC0005c.f20m, c0003a5);
        m13c("brainpoolP224t1", InterfaceC0005c.f21n, c0003a6);
        m13c("brainpoolP256r1", InterfaceC0005c.f22o, c0003a7);
        m13c("brainpoolP256t1", InterfaceC0005c.f23p, c0003a8);
        m13c("brainpoolP320r1", InterfaceC0005c.f24q, c0003a9);
        m13c("brainpoolP320t1", InterfaceC0005c.f25r, c0003a10);
        m13c("brainpoolP384r1", InterfaceC0005c.f26s, c0003a11);
        m13c("brainpoolP384t1", InterfaceC0005c.f27t, c0003a12);
        m13c("brainpoolP512r1", InterfaceC0005c.f28u, c0003a13);
        m13c("brainpoolP512t1", InterfaceC0005c.f29v, c0003a14);
    }

    /* JADX INFO: renamed from: a */
    public static BigInteger m11a(String str) {
        return new BigInteger(1, AbstractC1559c.m3438c(str));
    }

    /* JADX INFO: renamed from: b */
    public static C5007k m12b(AbstractC6005h abstractC6005h, String str) {
        C5007k c5007k = new C5007k(abstractC6005h, AbstractC1559c.m3438c(str));
        AbstractC5996a0.m13713e(c5007k.m12423q());
        return c5007k;
    }

    /* JADX INFO: renamed from: c */
    public static void m13c(String str, C8783q c8783q, AbstractC5006j abstractC5006j) {
        f5a.put(AbstractC1071k.m2677e(str), c8783q);
        f7c.put(c8783q, str);
        f6b.put(c8783q, abstractC5006j);
    }
}
