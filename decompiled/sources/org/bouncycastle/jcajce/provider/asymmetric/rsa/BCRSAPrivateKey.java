package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import b50.AbstractC1062b;
import b50.AbstractC1071k;
import c10.C1368m1;
import c10.C1371n1;
import f00.C4469b;
import g20.InterfaceC5041h;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateKey;
import java.util.Enumeration;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import p599yz.C12921t;
import p599yz.InterfaceC12916o;
import z10.InterfaceC12962a;

/* JADX INFO: loaded from: classes2.dex */
public class BCRSAPrivateKey implements RSAPrivateKey, InterfaceC5041h, InterfaceC12962a {

    /* JADX INFO: renamed from: f */
    public static final BigInteger f33222f = BigInteger.valueOf(0);

    /* JADX INFO: renamed from: a */
    public BigInteger f33223a;

    /* JADX INFO: renamed from: b */
    public BigInteger f33224b;

    /* JADX INFO: renamed from: c */
    public transient C4469b f33225c;

    /* JADX INFO: renamed from: d */
    public transient C1368m1 f33226d;

    /* JADX INFO: renamed from: e */
    public transient PKCS12BagAttributeCarrierImpl f33227e;

    public BCRSAPrivateKey(C1371n1 c1371n1) {
        C4469b c4469b = BCRSAPublicKey.f33228e;
        try {
            c4469b.getEncoded();
        } catch (IOException unused) {
        }
        this.f33225c = c4469b;
        this.f33227e = new PKCS12BagAttributeCarrierImpl();
        this.f33223a = c1371n1.f5571b;
        this.f33224b = c1371n1.f5572c;
        this.f33226d = c1371n1;
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: c */
    public final InterfaceC8753g mo12515c(C8783q c8783q) {
        return this.f33227e.mo12515c(c8783q);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: d */
    public final void mo12516d(C8783q c8783q, InterfaceC8753g interfaceC8753g) {
        this.f33227e.mo12516d(c8783q, interfaceC8753g);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: e */
    public final Enumeration mo12517e() {
        return this.f33227e.f33319b.elements();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RSAPrivateKey)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        RSAPrivateKey rSAPrivateKey = (RSAPrivateKey) obj;
        return this.f33223a.equals(rSAPrivateKey.getModulus()) && AbstractC1062b.m2603a(Math.max((this.f33223a.bitLength() + 7) / 8, (rSAPrivateKey.getModulus().bitLength() + 7) / 8), this.f33224b, rSAPrivateKey.getPrivateExponent());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f33225c.f21996a.m18033x(InterfaceC12916o.f47745V0) ? "RSASSA-PSS" : "RSA";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        C4469b c4469b = this.f33225c;
        BigInteger bigInteger = this.f33223a;
        BigInteger bigInteger2 = f33222f;
        return KeyUtil.m16758a(c4469b, new C12921t(bigInteger, bigInteger2, this.f33224b, bigInteger2, bigInteger2, bigInteger2, bigInteger2, bigInteger2));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // java.security.interfaces.RSAKey
    public final BigInteger getModulus() {
        return this.f33223a;
    }

    @Override // java.security.interfaces.RSAPrivateKey
    public final BigInteger getPrivateExponent() {
        return this.f33224b;
    }

    public int hashCode() {
        return this.f33223a.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RSA Private Key [");
        String str = AbstractC1071k.f4808a;
        sb2.append(RSAUtil.m16722b(this.f33223a));
        sb2.append("],[]");
        sb2.append(str);
        sb2.append("            modulus: ");
        sb2.append(this.f33223a.toString(16));
        sb2.append(str);
        return sb2.toString();
    }

    public BCRSAPrivateKey(C4469b c4469b, C1368m1 c1368m1) {
        C4469b c4469b2 = BCRSAPublicKey.f33228e;
        try {
            c4469b2.getEncoded();
        } catch (IOException unused) {
        }
        this.f33225c = c4469b2;
        this.f33227e = new PKCS12BagAttributeCarrierImpl();
        this.f33225c = c4469b;
        try {
            c4469b.getEncoded();
        } catch (IOException unused2) {
        }
        this.f33223a = c1368m1.f5571b;
        this.f33224b = c1368m1.f5572c;
        this.f33226d = c1368m1;
    }
}
