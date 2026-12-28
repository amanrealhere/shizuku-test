package p431rt;

import java.util.Arrays;

/* JADX INFO: renamed from: rt.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9159c {

    /* JADX INFO: renamed from: a */
    public static final char[] f38019a;

    static {
        char[] cArr = new char[512];
        for (int i11 = 0; i11 < 256; i11++) {
            cArr[i11] = "0123456789abcdef".charAt(i11 >>> 4);
            cArr[i11 | 256] = "0123456789abcdef".charAt(i11 & 15);
        }
        f38019a = cArr;
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i12 = 0; i12 < 16; i12++) {
            bArr["0123456789abcdef".charAt(i12)] = (byte) i12;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18451a(byte b9, char[] cArr, int i11) {
        int i12 = b9 & 255;
        char[] cArr2 = f38019a;
        cArr[i11] = cArr2[i12];
        cArr[i11 + 1] = cArr2[i12 | 256];
    }

    /* JADX INFO: renamed from: b */
    public static void m18452b(char[] cArr, int i11) {
        m18451a((byte) 0, cArr, i11);
        m18451a((byte) 0, cArr, i11 + 2);
        m18451a((byte) 0, cArr, i11 + 4);
        m18451a((byte) 0, cArr, i11 + 6);
        m18451a((byte) 0, cArr, i11 + 8);
        m18451a((byte) 0, cArr, i11 + 10);
        m18451a((byte) 0, cArr, i11 + 12);
        m18451a((byte) 0, cArr, i11 + 14);
    }
}
