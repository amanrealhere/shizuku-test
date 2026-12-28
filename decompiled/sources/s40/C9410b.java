package s40;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c50.AbstractC1559c;
import com.samsung.android.ocr.MOCRLang;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import l00.C6489h0;
import p578y9.AbstractC12583q0;
import q00.AbstractC8471a;
import t30.C9714c;

/* JADX INFO: renamed from: s40.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C9410b implements PublicKey, Key {

    /* JADX INFO: renamed from: a */
    public transient C9714c f38768a;

    /* JADX INFO: renamed from: b */
    public transient String f38769b;

    /* JADX INFO: renamed from: c */
    public transient byte[] f38770c;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C9410b) {
            return Arrays.equals(AbstractC1064d.m2647h(this.f38768a.f40099c), AbstractC1064d.m2647h(((C9410b) obj).f38768a.f40099c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f38769b;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        if (this.f38770c == null) {
            try {
                this.f38770c = AbstractC12583q0.m22121a(this.f38768a).getEncoded();
            } catch (IOException unused) {
                return null;
            }
        }
        return AbstractC1064d.m2647h(this.f38770c);
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return AbstractC1064d.m2664y(AbstractC1064d.m2647h(this.f38768a.f40099c));
    }

    public final String toString() {
        byte[] bArrM2647h = AbstractC1064d.m2647h(this.f38768a.f40099c);
        int iMin = Math.min(16, bArrM2647h.length);
        StringBuilder sb2 = new StringBuilder();
        String str = AbstractC1071k.f4808a;
        sb2.append(this.f38769b);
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
        sb2.append("] (");
        AbstractC8471a.m17561v(sb2, bArrM2647h.length, " bytes)", str, "    public data: ");
        sb2.append(AbstractC1559c.m3440e(0, iMin, bArrM2647h));
        if (bArrM2647h.length > iMin) {
            sb2.append("...");
        }
        sb2.append(str);
        return sb2.toString();
    }
}
