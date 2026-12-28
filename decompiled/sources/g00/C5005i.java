package g00;

import b50.AbstractC1064d;
import j20.AbstractC5996a0;
import j20.AbstractC6005h;
import j20.C6003f;
import j20.C6004g;
import j20.InterfaceC5995a;
import java.math.BigInteger;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8778o0;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import q20.C8498d;
import q20.InterfaceC8495a;

/* JADX INFO: renamed from: g00.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C5005i extends AbstractC8774n implements InterfaceC5009m {

    /* JADX INFO: renamed from: f */
    public static final BigInteger f23589f = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: a */
    public C5008l f23590a;

    /* JADX INFO: renamed from: b */
    public C5004h f23591b;

    /* JADX INFO: renamed from: c */
    public C5007k f23592c;

    /* JADX INFO: renamed from: d */
    public BigInteger f23593d;

    /* JADX INFO: renamed from: e */
    public BigInteger f23594e;

    public C5005i(AbstractC6005h abstractC6005h, C5007k c5007k, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        C5008l c5008l;
        C5004h c5004h = new C5004h();
        c5004h.f23588c = null;
        c5004h.f23586a = abstractC6005h;
        c5004h.f23587b = AbstractC1064d.m2647h(bArr);
        InterfaceC8495a interfaceC8495a = abstractC6005h.f26890a;
        boolean zM13720r = AbstractC5996a0.m13720r(interfaceC8495a);
        C8783q c8783q = InterfaceC5009m.f23643x;
        if (zM13720r) {
            c5004h.f23588c = c8783q;
        } else {
            if (interfaceC8495a.mo17608a() <= 1 || !interfaceC8495a.mo17609b().equals(InterfaceC5995a.f26861z0) || !(interfaceC8495a instanceof C8498d)) {
                throw new IllegalArgumentException("This type of ECCurve is not implemented");
            }
            c5004h.f23588c = InterfaceC5009m.f23644y;
        }
        this.f23591b = c5004h;
        this.f23592c = c5007k;
        this.f23593d = bigInteger;
        this.f23594e = bigInteger2;
        if (AbstractC5996a0.m13720r(interfaceC8495a)) {
            BigInteger bigIntegerMo17609b = interfaceC8495a.mo17609b();
            c5008l = new C5008l();
            c5008l.f23600a = c8783q;
            c5008l.f23601b = new C8768l(bigIntegerMo17609b);
        } else {
            if (interfaceC8495a.mo17608a() <= 1 || !interfaceC8495a.mo17609b().equals(InterfaceC5995a.f26861z0) || !(interfaceC8495a instanceof C8498d)) {
                throw new IllegalArgumentException("'curve' is of an unsupported type");
            }
            int[] iArrM2648i = AbstractC1064d.m2648i(((C8498d) interfaceC8495a).f36015b.f36013a);
            if (iArrM2648i.length == 3) {
                c5008l = new C5008l(iArrM2648i[2], iArrM2648i[1], 0, 0);
            } else {
                if (iArrM2648i.length != 5) {
                    throw new IllegalArgumentException("Only trinomial and pentomial curves are supported");
                }
                c5008l = new C5008l(iArrM2648i[4], iArrM2648i[1], iArrM2648i[2], iArrM2648i[3]);
            }
        }
        this.f23590a = c5008l;
    }

    /* JADX INFO: renamed from: q */
    public static C5005i m12419q(Object obj) {
        C5008l c5008l;
        int iM18002H;
        int iM18002H2;
        int i11;
        if (obj instanceof C5005i) {
            return (C5005i) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(obj);
        C5005i c5005i = new C5005i();
        if (!(abstractC8801wM18046D.mo18042F(0) instanceof C8768l) || !((C8768l) abstractC8801wM18046D.mo18042F(0)).m18000E(1)) {
            throw new IllegalArgumentException("bad version in X9ECParameters");
        }
        BigInteger bigIntegerM17999D = ((C8768l) abstractC8801wM18046D.mo18042F(4)).m17999D();
        c5005i.f23593d = bigIntegerM17999D;
        if (abstractC8801wM18046D.size() == 6) {
            c5005i.f23594e = ((C8768l) abstractC8801wM18046D.mo18042F(5)).m17999D();
        }
        InterfaceC8753g interfaceC8753gMo18042F = abstractC8801wM18046D.mo18042F(1);
        if (interfaceC8753gMo18042F instanceof C5008l) {
            c5008l = (C5008l) interfaceC8753gMo18042F;
        } else if (interfaceC8753gMo18042F != null) {
            AbstractC8801w abstractC8801wM18046D2 = AbstractC8801w.m18046D(interfaceC8753gMo18042F);
            C5008l c5008l2 = new C5008l();
            c5008l2.f23600a = C8783q.m18012F(abstractC8801wM18046D2.mo18042F(0));
            c5008l2.f23601b = abstractC8801wM18046D2.mo18042F(1).mo2505f();
            c5008l = c5008l2;
        } else {
            c5008l = null;
        }
        c5005i.f23590a = c5008l;
        BigInteger bigInteger = c5005i.f23594e;
        AbstractC8801w abstractC8801wM18046D3 = AbstractC8801w.m18046D(abstractC8801wM18046D.mo18042F(2));
        C5004h c5004h = new C5004h();
        c5004h.f23588c = null;
        C8783q c8783q = c5008l.f23600a;
        AbstractC8792t abstractC8792t = c5008l.f23601b;
        c5004h.f23588c = c8783q;
        if (c8783q.m18033x(InterfaceC5009m.f23643x)) {
            c5004h.f23586a = new C6004g(((C8768l) abstractC8792t).m17999D(), new BigInteger(1, AbstractC8786r.m18027B(abstractC8801wM18046D3.mo18042F(0)).f36714a), new BigInteger(1, AbstractC8786r.m18027B(abstractC8801wM18046D3.mo18042F(1)).f36714a), bigIntegerM17999D, bigInteger, false);
        } else {
            if (!c5004h.f23588c.m18033x(InterfaceC5009m.f23644y)) {
                throw new IllegalArgumentException("This type of ECCurve is not implemented");
            }
            AbstractC8801w abstractC8801wM18046D4 = AbstractC8801w.m18046D(abstractC8792t);
            int iM18002H3 = ((C8768l) abstractC8801wM18046D4.mo18042F(0)).m18002H();
            C8783q c8783q2 = (C8783q) abstractC8801wM18046D4.mo18042F(1);
            if (c8783q2.m18033x(InterfaceC5009m.f23645z)) {
                iM18002H2 = C8768l.m17994B(abstractC8801wM18046D4.mo18042F(2)).m18002H();
                iM18002H = 0;
                i11 = 0;
            } else {
                if (!c8783q2.m18033x(InterfaceC5009m.f23602A)) {
                    throw new IllegalArgumentException("This type of EC basis is not implemented");
                }
                AbstractC8801w abstractC8801wM18046D5 = AbstractC8801w.m18046D(abstractC8801wM18046D4.mo18042F(2));
                int iM18002H4 = C8768l.m17994B(abstractC8801wM18046D5.mo18042F(0)).m18002H();
                int iM18002H5 = C8768l.m17994B(abstractC8801wM18046D5.mo18042F(1)).m18002H();
                iM18002H = C8768l.m17994B(abstractC8801wM18046D5.mo18042F(2)).m18002H();
                iM18002H2 = iM18002H4;
                i11 = iM18002H5;
            }
            c5004h.f23586a = new C6003f(iM18002H3, iM18002H2, i11, iM18002H, new BigInteger(1, AbstractC8786r.m18027B(abstractC8801wM18046D3.mo18042F(0)).f36714a), new BigInteger(1, AbstractC8786r.m18027B(abstractC8801wM18046D3.mo18042F(1)).f36714a), bigIntegerM17999D, bigInteger);
        }
        if (abstractC8801wM18046D3.size() == 3) {
            c5004h.f23587b = ((C8778o0) abstractC8801wM18046D3.mo18042F(2)).m17954C();
        }
        c5005i.f23591b = c5004h;
        InterfaceC8753g interfaceC8753gMo18042F2 = abstractC8801wM18046D.mo18042F(3);
        if (interfaceC8753gMo18042F2 instanceof C5007k) {
            c5005i.f23592c = (C5007k) interfaceC8753gMo18042F2;
            return c5005i;
        }
        c5005i.f23592c = new C5007k(c5004h.f23586a, ((AbstractC8786r) interfaceC8753gMo18042F2).f36714a);
        return c5005i;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(6);
        c8756h.m17969a(new C8768l(f23589f));
        c8756h.m17969a(this.f23590a);
        c8756h.m17969a(this.f23591b);
        c8756h.m17969a(this.f23592c);
        c8756h.m17969a(new C8768l(this.f23593d));
        BigInteger bigInteger = this.f23594e;
        if (bigInteger != null) {
            c8756h.m17969a(new C8768l(bigInteger));
        }
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    /* JADX INFO: renamed from: r */
    public final byte[] m12420r() {
        return AbstractC1064d.m2647h(this.f23591b.f23587b);
    }
}
