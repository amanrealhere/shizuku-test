package org.bouncycastle.jcajce.provider.asymmetric.p352dh;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.C1357j;
import c10.C1363l;
import c10.C1366m;
import c20.C1492d;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import f00.C4469b;
import f00.C4478f0;
import g00.C4998b;
import g00.C5000d;
import g00.InterfaceC5009m;
import java.io.IOException;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import p004a3.AbstractC0073a;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8783q;
import p599yz.C12905d;
import p599yz.InterfaceC12916o;

/* JADX INFO: loaded from: classes2.dex */
public class BCDHPublicKey implements DHPublicKey {

    /* JADX INFO: renamed from: a */
    public BigInteger f32888a;

    /* JADX INFO: renamed from: b */
    public transient C1363l f32889b;

    /* JADX INFO: renamed from: c */
    public transient DHParameterSpec f32890c;

    /* JADX INFO: renamed from: d */
    public final transient C4478f0 f32891d;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x005e, code lost:
    
        if (p410qz.C8768l.m17994B(r3.mo18042F(2)).m17999D().compareTo(java.math.BigInteger.valueOf(p410qz.C8768l.m17994B(r3.mo18042F(0)).m17999D().bitLength())) > 0) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BCDHPublicKey(C4478f0 c4478f0) {
        this.f32891d = c4478f0;
        try {
            AbstractC8792t abstractC8792tM11896r = c4478f0.m11896r();
            C4469b c4469b = c4478f0.f22022a;
            BigInteger bigIntegerM17999D = ((C8768l) abstractC8792tM11896r).m17999D();
            this.f32888a = bigIntegerM17999D;
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(c4469b.f21997b);
            C8783q c8783q = c4469b.f21996a;
            if (!c8783q.m18033x(InterfaceC12916o.f47758c1) && abstractC8801wM18046D.size() != 2) {
                if (abstractC8801wM18046D.size() <= 3) {
                }
                if (!c8783q.m18033x(InterfaceC5009m.f23640t0)) {
                    throw new IllegalArgumentException(AbstractC2834b.m8495l("unknown algorithm type: ", c8783q));
                }
                C4998b c4998bM12414q = C4998b.m12414q(abstractC8801wM18046D);
                C5000d c5000d = c4998bM12414q.f23575e;
                C8768l c8768l = c4998bM12414q.f23574d;
                C8768l c8768l2 = c4998bM12414q.f23573c;
                C8768l c8768l3 = c4998bM12414q.f23572b;
                C8768l c8768l4 = c4998bM12414q.f23571a;
                if (c5000d != null) {
                    this.f32889b = new C1363l(bigIntegerM17999D, new C1357j(c8768l4.m17998C(), c8768l3.m17998C(), c8768l2.m17998C(), MOCRLang.GURMUKHI, 0, c8768l != null ? c8768l.m17998C() : null, new C1366m(c5000d.f23579a.m17954C(), c5000d.f23580b.m17998C().intValue())));
                } else {
                    this.f32889b = new C1363l(bigIntegerM17999D, new C1357j(c8768l4.m17998C(), c8768l3.m17998C(), c8768l2.m17998C(), MOCRLang.GURMUKHI, 0, c8768l != null ? c8768l.m17998C() : null, null));
                }
                this.f32890c = new C1492d(this.f32889b.f5531b);
                return;
            }
            C12905d c12905dM22397q = C12905d.m22397q(abstractC8801wM18046D);
            BigInteger bigIntegerM22398r = c12905dM22397q.m22398r();
            C8768l c8768l5 = c12905dM22397q.f47692b;
            C8768l c8768l6 = c12905dM22397q.f47691a;
            if (bigIntegerM22398r != null) {
                DHParameterSpec dHParameterSpec = new DHParameterSpec(c8768l6.m17998C(), c8768l5.m17998C(), c12905dM22397q.m22398r().intValue());
                this.f32890c = dHParameterSpec;
                this.f32889b = new C1363l(bigIntegerM17999D, new C1357j(dHParameterSpec.getL(), dHParameterSpec.getP(), dHParameterSpec.getG()));
            } else {
                DHParameterSpec dHParameterSpec2 = new DHParameterSpec(c8768l6.m17998C(), c8768l5.m17998C());
                this.f32890c = dHParameterSpec2;
                this.f32889b = new C1363l(bigIntegerM17999D, new C1357j(0, dHParameterSpec2.getP(), dHParameterSpec2.getG()));
            }
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DH public key");
        }
    }

    public final boolean equals(Object obj) {
        DHParameterSpec dHParameterSpec = this.f32890c;
        if (!(obj instanceof DHPublicKey)) {
            return false;
        }
        DHPublicKey dHPublicKey = (DHPublicKey) obj;
        return this.f32888a.equals(dHPublicKey.getY()) && dHParameterSpec.getG().equals(dHPublicKey.getParams().getG()) && dHParameterSpec.getP().equals(dHPublicKey.getParams().getP()) && dHParameterSpec.getL() == dHPublicKey.getParams().getL();
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "DH";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        BigInteger bigInteger = this.f32888a;
        DHParameterSpec dHParameterSpec = this.f32890c;
        C4478f0 c4478f0 = this.f32891d;
        if (c4478f0 != null) {
            return KeyUtil.m16760c(c4478f0);
        }
        if (dHParameterSpec instanceof C1492d) {
            C1492d c1492d = (C1492d) dHParameterSpec;
            if (c1492d.f6005a != null) {
                C1357j c1357jM3339a = c1492d.m3339a();
                C1366m c1366m = c1357jM3339a.f5540s;
                C5000d c5000d = c1366m != null ? new C5000d(AbstractC1064d.m2647h(c1366m.f5567a), c1366m.f5568b) : null;
                C8783q c8783q = InterfaceC5009m.f23640t0;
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
                C8768l c8768l = new C8768l(bigInteger2);
                C8768l c8768l2 = new C8768l(bigInteger3);
                C8768l c8768l3 = new C8768l(bigInteger4);
                C8768l c8768l4 = bigInteger5 != null ? new C8768l(bigInteger5) : null;
                C8756h c8756h = new C8756h(5);
                c8756h.m17969a(c8768l);
                c8756h.m17969a(c8768l2);
                c8756h.m17969a(c8768l3);
                if (c8768l4 != null) {
                    c8756h.m17969a(c8768l4);
                }
                if (c5000d != null) {
                    c8756h.m17969a(c5000d);
                }
                C8737a1 c8737a1 = new C8737a1(c8756h);
                c8737a1.f36616c = -1;
                return KeyUtil.m16759b(new C4469b(c8783q, c8737a1), new C8768l(bigInteger));
            }
        }
        C8783q c8783q2 = InterfaceC12916o.f47758c1;
        BigInteger p3 = dHParameterSpec.getP();
        BigInteger g11 = dHParameterSpec.getG();
        int l11 = dHParameterSpec.getL();
        C8768l c8768l5 = new C8768l(p3);
        C8768l c8768l6 = new C8768l(g11);
        C8768l c8768lM17997K = l11 != 0 ? C8768l.m17997K(l11) : null;
        C8756h c8756h2 = new C8756h(3);
        c8756h2.m17969a(c8768l5);
        c8756h2.m17969a(c8768l6);
        if ((c8768lM17997K != null ? c8768lM17997K.m17998C() : null) != null) {
            c8756h2.m17969a(c8768lM17997K);
        }
        C8737a1 c8737a2 = new C8737a1(c8756h2);
        c8737a2.f36616c = -1;
        return KeyUtil.m16759b(new C4469b(c8783q2, c8737a2), new C8768l(bigInteger));
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    @Override // javax.crypto.interfaces.DHKey
    public final DHParameterSpec getParams() {
        return this.f32890c;
    }

    @Override // javax.crypto.interfaces.DHPublicKey
    public final BigInteger getY() {
        return this.f32888a;
    }

    public final int hashCode() {
        int iHashCode = this.f32888a.hashCode();
        DHParameterSpec dHParameterSpec = this.f32890c;
        return dHParameterSpec.getL() ^ ((iHashCode ^ dHParameterSpec.getG().hashCode()) ^ dHParameterSpec.getP().hashCode());
    }

    public final String toString() {
        BigInteger bigInteger = this.f32888a;
        DHParameterSpec dHParameterSpec = this.f32890c;
        C1357j c1357j = new C1357j(0, dHParameterSpec.getP(), dHParameterSpec.getG());
        StringBuilder sb2 = new StringBuilder("DH Public Key [");
        String str = AbstractC1071k.f4808a;
        AbstractC0073a.m146B(sb2, DHUtil.m16658a(bigInteger, c1357j), "]", str, "             Y: ");
        sb2.append(bigInteger.toString(16));
        sb2.append(str);
        return sb2.toString();
    }

    public BCDHPublicKey(DHPublicKeySpec dHPublicKeySpec) {
        BigInteger y6 = dHPublicKeySpec.getY();
        this.f32888a = y6;
        this.f32890c = new DHParameterSpec(dHPublicKeySpec.getP(), dHPublicKeySpec.getG());
        this.f32889b = new C1363l(y6, new C1357j(0, dHPublicKeySpec.getP(), dHPublicKeySpec.getG()));
    }
}
