package org.bouncycastle.jcajce.provider.asymmetric.util;

import a00.AbstractC0004b;
import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.C1384s;
import g00.AbstractC5002f;
import g00.AbstractC5006j;
import g00.C5003g;
import g00.C5005i;
import g00.C5007k;
import h20.C5286c;
import h20.C5287d;
import h20.C5288e;
import j20.AbstractC5996a0;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import j20.C6003f;
import j20.C6004g;
import java.math.BigInteger;
import java.security.spec.ECField;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import m00.AbstractC7036b;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p410qz.AbstractC8771m;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8783q;
import p435rz.AbstractC9356a;
import p474u9.AbstractC10140h7;
import p522w9.AbstractC11327u0;
import p536wz.AbstractC11574c;
import p625zz.AbstractC13230c;
import q20.C8498d;
import q20.InterfaceC8495a;
import tz.AbstractC9929b;
import tz.C9933f;
import uz.AbstractC10490a;

/* JADX INFO: loaded from: classes2.dex */
public class EC5Util {

    public static class CustomCurves {

        /* JADX INFO: renamed from: a */
        public static final HashMap f33316a;

        static {
            HashMap map = new HashMap();
            Enumeration enumerationElements = AbstractC7036b.f30148e.elements();
            while (enumerationElements.hasMoreElements()) {
                String str = (String) enumerationElements.nextElement();
                C8783q c8783q = (C8783q) AbstractC5002f.f23582a.get(AbstractC1071k.m2677e(str));
                AbstractC5006j abstractC5006j = null;
                AbstractC5006j abstractC5006j2 = c8783q == null ? null : (AbstractC5006j) AbstractC5002f.f23583b.get(c8783q);
                if (abstractC5006j2 == null) {
                    C8783q c8783q2 = (C8783q) AbstractC13230c.f48518a.get(AbstractC1071k.m2677e(str));
                    abstractC5006j2 = c8783q2 == null ? null : (AbstractC5006j) AbstractC13230c.f48519b.get(c8783q2);
                }
                if (abstractC5006j2 == null) {
                    C8783q c8783q3 = (C8783q) AbstractC11574c.f44703a.get(AbstractC1071k.m2680h(str));
                    abstractC5006j2 = c8783q3 != null ? (AbstractC5006j) AbstractC13230c.f48519b.get(c8783q3) : null;
                }
                if (abstractC5006j2 == null) {
                    C8783q c8783q4 = (C8783q) AbstractC0004b.f5a.get(AbstractC1071k.m2677e(str));
                    abstractC5006j2 = c8783q4 == null ? null : (AbstractC5006j) AbstractC0004b.f6b.get(c8783q4);
                }
                if (abstractC5006j2 == null) {
                    C8783q c8783q5 = (C8783q) AbstractC9356a.f38381a.get(AbstractC1071k.m2677e(str));
                    abstractC5006j2 = c8783q5 == null ? null : (AbstractC5006j) AbstractC9356a.f38382b.get(c8783q5);
                }
                if (abstractC5006j2 == null) {
                    C8783q c8783qM19187f = AbstractC9929b.m19187f(str);
                    abstractC5006j2 = c8783qM19187f == null ? null : (AbstractC5006j) AbstractC9929b.f40659b.get(c8783qM19187f);
                }
                if (abstractC5006j2 == null) {
                    C8783q c8783q6 = (C8783q) AbstractC10490a.f41946a.get(AbstractC1071k.m2677e(str));
                    if (c8783q6 != null) {
                        abstractC5006j = (AbstractC5006j) AbstractC10490a.f41947b.get(c8783q6);
                    }
                } else {
                    abstractC5006j = abstractC5006j2;
                }
                if (abstractC5006j != null) {
                    AbstractC6005h abstractC6005hM12421c = abstractC5006j.m12421c();
                    if (AbstractC5996a0.m13720r(abstractC6005hM12421c.f26890a)) {
                        map.put(abstractC6005hM12421c, AbstractC7036b.m15242e(str).m12421c());
                    }
                }
            }
            AbstractC6005h abstractC6005hM12421c2 = AbstractC7036b.m15242e("Curve25519").m12421c();
            map.put(new C6004g(abstractC6005hM12421c2.f26890a.mo17609b(), abstractC6005hM12421c2.f26891b.mo13729L(), abstractC6005hM12421c2.f26892c.mo13729L(), abstractC6005hM12421c2.f26893d, abstractC6005hM12421c2.f26894e, true), abstractC6005hM12421c2);
            f33316a = map;
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC6005h m16730a(EllipticCurve ellipticCurve) {
        int i11;
        ECField field = ellipticCurve.getField();
        BigInteger a11 = ellipticCurve.getA();
        BigInteger b9 = ellipticCurve.getB();
        if (field instanceof ECFieldFp) {
            C6004g c6004g = new C6004g(((ECFieldFp) field).getP(), a11, b9, null, null, false);
            AbstractC6005h abstractC6005h = (AbstractC6005h) CustomCurves.f33316a.get(c6004g);
            return abstractC6005h != null ? abstractC6005h : c6004g;
        }
        ECFieldF2m eCFieldF2m = (ECFieldF2m) field;
        int m9 = eCFieldF2m.getM();
        int[] midTermsOfReductionPolynomial = eCFieldF2m.getMidTermsOfReductionPolynomial();
        int[] iArr = new int[3];
        if (midTermsOfReductionPolynomial.length == 1) {
            iArr[0] = midTermsOfReductionPolynomial[0];
        } else {
            if (midTermsOfReductionPolynomial.length != 3) {
                throw new IllegalArgumentException("Only Trinomials and pentanomials supported");
            }
            int i12 = midTermsOfReductionPolynomial[0];
            int i13 = midTermsOfReductionPolynomial[1];
            if (i12 >= i13 || i12 >= (i11 = midTermsOfReductionPolynomial[2])) {
                int i14 = midTermsOfReductionPolynomial[2];
                if (i13 < i14) {
                    iArr[0] = i13;
                    int i15 = midTermsOfReductionPolynomial[0];
                    if (i15 < i14) {
                        iArr[1] = i15;
                        iArr[2] = i14;
                    } else {
                        iArr[1] = i14;
                        iArr[2] = i15;
                    }
                } else {
                    iArr[0] = i14;
                    int i16 = midTermsOfReductionPolynomial[0];
                    if (i16 < i13) {
                        iArr[1] = i16;
                        iArr[2] = midTermsOfReductionPolynomial[1];
                    } else {
                        iArr[1] = i13;
                        iArr[2] = i16;
                    }
                }
            } else {
                iArr[0] = i12;
                if (i13 < i11) {
                    iArr[1] = i13;
                    iArr[2] = i11;
                } else {
                    iArr[1] = i11;
                    iArr[2] = midTermsOfReductionPolynomial[1];
                }
            }
        }
        return new C6003f(m9, iArr[0], iArr[1], iArr[2], a11, b9, null, null);
    }

    /* JADX INFO: renamed from: b */
    public static EllipticCurve m16731b(AbstractC6005h abstractC6005h) {
        ECField eCFieldF2m;
        InterfaceC8495a interfaceC8495a = abstractC6005h.f26890a;
        if (AbstractC5996a0.m13720r(interfaceC8495a)) {
            eCFieldF2m = new ECFieldFp(interfaceC8495a.mo17609b());
        } else {
            int[] iArr = ((C8498d) interfaceC8495a).f36015b.f36013a;
            int[] iArrM2648i = AbstractC1064d.m2648i(iArr);
            int[] iArrM2660u = AbstractC1064d.m2660u(1, iArrM2648i.length - 1, iArrM2648i);
            int length = iArrM2660u.length - 1;
            for (int i11 = 0; i11 < length; i11++) {
                int i12 = iArrM2660u[i11];
                iArrM2660u[i11] = iArrM2660u[length];
                iArrM2660u[length] = i12;
                length--;
            }
            eCFieldF2m = new ECFieldF2m(iArr[iArr.length - 1], iArrM2660u);
        }
        return new EllipticCurve(eCFieldF2m, abstractC6005h.f26891b.mo13729L(), abstractC6005h.f26892c.mo13729L(), null);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC6013p m16732c(AbstractC6005h abstractC6005h, ECPoint eCPoint) {
        return abstractC6005h.mo13747d(eCPoint.getAffineX(), eCPoint.getAffineY());
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC6013p m16733d(ECParameterSpec eCParameterSpec, ECPoint eCPoint) {
        return m16732c(m16730a(eCParameterSpec.getCurve()), eCPoint);
    }

    /* JADX INFO: renamed from: e */
    public static ECPoint m16734e(AbstractC6013p abstractC6013p) {
        AbstractC6013p abstractC6013pM13816p = abstractC6013p.m13816p();
        abstractC6013pM13816p.m13806b();
        return new ECPoint(abstractC6013pM13816p.f26912b.mo13729L(), abstractC6013pM13816p.m13808e().mo13729L());
    }

    /* JADX INFO: renamed from: f */
    public static C5288e m16735f(ECParameterSpec eCParameterSpec) {
        AbstractC6005h abstractC6005hM16730a = m16730a(eCParameterSpec.getCurve());
        AbstractC6013p abstractC6013pM16732c = m16732c(abstractC6005hM16730a, eCParameterSpec.getGenerator());
        BigInteger order = eCParameterSpec.getOrder();
        BigInteger bigIntegerValueOf = BigInteger.valueOf(eCParameterSpec.getCofactor());
        byte[] seed = eCParameterSpec.getCurve().getSeed();
        return eCParameterSpec instanceof C5287d ? new C5286c(((C5287d) eCParameterSpec).f24520a, abstractC6005hM16730a, abstractC6013pM16732c, order, bigIntegerValueOf, seed) : new C5288e(abstractC6005hM16730a, abstractC6013pM16732c, order, bigIntegerValueOf, seed);
    }

    /* JADX INFO: renamed from: g */
    public static ECParameterSpec m16736g(EllipticCurve ellipticCurve, C5288e c5288e) {
        ECPoint eCPointM16734e = m16734e(c5288e.f24523c);
        return c5288e instanceof C5286c ? new C5287d(((C5286c) c5288e).f24519f, ellipticCurve, eCPointM16734e, c5288e.f24524d, c5288e.f24525e) : new ECParameterSpec(ellipticCurve, eCPointM16734e, c5288e.f24524d, c5288e.f24525e.intValue());
    }

    /* JADX INFO: renamed from: h */
    public static ECParameterSpec m16737h(C5003g c5003g, AbstractC6005h abstractC6005h) {
        AbstractC8792t abstractC8792t = c5003g.f23585a;
        if (abstractC8792t instanceof C8783q) {
            C8783q c8783q = (C8783q) abstractC8792t;
            C5005i c5005iM16746f = ECUtil.m16746f(c8783q);
            if (c5005iM16746f == null) {
                Map mapMo16806a = BouncyCastleProvider.f33728c.mo16806a();
                if (!mapMo16806a.isEmpty()) {
                    c5005iM16746f = (C5005i) mapMo16806a.get(c8783q);
                }
            }
            c5005iM16746f.m12420r();
            return new C5287d(AbstractC11327u0.m20575d(c8783q), m16731b(abstractC6005h), m16734e(c5005iM16746f.f23592c.m12423q()), c5005iM16746f.f23593d, c5005iM16746f.f23594e);
        }
        if (abstractC8792t instanceof AbstractC8771m) {
            return null;
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8792t);
        if (abstractC8801wM18046D.size() <= 3) {
            C9933f c9933fM19189q = C9933f.m19189q(abstractC8801wM18046D);
            C5286c c5286cM19386a = AbstractC10140h7.m19386a(AbstractC9929b.m19186e(c9933fM19189q.f40668a));
            return new C5287d(AbstractC9929b.m19186e(c9933fM19189q.f40668a), m16731b(c5286cM19386a.f24521a), m16734e(c5286cM19386a.f24523c), c5286cM19386a.f24524d, c5286cM19386a.f24525e);
        }
        C5005i c5005iM12419q = C5005i.m12419q(abstractC8801wM18046D);
        c5005iM12419q.m12420r();
        BigInteger bigInteger = c5005iM12419q.f23593d;
        C5007k c5007k = c5005iM12419q.f23592c;
        BigInteger bigInteger2 = c5005iM12419q.f23594e;
        EllipticCurve ellipticCurveM16731b = m16731b(abstractC6005h);
        return bigInteger2 != null ? new ECParameterSpec(ellipticCurveM16731b, m16734e(c5007k.m12423q()), bigInteger, bigInteger2.intValue()) : new ECParameterSpec(ellipticCurveM16731b, m16734e(c5007k.m12423q()), bigInteger, 1);
    }

    /* JADX INFO: renamed from: i */
    public static ECParameterSpec m16738i(C5005i c5005i) {
        return new ECParameterSpec(m16731b(c5005i.f23591b.f23586a), m16734e(c5005i.f23592c.m12423q()), c5005i.f23593d, c5005i.f23594e.intValue());
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC6005h m16739j(ProviderConfiguration providerConfiguration, C5003g c5003g) {
        Set setMo16808c = providerConfiguration.mo16808c();
        AbstractC8792t abstractC8792t = c5003g.f23585a;
        if (!(abstractC8792t instanceof C8783q)) {
            if (abstractC8792t instanceof AbstractC8771m) {
                return providerConfiguration.mo16807b().f24521a;
            }
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8792t);
            if (setMo16808c.isEmpty()) {
                return abstractC8801wM18046D.size() > 3 ? C5005i.m12419q(abstractC8801wM18046D).f23591b.f23586a : AbstractC9929b.m19185d(C8783q.m18012F(abstractC8801wM18046D.mo18042F(0))).f23591b.f23586a;
            }
            throw new IllegalStateException("encoded parameters not acceptable");
        }
        C8783q c8783qM18012F = C8783q.m18012F(abstractC8792t);
        if (!setMo16808c.isEmpty() && !setMo16808c.contains(c8783qM18012F)) {
            throw new IllegalStateException("named curve not acceptable");
        }
        C5005i c5005iM16746f = ECUtil.m16746f(c8783qM18012F);
        if (c5005iM16746f == null) {
            c5005iM16746f = (C5005i) providerConfiguration.mo16806a().get(c8783qM18012F);
        }
        return c5005iM16746f.f23591b.f23586a;
    }

    /* JADX INFO: renamed from: k */
    public static C1384s m16740k(ProviderConfiguration providerConfiguration, ECParameterSpec eCParameterSpec) {
        if (eCParameterSpec != null) {
            return ECUtil.m16745e(providerConfiguration, m16735f(eCParameterSpec));
        }
        C5288e c5288eMo16807b = providerConfiguration.mo16807b();
        return new C1384s(c5288eMo16807b.f24521a, c5288eMo16807b.f24523c, c5288eMo16807b.f24524d, c5288eMo16807b.f24525e, c5288eMo16807b.f24522b);
    }
}
