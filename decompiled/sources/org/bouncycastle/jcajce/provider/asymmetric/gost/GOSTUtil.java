package org.bouncycastle.jcajce.provider.asymmetric.gost;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.C1370n0;
import com.samsung.android.ocr.MOCRLang;
import java.math.BigInteger;
import l00.C6489h0;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
class GOSTUtil {
    /* JADX INFO: renamed from: a */
    public static String m16707a(BigInteger bigInteger, C1370n0 c1370n0) {
        byte[] bArrM2653n = AbstractC1064d.m2653n(bigInteger.toByteArray(), c1370n0.f5574a.toByteArray(), c1370n0.f5576c.toByteArray());
        if (MOCRLang.GURMUKHI % 8 != 0) {
            throw new IllegalArgumentException("bitLength must be a multiple of 8");
        }
        C6489h0 c6489h0 = new C6489h0(256);
        c6489h0.m14448k(0, bArrM2653n.length, bArrM2653n);
        int i11 = MOCRLang.GURMUKHI / 8;
        byte[] bArr = new byte[i11];
        c6489h0.mo12729h(0, i11, bArr);
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 != bArr.length; i12++) {
            if (i12 > 0) {
                sb2.append(":");
            }
            int i13 = (bArr[i12] >>> 4) & 15;
            char[] cArr = AbstractC1064d.f4804a;
            sb2.append(cArr[i13]);
            sb2.append(cArr[bArr[i12] & 15]);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m16708b(BigInteger bigInteger, C1370n0 c1370n0) {
        StringBuilder sb2 = new StringBuilder("GOST3410 Private Key [");
        String str = AbstractC1071k.f4808a;
        BigInteger bigIntegerModPow = c1370n0.f5576c.modPow(bigInteger, c1370n0.f5574a);
        AbstractC0073a.m146B(sb2, m16707a(bigIntegerModPow, c1370n0), "]", str, "                  Y: ");
        sb2.append(bigIntegerModPow.toString(16));
        sb2.append(str);
        return sb2.toString();
    }
}
