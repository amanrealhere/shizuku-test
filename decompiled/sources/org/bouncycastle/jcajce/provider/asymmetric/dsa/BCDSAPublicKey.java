package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import b50.AbstractC1071k;
import c10.C1378q;
import f00.C4469b;
import f00.C4478f0;
import f00.C4487k;
import g00.InterfaceC5009m;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAParameterSpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import p410qz.AbstractC8792t;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.C8799v0;
import p410qz.InterfaceC8753g;

/* JADX INFO: loaded from: classes2.dex */
public class BCDSAPublicKey implements DSAPublicKey {

    /* JADX INFO: renamed from: a */
    public BigInteger f32922a;

    /* JADX INFO: renamed from: b */
    public transient C1378q f32923b;

    /* JADX INFO: renamed from: c */
    public transient DSAParams f32924c;

    static {
        BigInteger.valueOf(0L);
    }

    public BCDSAPublicKey(C4478f0 c4478f0) {
        try {
            AbstractC8792t abstractC8792tM11896r = c4478f0.m11896r();
            C4469b c4469b = c4478f0.f22022a;
            BigInteger bigIntegerM17999D = ((C8768l) abstractC8792tM11896r).m17999D();
            this.f32922a = bigIntegerM17999D;
            InterfaceC8753g interfaceC8753g = c4469b.f21997b;
            if (interfaceC8753g == null || C8799v0.f36735b.m18033x(interfaceC8753g.mo2505f())) {
                this.f32924c = null;
            } else {
                C4487k c4487kM11903q = C4487k.m11903q(c4469b.f21997b);
                this.f32924c = new DSAParameterSpec(c4487kM11903q.f22048a.m17998C(), c4487kM11903q.f22049b.m17998C(), c4487kM11903q.f22050c.m17998C());
            }
            this.f32923b = new C1378q(bigIntegerM17999D, DSAUtil.m16665b(this.f32924c));
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DSA public key");
        }
    }

    public final boolean equals(Object obj) {
        BigInteger bigInteger = this.f32922a;
        DSAParams dSAParams = this.f32924c;
        if (!(obj instanceof DSAPublicKey)) {
            return false;
        }
        DSAPublicKey dSAPublicKey = (DSAPublicKey) obj;
        if (dSAParams != null) {
            return bigInteger.equals(dSAPublicKey.getY()) && dSAPublicKey.getParams() != null && dSAParams.getG().equals(dSAPublicKey.getParams().getG()) && dSAParams.getP().equals(dSAPublicKey.getParams().getP()) && dSAParams.getQ().equals(dSAPublicKey.getParams().getQ());
        }
        return bigInteger.equals(dSAPublicKey.getY()) && dSAPublicKey.getParams() == null;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "DSA";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        BigInteger bigInteger = this.f32922a;
        DSAParams dSAParams = this.f32924c;
        if (dSAParams == null) {
            return KeyUtil.m16759b(new C4469b(InterfaceC5009m.f23635o0), new C8768l(bigInteger));
        }
        C8783q c8783q = InterfaceC5009m.f23635o0;
        BigInteger p3 = dSAParams.getP();
        BigInteger q5 = dSAParams.getQ();
        BigInteger g11 = dSAParams.getG();
        C8768l c8768l = new C8768l(p3);
        C8768l c8768l2 = new C8768l(q5);
        C8768l c8768l3 = new C8768l(g11);
        C8756h c8756h = new C8756h(3);
        c8756h.m17969a(c8768l);
        c8756h.m17969a(c8768l2);
        c8756h.m17969a(c8768l3);
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return KeyUtil.m16759b(new C4469b(c8783q, c8737a1), new C8768l(bigInteger));
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    @Override // java.security.interfaces.DSAKey
    public final DSAParams getParams() {
        return this.f32924c;
    }

    @Override // java.security.interfaces.DSAPublicKey
    public final BigInteger getY() {
        return this.f32922a;
    }

    public final int hashCode() {
        BigInteger bigInteger = this.f32922a;
        DSAParams dSAParams = this.f32924c;
        if (dSAParams == null) {
            return bigInteger.hashCode();
        }
        return dSAParams.getQ().hashCode() ^ ((bigInteger.hashCode() ^ dSAParams.getG().hashCode()) ^ dSAParams.getP().hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DSA Public Key [");
        String str = AbstractC1071k.f4808a;
        BigInteger bigInteger = this.f32922a;
        sb2.append(DSAUtil.m16664a(bigInteger, this.f32924c));
        sb2.append("]");
        sb2.append(str);
        sb2.append("            Y: ");
        sb2.append(bigInteger.toString(16));
        sb2.append(str);
        return sb2.toString();
    }

    public BCDSAPublicKey(DSAPublicKey dSAPublicKey) {
        BigInteger y6 = dSAPublicKey.getY();
        this.f32922a = y6;
        DSAParams params = dSAPublicKey.getParams();
        this.f32924c = params;
        this.f32923b = new C1378q(y6, DSAUtil.m16665b(params));
    }
}
