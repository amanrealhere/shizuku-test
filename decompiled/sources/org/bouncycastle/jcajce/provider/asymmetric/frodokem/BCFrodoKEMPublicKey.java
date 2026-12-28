package org.bouncycastle.jcajce.provider.asymmetric.frodokem;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.C1358j0;
import c10.C1364l0;
import c20.C1494f;
import c50.AbstractC1559c;
import com.samsung.android.ocr.MOCRLang;
import j10.AbstractC5992h;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import l00.C6489h0;

/* JADX INFO: loaded from: classes2.dex */
public class BCFrodoKEMPublicKey implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C1364l0 f33134a;

    /* JADX INFO: renamed from: b */
    public transient String f33135b;

    public BCFrodoKEMPublicKey(C1364l0 c1364l0) {
        this.f33134a = c1364l0;
        this.f33135b = C1494f.m3340a(((C1358j0) c1364l0.f220b).f5549a).f6020a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCFrodoKEMPublicKey) {
            return Arrays.equals(getEncoded(), ((BCFrodoKEMPublicKey) obj).getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f33135b;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return AbstractC5992h.m13706a(this.f33134a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(getEncoded());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        String str = AbstractC1071k.f4808a;
        byte[] bArrM2647h = AbstractC1064d.m2647h(this.f33134a.f5564c);
        sb2.append(this.f33135b);
        sb2.append(" Public Key [");
        if (MOCRLang.GURMUKHI % 8 != 0) {
            throw new IllegalArgumentException("bitLength must be a multiple of 8");
        }
        C6489h0 c6489h0 = new C6489h0(256);
        c6489h0.m14448k(0, bArrM2647h.length, bArrM2647h);
        int i11 = MOCRLang.GURMUKHI / 8;
        byte[] bArr = new byte[i11];
        c6489h0.mo12729h(0, i11, bArr);
        StringBuilder sb3 = new StringBuilder();
        for (int i12 = 0; i12 != bArr.length; i12++) {
            if (i12 > 0) {
                sb3.append(":");
            }
            int i13 = (bArr[i12] >>> 4) & 15;
            char[] cArr = AbstractC1064d.f4804a;
            sb3.append(cArr[i13]);
            sb3.append(cArr[bArr[i12] & 15]);
        }
        sb2.append(sb3.toString());
        sb2.append("]");
        sb2.append(str);
        sb2.append("    public data: ");
        sb2.append(AbstractC1559c.m3440e(0, bArrM2647h.length, bArrM2647h));
        sb2.append(str);
        return sb2.toString();
    }
}
