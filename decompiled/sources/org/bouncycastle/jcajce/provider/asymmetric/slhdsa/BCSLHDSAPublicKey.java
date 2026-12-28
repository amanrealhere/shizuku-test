package org.bouncycastle.jcajce.provider.asymmetric.slhdsa;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.C1380q1;
import c10.C1389t1;
import c50.AbstractC1559c;
import j10.AbstractC5992h;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import l00.C6489h0;
import z10.InterfaceC12962a;

/* JADX INFO: loaded from: classes2.dex */
public class BCSLHDSAPublicKey implements InterfaceC12962a, PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C1389t1 f33284a;

    public BCSLHDSAPublicKey(C1389t1 c1389t1) {
        this.f33284a = c1389t1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BCSLHDSAPublicKey)) {
            return false;
        }
        C1389t1 c1389t1 = this.f33284a;
        byte[] bArrM2652m = AbstractC1064d.m2652m(c1389t1.f5654c, c1389t1.f5655d);
        C1389t1 c1389t2 = ((BCSLHDSAPublicKey) obj).f33284a;
        return Arrays.equals(bArrM2652m, AbstractC1064d.m2652m(c1389t2.f5654c, c1389t2.f5655d));
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SLH-DSA-".concat(AbstractC1071k.m2680h(((C1380q1) this.f33284a.f220b).f5628a));
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC5992h.m13706a(this.f33284a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        C1389t1 c1389t1 = this.f33284a;
        return AbstractC1064d.m2664y(AbstractC1064d.m2652m(c1389t1.f5654c, c1389t1.f5655d));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        String str = AbstractC1071k.f4808a;
        C1389t1 c1389t1 = this.f33284a;
        byte[] bArrM2652m = AbstractC1064d.m2652m(c1389t1.f5654c, c1389t1.f5655d);
        sb2.append(getAlgorithm());
        sb2.append(" Public Key [");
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
