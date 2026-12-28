package p474u9;

import com.google.protobuf.C1760a7;

/* JADX INFO: renamed from: u9.j5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10160j5 {
    /* JADX INFO: renamed from: a */
    public static void m19409a(byte b9, byte b11, byte b12, byte b13, char[] cArr, int i11) throws C1760a7 {
        if (!m19412d(b11)) {
            if ((((b11 + 112) + (b9 << 28)) >> 30) == 0 && !m19412d(b12) && !m19412d(b13)) {
                int i12 = ((b9 & 7) << 18) | ((b11 & 63) << 12) | ((b12 & 63) << 6) | (b13 & 63);
                cArr[i11] = (char) ((i12 >>> 10) + 55232);
                cArr[i11 + 1] = (char) ((i12 & 1023) + 56320);
                return;
            }
        }
        throw C1760a7.m3913c();
    }

    /* JADX INFO: renamed from: b */
    public static void m19410b(byte b9, byte b11, char[] cArr, int i11) throws C1760a7 {
        if (b9 < -62 || m19412d(b11)) {
            throw C1760a7.m3913c();
        }
        cArr[i11] = (char) (((b9 & 31) << 6) | (b11 & 63));
    }

    /* JADX INFO: renamed from: c */
    public static void m19411c(byte b9, byte b11, byte b12, char[] cArr, int i11) throws C1760a7 {
        if (m19412d(b11) || ((b9 == -32 && b11 < -96) || ((b9 == -19 && b11 >= -96) || m19412d(b12)))) {
            throw C1760a7.m3913c();
        }
        cArr[i11] = (char) (((b9 & 15) << 12) | ((b11 & 63) << 6) | (b12 & 63));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m19412d(byte b9) {
        return b9 > -65;
    }
}
