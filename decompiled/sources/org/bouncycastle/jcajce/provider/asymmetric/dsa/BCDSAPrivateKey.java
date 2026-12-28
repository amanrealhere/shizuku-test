package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import b50.AbstractC1062b;
import b50.AbstractC1071k;
import f00.C4469b;
import g00.InterfaceC5009m;
import g20.InterfaceC5041h;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPrivateKey;
import java.util.Enumeration;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;

/* JADX INFO: loaded from: classes2.dex */
public class BCDSAPrivateKey implements DSAPrivateKey, InterfaceC5041h {

    /* JADX INFO: renamed from: a */
    public BigInteger f32919a;

    /* JADX INFO: renamed from: b */
    public transient DSAParams f32920b;

    /* JADX INFO: renamed from: c */
    public transient PKCS12BagAttributeCarrierImpl f32921c;

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: c */
    public final InterfaceC8753g mo12515c(C8783q c8783q) {
        return this.f32921c.mo12515c(c8783q);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: d */
    public final void mo12516d(C8783q c8783q, InterfaceC8753g interfaceC8753g) {
        this.f32921c.mo12516d(c8783q, interfaceC8753g);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: e */
    public final Enumeration mo12517e() {
        return this.f32921c.f33319b.elements();
    }

    public final boolean equals(Object obj) {
        DSAParams dSAParams = this.f32920b;
        if (!(obj instanceof DSAPrivateKey)) {
            return false;
        }
        DSAPrivateKey dSAPrivateKey = (DSAPrivateKey) obj;
        return dSAParams.getG().equals(dSAPrivateKey.getParams().getG()) && dSAParams.getP().equals(dSAPrivateKey.getParams().getP()) && dSAParams.getQ().equals(dSAPrivateKey.getParams().getQ()) && AbstractC1062b.m2603a(Math.max((dSAParams.getQ().bitLength() + 7) / 8, (dSAPrivateKey.getParams().getQ().bitLength() + 7) / 8), this.f32919a, dSAPrivateKey.getX());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "DSA";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        C8783q c8783q = InterfaceC5009m.f23635o0;
        DSAParams dSAParams = this.f32920b;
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
        return KeyUtil.m16758a(new C4469b(c8783q, c8737a1), new C8768l(this.f32919a));
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    @Override // java.security.interfaces.DSAKey
    public final DSAParams getParams() {
        return this.f32920b;
    }

    @Override // java.security.interfaces.DSAPrivateKey
    public final BigInteger getX() {
        return this.f32919a;
    }

    public final int hashCode() {
        DSAParams dSAParams = this.f32920b;
        BigInteger bigInteger = this.f32919a;
        if (dSAParams == null) {
            return 0;
        }
        return ((dSAParams.getG().modPow(bigInteger, dSAParams.getP()).hashCode() ^ dSAParams.getG().hashCode()) ^ dSAParams.getP().hashCode()) ^ dSAParams.getQ().hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DSA Private Key [");
        String str = AbstractC1071k.f4808a;
        DSAParams dSAParams = this.f32920b;
        BigInteger bigIntegerModPow = dSAParams.getG().modPow(this.f32919a, dSAParams.getP());
        sb2.append(DSAUtil.m16664a(bigIntegerModPow, dSAParams));
        sb2.append("]");
        sb2.append(str);
        sb2.append("            Y: ");
        sb2.append(bigIntegerModPow.toString(16));
        sb2.append(str);
        return sb2.toString();
    }
}
