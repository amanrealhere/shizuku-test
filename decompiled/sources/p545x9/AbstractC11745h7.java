package p545x9;

/* JADX INFO: renamed from: x9.h7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11745h7 {
    /* JADX INFO: renamed from: a */
    public static boolean m21049a(byte b9) {
        return b9 >= 48 && b9 <= 57;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m21050b(int i11, int i12, byte[] bArr) {
        if (i11 + i12 <= bArr.length) {
            for (int i13 = 0; i13 < i12; i13++) {
                if (m21049a(bArr[i11 + i13])) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m21051c(int i11, byte[] bArr) {
        byte b9;
        if (i11 + 5 != bArr.length || ((b9 = bArr[i11]) != 43 && b9 != 45)) {
            return false;
        }
        int i12 = i11 + 1;
        return m21050b(i12, 4, bArr) && m21052d(i12, bArr) <= 14 && m21052d(i11 + 3, bArr) <= 59;
    }

    /* JADX INFO: renamed from: d */
    public static int m21052d(int i11, byte[] bArr) {
        return (bArr[i11 + 1] - 48) + ((bArr[i11] - 48) * 10);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m21053e(int i11, byte[] bArr) {
        return i11 + 2 <= bArr.length && m21049a(bArr[i11]) && m21049a(bArr[i11 + 1]);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m21054f(int i11, byte[] bArr) {
        int iM21052d = m21052d(i11, bArr);
        int iM21052d2 = m21052d(i11 + 2, bArr);
        return iM21052d >= 1 && iM21052d <= 12 && iM21052d2 >= 1 && iM21052d2 <= 31 && m21052d(i11 + 4, bArr) <= 23;
    }
}
