package org.bouncycastle.jcajce.provider.asymmetric.slhdsa;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.C1380q1;
import c10.C1383r1;
import c10.C1386s1;
import c10.C1389t1;
import c50.AbstractC1559c;
import j10.AbstractC5987c;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import l00.C6489h0;
import p410qz.AbstractC8804x;
import z10.InterfaceC12962a;

/* JADX INFO: loaded from: classes2.dex */
public class BCSLHDSAPrivateKey implements PrivateKey, Key, InterfaceC12962a {

    /* JADX INFO: renamed from: a */
    public transient C1386s1 f33282a;

    /* JADX INFO: renamed from: b */
    public transient AbstractC8804x f33283b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCSLHDSAPrivateKey) {
            return AbstractC1064d.m2657r(this.f33282a.getEncoded(), ((BCSLHDSAPrivateKey) obj).f33282a.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SLH-DSA-".concat(AbstractC1071k.m2680h(((C1380q1) this.f33282a.f220b).f5628a));
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC5987c.m13697a(this.f33282a, this.f33283b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        C1386s1 c1386s1 = this.f33282a;
        C1380q1 c1380q1 = (C1380q1) c1386s1.f220b;
        C1383r1 c1383r1 = c1386s1.f5649d;
        return new BCSLHDSAPublicKey(new C1389t1(c1380q1, AbstractC1064d.m2652m(c1383r1.f5638b, c1383r1.f5639c))).hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        String str = AbstractC1071k.f4808a;
        C1383r1 c1383r1 = this.f33282a.f5649d;
        byte[] bArrM2652m = AbstractC1064d.m2652m(c1383r1.f5638b, c1383r1.f5639c);
        sb2.append(getAlgorithm());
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
