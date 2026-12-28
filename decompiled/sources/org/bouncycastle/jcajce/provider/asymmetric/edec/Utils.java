package org.bouncycastle.jcajce.provider.asymmetric.edec;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.AbstractC1333b;
import c10.C1331a0;
import c10.C1337c0;
import c10.C1398w1;
import c10.C1404y1;
import c50.AbstractC1559c;
import l00.C6489h0;

/* JADX INFO: loaded from: classes2.dex */
class Utils {
    /* JADX INFO: renamed from: a */
    public static boolean m16702a(byte[] bArr, byte[] bArr2) {
        if (bArr2.length < bArr.length) {
            return !m16702a(bArr, bArr);
        }
        int i11 = 0;
        for (int i12 = 0; i12 != bArr.length; i12++) {
            i11 |= bArr[i12] ^ bArr2[i12];
        }
        return i11 == 0;
    }

    /* JADX INFO: renamed from: b */
    public static String m16703b(String str, String str2, AbstractC1333b abstractC1333b) {
        byte[] bArrM2647h;
        StringBuilder sb2 = new StringBuilder();
        String str3 = AbstractC1071k.f4808a;
        if (abstractC1333b instanceof C1404y1) {
            bArrM2647h = AbstractC1064d.m2647h(((C1404y1) abstractC1333b).f5687b);
        } else if (abstractC1333b instanceof C1337c0) {
            bArrM2647h = ((C1337c0) abstractC1333b).getEncoded();
        } else {
            bArrM2647h = abstractC1333b instanceof C1398w1 ? AbstractC1064d.m2647h(((C1398w1) abstractC1333b).f5672b) : ((C1331a0) abstractC1333b).getEncoded();
        }
        sb2.append(str2);
        sb2.append(" ");
        sb2.append(str);
        sb2.append(" [");
        C6489h0 c6489h0 = new C6489h0(256);
        c6489h0.m14448k(0, bArrM2647h.length, bArrM2647h);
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
        sb2.append(str3);
        sb2.append("    public data: ");
        sb2.append(AbstractC1559c.m3440e(0, bArrM2647h.length, bArrM2647h));
        sb2.append(str3);
        return sb2.toString();
    }
}
