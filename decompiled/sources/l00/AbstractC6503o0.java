package l00;

import h00.InterfaceC5263v;

/* JADX INFO: renamed from: l00.o0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6503o0 {
    /* JADX INFO: renamed from: a */
    public static C6501n0 m14460a(InterfaceC5263v interfaceC5263v) {
        interfaceC5263v.mo11228i();
        return new C6501n0(interfaceC5263v.mo11224b(), 0);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m14461b(long j11) {
        long j12 = j11;
        byte b9 = 1;
        while (true) {
            j12 >>= 8;
            if (j12 == 0) {
                break;
            }
            b9 = (byte) (b9 + 1);
        }
        byte[] bArr = new byte[b9 + 1];
        bArr[0] = b9;
        for (int i11 = 1; i11 <= b9; i11++) {
            bArr[i11] = (byte) (j11 >> ((b9 - i11) * 8));
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m14462c(long j11) {
        long j12 = j11;
        byte b9 = 1;
        while (true) {
            j12 >>= 8;
            if (j12 == 0) {
                break;
            }
            b9 = (byte) (b9 + 1);
        }
        byte[] bArr = new byte[b9 + 1];
        bArr[b9] = b9;
        for (int i11 = 0; i11 < b9; i11++) {
            bArr[i11] = (byte) (j11 >> (((b9 - i11) - 1) * 8));
        }
        return bArr;
    }
}
