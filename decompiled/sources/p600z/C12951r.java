package p600z;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;

/* JADX INFO: renamed from: z.r */
/* JADX INFO: loaded from: classes.dex */
public final class C12951r {

    /* JADX INFO: renamed from: a */
    public long[] f47890a;

    /* JADX INFO: renamed from: b */
    public long[] f47891b;

    /* JADX INFO: renamed from: c */
    public Object[] f47892c;

    /* JADX INFO: renamed from: d */
    public int f47893d;

    /* JADX INFO: renamed from: e */
    public int f47894e;

    /* JADX INFO: renamed from: f */
    public int f47895f;

    /* JADX INFO: renamed from: a */
    public final int m22463a(int i11) {
        int i12 = this.f47893d;
        int i13 = i11 & i12;
        int i14 = 0;
        while (true) {
            long[] jArr = this.f47890a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j11 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j12 = j11 & ((~j11) << 7) & (-9187201950435737472L);
            if (j12 != 0) {
                return (i13 + (Long.numberOfTrailingZeros(j12) >> 3)) & i12;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m22464b(long j11) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j11) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.f47893d;
        int i14 = (i11 >>> 7) & i13;
        int i15 = 0;
        loop0: while (true) {
            long[] jArr = this.f47890a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j12 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j13 = (((long) i12) * 72340172838076673L) ^ j12;
            for (long j14 = (~j13) & (j13 - 72340172838076673L) & (-9187201950435737472L); j14 != 0; j14 &= j14 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j14) >> 3) + i14) & i13;
                if (this.f47891b[iNumberOfTrailingZeros] == j11) {
                    break loop0;
                }
            }
            if ((j12 & ((~j12) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.f47892c[iNumberOfTrailingZeros];
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m22465c(int i11) {
        long[] jArr;
        int iMax = i11 > 0 ? Math.max(7, AbstractC12934d0.m22421c(i11)) : 0;
        this.f47893d = iMax;
        if (iMax == 0) {
            jArr = AbstractC12934d0.f47848a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC7329l.m15702s(jArr);
        }
        this.f47890a = jArr;
        int i12 = iMax >> 3;
        long j11 = 255 << ((iMax & 7) << 3);
        jArr[i12] = (jArr[i12] & (~j11)) | j11;
        this.f47895f = AbstractC12934d0.m22419a(this.f47893d) - this.f47894e;
        this.f47891b = new long[iMax];
        this.f47892c = new Object[iMax];
    }

    /* JADX INFO: renamed from: d */
    public final void m22466d(long j11, C12955v c12955v) {
        long j12;
        long j13;
        int i11;
        int i12;
        long j14;
        int iNumberOfTrailingZeros;
        long[] jArr;
        Object[] objArr;
        long[] jArr2;
        int i13 = -862048943;
        int iHashCode = Long.hashCode(j11) * (-862048943);
        int i14 = iHashCode ^ (iHashCode << 16);
        int i15 = i14 >>> 7;
        int i16 = i14 & 127;
        int i17 = this.f47893d;
        int i18 = i15 & i17;
        int i19 = 0;
        loop0: while (true) {
            long[] jArr3 = this.f47890a;
            int i21 = i18 >> 3;
            int i22 = (i18 & 7) << 3;
            int i23 = 1;
            long j15 = ((jArr3[i21 + 1] << (64 - i22)) & ((-i22) >> 63)) | (jArr3[i21] >>> i22);
            long j16 = i16;
            int i24 = i19;
            int i25 = 0;
            long j17 = j15 ^ (j16 * 72340172838076673L);
            long j18 = (~j17) & (j17 - 72340172838076673L) & (-9187201950435737472L);
            while (j18 != 0) {
                iNumberOfTrailingZeros = (i18 + (Long.numberOfTrailingZeros(j18) >> 3)) & i17;
                int i26 = i13;
                if (this.f47891b[iNumberOfTrailingZeros] == j11) {
                    break loop0;
                }
                j18 &= j18 - 1;
                i13 = i26;
            }
            int i27 = i13;
            if ((((~j15) << 6) & j15 & (-9187201950435737472L)) != 0) {
                int iM22463a = m22463a(i15);
                if (this.f47895f != 0 || ((this.f47890a[iM22463a >> 3] >> ((iM22463a & 7) << 3)) & 255) == 254) {
                    j12 = 255;
                    j13 = j16;
                    i11 = 0;
                    i12 = 1;
                    j14 = 128;
                } else {
                    int i28 = this.f47893d;
                    if (i28 > 8) {
                        j14 = 128;
                        if (Long.compareUnsigned(((long) this.f47894e) * 32, ((long) i28) * 25) <= 0) {
                            long[] jArr4 = this.f47890a;
                            int i29 = this.f47893d;
                            long[] jArr5 = this.f47891b;
                            Object[] objArr2 = this.f47892c;
                            int i31 = (i29 + 7) >> 3;
                            j12 = 255;
                            int i32 = 0;
                            while (i32 < i31) {
                                long j19 = jArr4[i32] & (-9187201950435737472L);
                                jArr4[i32] = (-72340172838076674L) & ((~j19) + (j19 >>> 7));
                                i32++;
                                i23 = i23;
                                i25 = i25;
                                j16 = j16;
                            }
                            j13 = j16;
                            i11 = i25;
                            int i33 = i23;
                            char c11 = 7;
                            int iM15707x = AbstractC7329l.m15707x(jArr4);
                            int i34 = iM15707x - 1;
                            long j21 = 72057594037927935L;
                            jArr4[i34] = (jArr4[i34] & 72057594037927935L) | (-72057594037927936L);
                            jArr4[iM15707x] = jArr4[i11];
                            int i35 = i11;
                            while (i35 != i29) {
                                int i36 = i35 >> 3;
                                int i37 = (i35 & 7) << 3;
                                long j22 = (jArr4[i36] >> i37) & 255;
                                if (j22 != 128 && j22 == 254) {
                                    int iHashCode2 = Long.hashCode(jArr5[i35]) * i27;
                                    int i38 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i39 = i38 >>> 7;
                                    int iM22463a2 = m22463a(i39);
                                    int i41 = i39 & i29;
                                    char c12 = c11;
                                    if (((iM22463a2 - i41) & i29) / 8 == ((i35 - i41) & i29) / 8) {
                                        int i42 = i33;
                                        long j23 = j21;
                                        jArr4[i36] = (((long) (i38 & 127)) << i37) | (jArr4[i36] & (~(255 << i37)));
                                        jArr4[jArr4.length - i42] = (jArr4[i11] & j23) | Long.MIN_VALUE;
                                        i35++;
                                        i33 = i42;
                                        c11 = c12;
                                        j21 = j23;
                                    } else {
                                        int i43 = i33;
                                        long j24 = j21;
                                        int i44 = iM22463a2 >> 3;
                                        long j25 = jArr4[i44];
                                        int i45 = (iM22463a2 & 7) << 3;
                                        if (((j25 >> i45) & 255) == 128) {
                                            jArr2 = jArr5;
                                            objArr = objArr2;
                                            jArr4[i44] = (j25 & (~(255 << i45))) | (((long) (i38 & 127)) << i45);
                                            jArr4[i36] = (jArr4[i36] & (~(255 << i37))) | (128 << i37);
                                            jArr2[iM22463a2] = jArr2[i35];
                                            jArr2[i35] = 0;
                                            objArr[iM22463a2] = objArr[i35];
                                            objArr[i35] = null;
                                        } else {
                                            objArr = objArr2;
                                            jArr2 = jArr5;
                                            jArr4[i44] = (((long) (i38 & 127)) << i45) | (j25 & (~(255 << i45)));
                                            long j26 = jArr2[iM22463a2];
                                            jArr2[iM22463a2] = jArr2[i35];
                                            jArr2[i35] = j26;
                                            Object obj = objArr[iM22463a2];
                                            objArr[iM22463a2] = objArr[i35];
                                            objArr[i35] = obj;
                                            i35--;
                                        }
                                        jArr4[jArr4.length - 1] = (jArr4[i11] & j24) | Long.MIN_VALUE;
                                        i35++;
                                        jArr5 = jArr2;
                                        i33 = i43;
                                        c11 = c12;
                                        j21 = j24;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    i35++;
                                }
                            }
                            i12 = i33;
                            this.f47895f = AbstractC12934d0.m22419a(this.f47893d) - this.f47894e;
                        }
                        iM22463a = m22463a(i15);
                    } else {
                        j14 = 128;
                    }
                    j12 = 255;
                    j13 = j16;
                    i11 = 0;
                    i12 = 1;
                    int iM22420b = AbstractC12934d0.m22420b(this.f47893d);
                    long[] jArr6 = this.f47890a;
                    long[] jArr7 = this.f47891b;
                    Object[] objArr3 = this.f47892c;
                    int i46 = this.f47893d;
                    m22465c(iM22420b);
                    long[] jArr8 = this.f47890a;
                    long[] jArr9 = this.f47891b;
                    Object[] objArr4 = this.f47892c;
                    int i47 = this.f47893d;
                    int i48 = 0;
                    while (i48 < i46) {
                        if (((jArr6[i48 >> 3] >> ((i48 & 7) << 3)) & 255) < j14) {
                            long j27 = jArr7[i48];
                            int iHashCode3 = Long.hashCode(j27) * i27;
                            int i49 = iHashCode3 ^ (iHashCode3 << 16);
                            int iM22463a3 = m22463a(i49 >>> 7);
                            jArr = jArr8;
                            long j28 = i49 & 127;
                            int i51 = iM22463a3 >> 3;
                            int i52 = (iM22463a3 & 7) << 3;
                            long j29 = (jArr[i51] & (~(255 << i52))) | (j28 << i52);
                            jArr[i51] = j29;
                            jArr[(((iM22463a3 - 7) & i47) + (i47 & 7)) >> 3] = j29;
                            jArr9[iM22463a3] = j27;
                            objArr4[iM22463a3] = objArr3[i48];
                        } else {
                            jArr = jArr8;
                        }
                        i48++;
                        jArr6 = jArr6;
                        jArr8 = jArr;
                    }
                    iM22463a = m22463a(i15);
                }
                iNumberOfTrailingZeros = iM22463a;
                this.f47894e++;
                int i53 = this.f47895f;
                long[] jArr10 = this.f47890a;
                int i54 = iNumberOfTrailingZeros >> 3;
                long j31 = jArr10[i54];
                int i55 = (iNumberOfTrailingZeros & 7) << 3;
                if (((j31 >> i55) & j12) != j14) {
                    i12 = i11;
                }
                this.f47895f = i53 - i12;
                int i56 = this.f47893d;
                long j32 = (j31 & (~(j12 << i55))) | (j13 << i55);
                jArr10[i54] = j32;
                jArr10[(((iNumberOfTrailingZeros - 7) & i56) + (i56 & 7)) >> 3] = j32;
                break;
            }
            i19 = i24 + 8;
            i18 = (i18 + i19) & i17;
            i13 = i27;
        }
        this.f47891b[iNumberOfTrailingZeros] = j11;
        this.f47892c[iNumberOfTrailingZeros] = c12955v;
    }

    public final boolean equals(Object obj) {
        long[] jArr;
        long[] jArr2;
        Object[] objArr;
        boolean z9;
        long[] jArr3;
        long[] jArr4;
        long j11;
        long j12;
        Object[] objArr2;
        int i11;
        if (obj != this) {
            if (obj instanceof C12951r) {
                C12951r c12951r = (C12951r) obj;
                if (c12951r.f47894e == this.f47894e) {
                    long[] jArr5 = this.f47891b;
                    Object[] objArr3 = this.f47892c;
                    long[] jArr6 = this.f47890a;
                    int length = jArr6.length - 2;
                    if (length >= 0) {
                        int i12 = 0;
                        while (true) {
                            long j13 = jArr6[i12];
                            char c11 = 7;
                            long j14 = -9187201950435737472L;
                            if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i13 = 8;
                                int i14 = 8 - ((~(i12 - length)) >>> 31);
                                int i15 = 0;
                                while (i15 < i14) {
                                    if ((j13 & 255) < 128) {
                                        int i16 = (i12 << 3) + i15;
                                        jArr4 = jArr5;
                                        long j15 = jArr4[i16];
                                        Object obj2 = objArr3[i16];
                                        if (obj2 != null) {
                                            jArr3 = jArr6;
                                            j11 = j13;
                                            j12 = j14;
                                            objArr2 = objArr3;
                                            if (!obj2.equals(c12951r.m22464b(j15))) {
                                                return false;
                                            }
                                        } else {
                                            if (c12951r.m22464b(j15) != null) {
                                                return false;
                                            }
                                            int iHashCode = Long.hashCode(j15) * (-862048943);
                                            int i17 = iHashCode ^ (iHashCode << 16);
                                            int i18 = i17 & 127;
                                            j12 = j14;
                                            int i19 = c12951r.f47893d;
                                            int i21 = (i17 >>> 7) & i19;
                                            int i22 = 0;
                                            while (true) {
                                                long[] jArr7 = c12951r.f47890a;
                                                int i23 = i21 >> 3;
                                                jArr3 = jArr6;
                                                int i24 = (i21 & 7) << 3;
                                                long j16 = jArr7[i23] >>> i24;
                                                long j17 = jArr7[i23 + 1] << (64 - i24);
                                                int i25 = i21;
                                                objArr2 = objArr3;
                                                long j18 = j16 | (j17 & ((-i24) >> 63));
                                                j11 = j13;
                                                long j19 = (((long) i18) * 72340172838076673L) ^ j18;
                                                for (long j21 = (j19 - 72340172838076673L) & (~j19) & j12; j21 != 0; j21 &= j21 - 1) {
                                                    int iNumberOfTrailingZeros = (i25 + (Long.numberOfTrailingZeros(j21) >> 3)) & i19;
                                                    if (c12951r.f47891b[iNumberOfTrailingZeros] == j15) {
                                                        i11 = iNumberOfTrailingZeros;
                                                        break;
                                                    }
                                                }
                                                if ((j18 & ((~j18) << 6) & j12) != 0) {
                                                    i11 = -1;
                                                    break;
                                                }
                                                i22 += 8;
                                                i21 = (i25 + i22) & i19;
                                                objArr3 = objArr2;
                                                jArr6 = jArr3;
                                                j13 = j11;
                                            }
                                            if (!(i11 >= 0)) {
                                                return false;
                                            }
                                        }
                                    } else {
                                        jArr3 = jArr6;
                                        jArr4 = jArr5;
                                        j11 = j13;
                                        j12 = j14;
                                        objArr2 = objArr3;
                                    }
                                    j13 = j11 >> i13;
                                    i15++;
                                    c11 = c11;
                                    objArr3 = objArr2;
                                    jArr5 = jArr4;
                                    j14 = j12;
                                    jArr6 = jArr3;
                                    i13 = i13;
                                }
                                jArr = jArr6;
                                jArr2 = jArr5;
                                int i26 = i13;
                                z9 = true;
                                objArr = objArr3;
                                if (i14 != i26) {
                                    return true;
                                }
                            } else {
                                jArr = jArr6;
                                jArr2 = jArr5;
                                objArr = objArr3;
                                z9 = true;
                            }
                            if (i12 == length) {
                                return z9;
                            }
                            i12++;
                            objArr3 = objArr;
                            jArr5 = jArr2;
                            jArr6 = jArr;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long[] jArr = this.f47891b;
        Object[] objArr = this.f47892c;
        long[] jArr2 = this.f47890a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return 0;
        }
        int i11 = 0;
        int iHashCode = 0;
        while (true) {
            long j11 = jArr2[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        int i14 = (i11 << 3) + i13;
                        long j12 = jArr[i14];
                        Object obj = objArr[i14];
                        iHashCode += (obj != null ? obj.hashCode() : 0) ^ Long.hashCode(j12);
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return iHashCode;
                }
            }
            if (i11 == length) {
                return iHashCode;
            }
            i11++;
        }
    }

    public final String toString() {
        int i11;
        int i12;
        if (this.f47894e == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder("{");
        long[] jArr = this.f47891b;
        Object[] objArr = this.f47892c;
        long[] jArr2 = this.f47890a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i13 = 0;
            int i14 = 0;
            while (true) {
                long j11 = jArr2[i13];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i15 = 8 - ((~(i13 - length)) >>> 31);
                    int i16 = 0;
                    while (i16 < i15) {
                        if ((255 & j11) < 128) {
                            int i17 = (i13 << 3) + i16;
                            i12 = i13;
                            long j12 = jArr[i17];
                            Object obj = objArr[i17];
                            sb2.append(j12);
                            sb2.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb2.append(obj);
                            i14++;
                            if (i14 < this.f47894e) {
                                sb2.append(ArcCommonLog.TAG_COMMA);
                            }
                        } else {
                            i12 = i13;
                        }
                        j11 >>= 8;
                        i16++;
                        i13 = i12;
                    }
                    int i18 = i13;
                    if (i15 != 8) {
                        break;
                    }
                    i11 = i18;
                } else {
                    i11 = i13;
                }
                if (i11 == length) {
                    break;
                }
                i13 = i11 + 1;
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }
}
