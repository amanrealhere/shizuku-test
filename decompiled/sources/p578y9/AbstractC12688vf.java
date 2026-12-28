package p578y9;

import p474u9.AbstractC10177l0;
import p566xx.AbstractC12155e;

/* JADX INFO: renamed from: y9.vf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12688vf {
    /* JADX INFO: renamed from: a */
    public static final void m22205a(int i11, String str) {
        if (str.charAt(i11) == '-') {
            return;
        }
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Expected '-' (hyphen) at index ", ", but was '");
        sbM19444j.append(str.charAt(i11));
        sbM19444j.append('\'');
        throw new IllegalArgumentException(sbM19444j.toString().toString());
    }

    /* JADX INFO: renamed from: b */
    public static final void m22206b(long j11, byte[] bArr, int i11, int i12, int i13) {
        int i14 = 7 - i12;
        int i15 = 8 - i13;
        if (i15 > i14) {
            return;
        }
        while (true) {
            int i16 = AbstractC12155e.f46102a[(int) ((j11 >> (i14 << 3)) & 255)];
            int i17 = i11 + 1;
            bArr[i11] = (byte) (i16 >> 8);
            i11 += 2;
            bArr[i17] = (byte) i16;
            if (i14 == i15) {
                return;
            } else {
                i14--;
            }
        }
    }
}
