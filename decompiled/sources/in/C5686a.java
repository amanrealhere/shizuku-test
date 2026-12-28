package in;

import java.io.Serializable;
import java.lang.reflect.Array;

/* JADX INFO: renamed from: in.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5686a implements Serializable {

    /* JADX INFO: renamed from: a */
    public final double[][] f25834a;

    /* JADX INFO: renamed from: b */
    public final int f25835b;

    /* JADX INFO: renamed from: c */
    public final int f25836c;

    /* JADX INFO: renamed from: d */
    public final int[] f25837d;

    public C5686a(C5687b c5687b) {
        int i11;
        int i12 = c5687b.f25839b;
        int i13 = c5687b.f25840c;
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i12, i13);
        for (int i14 = 0; i14 < i12; i14++) {
            for (int i15 = 0; i15 < i13; i15++) {
                dArr[i14][i15] = c5687b.f25838a[i14][i15];
            }
        }
        this.f25834a = dArr;
        this.f25835b = i12;
        this.f25836c = i13;
        this.f25837d = new int[i12];
        int i16 = 0;
        while (true) {
            i11 = this.f25835b;
            if (i16 >= i11) {
                break;
            }
            this.f25837d[i16] = i16;
            i16++;
        }
        double[] dArr2 = new double[i11];
        int i17 = 0;
        while (i17 < this.f25836c) {
            for (int i18 = 0; i18 < this.f25835b; i18++) {
                dArr2[i18] = this.f25834a[i18][i17];
            }
            int i19 = 0;
            while (true) {
                double d11 = 0.0d;
                if (i19 >= this.f25835b) {
                    break;
                }
                double[] dArr3 = this.f25834a[i19];
                int iMin = Math.min(i19, i17);
                for (int i21 = 0; i21 < iMin; i21++) {
                    d11 += dArr3[i21] * dArr2[i21];
                }
                double d12 = dArr2[i19] - d11;
                dArr2[i19] = d12;
                dArr3[i17] = d12;
                i19++;
            }
            int i22 = i17 + 1;
            int i23 = i17;
            for (int i24 = i22; i24 < this.f25835b; i24++) {
                if (Math.abs(dArr2[i24]) > Math.abs(dArr2[i23])) {
                    i23 = i24;
                }
            }
            if (i23 != i17) {
                for (int i25 = 0; i25 < this.f25836c; i25++) {
                    double[][] dArr4 = this.f25834a;
                    double[] dArr5 = dArr4[i23];
                    double d13 = dArr5[i25];
                    double[] dArr6 = dArr4[i17];
                    dArr5[i25] = dArr6[i25];
                    dArr6[i25] = d13;
                }
                int[] iArr = this.f25837d;
                int i26 = iArr[i23];
                iArr[i23] = iArr[i17];
                iArr[i17] = i26;
            }
            if (i17 < this.f25835b && this.f25834a[i17][i17] != 0.0d) {
                for (int i27 = i22; i27 < this.f25835b; i27++) {
                    double[][] dArr7 = this.f25834a;
                    double[] dArr8 = dArr7[i27];
                    dArr8[i17] = dArr8[i17] / dArr7[i17][i17];
                }
            }
            i17 = i22;
        }
    }
}
