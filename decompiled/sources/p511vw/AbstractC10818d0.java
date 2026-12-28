package p511vw;

/* JADX INFO: renamed from: vw.d0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10818d0 {

    /* JADX INFO: renamed from: a */
    public static final C10814b0 f43129a = new C10814b0();

    /* JADX INFO: renamed from: b */
    public static final C10816c0 f43130b = new C10816c0();

    /* JADX INFO: renamed from: a */
    public static int m20169a(int i11, int i12) {
        if (i11 > -12 || i12 > -65) {
            return -1;
        }
        return i11 ^ (i12 << 8);
    }

    /* JADX INFO: renamed from: b */
    public static int m20170b(int i11, int i12, byte[] bArr) {
        byte b9 = bArr[i11 - 1];
        int i13 = i12 - i11;
        if (i13 == 0) {
            if (b9 > -12) {
                return -1;
            }
            return b9;
        }
        if (i13 == 1) {
            return m20169a(b9, bArr[i11]);
        }
        if (i13 != 2) {
            throw new AssertionError();
        }
        byte b11 = bArr[i11];
        byte b12 = bArr[i11 + 1];
        if (b9 > -12 || b11 > -65 || b12 > -65) {
            return -1;
        }
        return (b12 << 16) ^ ((b11 << 8) ^ b9);
    }

    /* JADX INFO: renamed from: c */
    public static int m20171c(int i11, int i12, byte[] bArr) {
        while (i11 < i12 && bArr[i11] >= 0) {
            i11++;
        }
        if (i11 >= i12) {
            return 0;
        }
        while (i11 < i12) {
            int i13 = i11 + 1;
            byte b9 = bArr[i11];
            if (b9 >= 0) {
                i11 = i13;
            } else if (b9 < -32) {
                if (i13 >= i12) {
                    return b9;
                }
                if (b9 < -62) {
                    return -1;
                }
                i11 += 2;
                if (bArr[i13] > -65) {
                    return -1;
                }
            } else if (b9 < -16) {
                if (i13 >= i12 - 1) {
                    return m20170b(i13, i12, bArr);
                }
                int i14 = i11 + 2;
                byte b11 = bArr[i13];
                if (b11 > -65) {
                    return -1;
                }
                if (b9 == -32 && b11 < -96) {
                    return -1;
                }
                if (b9 == -19 && b11 >= -96) {
                    return -1;
                }
                i11 += 3;
                if (bArr[i14] > -65) {
                    return -1;
                }
            } else {
                if (i13 >= i12 - 2) {
                    return m20170b(i13, i12, bArr);
                }
                int i15 = i11 + 2;
                byte b12 = bArr[i13];
                if (b12 > -65) {
                    return -1;
                }
                if ((((b12 + 112) + (b9 << 28)) >> 30) != 0) {
                    return -1;
                }
                int i16 = i11 + 3;
                if (bArr[i15] > -65) {
                    return -1;
                }
                i11 += 4;
                if (bArr[i16] > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }
}
