package u00;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;

/* JADX INFO: renamed from: u00.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C9993a {

    /* JADX INFO: renamed from: c */
    public static final long[] f40872c = {6148914691236517205L, 3689348814741910323L, 1085102592571150095L, 71777214294589695L, 281470681808895L, SeslTokenColorPrimitives.basic_token_gray_white};

    /* JADX INFO: renamed from: a */
    public final int f40873a;

    /* JADX INFO: renamed from: b */
    public final int f40874b;

    public C9993a(int i11, int i12) {
        this.f40873a = i11;
        this.f40874b = i12;
    }

    /* JADX INFO: renamed from: a */
    public static void m19265a(int i11, long[] jArr, long[] jArr2) {
        int i12 = 1 << i11;
        int i13 = 0;
        for (int i14 = 0; i14 < 128; i14 += i12 * 2) {
            int i15 = i14;
            while (i15 < i14 + i12) {
                long j11 = jArr[i15];
                int i16 = i15 + i12;
                long j12 = (jArr[i16] ^ j11) & jArr2[i13];
                jArr[i15] = j11 ^ j12;
                jArr[i16] = jArr[i16] ^ j12;
                i15++;
                i13++;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m19266b(int i11, long[] jArr, long[] jArr2) {
        int i12 = 1 << i11;
        int i13 = 0;
        for (int i14 = 0; i14 < 64; i14 += i12 * 2) {
            for (int i15 = i14; i15 < i14 + i12; i15++) {
                long j11 = jArr[i15];
                int i16 = i15 + i12;
                int i17 = i13 + 1;
                long j12 = (jArr[i16] ^ j11) & jArr2[i13];
                jArr[i15] = j11 ^ j12;
                jArr[i16] = jArr[i16] ^ j12;
                int i18 = i15 + 64;
                long j13 = jArr[i18];
                int i19 = i18 + i12;
                i13 += 2;
                long j14 = jArr2[i17] & (jArr[i19] ^ j13);
                jArr[i18] = j13 ^ j14;
                jArr[i19] = jArr[i19] ^ j14;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m19267c(int i11, long[] jArr, long[] jArr2) {
        long[] jArr3;
        int i12;
        System.arraycopy(jArr2, i11, jArr, i11, 64);
        int i13 = 5;
        do {
            jArr3 = f40872c;
            long j11 = jArr3[i13];
            int i14 = 1 << i13;
            int i15 = i11;
            while (true) {
                i12 = i11 + 64;
                if (i15 >= i12) {
                    break;
                }
                for (int i16 = i15; i16 < i15 + i14; i16 += 4) {
                    long j12 = jArr[i16];
                    int i17 = i16 + 1;
                    long j13 = jArr[i17];
                    int i18 = i16 + 2;
                    long j14 = jArr[i18];
                    int i19 = i16 + 3;
                    long j15 = jArr[i19];
                    int i21 = i16 + i14;
                    long j16 = jArr[i21];
                    int i22 = i21 + 1;
                    long j17 = jArr[i22];
                    int i23 = i21 + 2;
                    long j18 = jArr[i23];
                    int i24 = i21 + 3;
                    long j19 = jArr[i24];
                    long j21 = ((j12 >>> i14) ^ j16) & j11;
                    long j22 = ((j13 >>> i14) ^ j17) & j11;
                    long j23 = ((j14 >>> i14) ^ j18) & j11;
                    long j24 = ((j15 >>> i14) ^ j19) & j11;
                    jArr[i16] = j12 ^ (j21 << i14);
                    jArr[i17] = (j22 << i14) ^ j13;
                    jArr[i18] = j14 ^ (j23 << i14);
                    jArr[i19] = j15 ^ (j24 << i14);
                    jArr[i21] = j16 ^ j21;
                    jArr[i22] = j17 ^ j22;
                    jArr[i23] = j18 ^ j23;
                    jArr[i24] = j19 ^ j24;
                }
                i15 += i14 * 2;
            }
            i13--;
        } while (i13 >= 2);
        do {
            long j25 = jArr3[i13];
            int i25 = 1 << i13;
            for (int i26 = i11; i26 < i12; i26 += i25 * 2) {
                for (int i27 = i26; i27 < i26 + i25; i27++) {
                    long j26 = jArr[i27];
                    int i28 = i27 + i25;
                    long j27 = jArr[i28];
                    long j28 = ((j26 >>> i25) ^ j27) & j25;
                    jArr[i27] = j26 ^ (j28 << i25);
                    jArr[i28] = j27 ^ j28;
                }
            }
            i13--;
        } while (i13 >= 0);
    }
}
