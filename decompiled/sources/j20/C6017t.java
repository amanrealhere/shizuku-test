package j20;

import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;

/* JADX INFO: renamed from: j20.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C6017t implements Cloneable {

    /* JADX INFO: renamed from: b */
    public static final short[] f26922b = {0, 1, 4, 5, 16, 17, 20, 21, 64, 65, 68, 69, 80, 81, 84, 85, 256, 257, 260, 261, 272, 273, 276, 277, 320, 321, 324, 325, 336, 337, 340, 341, 1024, 1025, 1028, 1029, 1040, 1041, 1044, 1045, 1088, 1089, 1092, 1093, 1104, 1105, 1108, 1109, 1280, 1281, 1284, 1285, 1296, 1297, 1300, 1301, 1344, 1345, 1348, 1349, 1360, 1361, 1364, 1365, 4096, 4097, 4100, 4101, 4112, 4113, 4116, 4117, 4160, 4161, 4164, 4165, 4176, 4177, 4180, 4181, 4352, 4353, 4356, 4357, 4368, 4369, 4372, 4373, 4416, 4417, 4420, 4421, 4432, 4433, 4436, 4437, 5120, 5121, 5124, 5125, 5136, 5137, 5140, 5141, 5184, 5185, 5188, 5189, 5200, 5201, 5204, 5205, 5376, 5377, 5380, 5381, 5392, 5393, 5396, 5397, 5440, 5441, 5444, 5445, 5456, 5457, 5460, 5461, 16384, 16385, 16388, 16389, 16400, 16401, 16404, 16405, 16448, 16449, 16452, 16453, 16464, 16465, 16468, 16469, 16640, 16641, 16644, 16645, 16656, 16657, 16660, 16661, 16704, 16705, 16708, 16709, 16720, 16721, 16724, 16725, 17408, 17409, 17412, 17413, 17424, 17425, 17428, 17429, 17472, 17473, 17476, 17477, 17488, 17489, 17492, 17493, 17664, 17665, 17668, 17669, 17680, 17681, 17684, 17685, 17728, 17729, 17732, 17733, 17744, 17745, 17748, 17749, 20480, 20481, 20484, 20485, 20496, 20497, 20500, 20501, 20544, 20545, 20548, 20549, 20560, 20561, 20564, 20565, 20736, 20737, 20740, 20741, 20752, 20753, 20756, 20757, 20800, 20801, 20804, 20805, 20816, 20817, 20820, 20821, 21504, 21505, 21508, 21509, 21520, 21521, 21524, 21525, 21568, 21569, 21572, 21573, 21584, 21585, 21588, 21589, 21760, 21761, 21764, 21765, 21776, 21777, 21780, 21781, 21824, 21825, 21828, 21829, 21840, 21841, 21844, 21845};

    /* JADX INFO: renamed from: a */
    public long[] f26923a;

    public C6017t(int i11) {
        this.f26923a = new long[i11];
    }

    /* JADX INFO: renamed from: a */
    public static void m13818a(int i11, int i12, int i13, long[] jArr, long[] jArr2) {
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = i11 + i14;
            jArr[i15] = jArr[i15] ^ jArr2[i12 + i14];
        }
    }

    /* JADX INFO: renamed from: d */
    public static long m13819d(long[] jArr, int i11, long[] jArr2, int i12, int i13, int i14) {
        int i15 = 64 - i14;
        long j11 = 0;
        for (int i16 = 0; i16 < i13; i16++) {
            long j12 = jArr2[i12 + i16];
            int i17 = i11 + i16;
            jArr[i17] = (j11 | (j12 << i14)) ^ jArr[i17];
            j11 = j12 >>> i15;
        }
        return j11;
    }

    /* JADX INFO: renamed from: g */
    public static void m13820g(long[] jArr, int i11) {
        int i12 = i11 >>> 6;
        jArr[i12] = (1 << (i11 & 63)) ^ jArr[i12];
    }

    /* JADX INFO: renamed from: i */
    public static void m13821i(int i11, int i12, int i13, long[] jArr, long[] jArr2) {
        int i14 = i13 >>> 6;
        int i15 = i13 & 63;
        int i16 = i12;
        if (i15 == 0) {
            m13818a(i14, i11, i16, jArr, jArr2);
            return;
        }
        int i17 = i14 + 1;
        int i18 = 64 - i15;
        int i19 = 64 - i18;
        long j11 = 0;
        while (true) {
            i16--;
            if (i16 < 0) {
                jArr[i14] = jArr[i14] ^ j11;
                return;
            }
            long j12 = jArr2[i11 + i16];
            int i21 = i17 + i16;
            jArr[i21] = (j11 | (j12 >>> i18)) ^ jArr[i21];
            j11 = j12 << i19;
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m13822k(int i11, long j11, long[] jArr) {
        int i12 = i11 >>> 6;
        int i13 = i11 & 63;
        if (i13 == 0) {
            jArr[i12] = jArr[i12] ^ j11;
            return;
        }
        jArr[i12] = jArr[i12] ^ (j11 << i13);
        long j12 = j11 >>> (64 - i13);
        if (j12 != 0) {
            int i14 = i12 + 1;
            jArr[i14] = j12 ^ jArr[i14];
        }
    }

    /* JADX INFO: renamed from: n */
    public static long m13823n(int i11) {
        int i12 = i11 & ScoverState.TYPE_NFC_SMART_COVER;
        short[] sArr = f26922b;
        int i13 = sArr[i12] | (sArr[(i11 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER] << 16);
        return ((((long) ((sArr[i11 >>> 24] << 16) | sArr[(i11 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER])) & SeslTokenColorPrimitives.basic_token_gray_white) << 32) | (SeslTokenColorPrimitives.basic_token_gray_white & ((long) i13));
    }

    /* JADX INFO: renamed from: q */
    public static void m13824q(long j11, long[] jArr, int i11, long[] jArr2) {
        int i12 = i11;
        long[] jArr3 = jArr2;
        if ((j11 & 1) != 0) {
            m13818a(0, 0, i12, jArr3, jArr);
        }
        long j12 = j11;
        int i13 = 1;
        while (true) {
            j12 >>>= 1;
            if (j12 == 0) {
                return;
            }
            if ((j12 & 1) != 0) {
                long jM13819d = m13819d(jArr3, 0, jArr, 0, i12, i13);
                if (jM13819d != 0) {
                    jArr2[i11] = jArr2[i11] ^ jM13819d;
                }
            }
            i13++;
            i12 = i11;
            jArr3 = jArr2;
        }
    }

    /* JADX INFO: renamed from: u */
    public static int m13825u(long[] jArr, int i11, int i12, int[] iArr) {
        int i13 = (i12 + 63) >>> 6;
        if (i11 < i13) {
            return i11;
        }
        int i14 = i11 << 6;
        int iMin = Math.min(i14, (i12 << 1) - 1);
        int i15 = i14 - iMin;
        while (i15 >= 64) {
            i11--;
            i15 -= 64;
        }
        int length = iArr.length;
        int i16 = iArr[length - 1];
        int i17 = length > 1 ? iArr[length - 2] : 0;
        int iMax = Math.max(i12, i16 + 64);
        int iMin2 = (Math.min(iMin - iMax, i12 - i17) + i15) >> 6;
        if (iMin2 > 1) {
            int i18 = i11 - iMin2;
            iMin = i18 << 6;
            int i19 = iMin - i12;
            int length2 = iArr.length;
            while (true) {
                length2--;
                if (length2 < 0) {
                    break;
                }
                m13821i(i18, i11 - i18, iArr[length2] + i19, jArr, jArr);
            }
            m13821i(i18, i11 - i18, i19, jArr, jArr);
            while (i11 > i18) {
                i11--;
                jArr[i11] = 0;
            }
        }
        if (iMin > iMax) {
            int i21 = iMax >>> 6;
            while (true) {
                i11--;
                if (i11 <= i21) {
                    break;
                }
                long j11 = jArr[i11];
                if (j11 != 0) {
                    jArr[i11] = 0;
                    int i22 = (i11 << 6) - i12;
                    int length3 = iArr.length;
                    while (true) {
                        length3--;
                        if (length3 < 0) {
                            break;
                        }
                        m13822k(iArr[length3] + i22, j11, jArr);
                    }
                    m13822k(i22, j11, jArr);
                }
            }
            int i23 = iMax & 63;
            long j12 = jArr[i21];
            long j13 = j12 >>> i23;
            if (j13 != 0) {
                jArr[i21] = j12 ^ (j13 << i23);
                int i24 = iMax - i12;
                int length4 = iArr.length;
                while (true) {
                    length4--;
                    if (length4 < 0) {
                        break;
                    }
                    m13822k(iArr[length4] + i24, j13, jArr);
                }
                m13822k(i24, j13, jArr);
            }
        } else {
            iMax = iMin;
        }
        if (iMax > i12) {
            while (true) {
                iMax--;
                if (iMax < i12) {
                    break;
                }
                if (((1 << (iMax & 63)) & jArr[iMax >>> 6]) != 0) {
                    m13820g(jArr, iMax);
                    int i25 = iMax - i12;
                    int length5 = iArr.length;
                    while (true) {
                        length5--;
                        if (length5 < 0) {
                            break;
                        }
                        m13820g(jArr, iArr[length5] + i25);
                    }
                    m13820g(jArr, i25);
                }
            }
        }
        return i13;
    }

    /* JADX INFO: renamed from: v */
    public static void m13826v(long[] jArr, int i11, long[] jArr2, int i12, int i13, int i14) {
        int i15 = 64 - i14;
        long j11 = 0;
        for (int i16 = 0; i16 < i13; i16++) {
            long j12 = jArr[i11 + i16];
            jArr2[i12 + i16] = j11 | (j12 << i14);
            j11 = j12 >>> i15;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m13827b(C6017t c6017t, int i11, int i12) {
        int i13 = (i11 + 63) >>> 6;
        int i14 = i12 >>> 6;
        int i15 = i12 & 63;
        if (i15 == 0) {
            m13818a(i14, 0, i13, this.f26923a, c6017t.f26923a);
            return;
        }
        long jM13819d = m13819d(this.f26923a, i14, c6017t.f26923a, 0, i13, i15);
        if (jM13819d != 0) {
            long[] jArr = this.f26923a;
            int i16 = i13 + i14;
            jArr[i16] = jM13819d ^ jArr[i16];
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m13828c(C6017t c6017t) {
        int iM13831m = c6017t.m13831m();
        if (iM13831m == 0) {
            return;
        }
        long[] jArr = this.f26923a;
        if (iM13831m > jArr.length) {
            long[] jArr2 = new long[iM13831m];
            System.arraycopy(jArr, 0, jArr2, 0, Math.min(jArr.length, iM13831m));
            this.f26923a = jArr2;
        }
        m13818a(0, 0, iM13831m, this.f26923a, c6017t.f26923a);
    }

    public final Object clone() {
        long[] jArr = this.f26923a;
        return new C6017t(jArr == null ? null : (long[]) jArr.clone());
    }

    /* JADX INFO: renamed from: e */
    public final int m13829e() {
        int length = this.f26923a.length;
        while (length != 0) {
            length--;
            long j11 = this.f26923a[length];
            if (j11 != 0) {
                return (64 - Long.numberOfLeadingZeros(j11)) + (length * 64);
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6017t)) {
            return false;
        }
        C6017t c6017t = (C6017t) obj;
        int iM13831m = m13831m();
        if (c6017t.m13831m() != iM13831m) {
            return false;
        }
        for (int i11 = 0; i11 < iM13831m; i11++) {
            if (this.f26923a[i11] != c6017t.f26923a[i11]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final int m13830f(int i11) {
        int i12 = (i11 + 62) >>> 6;
        while (i12 != 0) {
            i12--;
            long j11 = this.f26923a[i12];
            if (j11 != 0) {
                return (64 - Long.numberOfLeadingZeros(j11)) + (i12 * 64);
            }
        }
        return 0;
    }

    public final int hashCode() {
        int iM13831m = m13831m();
        int i11 = 1;
        for (int i12 = 0; i12 < iM13831m; i12++) {
            long j11 = this.f26923a[i12];
            i11 = (((i11 * 31) ^ ((int) j11)) * 31) ^ ((int) (j11 >>> 32));
        }
        return i11;
    }

    /* JADX INFO: renamed from: m */
    public final int m13831m() {
        long[] jArr = this.f26923a;
        int iMin = Math.min(jArr.length, jArr.length);
        if (iMin >= 1) {
            if (jArr[0] != 0) {
                while (true) {
                    int i11 = iMin - 1;
                    if (jArr[i11] != 0) {
                        return iMin;
                    }
                    iMin = i11;
                }
            } else {
                while (true) {
                    int i12 = iMin - 1;
                    if (jArr[i12] != 0) {
                        return iMin;
                    }
                    if (i12 > 0) {
                        iMin = i12;
                    }
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m13832o() {
        long[] jArr = this.f26923a;
        if (jArr[0] != 1) {
            return false;
        }
        for (int i11 = 1; i11 < jArr.length; i11++) {
            if (jArr[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final C6017t m13833p(C6017t c6017t) {
        int i11;
        int i12;
        C6017t c6017t2;
        C6017t c6017t3;
        long[] jArr;
        int iM13829e = m13829e();
        if (iM13829e == 0) {
            return this;
        }
        int iM13829e2 = c6017t.m13829e();
        if (iM13829e2 == 0) {
            return c6017t;
        }
        if (iM13829e > iM13829e2) {
            i12 = iM13829e;
            i11 = iM13829e2;
            c6017t3 = this;
            c6017t2 = c6017t;
        } else {
            i11 = iM13829e;
            i12 = iM13829e2;
            c6017t2 = this;
            c6017t3 = c6017t;
        }
        int i13 = (i11 + 63) >>> 6;
        int i14 = (i12 + 63) >>> 6;
        int i15 = ((i11 + i12) + 62) >>> 6;
        if (i13 == 1) {
            long j11 = c6017t2.f26923a[0];
            if (j11 == 1) {
                return c6017t3;
            }
            long[] jArr2 = new long[i15];
            m13824q(j11, c6017t3.f26923a, i14, jArr2);
            return new C6017t(jArr2, i15);
        }
        int i16 = (i12 + 70) >>> 6;
        int[] iArr = new int[16];
        int i17 = i16 << 4;
        long[] jArr3 = new long[i17];
        iArr[1] = i16;
        System.arraycopy(c6017t3.f26923a, 0, jArr3, i16, i14);
        int i18 = 2;
        int i19 = i16;
        while (i18 < 16) {
            int i21 = i19 + i16;
            iArr[i18] = i21;
            if ((i18 & 1) == 0) {
                m13826v(jArr3, i21 >>> 1, jArr3, i21, i16, 1);
                jArr = jArr3;
            } else {
                jArr = jArr3;
                int i22 = i21 - i16;
                for (int i23 = 0; i23 < i16; i23++) {
                    jArr[i21 + i23] = jArr[i16 + i23] ^ jArr[i22 + i23];
                }
            }
            i18++;
            i19 = i21;
            jArr3 = jArr;
        }
        long[] jArr4 = jArr3;
        long[] jArr5 = new long[i17];
        m13826v(jArr4, 0, jArr5, 0, i17, 4);
        long[] jArr6 = c6017t2.f26923a;
        int i24 = i15 << 3;
        long[] jArr7 = new long[i24];
        for (int i25 = 0; i25 < i13; i25++) {
            long j12 = jArr6[i25];
            int i26 = i25;
            while (true) {
                int i27 = iArr[((int) j12) & 15];
                int i28 = iArr[((int) (j12 >>> 4)) & 15];
                for (int i29 = 0; i29 < i16; i29++) {
                    int i31 = i26 + i29;
                    jArr7[i31] = jArr7[i31] ^ (jArr4[i27 + i29] ^ jArr5[i28 + i29]);
                }
                j12 >>>= 8;
                if (j12 == 0) {
                    break;
                }
                i26 += i15;
            }
        }
        while (true) {
            int i32 = i24 - i15;
            if (i32 == 0) {
                return new C6017t(jArr7, i15);
            }
            m13819d(jArr7, i32 - i15, jArr7, i32, i15, 8);
            i24 = i32;
        }
    }

    public final String toString() {
        int iM13831m = m13831m();
        if (iM13831m == 0) {
            return "0";
        }
        int i11 = iM13831m - 1;
        StringBuffer stringBuffer = new StringBuffer(Long.toBinaryString(this.f26923a[i11]));
        while (true) {
            i11--;
            if (i11 < 0) {
                return stringBuffer.toString();
            }
            String binaryString = Long.toBinaryString(this.f26923a[i11]);
            int length = binaryString.length();
            if (length < 64) {
                stringBuffer.append("0000000000000000000000000000000000000000000000000000000000000000".substring(length));
            }
            stringBuffer.append(binaryString);
        }
    }

    public C6017t(long[] jArr) {
        this.f26923a = jArr;
    }

    public C6017t(long[] jArr, int i11) {
        if (i11 == jArr.length) {
            this.f26923a = jArr;
            return;
        }
        long[] jArr2 = new long[i11];
        this.f26923a = jArr2;
        System.arraycopy(jArr, 0, jArr2, 0, i11);
    }
}
