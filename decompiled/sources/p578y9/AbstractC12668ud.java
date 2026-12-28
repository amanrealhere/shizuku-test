package p578y9;

import b50.AbstractC1064d;
import java.lang.reflect.Array;
import p474u9.AbstractC10177l0;
import y40.C12270b;

/* JADX INFO: renamed from: y9.ud */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12668ud {
    /* JADX INFO: renamed from: a */
    public static short[][] m22183a(short[][] sArr) {
        short[][] sArr2 = new short[sArr.length][];
        for (int i11 = 0; i11 < sArr.length; i11++) {
            sArr2[i11] = AbstractC1064d.m2650k(sArr[i11]);
        }
        return sArr2;
    }

    /* JADX INFO: renamed from: b */
    public static short[][][] m22184b(short[][][] sArr) {
        short[][][] sArr2 = (short[][][]) Array.newInstance((Class<?>) short[].class, sArr.length, sArr[0].length);
        for (int i11 = 0; i11 < sArr.length; i11++) {
            for (int i12 = 0; i12 < sArr[0].length; i12++) {
                sArr2[i11][i12] = AbstractC1064d.m2650k(sArr[i11][i12]);
            }
        }
        return sArr2;
    }

    /* JADX INFO: renamed from: c */
    public static short[][][] m22185c(C12270b c12270b, int i11, int i12, int i13, boolean z9) {
        byte[] bArr = new byte[z9 ? (((i12 + 1) * i12) / 2) * i11 : i11 * i12 * i13];
        c12270b.nextBytes(bArr);
        short[][][] sArr = (short[][][]) Array.newInstance((Class<?>) Short.TYPE, i11, i12, i13);
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15++) {
            for (int i16 = 0; i16 < i13; i16++) {
                for (int i17 = 0; i17 < i11; i17++) {
                    if (!z9 || i15 <= i16) {
                        sArr[i17][i15][i16] = (short) (bArr[i14] & 255);
                        i14++;
                    }
                }
            }
        }
        return sArr;
    }

    /* JADX INFO: renamed from: d */
    public static short[][] m22186d(C12270b c12270b, int i11, int i12) {
        byte[] bArr = new byte[i11 * i12];
        c12270b.nextBytes(bArr);
        short[][] sArr = (short[][]) Array.newInstance((Class<?>) Short.TYPE, i11, i12);
        for (int i13 = 0; i13 < i12; i13++) {
            for (int i14 = 0; i14 < i11; i14++) {
                sArr[i14][i13] = (short) (bArr[(i13 * i11) + i14] & 255);
            }
        }
        return sArr;
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m22187e(short[][] sArr) {
        int length = sArr.length;
        int length2 = sArr[0].length;
        byte[] bArr = new byte[length * length2];
        for (int i11 = 0; i11 < length2; i11++) {
            for (int i12 = 0; i12 < length; i12++) {
                bArr[(i11 * length) + i12] = (byte) sArr[i12][i11];
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m22188f(short[][][] sArr, boolean z9) {
        int length = sArr.length;
        short[][] sArr2 = sArr[0];
        int length2 = sArr2.length;
        int length3 = sArr2[0].length;
        byte[] bArr = new byte[z9 ? (((length2 + 1) * length2) / 2) * length : length * length2 * length3];
        int i11 = 0;
        for (int i12 = 0; i12 < length2; i12++) {
            for (int i13 = 0; i13 < length3; i13++) {
                for (short[][] sArr3 : sArr) {
                    if (!z9 || i12 <= i13) {
                        bArr[i11] = (byte) sArr3[i12][i13];
                        i11++;
                    }
                }
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: g */
    public static int m22189g(short[][] sArr, byte[] bArr, int i11) {
        int length = sArr.length;
        int length2 = sArr[0].length;
        for (int i12 = 0; i12 < length2; i12++) {
            for (int i13 = 0; i13 < length; i13++) {
                sArr[i13][i12] = (short) (bArr[AbstractC10177l0.m19434B(i12, length, i11, i13)] & 255);
            }
        }
        return length * length2;
    }

    /* JADX INFO: renamed from: h */
    public static int m22190h(short[][][] sArr, byte[] bArr, int i11, boolean z9) {
        short[][] sArr2 = sArr[0];
        int length = sArr2.length;
        int length2 = sArr2[0].length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            for (int i14 = 0; i14 < length2; i14++) {
                for (short[][] sArr3 : sArr) {
                    if (!z9 || i13 <= i14) {
                        sArr3[i13][i14] = (short) (bArr[i12 + i11] & 255);
                        i12++;
                    }
                }
            }
        }
        return i12;
    }
}
