package org.bouncycastle.jcajce.provider.asymmetric.p352dh;

import b50.AbstractC1062b;
import b50.AbstractC1064d;
import b50.AbstractC1068h;
import b50.AbstractC1071k;
import c10.C1357j;
import c10.C1366m;
import c20.C1492d;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import f00.C4469b;
import g00.C4998b;
import g00.C5000d;
import g00.InterfaceC5009m;
import g20.InterfaceC5041h;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import p004a3.AbstractC0073a;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8804x;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import p599yz.C12905d;
import p599yz.C12918q;
import p599yz.InterfaceC12916o;

/* JADX INFO: loaded from: classes2.dex */
public class BCDHPrivateKey implements DHPrivateKey, InterfaceC5041h {

    /* JADX INFO: renamed from: a */
    public BigInteger f32884a;

    /* JADX INFO: renamed from: b */
    public transient DHParameterSpec f32885b;

    /* JADX INFO: renamed from: c */
    public final transient C12918q f32886c;

    /* JADX INFO: renamed from: d */
    public transient PKCS12BagAttributeCarrierImpl f32887d = new PKCS12BagAttributeCarrierImpl();

    public BCDHPrivateKey(C12918q c12918q) {
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(c12918q.f47790b.f21997b);
        C8768l c8768l = (C8768l) c12918q.m22411s();
        C8783q c8783q = c12918q.f47790b.f21996a;
        this.f32886c = c12918q;
        this.f32884a = c8768l.m17999D();
        boolean zM18033x = c8783q.m18033x(InterfaceC12916o.f47758c1);
        int i11 = MOCRLang.GURMUKHI;
        if (!zM18033x) {
            if (!c8783q.m18033x(InterfaceC5009m.f23640t0)) {
                throw new IllegalArgumentException(AbstractC2834b.m8495l("unknown algorithm type: ", c8783q));
            }
            C4998b c4998bM12414q = C4998b.m12414q(abstractC8801wM18046D);
            C8768l c8768l2 = c4998bM12414q.f23571a;
            C8768l c8768l3 = c4998bM12414q.f23574d;
            C8768l c8768l4 = c4998bM12414q.f23572b;
            C8768l c8768l5 = c4998bM12414q.f23573c;
            this.f32885b = new C1492d(0, 0, c8768l2.m17998C(), c8768l5.m17998C(), c8768l4.m17998C(), c8768l3 == null ? null : c8768l3.m17998C());
            BigInteger bigIntegerM17998C = c4998bM12414q.f23571a.m17998C();
            c8768l4.m17998C();
            c8768l5.m17998C();
            if (c8768l3 != null) {
                c8768l3.m17998C();
            }
            if (160 >= bigIntegerM17998C.bitLength() && !AbstractC1068h.m2669c("org.bouncycastle.dh.allow_unsafe_p_value")) {
                throw new IllegalArgumentException("unsafe p value so small specific l required");
            }
            return;
        }
        C12905d c12905dM22397q = C12905d.m22397q(abstractC8801wM18046D);
        BigInteger bigIntegerM22398r = c12905dM22397q.m22398r();
        C8768l c8768l6 = c12905dM22397q.f47692b;
        C8768l c8768l7 = c12905dM22397q.f47691a;
        if (bigIntegerM22398r == null) {
            this.f32885b = new DHParameterSpec(c8768l7.m17998C(), c8768l6.m17998C());
            BigInteger bigIntegerM17998C2 = c8768l7.m17998C();
            c8768l6.m17998C();
            if (160 >= bigIntegerM17998C2.bitLength() && !AbstractC1068h.m2669c("org.bouncycastle.dh.allow_unsafe_p_value")) {
                throw new IllegalArgumentException("unsafe p value so small specific l required");
            }
            return;
        }
        this.f32885b = new DHParameterSpec(c8768l7.m17998C(), c8768l6.m17998C(), c12905dM22397q.m22398r().intValue());
        BigInteger bigIntegerM17998C3 = c8768l7.m17998C();
        c8768l6.m17998C();
        int iIntValue = c12905dM22397q.m22398r().intValue();
        if (iIntValue != 0 && iIntValue < 160) {
            i11 = iIntValue;
        }
        if (iIntValue != 0) {
            if (iIntValue >= bigIntegerM17998C3.bitLength()) {
                throw new IllegalArgumentException("when l value specified, it must be less than bitlength(p)");
            }
            if (iIntValue < i11) {
                throw new IllegalArgumentException("when l value specified, it may not be less than m value");
            }
        }
        if (i11 >= bigIntegerM17998C3.bitLength() && !AbstractC1068h.m2669c("org.bouncycastle.dh.allow_unsafe_p_value")) {
            throw new IllegalArgumentException("unsafe p value so small specific l required");
        }
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: c */
    public final InterfaceC8753g mo12515c(C8783q c8783q) {
        return this.f32887d.mo12515c(c8783q);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: d */
    public final void mo12516d(C8783q c8783q, InterfaceC8753g interfaceC8753g) {
        this.f32887d.mo12516d(c8783q, interfaceC8753g);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: e */
    public final Enumeration mo12517e() {
        return this.f32887d.f33319b.elements();
    }

    public final boolean equals(Object obj) {
        DHParameterSpec dHParameterSpec = this.f32885b;
        if (!(obj instanceof DHPrivateKey)) {
            return false;
        }
        DHPrivateKey dHPrivateKey = (DHPrivateKey) obj;
        int l11 = dHParameterSpec.getL();
        if (l11 <= 0) {
            l11 = dHParameterSpec.getP().bitLength();
        }
        int i11 = (l11 + 7) / 8;
        DHParameterSpec params = dHPrivateKey.getParams();
        int l12 = params.getL();
        return dHParameterSpec.getG().equals(dHPrivateKey.getParams().getG()) && dHParameterSpec.getP().equals(dHPrivateKey.getParams().getP()) && dHParameterSpec.getL() == dHPrivateKey.getParams().getL() && AbstractC1062b.m2603a(Math.max(i11, l12 > 0 ? (l12 + 7) / 8 : (params.getP().bitLength() + 7) / 8), this.f32884a, dHPrivateKey.getX());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "DH";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        C12918q c12918q;
        BigInteger bigInteger = this.f32884a;
        DHParameterSpec dHParameterSpec = this.f32885b;
        try {
            C12918q c12918q2 = this.f32886c;
            if (c12918q2 != null) {
                return c12918q2.m18007m("DER");
            }
            if (!(dHParameterSpec instanceof C1492d) || ((C1492d) dHParameterSpec).f6005a == null) {
                C8783q c8783q = InterfaceC12916o.f47758c1;
                BigInteger p3 = dHParameterSpec.getP();
                BigInteger g11 = dHParameterSpec.getG();
                int l11 = dHParameterSpec.getL();
                C8768l c8768l = new C8768l(p3);
                C8768l c8768l2 = new C8768l(g11);
                C8768l c8768lM17997K = l11 != 0 ? C8768l.m17997K(l11) : null;
                C8756h c8756h = new C8756h(3);
                c8756h.m17969a(c8768l);
                c8756h.m17969a(c8768l2);
                if ((c8768lM17997K == null ? null : c8768lM17997K.m17998C()) != null) {
                    c8756h.m17969a(c8768lM17997K);
                }
                C8737a1 c8737a1 = new C8737a1(c8756h);
                c8737a1.f36616c = -1;
                c12918q = new C12918q(new C4469b(c8783q, c8737a1), new C8768l(bigInteger), (AbstractC8804x) null, (byte[]) null);
            } else {
                C1357j c1357jM3339a = ((C1492d) dHParameterSpec).m3339a();
                C1366m c1366m = c1357jM3339a.f5540s;
                C5000d c5000d = c1366m != null ? new C5000d(AbstractC1064d.m2647h(c1366m.f5567a), c1366m.f5568b) : null;
                C8783q c8783q2 = InterfaceC5009m.f23640t0;
                BigInteger bigInteger2 = c1357jM3339a.f5535b;
                BigInteger bigInteger3 = c1357jM3339a.f5534a;
                BigInteger bigInteger4 = c1357jM3339a.f5536c;
                BigInteger bigInteger5 = c1357jM3339a.f5537d;
                if (bigInteger2 == null) {
                    throw new IllegalArgumentException("'p' cannot be null");
                }
                if (bigInteger3 == null) {
                    throw new IllegalArgumentException("'g' cannot be null");
                }
                if (bigInteger4 == null) {
                    throw new IllegalArgumentException("'q' cannot be null");
                }
                C8768l c8768l3 = new C8768l(bigInteger2);
                C8768l c8768l4 = new C8768l(bigInteger3);
                C8768l c8768l5 = new C8768l(bigInteger4);
                C8768l c8768l6 = bigInteger5 != null ? new C8768l(bigInteger5) : null;
                C8756h c8756h2 = new C8756h(5);
                c8756h2.m17969a(c8768l3);
                c8756h2.m17969a(c8768l4);
                c8756h2.m17969a(c8768l5);
                if (c8768l6 != null) {
                    c8756h2.m17969a(c8768l6);
                }
                if (c5000d != null) {
                    c8756h2.m17969a(c5000d);
                }
                C8737a1 c8737a2 = new C8737a1(c8756h2);
                c8737a2.f36616c = -1;
                c12918q = new C12918q(new C4469b(c8783q2, c8737a2), new C8768l(bigInteger), (AbstractC8804x) null, (byte[]) null);
            }
            return c12918q.m18007m("DER");
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    @Override // javax.crypto.interfaces.DHKey
    public final DHParameterSpec getParams() {
        return this.f32885b;
    }

    @Override // javax.crypto.interfaces.DHPrivateKey
    public final BigInteger getX() {
        return this.f32884a;
    }

    public final int hashCode() {
        DHParameterSpec dHParameterSpec = this.f32885b;
        return ((dHParameterSpec.getG().modPow(this.f32884a, dHParameterSpec.getP()).hashCode() ^ dHParameterSpec.getG().hashCode()) ^ dHParameterSpec.getP().hashCode()) ^ dHParameterSpec.getL();
    }

    public final String toString() {
        BigInteger bigInteger = this.f32884a;
        DHParameterSpec dHParameterSpec = this.f32885b;
        C1357j c1357j = new C1357j(0, dHParameterSpec.getP(), dHParameterSpec.getG());
        StringBuilder sb2 = new StringBuilder("DH Private Key [");
        String str = AbstractC1071k.f4808a;
        BigInteger bigIntegerModPow = c1357j.f5534a.modPow(bigInteger, c1357j.f5535b);
        AbstractC0073a.m146B(sb2, DHUtil.m16658a(bigIntegerModPow, c1357j), "]", str, "              Y: ");
        sb2.append(bigIntegerModPow.toString(16));
        sb2.append(str);
        return sb2.toString();
    }
}
