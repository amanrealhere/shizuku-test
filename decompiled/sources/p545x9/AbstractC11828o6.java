package p545x9;

/* JADX INFO: renamed from: x9.o6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11828o6 {
    /* JADX INFO: renamed from: a */
    public static String m21128a(int i11) {
        char[] cArr = new char[2];
        for (int i12 = 0; i12 < 2; i12++) {
            cArr[1 - i12] = Character.forDigit(i11 & 15, 16);
            i11 >>= 4;
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: b */
    public static String m21129b(int i11) {
        char[] cArr = new char[4];
        for (int i12 = 0; i12 < 4; i12++) {
            cArr[3 - i12] = Character.forDigit(i11 & 15, 16);
            i11 >>= 4;
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: c */
    public static String m21130c(int i11) {
        char[] cArr = new char[8];
        for (int i12 = 0; i12 < 8; i12++) {
            cArr[7 - i12] = Character.forDigit(i11 & 15, 16);
            i11 >>= 4;
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: d */
    public static String m21131d(long j11) {
        char[] cArr = new char[16];
        for (int i11 = 0; i11 < 16; i11++) {
            cArr[15 - i11] = Character.forDigit(((int) j11) & 15, 16);
            j11 >>= 4;
        }
        return new String(cArr);
    }
}
