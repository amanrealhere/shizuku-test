package org.bouncycastle.jcajce.provider.asymmetric.mlkem;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.C1332a1;
import c10.C1335b1;
import c10.C1338c1;
import c50.AbstractC1559c;
import j10.AbstractC5987c;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import l00.C6489h0;
import p410qz.AbstractC8804x;
import z10.InterfaceC12962a;

/* JADX INFO: loaded from: classes2.dex */
public class BCMLKEMPrivateKey implements InterfaceC12962a, PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C1335b1 f33190a;

    /* JADX INFO: renamed from: b */
    public transient String f33191b;

    /* JADX INFO: renamed from: c */
    public transient AbstractC8804x f33192c;

    /* JADX INFO: renamed from: d */
    public transient byte[] f33193d;

    public BCMLKEMPrivateKey(C1335b1 c1335b1) {
        this.f33190a = c1335b1;
        this.f33191b = AbstractC1071k.m2680h(((C1332a1) c1335b1.f220b).f5472a);
    }

    /* JADX INFO: renamed from: a */
    public final BCMLKEMPublicKey m16716a() {
        C1335b1 c1335b1 = this.f33190a;
        return new BCMLKEMPublicKey(new C1338c1((C1332a1) c1335b1.f220b, c1335b1.f5482f, c1335b1.f5483s));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCMLKEMPrivateKey) {
            return AbstractC1064d.m2657r(this.f33190a.getEncoded(), ((BCMLKEMPrivateKey) obj).f33190a.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f33191b;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            byte[] bArr = this.f33193d;
            return bArr != null ? bArr : AbstractC5987c.m13697a(this.f33190a, this.f33192c).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return m16716a().hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        String str = AbstractC1071k.f4808a;
        C1335b1 c1335b1 = this.f33190a;
        byte[] bArrM2652m = AbstractC1064d.m2652m(c1335b1.f5482f, c1335b1.f5483s);
        sb2.append(this.f33191b);
        sb2.append(" Private Key [");
        C6489h0 c6489h0 = new C6489h0(256);
        c6489h0.m14448k(0, bArrM2652m.length, bArrM2652m);
        byte[] bArr = new byte[20];
        c6489h0.mo12729h(0, 20, bArr);
        StringBuilder sb3 = new StringBuilder();
        for (int i11 = 0; i11 != 20; i11++) {
            if (i11 > 0) {
                sb3.append(":");
            }
            int i12 = (bArr[i11] >>> 4) & 15;
            char[] cArr = AbstractC1064d.f4804a;
            sb3.append(cArr[i12]);
            sb3.append(cArr[bArr[i11] & 15]);
        }
        sb2.append(sb3.toString());
        sb2.append("]");
        sb2.append(str);
        sb2.append("    public data: ");
        sb2.append(AbstractC1559c.m3440e(0, bArrM2652m.length, bArrM2652m));
        sb2.append(str);
        return sb2.toString();
    }
}
