package c10;

import b50.AbstractC1064d;

/* JADX INFO: renamed from: c10.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1348g extends C1388t0 {

    /* JADX INFO: renamed from: b */
    public static final byte[] f5523b = {1, 1, 1, 1, 1, 1, 1, 1, 31, 31, 31, 31, 14, 14, 14, 14, -32, -32, -32, -32, -15, -15, -15, -15, -2, -2, -2, -2, -2, -2, -2, -2, 1, -2, 1, -2, 1, -2, 1, -2, 31, -32, 31, -32, 14, -15, 14, -15, 1, -32, 1, -32, 1, -15, 1, -15, 31, -2, 31, -2, 14, -2, 14, -2, 1, 31, 1, 31, 1, 14, 1, 14, -32, -2, -32, -2, -15, -2, -15, -2, -2, 1, -2, 1, -2, 1, -2, 1, -32, 31, -32, 31, -15, 14, -15, 14, -32, 1, -32, 1, -15, 1, -15, 1, -2, 31, -2, 31, -2, 14, -2, 14, 31, 1, 31, 1, 14, 1, 14, 1, -2, -32, -2, -32, -2, -15, -2, -15};

    /* JADX INFO: renamed from: a */
    public static boolean m3048a(byte[] bArr) {
        if (bArr.length == 16) {
            boolean z9 = false;
            for (int i11 = 0; i11 != 8; i11++) {
                if (bArr[i11] != bArr[i11 + 8]) {
                    z9 = true;
                }
            }
            return z9;
        }
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        for (int i12 = 0; i12 != 8; i12++) {
            byte b9 = bArr[i12];
            byte b11 = bArr[i12 + 8];
            z11 |= b9 != b11;
            byte b12 = bArr[i12 + 16];
            z12 |= b9 != b12;
            z13 |= b11 != b12;
        }
        return z11 && z12 && z13;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3049b(int i11, byte[] bArr) {
        if (i11 > bArr.length - 8) {
            throw new IllegalArgumentException("key material too short.");
        }
        for (int i12 = 0; i12 < 16; i12++) {
            if (AbstractC1064d.m2656q(bArr, 8, i11, f5523b, i12 * 8)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static void m3050c(byte[] bArr) {
        for (int i11 = 0; i11 < bArr.length; i11++) {
            byte b9 = bArr[i11];
            bArr[i11] = (byte) (((((b9 >> 7) ^ ((((((b9 >> 1) ^ (b9 >> 2)) ^ (b9 >> 3)) ^ (b9 >> 4)) ^ (b9 >> 5)) ^ (b9 >> 6))) ^ 1) & 1) | (b9 & 254));
        }
    }
}
