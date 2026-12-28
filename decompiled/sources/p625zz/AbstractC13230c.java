package p625zz;

import c50.AbstractC1559c;
import g00.AbstractC5006j;
import g00.C5007k;
import j20.AbstractC5996a0;
import j20.AbstractC6005h;
import j20.C6004g;
import java.math.BigInteger;
import java.util.Hashtable;
import m00.C7035a;
import n20.C7463b;
import p271kx.C6455o;
import p410qz.C8783q;

/* JADX INFO: renamed from: zz.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC13230c {

    /* JADX INFO: renamed from: a */
    public static final Hashtable f48518a;

    /* JADX INFO: renamed from: b */
    public static final Hashtable f48519b;

    /* JADX INFO: renamed from: c */
    public static final Hashtable f48520c;

    static {
        C7035a c7035a = new C7035a(29);
        C13229b c13229b = new C13229b(10);
        C13229b c13229b2 = new C13229b(15);
        C13229b c13229b3 = new C13229b(16);
        C13229b c13229b4 = new C13229b(17);
        C13229b c13229b5 = new C13229b(18);
        C13229b c13229b6 = new C13229b(19);
        C13229b c13229b7 = new C13229b(20);
        C13229b c13229b8 = new C13229b(21);
        C7035a c7035a2 = new C7035a(19);
        C7035a c7035a3 = new C7035a(20);
        C7035a c7035a4 = new C7035a(21);
        C7035a c7035a5 = new C7035a(22);
        C7035a c7035a6 = new C7035a(23);
        C7035a c7035a7 = new C7035a(24);
        C7035a c7035a8 = new C7035a(25);
        C7035a c7035a9 = new C7035a(26);
        C7035a c7035a10 = new C7035a(27);
        C7035a c7035a11 = new C7035a(28);
        C13229b c13229b9 = new C13229b(0);
        C13229b c13229b10 = new C13229b(1);
        C13229b c13229b11 = new C13229b(2);
        C13229b c13229b12 = new C13229b(3);
        C13229b c13229b13 = new C13229b(4);
        C13229b c13229b14 = new C13229b(5);
        C13229b c13229b15 = new C13229b(6);
        C13229b c13229b16 = new C13229b(7);
        C13229b c13229b17 = new C13229b(8);
        C13229b c13229b18 = new C13229b(9);
        C13229b c13229b19 = new C13229b(11);
        C13229b c13229b20 = new C13229b(12);
        C13229b c13229b21 = new C13229b(13);
        C13229b c13229b22 = new C13229b(14);
        f48518a = new Hashtable();
        f48519b = new Hashtable();
        f48520c = new Hashtable();
        m22709d("secp112r1", InterfaceC13231d.f48547g, c7035a);
        m22709d("secp112r2", InterfaceC13231d.f48548h, c13229b);
        m22709d("secp128r1", InterfaceC13231d.f48561u, c13229b2);
        m22709d("secp128r2", InterfaceC13231d.f48562v, c13229b3);
        m22709d("secp160k1", InterfaceC13231d.f48550j, c13229b4);
        m22709d("secp160r1", InterfaceC13231d.f48549i, c13229b5);
        m22709d("secp160r2", InterfaceC13231d.f48563w, c13229b6);
        m22709d("secp192k1", InterfaceC13231d.f48564x, c13229b7);
        m22709d("secp192r1", InterfaceC13231d.f48527G, c13229b8);
        m22709d("secp224k1", InterfaceC13231d.f48565y, c7035a2);
        m22709d("secp224r1", InterfaceC13231d.f48566z, c7035a3);
        m22709d("secp256k1", InterfaceC13231d.f48551k, c7035a4);
        m22709d("secp256r1", InterfaceC13231d.f48528H, c7035a5);
        m22709d("secp384r1", InterfaceC13231d.f48521A, c7035a6);
        m22709d("secp521r1", InterfaceC13231d.f48522B, c7035a7);
        m22709d("sect113r1", InterfaceC13231d.f48545e, c7035a8);
        m22709d("sect113r2", InterfaceC13231d.f48546f, c7035a9);
        m22709d("sect131r1", InterfaceC13231d.f48555o, c7035a10);
        m22709d("sect131r2", InterfaceC13231d.f48556p, c7035a11);
        m22709d("sect163k1", InterfaceC13231d.f48542b, c13229b9);
        m22709d("sect163r1", InterfaceC13231d.f48543c, c13229b10);
        m22709d("sect163r2", InterfaceC13231d.f48552l, c13229b11);
        m22709d("sect193r1", InterfaceC13231d.f48557q, c13229b12);
        m22709d("sect193r2", InterfaceC13231d.f48558r, c13229b13);
        m22709d("sect233k1", InterfaceC13231d.f48559s, c13229b14);
        m22709d("sect233r1", InterfaceC13231d.f48560t, c13229b15);
        m22709d("sect239k1", InterfaceC13231d.f48544d, c13229b16);
        m22709d("sect283k1", InterfaceC13231d.f48553m, c13229b17);
        m22709d("sect283r1", InterfaceC13231d.f48554n, c13229b18);
        m22709d("sect409k1", InterfaceC13231d.f48523C, c13229b19);
        m22709d("sect409r1", InterfaceC13231d.f48524D, c13229b20);
        m22709d("sect571k1", InterfaceC13231d.f48525E, c13229b21);
        m22709d("sect571r1", InterfaceC13231d.f48526F, c13229b22);
    }

    /* JADX INFO: renamed from: a */
    public static BigInteger m22706a(String str) {
        return new BigInteger(1, AbstractC1559c.m3438c(str));
    }

    /* JADX INFO: renamed from: b */
    public static C5007k m22707b(AbstractC6005h abstractC6005h, String str) {
        C5007k c5007k = new C5007k(abstractC6005h, AbstractC1559c.m3438c(str));
        AbstractC5996a0.m13713e(c5007k.m12423q());
        return c5007k;
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC6005h m22708c(C6004g c6004g, C6455o c6455o) {
        int i11;
        AbstractC5996a0 abstractC5996a0;
        synchronized (c6004g) {
            i11 = c6004g.f26895f;
            abstractC5996a0 = c6004g.f26897h;
        }
        C7463b c7463b = new C7463b(c6004g, c6455o);
        if (!c6004g.mo13763s(i11)) {
            throw new IllegalStateException("unsupported coordinate system");
        }
        AbstractC6005h abstractC6005hMo13755a = c6004g.mo13755a();
        if (abstractC6005hMo13755a == c6004g) {
            throw new IllegalStateException("implementation returned current curve");
        }
        synchronized (abstractC6005hMo13755a) {
            abstractC6005hMo13755a.f26895f = i11;
            abstractC6005hMo13755a.f26896g = c7463b;
            abstractC6005hMo13755a.f26897h = abstractC5996a0;
        }
        return abstractC6005hMo13755a;
    }

    /* JADX INFO: renamed from: d */
    public static void m22709d(String str, C8783q c8783q, AbstractC5006j abstractC5006j) {
        f48518a.put(str, c8783q);
        f48520c.put(c8783q, str);
        f48519b.put(c8783q, abstractC5006j);
    }
}
