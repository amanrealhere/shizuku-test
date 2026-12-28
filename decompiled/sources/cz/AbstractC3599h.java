package cz;

import kotlin.jvm.internal.AbstractC6405j;
import md.C7247b;
import p004a3.AbstractC0073a;
import p227iz.C5909j;
import p535wy.AbstractC11571b;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: cz.h */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3599h {

    /* JADX INFO: renamed from: a */
    public static final C5909j f19473a;

    /* JADX INFO: renamed from: b */
    public static final String[] f19474b;

    /* JADX INFO: renamed from: c */
    public static final String[] f19475c;

    /* JADX INFO: renamed from: d */
    public static final String[] f19476d;

    static {
        C5909j c5909j = C5909j.f26513d;
        f19473a = C7247b.m15586B("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        f19474b = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        f19475c = new String[64];
        String[] strArr = new String[256];
        for (int i11 = 0; i11 < 256; i11++) {
            String binaryString = Integer.toBinaryString(i11);
            AbstractC6405j.m14277e(binaryString, "toBinaryString(it)");
            strArr[i11] = AbstractC12172v.m21692m(AbstractC11571b.m20829i("%8s", binaryString), ' ', '0');
        }
        f19476d = strArr;
        String[] strArr2 = f19475c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i12 = iArr[0];
        strArr2[i12 | 8] = AbstractC0073a.m167s(new StringBuilder(), strArr2[i12], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i13 = 0; i13 < 3; i13++) {
            int i14 = iArr2[i13];
            int i15 = iArr[0];
            String[] strArr3 = f19475c;
            int i16 = i15 | i14;
            strArr3[i16] = strArr3[i15] + '|' + strArr3[i14];
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strArr3[i15]);
            sb2.append('|');
            strArr3[i16 | 8] = AbstractC0073a.m167s(sb2, strArr3[i14], "|PADDED");
        }
        int length = f19475c.length;
        for (int i17 = 0; i17 < length; i17++) {
            String[] strArr4 = f19475c;
            if (strArr4[i17] == null) {
                strArr4[i17] = f19476d[i17];
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX INFO: renamed from: a */
    public static String m10838a(int i11, int i12, int i13, int i14, boolean z9) {
        String strM21691l;
        String str;
        String[] strArr = f19474b;
        String strM20829i = i13 < strArr.length ? strArr[i13] : AbstractC11571b.m20829i("0x%02x", Integer.valueOf(i13));
        if (i14 == 0) {
            strM21691l = "";
        } else {
            String[] strArr2 = f19476d;
            if (i13 == 2 || i13 == 3) {
                strM21691l = strArr2[i14];
            } else if (i13 == 4 || i13 == 6) {
                strM21691l = i14 == 1 ? "ACK" : strArr2[i14];
            } else if (i13 == 7 || i13 == 8) {
                strM21691l = strArr2[i14];
            } else {
                String[] strArr3 = f19475c;
                if (i14 < strArr3.length) {
                    str = strArr3[i14];
                    AbstractC6405j.m14275c(str);
                } else {
                    str = strArr2[i14];
                }
                if (i13 != 5 || (i14 & 4) == 0) {
                    strM21691l = (i13 != 0 || (i14 & 32) == 0) ? str : AbstractC12172v.m21691l(str, "PRIORITY", "COMPRESSED", false);
                } else {
                    strM21691l = AbstractC12172v.m21691l(str, "HEADERS", "PUSH_PROMISE", false);
                }
            }
        }
        return AbstractC11571b.m20829i("%s 0x%08x %5d %-13s %s", z9 ? "<<" : ">>", Integer.valueOf(i11), Integer.valueOf(i12), strM20829i, strM21691l);
    }
}
