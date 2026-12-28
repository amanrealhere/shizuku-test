package p578y9;

import java.lang.reflect.Array;
import y40.AbstractC12269a;

/* JADX INFO: renamed from: y9.td */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12650td {
    /* JADX INFO: renamed from: a */
    public static short[][] m22169a(short[][] sArr, short[][] sArr2) {
        if (sArr.length == sArr2.length) {
            short[] sArr3 = sArr[0];
            if (sArr3.length == sArr2[0].length) {
                short[][] sArr4 = (short[][]) Array.newInstance((Class<?>) Short.TYPE, sArr.length, sArr3.length);
                for (int i11 = 0; i11 < sArr.length; i11++) {
                    for (int i12 = 0; i12 < sArr[0].length; i12++) {
                        short[] sArr5 = sArr4[i11];
                        short s5 = sArr[i11][i12];
                        short s6 = sArr2[i11][i12];
                        byte[][] bArr = AbstractC12269a.f46493a;
                        sArr5[i12] = (short) (s5 ^ s6);
                    }
                }
                return sArr4;
            }
        }
        throw new RuntimeException("Addition is not possible!");
    }

    /* JADX INFO: renamed from: b */
    public static short[][] m22170b(short[][] sArr) {
        if (sArr.length == sArr[0].length) {
            return m22169a(sArr, m22173e(sArr));
        }
        throw new RuntimeException("Addition is not possible!");
    }

    /* JADX INFO: renamed from: c */
    public static short[][] m22171c(short[][] sArr, short[][] sArr2) {
        if (sArr[0].length != sArr2.length) {
            throw new RuntimeException("Multiplication is not possible!");
        }
        short[][] sArr3 = (short[][]) Array.newInstance((Class<?>) Short.TYPE, sArr.length, sArr2[0].length);
        for (int i11 = 0; i11 < sArr.length; i11++) {
            for (int i12 = 0; i12 < sArr2.length; i12++) {
                for (int i13 = 0; i13 < sArr2[0].length; i13++) {
                    short s5 = (short) (AbstractC12269a.f46493a[sArr[i11][i12]][sArr2[i12][i13]] & 255);
                    short[] sArr4 = sArr3[i11];
                    sArr4[i13] = (short) (s5 ^ sArr4[i13]);
                }
            }
        }
        return sArr3;
    }

    /* JADX INFO: renamed from: d */
    public static short[][][] m22172d(short[][] sArr, short[][][] sArr2, short[][][] sArr3) {
        short[][] sArr4 = sArr2[0];
        int length = sArr4.length;
        short[][] sArr5 = sArr3[0];
        if (length == sArr5.length) {
            int length2 = sArr4[0].length;
            short[] sArr6 = sArr5[0];
            if (length2 == sArr6.length && sArr2.length == sArr[0].length && sArr3.length == sArr.length) {
                short[][][] sArr7 = (short[][][]) Array.newInstance((Class<?>) Short.TYPE, sArr3.length, sArr5.length, sArr6.length);
                for (int i11 = 0; i11 < sArr2[0].length; i11++) {
                    for (int i12 = 0; i12 < sArr2[0][0].length; i12++) {
                        for (int i13 = 0; i13 < sArr.length; i13++) {
                            for (int i14 = 0; i14 < sArr[0].length; i14++) {
                                short s5 = (short) (AbstractC12269a.f46493a[sArr[i13][i14]][sArr2[i14][i11][i12]] & 255);
                                short[] sArr8 = sArr7[i13][i11];
                                sArr8[i12] = (short) (s5 ^ sArr8[i12]);
                            }
                            short[] sArr9 = sArr7[i13][i11];
                            short s6 = sArr3[i13][i11][i12];
                            short s11 = sArr9[i12];
                            byte[][] bArr = AbstractC12269a.f46493a;
                            sArr9[i12] = (short) (s6 ^ s11);
                        }
                    }
                }
                return sArr7;
            }
        }
        throw new RuntimeException("Multiplication not possible!");
    }

    /* JADX INFO: renamed from: e */
    public static short[][] m22173e(short[][] sArr) {
        short[][] sArr2 = (short[][]) Array.newInstance((Class<?>) Short.TYPE, sArr[0].length, sArr.length);
        for (int i11 = 0; i11 < sArr.length; i11++) {
            for (int i12 = 0; i12 < sArr[0].length; i12++) {
                sArr2[i12][i11] = sArr[i11][i12];
            }
        }
        return sArr2;
    }
}
