package org.bouncycastle.jcajce.provider.asymmetric.mldsa;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.C1397w0;
import c10.C1400x0;
import c10.C1403y0;
import c20.C1503o;
import c50.AbstractC1559c;
import j10.AbstractC5987c;
import java.security.Key;
import java.security.PrivateKey;
import l00.C6489h0;
import p410qz.AbstractC8804x;
import z10.InterfaceC12962a;

/* JADX INFO: loaded from: classes2.dex */
public class BCMLDSAPrivateKey implements InterfaceC12962a, PrivateKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C1400x0 f33169a;

    /* JADX INFO: renamed from: b */
    public transient String f33170b;

    /* JADX INFO: renamed from: c */
    public transient byte[] f33171c;

    /* JADX INFO: renamed from: d */
    public transient AbstractC8804x f33172d;

    public BCMLDSAPrivateKey(C1400x0 c1400x0) {
        this.f33169a = c1400x0;
        this.f33170b = AbstractC1071k.m2680h(C1503o.m3347a(((C1397w0) c1400x0.f220b).f5670b).f6044a);
    }

    /* JADX INFO: renamed from: a */
    public final BCMLDSAPublicKey m16710a() {
        C1400x0 c1400x0 = this.f33169a;
        byte[] bArr = c1400x0.f5675L;
        C1403y0 c1403y0 = bArr == null ? null : new C1403y0((C1397w0) c1400x0.f220b, c1400x0.f5678c, bArr);
        if (c1403y0 == null) {
            return null;
        }
        return new BCMLDSAPublicKey(c1403y0);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCMLDSAPrivateKey) {
            return AbstractC1064d.m2657r(this.f33169a.getEncoded(), ((BCMLDSAPrivateKey) obj).f33169a.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f33170b;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        if (this.f33171c == null) {
            C1400x0 c1400x0 = this.f33169a;
            AbstractC8804x abstractC8804x = this.f33172d;
            if (!c1400x0.f5474a) {
                throw new IllegalArgumentException("public key found");
            }
            byte[] bArrM18007m = null;
            try {
                bArrM18007m = AbstractC5987c.m13697a(c1400x0, abstractC8804x).m18007m("DER");
            } catch (Exception unused) {
            }
            this.f33171c = bArrM18007m;
        }
        return AbstractC1064d.m2647h(this.f33171c);
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        BCMLDSAPublicKey bCMLDSAPublicKeyM16710a = m16710a();
        return bCMLDSAPublicKeyM16710a != null ? bCMLDSAPublicKeyM16710a.hashCode() : C1503o.m3347a(((C1397w0) this.f33169a.f220b).f5670b).hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        String str = AbstractC1071k.f4808a;
        C1400x0 c1400x0 = this.f33169a;
        byte[] bArrM2652m = AbstractC1064d.m2652m(c1400x0.f5678c, c1400x0.f5675L);
        sb2.append(this.f33170b);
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
