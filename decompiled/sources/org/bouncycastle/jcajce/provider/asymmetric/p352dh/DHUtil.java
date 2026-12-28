package org.bouncycastle.jcajce.provider.asymmetric.p352dh;

import b50.AbstractC1064d;
import c10.C1357j;
import java.math.BigInteger;
import l00.C6489h0;

/* JADX INFO: loaded from: classes2.dex */
class DHUtil {
    /* JADX INFO: renamed from: a */
    public static String m16658a(BigInteger bigInteger, C1357j c1357j) {
        byte[] bArrM2653n = AbstractC1064d.m2653n(bigInteger.toByteArray(), c1357j.f5535b.toByteArray(), c1357j.f5534a.toByteArray());
        C6489h0 c6489h0 = new C6489h0(256);
        c6489h0.m14448k(0, bArrM2653n.length, bArrM2653n);
        byte[] bArr = new byte[20];
        c6489h0.mo12729h(0, 20, bArr);
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 != 20; i11++) {
            if (i11 > 0) {
                sb2.append(":");
            }
            int i12 = (bArr[i11] >>> 4) & 15;
            char[] cArr = AbstractC1064d.f4804a;
            sb2.append(cArr[i12]);
            sb2.append(cArr[bArr[i11] & 15]);
        }
        return sb2.toString();
    }
}
