package p578y9;

import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import p447sq.C9481a;

/* JADX INFO: renamed from: y9.p1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12566p1 {
    /* JADX INFO: renamed from: a */
    public static byte[] m22088a(long j11, long j12, byte[] bArr, ArrayList arrayList) throws NoSuchAlgorithmException {
        byte[] bArrM18620a;
        long j13 = 0;
        if (j11 < 0 || j12 <= 0 || j11 >= j12) {
            return null;
        }
        long j14 = j12 - 1;
        int i11 = 0;
        long j15 = j11;
        byte[] bArr2 = bArr;
        while (j14 > j13) {
            if (i11 >= arrayList.size()) {
                return null;
            }
            int i12 = i11 + 1;
            byte[] bArr3 = (byte[]) arrayList.get(i11);
            long j16 = j15 & 1;
            long j17 = j13;
            C9481a c9481a = C9481a.f38938a;
            if (j16 == 1 || j15 == j14) {
                bArrM18620a = c9481a.m18620a(bArr3, bArr2);
                if (j16 == j17) {
                    do {
                        j15 >>= 1;
                        j14 >>= 1;
                        if ((j15 & 1) != j17) {
                            break;
                        }
                    } while (j14 > j17);
                }
            } else {
                bArrM18620a = c9481a.m18620a(bArr2, bArr3);
            }
            bArr2 = bArrM18620a;
            j15 >>= 1;
            j14 >>= 1;
            i11 = i12;
            j13 = j17;
        }
        if (i11 != arrayList.size()) {
            return null;
        }
        return bArr2;
    }
}
