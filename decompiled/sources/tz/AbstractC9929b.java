package tz;

import c50.AbstractC1559c;
import g00.AbstractC5006j;
import g00.C5005i;
import g00.C5007k;
import j20.AbstractC5996a0;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import java.math.BigInteger;
import java.util.Hashtable;
import m00.C7035a;
import p410qz.C8783q;
import x10.InterfaceC11602a;

/* JADX INFO: renamed from: tz.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9929b {

    /* JADX INFO: renamed from: a */
    public static final Hashtable f40658a;

    /* JADX INFO: renamed from: b */
    public static final Hashtable f40659b;

    /* JADX INFO: renamed from: c */
    public static final Hashtable f40660c;

    static {
        C7035a c7035a = new C7035a(10);
        C7035a c7035a2 = new C7035a(11);
        C7035a c7035a3 = new C7035a(12);
        C7035a c7035a4 = new C7035a(13);
        C7035a c7035a5 = new C7035a(14);
        C7035a c7035a6 = new C7035a(15);
        C7035a c7035a7 = new C7035a(16);
        f40658a = new Hashtable();
        f40659b = new Hashtable();
        f40660c = new Hashtable();
        m19184c("GostR3410-2001-CryptoPro-A", InterfaceC9928a.f40651s, c7035a);
        m19184c("GostR3410-2001-CryptoPro-B", InterfaceC9928a.f40652t, c7035a2);
        m19184c("GostR3410-2001-CryptoPro-C", InterfaceC9928a.f40653u, c7035a3);
        m19184c("GostR3410-2001-CryptoPro-XchA", InterfaceC9928a.f40654v, c7035a);
        m19184c("GostR3410-2001-CryptoPro-XchB", InterfaceC9928a.f40655w, c7035a3);
        m19184c("Tc26-Gost-3410-12-256-paramSetA", InterfaceC11602a.f44928k, c7035a4);
        m19184c("Tc26-Gost-3410-12-256-paramSetB", InterfaceC11602a.f44929l, c7035a);
        m19184c("Tc26-Gost-3410-12-256-paramSetC", InterfaceC11602a.f44930m, c7035a2);
        m19184c("Tc26-Gost-3410-12-256-paramSetD", InterfaceC11602a.f44931n, c7035a3);
        m19184c("Tc26-Gost-3410-12-512-paramSetA", InterfaceC11602a.f44932o, c7035a5);
        m19184c("Tc26-Gost-3410-12-512-paramSetB", InterfaceC11602a.f44933p, c7035a6);
        m19184c("Tc26-Gost-3410-12-512-paramSetC", InterfaceC11602a.f44934q, c7035a7);
    }

    /* JADX INFO: renamed from: a */
    public static BigInteger m19182a(String str) {
        return new BigInteger(1, AbstractC1559c.m3438c(str));
    }

    /* JADX INFO: renamed from: b */
    public static C5007k m19183b(AbstractC6005h abstractC6005h, BigInteger bigInteger, BigInteger bigInteger2) {
        AbstractC6013p abstractC6013pMo13747d = abstractC6005h.mo13747d(bigInteger, bigInteger2);
        AbstractC5996a0.m13713e(abstractC6013pMo13747d);
        return new C5007k(abstractC6013pMo13747d, false);
    }

    /* JADX INFO: renamed from: c */
    public static void m19184c(String str, C8783q c8783q, AbstractC5006j abstractC5006j) {
        f40658a.put(str, c8783q);
        f40660c.put(c8783q, str);
        f40659b.put(c8783q, abstractC5006j);
    }

    /* JADX INFO: renamed from: d */
    public static C5005i m19185d(C8783q c8783q) {
        AbstractC5006j abstractC5006j = (AbstractC5006j) f40659b.get(c8783q);
        if (abstractC5006j == null) {
            return null;
        }
        return abstractC5006j.m12422d();
    }

    /* JADX INFO: renamed from: e */
    public static String m19186e(C8783q c8783q) {
        return (String) f40660c.get(c8783q);
    }

    /* JADX INFO: renamed from: f */
    public static C8783q m19187f(String str) {
        return (C8783q) f40658a.get(str);
    }
}
