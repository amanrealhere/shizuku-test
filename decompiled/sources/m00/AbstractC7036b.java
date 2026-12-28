package m00;

import b50.AbstractC1071k;
import c50.AbstractC1559c;
import g00.AbstractC5006j;
import g00.C5001e;
import g00.C5007k;
import j20.AbstractC5996a0;
import j20.AbstractC6001d;
import j20.AbstractC6005h;
import java.util.Hashtable;
import java.util.Vector;
import m10.AbstractC7075a;
import n20.C7463b;
import p271kx.C6455o;
import p410qz.C8783q;
import p625zz.InterfaceC13231d;
import uz.InterfaceC10491b;

/* JADX INFO: renamed from: m00.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7036b {

    /* JADX INFO: renamed from: a */
    public static final Hashtable f30144a;

    /* JADX INFO: renamed from: b */
    public static final Hashtable f30145b;

    /* JADX INFO: renamed from: c */
    public static final Hashtable f30146c;

    /* JADX INFO: renamed from: d */
    public static final Hashtable f30147d;

    /* JADX INFO: renamed from: e */
    public static final Vector f30148e;

    static {
        C5001e c5001e = new C5001e(17);
        C5001e c5001e2 = new C5001e(28);
        C7035a c7035a = new C7035a(2);
        C7035a c7035a2 = new C7035a(3);
        C7035a c7035a3 = new C7035a(4);
        C7035a c7035a4 = new C7035a(5);
        C7035a c7035a5 = new C7035a(6);
        C7035a c7035a6 = new C7035a(7);
        C7035a c7035a7 = new C7035a(8);
        C5001e c5001e3 = new C5001e(7);
        C5001e c5001e4 = new C5001e(8);
        C5001e c5001e5 = new C5001e(9);
        C5001e c5001e6 = new C5001e(10);
        C5001e c5001e7 = new C5001e(11);
        C5001e c5001e8 = new C5001e(12);
        C5001e c5001e9 = new C5001e(13);
        C5001e c5001e10 = new C5001e(14);
        C5001e c5001e11 = new C5001e(15);
        C5001e c5001e12 = new C5001e(16);
        C5001e c5001e13 = new C5001e(18);
        C5001e c5001e14 = new C5001e(19);
        C5001e c5001e15 = new C5001e(20);
        C5001e c5001e16 = new C5001e(21);
        C5001e c5001e17 = new C5001e(22);
        C5001e c5001e18 = new C5001e(23);
        C5001e c5001e19 = new C5001e(24);
        C5001e c5001e20 = new C5001e(25);
        C5001e c5001e21 = new C5001e(26);
        C5001e c5001e22 = new C5001e(27);
        C5001e c5001e23 = new C5001e(29);
        C7035a c7035a8 = new C7035a(0);
        C7035a c7035a9 = new C7035a(1);
        f30144a = new Hashtable();
        f30145b = new Hashtable();
        f30146c = new Hashtable();
        f30147d = new Hashtable();
        f30148e = new Vector();
        m15241d("curve25519", AbstractC7075a.f30224a, c5001e);
        m15241d("secp128r1", InterfaceC13231d.f48561u, c5001e2);
        m15241d("secp160k1", InterfaceC13231d.f48550j, c7035a);
        m15241d("secp160r1", InterfaceC13231d.f48549i, c7035a2);
        m15241d("secp160r2", InterfaceC13231d.f48563w, c7035a3);
        m15241d("secp192k1", InterfaceC13231d.f48564x, c7035a4);
        C8783q c8783q = InterfaceC13231d.f48527G;
        m15241d("secp192r1", c8783q, c7035a5);
        m15241d("secp224k1", InterfaceC13231d.f48565y, c7035a6);
        C8783q c8783q2 = InterfaceC13231d.f48566z;
        m15241d("secp224r1", c8783q2, c7035a7);
        m15241d("secp256k1", InterfaceC13231d.f48551k, c5001e3);
        C8783q c8783q3 = InterfaceC13231d.f48528H;
        m15241d("secp256r1", c8783q3, c5001e4);
        C8783q c8783q4 = InterfaceC13231d.f48521A;
        m15241d("secp384r1", c8783q4, c5001e5);
        C8783q c8783q5 = InterfaceC13231d.f48522B;
        m15241d("secp521r1", c8783q5, c5001e6);
        m15241d("sect113r1", InterfaceC13231d.f48545e, c5001e7);
        m15241d("sect113r2", InterfaceC13231d.f48546f, c5001e8);
        m15241d("sect131r1", InterfaceC13231d.f48555o, c5001e9);
        m15241d("sect131r2", InterfaceC13231d.f48556p, c5001e10);
        C8783q c8783q6 = InterfaceC13231d.f48542b;
        m15241d("sect163k1", c8783q6, c5001e11);
        m15241d("sect163r1", InterfaceC13231d.f48543c, c5001e12);
        C8783q c8783q7 = InterfaceC13231d.f48552l;
        m15241d("sect163r2", c8783q7, c5001e13);
        m15241d("sect193r1", InterfaceC13231d.f48557q, c5001e14);
        m15241d("sect193r2", InterfaceC13231d.f48558r, c5001e15);
        C8783q c8783q8 = InterfaceC13231d.f48559s;
        m15241d("sect233k1", c8783q8, c5001e16);
        C8783q c8783q9 = InterfaceC13231d.f48560t;
        m15241d("sect233r1", c8783q9, c5001e17);
        m15241d("sect239k1", InterfaceC13231d.f48544d, c5001e18);
        C8783q c8783q10 = InterfaceC13231d.f48553m;
        m15241d("sect283k1", c8783q10, c5001e19);
        C8783q c8783q11 = InterfaceC13231d.f48554n;
        m15241d("sect283r1", c8783q11, c5001e20);
        C8783q c8783q12 = InterfaceC13231d.f48523C;
        m15241d("sect409k1", c8783q12, c5001e21);
        C8783q c8783q13 = InterfaceC13231d.f48524D;
        m15241d("sect409r1", c8783q13, c5001e22);
        C8783q c8783q14 = InterfaceC13231d.f48525E;
        m15241d("sect571k1", c8783q14, c5001e23);
        C8783q c8783q15 = InterfaceC13231d.f48526F;
        m15241d("sect571r1", c8783q15, c7035a8);
        m15241d("sm2p256v1", InterfaceC10491b.f41954f, c7035a9);
        m15240c("B-163", c8783q7);
        m15240c("B-233", c8783q9);
        m15240c("B-283", c8783q11);
        m15240c("B-409", c8783q13);
        m15240c("B-571", c8783q15);
        m15240c("K-163", c8783q6);
        m15240c("K-233", c8783q8);
        m15240c("K-283", c8783q10);
        m15240c("K-409", c8783q12);
        m15240c("K-571", c8783q14);
        m15240c("P-192", c8783q);
        m15240c("P-224", c8783q2);
        m15240c("P-256", c8783q3);
        m15240c("P-384", c8783q4);
        m15240c("P-521", c8783q5);
    }

    /* JADX INFO: renamed from: a */
    public static C5007k m15238a(AbstractC6005h abstractC6005h, String str) {
        C5007k c5007k = new C5007k(abstractC6005h, AbstractC1559c.m3438c(str));
        AbstractC5996a0.m13713e(c5007k.m12423q());
        return c5007k;
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC6005h m15239b(AbstractC6001d abstractC6001d, C6455o c6455o) {
        int i11;
        AbstractC5996a0 abstractC5996a0;
        synchronized (abstractC6001d) {
            i11 = abstractC6001d.f26895f;
            abstractC5996a0 = abstractC6001d.f26897h;
        }
        C7463b c7463b = new C7463b(abstractC6001d, c6455o);
        if (!abstractC6001d.mo13763s(i11)) {
            throw new IllegalStateException("unsupported coordinate system");
        }
        AbstractC6005h abstractC6005hMo13755a = abstractC6001d.mo13755a();
        if (abstractC6005hMo13755a == abstractC6001d) {
            throw new IllegalStateException("implementation returned current curve");
        }
        synchronized (abstractC6005hMo13755a) {
            abstractC6005hMo13755a.f26895f = i11;
            abstractC6005hMo13755a.f26896g = c7463b;
            abstractC6005hMo13755a.f26897h = abstractC5996a0;
        }
        return abstractC6005hMo13755a;
    }

    /* JADX INFO: renamed from: c */
    public static void m15240c(String str, C8783q c8783q) {
        Object obj = f30146c.get(c8783q);
        if (obj == null) {
            throw new IllegalStateException();
        }
        String strM2677e = AbstractC1071k.m2677e(str);
        f30145b.put(strM2677e, c8783q);
        f30144a.put(strM2677e, obj);
    }

    /* JADX INFO: renamed from: d */
    public static void m15241d(String str, C8783q c8783q, AbstractC5006j abstractC5006j) {
        f30148e.addElement(str);
        f30147d.put(c8783q, str);
        f30146c.put(c8783q, abstractC5006j);
        String strM2677e = AbstractC1071k.m2677e(str);
        f30145b.put(strM2677e, c8783q);
        f30144a.put(strM2677e, abstractC5006j);
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC5006j m15242e(String str) {
        return (AbstractC5006j) f30144a.get(AbstractC1071k.m2677e(str));
    }
}
