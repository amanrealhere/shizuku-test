package p522w9;

import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c10.C1332a1;
import c10.C1334b0;
import c10.C1335b1;
import c10.C1338c1;
import c10.C1339d;
import c10.C1342e;
import c10.C1346f0;
import c10.C1349g0;
import c10.C1357j;
import c10.C1358j0;
import c10.C1360k;
import c10.C1361k0;
import c10.C1371n1;
import c10.C1372o;
import c10.C1375p;
import c10.C1380q1;
import c10.C1384s;
import c10.C1386s1;
import c10.C1387t;
import c10.C1395v1;
import c10.C1396w;
import c10.C1397w0;
import c10.C1399x;
import c10.C1400x0;
import c10.C1401x1;
import c10.C1403y0;
import c10.C1405z;
import f00.C4469b;
import f00.C4487k;
import f00.InterfaceC4496o0;
import g00.AbstractC5006j;
import g00.C5003g;
import g00.C5005i;
import g00.InterfaceC5009m;
import j10.AbstractC5993i;
import j10.C5988d;
import java.math.BigInteger;
import java.util.HashMap;
import m00.AbstractC7036b;
import o10.InterfaceC7769a;
import p004a3.AbstractC0073a;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8771m;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.C8805x0;
import p410qz.InterfaceC8753g;
import p536wz.InterfaceC11575d;
import p599yz.C12905d;
import p599yz.C12918q;
import p599yz.C12921t;
import p599yz.InterfaceC12916o;
import p625zz.C13228a;
import r10.InterfaceC8823a;
import tz.AbstractC9929b;
import tz.C9933f;
import tz.InterfaceC9928a;
import w10.C10919a;
import w10.InterfaceC10920b;
import x10.InterfaceC11602a;

/* JADX INFO: renamed from: w9.nb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11207nb {
    /* JADX INFO: renamed from: a */
    public static AbstractC1333b m20501a(C12918q c12918q) {
        C1338c1 c1338c1;
        BigInteger bigIntegerM17999D;
        C1387t c1387t;
        BigInteger bigInteger;
        C1384s c1384s;
        if (c12918q == null) {
            throw new IllegalArgumentException("keyInfo argument null");
        }
        AbstractC8741c abstractC8741c = c12918q.f47793e;
        AbstractC8786r abstractC8786r = c12918q.f47791c;
        C4469b c4469b = c12918q.f47790b;
        C8783q c8783q = c4469b.f21996a;
        InterfaceC8753g interfaceC8753g = c4469b.f21997b;
        if (c8783q.m18033x(InterfaceC12916o.f47729N0) || c8783q.m18033x(InterfaceC12916o.f47745V0) || c8783q.m18033x(InterfaceC4496o0.f22085m)) {
            C12921t c12921tM22413q = C12921t.m22413q(c12918q.m22411s());
            return new C1371n1(c12921tM22413q.f47806b, c12921tM22413q.f47807c, c12921tM22413q.f47808d, c12921tM22413q.f47809e, c12921tM22413q.f47810f, c12921tM22413q.f47811s, c12921tM22413q.f47802H, c12921tM22413q.f47803L, false);
        }
        if (c8783q.m18033x(InterfaceC12916o.f47758c1)) {
            C12905d c12905dM22397q = C12905d.m22397q(interfaceC8753g);
            C8768l c8768l = (C8768l) c12918q.m22411s();
            BigInteger bigIntegerM22398r = c12905dM22397q.m22398r();
            return new C1360k(c8768l.m17999D(), new C1357j(bigIntegerM22398r != null ? bigIntegerM22398r.intValue() : 0, c12905dM22397q.f47691a.m17998C(), c12905dM22397q.f47692b.m17998C()));
        }
        if (c8783q.m18033x(InterfaceC10920b.f43529i)) {
            C10919a c10919aM20309q = C10919a.m20309q(interfaceC8753g);
            return new C1349g0(((C8768l) c12918q.m22411s()).m17999D(), new C1346f0(0, c10919aM20309q.f43519a.m17998C(), c10919aM20309q.f43520b.m17998C()));
        }
        C1338c1 c1338c2 = null;
        C1372o c1372o = null;
        abstractC8786rM18027B = null;
        AbstractC8786r abstractC8786rM18027B = null;
        C1387t c1387t2 = null;
        if (c8783q.m18033x(InterfaceC5009m.f23635o0)) {
            C8768l c8768l2 = (C8768l) c12918q.m22411s();
            if (interfaceC8753g != null) {
                C4487k c4487kM11903q = C4487k.m11903q(interfaceC8753g.mo2505f());
                c1372o = new C1372o(c4487kM11903q.f22048a.m17998C(), c4487kM11903q.f22049b.m17998C(), c4487kM11903q.f22050c.m17998C());
            }
            return new C1375p(c8768l2.m17999D(), c1372o);
        }
        if (c8783q.m18033x(InterfaceC5009m.f23604C)) {
            C13228a c13228aM22702q = C13228a.m22702q(c12918q.m22411s());
            AbstractC8792t abstractC8792t = C5003g.m12418q(interfaceC8753g.mo2505f()).f23585a;
            if (abstractC8792t instanceof C8783q) {
                C8783q c8783qM18012F = C8783q.m18012F(abstractC8792t);
                AbstractC5006j abstractC5006j = (AbstractC5006j) AbstractC7036b.f30146c.get(c8783qM18012F);
                C5005i c5005iM12422d = abstractC5006j != null ? abstractC5006j.m12422d() : null;
                if (c5005iM12422d == null) {
                    c5005iM12422d = AbstractC11327u0.m20574c(c8783qM18012F);
                }
                c1384s = new C1396w(c8783qM18012F, c5005iM12422d);
            } else {
                c1384s = new C1384s(C5005i.m12419q(abstractC8792t));
            }
            return new C1399x(c13228aM22702q.m22703r(), c1384s);
        }
        if (c8783q.m18033x(InterfaceC7769a.f32524a)) {
            return 32 == abstractC8786r.f36714a.length ? new C1395v1(c12918q.m22410r().f36714a) : new C1395v1(AbstractC8786r.m18027B(c12918q.m22411s()).f36714a);
        }
        if (c8783q.m18033x(InterfaceC7769a.f32525b)) {
            return 56 == abstractC8786r.f36714a.length ? new C1401x1(c12918q.m22410r().f36714a) : new C1401x1(AbstractC8786r.m18027B(c12918q.m22411s()).f36714a);
        }
        if (c8783q.m18033x(InterfaceC7769a.f32526c)) {
            return new C1405z(AbstractC8786r.m18027B(c12918q.m22411s()).f36714a);
        }
        if (c8783q.m18033x(InterfaceC7769a.f32527d)) {
            return new C1334b0(AbstractC8786r.m18027B(c12918q.m22411s()).f36714a);
        }
        HashMap map = AbstractC5993i.f26850f;
        if (map.containsKey(c8783q)) {
            AbstractC8792t abstractC8792tM20502b = m20502b((C8805x0) c12918q.m22410r(), 32);
            C1397w0 c1397w0 = (C1397w0) map.get(c8783q);
            C1403y0 c1403y0M13698a = abstractC8741c != null ? C5988d.m13698a(c1397w0, abstractC8741c) : null;
            if (abstractC8792tM20502b instanceof AbstractC8786r) {
                return new C1400x0(c1397w0, ((AbstractC8786r) abstractC8792tM20502b).f36714a, c1403y0M13698a);
            }
            if (!(abstractC8792tM20502b instanceof AbstractC8801w)) {
                throw new IllegalArgumentException(AbstractC0073a.m167s(new StringBuilder("invalid "), c1397w0.f5670b, " private key"));
            }
            AbstractC8801w abstractC8801w = (AbstractC8801w) abstractC8792tM20502b;
            byte[] bArr = AbstractC8786r.m18027B(abstractC8801w.mo18042F(0)).f36714a;
            byte[] bArr2 = AbstractC8786r.m18027B(abstractC8801w.mo18042F(1)).f36714a;
            C1400x0 c1400x0 = new C1400x0(c1397w0, bArr, c1403y0M13698a);
            if (AbstractC1064d.m2657r(c1400x0.getEncoded(), bArr2)) {
                return c1400x0;
            }
            throw new IllegalArgumentException(AbstractC0073a.m167s(new StringBuilder("inconsistent "), c1397w0.f5670b, " private key"));
        }
        if (c8783q.m18033x(InterfaceC8823a.f36811v) || c8783q.m18033x(InterfaceC8823a.f36812w) || c8783q.m18033x(InterfaceC8823a.f36813x) || c8783q.m18033x(InterfaceC8823a.f36814y) || c8783q.m18033x(InterfaceC8823a.f36815z) || c8783q.m18033x(InterfaceC8823a.f36787A) || c8783q.m18033x(InterfaceC8823a.f36788B) || c8783q.m18033x(InterfaceC8823a.f36789C)) {
            return new C1361k0((C1358j0) AbstractC5993i.f26848d.get(c8783q), AbstractC8786r.m18027B(c12918q.m22411s()).f36714a);
        }
        if (c8783q.m18033x(InterfaceC11575d.f44740R0) || c8783q.m18033x(InterfaceC11575d.f44742S0) || c8783q.m18033x(InterfaceC11575d.f44744T0)) {
            AbstractC8792t abstractC8792tM20502b2 = m20502b((C8805x0) c12918q.m22410r(), 64);
            C1332a1 c1332a1 = (C1332a1) AbstractC5993i.f26846b.get(c8783q);
            if (abstractC8741c != null) {
                try {
                    AbstractC8792t abstractC8792tM18030y = AbstractC8792t.m18030y(abstractC8741c.m17955E());
                    if (abstractC8792tM18030y instanceof AbstractC8801w) {
                        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8792tM18030y);
                        c1338c1 = new C1338c1(c1332a1, AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(0)).f36714a, AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(1)).f36714a);
                    } else {
                        c1338c1 = new C1338c1(c1332a1, AbstractC8786r.m18027B(abstractC8792tM18030y).f36714a);
                    }
                    c1338c2 = c1338c1;
                } catch (Exception unused) {
                    c1338c2 = new C1338c1(c1332a1, abstractC8741c.m17955E());
                }
            }
            if (abstractC8792tM20502b2 instanceof AbstractC8786r) {
                return new C1335b1(c1332a1, ((AbstractC8786r) abstractC8792tM20502b2).f36714a, c1338c2);
            }
            if (!(abstractC8792tM20502b2 instanceof AbstractC8801w)) {
                throw new IllegalArgumentException(AbstractC0073a.m167s(new StringBuilder("invalid "), c1332a1.f5472a, " private key"));
            }
            AbstractC8801w abstractC8801w2 = (AbstractC8801w) abstractC8792tM20502b2;
            byte[] bArr3 = AbstractC8786r.m18027B(abstractC8801w2.mo18042F(0)).f36714a;
            byte[] bArr4 = AbstractC8786r.m18027B(abstractC8801w2.mo18042F(1)).f36714a;
            C1335b1 c1335b1 = new C1335b1(c1332a1, bArr3, c1338c2);
            if (AbstractC1064d.m2657r(c1335b1.getEncoded(), bArr4)) {
                return c1335b1;
            }
            throw new IllegalArgumentException(AbstractC0073a.m167s(new StringBuilder("inconsistent "), c1332a1.f5472a, " private key"));
        }
        HashMap map2 = AbstractC5993i.f26852h;
        if (map2.containsKey(c8783q)) {
            C1380q1 c1380q1 = (C1380q1) map2.get(c8783q);
            AbstractC8786r abstractC8786rM22410r = c12918q.m22410r();
            int iM3053c = c1380q1.f5629b.m3053c() * 4;
            byte[] bArr5 = abstractC8786rM22410r.f36714a;
            if (bArr5.length != iM3053c) {
                if (!AbstractC5993i.m13708a(bArr5) && bArr5[0] == 4) {
                    abstractC8786rM18027B = AbstractC8786r.m18027B(bArr5);
                }
                if (abstractC8786rM18027B != null) {
                    abstractC8786rM22410r = AbstractC8786r.m18027B(abstractC8786rM18027B);
                }
            }
            return new C1386s1(c1380q1, abstractC8786rM22410r.f36714a);
        }
        if (c8783q.m18021I(InterfaceC8823a.f36794e)) {
            return new C1342e((C1339d) AbstractC5993i.f26854j.get(c8783q), AbstractC8786r.m18027B(c12918q.m22411s()).f36714a);
        }
        if (!c8783q.m18033x(InterfaceC9928a.f40644l) && !c8783q.m18033x(InterfaceC11602a.f44923f) && !c8783q.m18033x(InterfaceC11602a.f44922e)) {
            throw new RuntimeException("algorithm identifier in private key not recognised");
        }
        C9933f c9933fM19189q = C9933f.m19189q(interfaceC8753g);
        AbstractC8792t abstractC8792tMo2505f = interfaceC8753g.mo2505f();
        if ((abstractC8792tMo2505f instanceof AbstractC8801w) && (AbstractC8801w.m18046D(abstractC8792tMo2505f).size() == 2 || AbstractC8801w.m18046D(abstractC8792tMo2505f).size() == 3)) {
            C8783q c8783q2 = c9933fM19189q.f40668a;
            c1387t = new C1387t(new C1396w(c8783q2, AbstractC9929b.m19185d(c8783q2)), c8783q2, c9933fM19189q.f40669b, c9933fM19189q.f40670c);
            int length = abstractC8786r.f36714a.length;
            if (length == 32 || length == 64) {
                bigInteger = new BigInteger(1, AbstractC1064d.m2632T(c12918q.m22410r().f36714a));
            } else {
                AbstractC8792t abstractC8792tM22411s = c12918q.m22411s();
                if (abstractC8792tM22411s instanceof C8768l) {
                    bigIntegerM17999D = C8768l.m17994B(abstractC8792tM22411s).m17998C();
                } else {
                    bigInteger = new BigInteger(1, AbstractC1064d.m2632T(AbstractC8786r.m18027B(abstractC8792tM22411s).f36714a));
                }
            }
            bigIntegerM17999D = bigInteger;
        } else {
            AbstractC8792t abstractC8792t2 = C5003g.m12418q(interfaceC8753g).f23585a;
            if (abstractC8792t2 instanceof C8783q) {
                C8783q c8783qM18012F2 = C8783q.m18012F(abstractC8792t2);
                c1387t2 = new C1387t(new C1396w(c8783qM18012F2, AbstractC11327u0.m20574c(c8783qM18012F2)), c9933fM19189q.f40668a, c9933fM19189q.f40669b, c9933fM19189q.f40670c);
            } else if (!(abstractC8792t2 instanceof AbstractC8771m)) {
                c1387t2 = new C1387t(new C1396w(c8783q, C5005i.m12419q(abstractC8792t2)), c9933fM19189q.f40668a, c9933fM19189q.f40669b, c9933fM19189q.f40670c);
            }
            AbstractC8792t abstractC8792tM22411s2 = c12918q.m22411s();
            bigIntegerM17999D = abstractC8792tM22411s2 instanceof C8768l ? C8768l.m17994B(abstractC8792tM22411s2).m17999D() : C13228a.m22702q(abstractC8792tM22411s2).m22703r();
            c1387t = c1387t2;
        }
        return new C1399x(bigIntegerM17999D, new C1387t(c1387t, c9933fM19189q.f40668a, c9933fM19189q.f40669b, c9933fM19189q.f40670c));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX INFO: renamed from: b */
    public static AbstractC8792t m20502b(C8805x0 c8805x0, int i11) {
        Object objM18027B;
        byte[] bArr = c8805x0.f36714a;
        if (bArr.length == i11) {
            return c8805x0;
        }
        if (AbstractC5993i.m13708a(bArr)) {
            objM18027B = null;
        } else {
            byte b9 = bArr[0];
            if (b9 == 48) {
                objM18027B = AbstractC8801w.m18046D(bArr);
            } else if (b9 == 4) {
                objM18027B = AbstractC8786r.m18027B(bArr);
            } else if ((b9 & 255) == 128) {
                objM18027B = (AbstractC8786r) AbstractC8786r.f36712b.m2707Q0(AbstractC8808z.m18056F(bArr), false);
            } else {
                objM18027B = null;
            }
        }
        if (objM18027B instanceof AbstractC8786r) {
            return AbstractC8786r.m18027B(objM18027B);
        }
        return objM18027B instanceof AbstractC8801w ? AbstractC8801w.m18046D(objM18027B) : c8805x0;
    }
}
