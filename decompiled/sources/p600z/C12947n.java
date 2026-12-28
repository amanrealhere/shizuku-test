package p600z;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;

/* JADX INFO: renamed from: z.n */
/* JADX INFO: loaded from: classes.dex */
public final class C12947n {

    /* JADX INFO: renamed from: a */
    public long[] f47871a = AbstractC12934d0.f47848a;

    /* JADX INFO: renamed from: b */
    public int[] f47872b;

    /* JADX INFO: renamed from: c */
    public int[] f47873c;

    /* JADX INFO: renamed from: d */
    public int f47874d;

    /* JADX INFO: renamed from: e */
    public int f47875e;

    /* JADX INFO: renamed from: f */
    public int f47876f;

    public C12947n() {
        int[] iArr = AbstractC12944k.f47866a;
        this.f47872b = iArr;
        this.f47873c = iArr;
        m22445d(AbstractC12934d0.m22422d(6));
    }

    /* JADX INFO: renamed from: a */
    public final void m22442a() {
        this.f47875e = 0;
        long[] jArr = this.f47871a;
        if (jArr != AbstractC12934d0.f47848a) {
            AbstractC7329l.m15702s(jArr);
            long[] jArr2 = this.f47871a;
            int i11 = this.f47874d;
            int i12 = i11 >> 3;
            long j11 = 255 << ((i11 & 7) << 3);
            jArr2[i12] = (jArr2[i12] & (~j11)) | j11;
        }
        this.f47876f = AbstractC12934d0.m22419a(this.f47874d) - this.f47875e;
    }

    /* JADX INFO: renamed from: b */
    public final int m22443b(int i11) {
        int i12 = this.f47874d;
        int i13 = i11 & i12;
        int i14 = 0;
        while (true) {
            long[] jArr = this.f47871a;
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

    /* JADX INFO: renamed from: c */
    public final int m22444c(int i11) {
        int iHashCode = Integer.hashCode(i11) * (-862048943);
        int i12 = iHashCode ^ (iHashCode << 16);
        int i13 = i12 & 127;
        int i14 = this.f47874d;
        int i15 = (i12 >>> 7) & i14;
        int i16 = 0;
        while (true) {
            long[] jArr = this.f47871a;
            int i17 = i15 >> 3;
            int i18 = (i15 & 7) << 3;
            long j11 = ((jArr[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr[i17] >>> i18);
            long j12 = (((long) i13) * 72340172838076673L) ^ j11;
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i15) & i14;
                if (this.f47872b[iNumberOfTrailingZeros] == i11) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j11 & ((~j11) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i16 += 8;
            i15 = (i15 + i16) & i14;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m22445d(int i11) {
        long[] jArr;
        int iMax = i11 > 0 ? Math.max(7, AbstractC12934d0.m22421c(i11)) : 0;
        this.f47874d = iMax;
        if (iMax == 0) {
            jArr = AbstractC12934d0.f47848a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC7329l.m15702s(jArr);
        }
        this.f47871a = jArr;
        int i12 = iMax >> 3;
        long j11 = 255 << ((iMax & 7) << 3);
        jArr[i12] = (jArr[i12] & (~j11)) | j11;
        this.f47876f = AbstractC12934d0.m22419a(this.f47874d) - this.f47875e;
        this.f47872b = new int[iMax];
        this.f47873c = new int[iMax];
    }

    /* JADX INFO: renamed from: e */
    public final void m22446e(int i11, int i12) {
        long j11;
        long j12;
        int i13;
        int i14;
        long j13;
        int iNumberOfTrailingZeros;
        long[] jArr;
        int[] iArr;
        int[] iArr2;
        int i15 = i11;
        int i16 = -862048943;
        int iHashCode = Integer.hashCode(i15) * (-862048943);
        int i17 = iHashCode ^ (iHashCode << 16);
        int i18 = i17 >>> 7;
        int i19 = i17 & 127;
        int i21 = this.f47874d;
        int i22 = i18 & i21;
        int i23 = 0;
        loop0: while (true) {
            long[] jArr2 = this.f47871a;
            int i24 = i22 >> 3;
            int i25 = (i22 & 7) << 3;
            int i26 = 1;
            int i27 = i23;
            int i28 = 0;
            long j14 = (((-i25) >> 63) & (jArr2[i24 + 1] << (64 - i25))) | (jArr2[i24] >>> i25);
            long j15 = i19;
            long j16 = j14 ^ (j15 * 72340172838076673L);
            long j17 = (j16 - 72340172838076673L) & (~j16) & (-9187201950435737472L);
            while (j17 != 0) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j17) >> 3) + i22) & i21;
                int i29 = i16;
                if (this.f47872b[iNumberOfTrailingZeros] == i15) {
                    break loop0;
                }
                j17 &= j17 - 1;
                i16 = i29;
            }
            int i31 = i16;
            if ((j14 & ((~j14) << 6) & (-9187201950435737472L)) != 0) {
                int iM22443b = m22443b(i18);
                long j18 = 255;
                if (this.f47876f != 0 || ((this.f47871a[iM22443b >> 3] >> ((iM22443b & 7) << 3)) & 255) == 254) {
                    j11 = j15;
                    j12 = 255;
                    i13 = 1;
                    i14 = 0;
                    j13 = 128;
                } else {
                    int i32 = this.f47874d;
                    if (i32 > 8) {
                        j13 = 128;
                        if (Long.compareUnsigned(((long) this.f47875e) * 32, ((long) i32) * 25) <= 0) {
                            long[] jArr3 = this.f47871a;
                            int i33 = this.f47874d;
                            int[] iArr3 = this.f47872b;
                            int[] iArr4 = this.f47873c;
                            int i34 = (i33 + 7) >> 3;
                            int i35 = 0;
                            while (i35 < i34) {
                                long j19 = jArr3[i35] & (-9187201950435737472L);
                                jArr3[i35] = (-72340172838076674L) & ((~j19) + (j19 >>> 7));
                                i35++;
                                j18 = j18;
                                j15 = j15;
                            }
                            j11 = j15;
                            j12 = j18;
                            char c11 = 7;
                            int iM15707x = AbstractC7329l.m15707x(jArr3);
                            int i36 = iM15707x - 1;
                            jArr3[i36] = (jArr3[i36] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iM15707x] = jArr3[0];
                            int i37 = 0;
                            while (i37 != i33) {
                                int i38 = i37 >> 3;
                                int i39 = (i37 & 7) << 3;
                                long j21 = (jArr3[i38] >> i39) & j12;
                                if (j21 != 128 && j21 == 254) {
                                    int iHashCode2 = Integer.hashCode(iArr3[i37]) * i31;
                                    int i41 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i42 = i41 >>> 7;
                                    int iM22443b2 = m22443b(i42);
                                    int i43 = i42 & i33;
                                    char c12 = c11;
                                    if (((iM22443b2 - i43) & i33) / 8 == ((i37 - i43) & i33) / 8) {
                                        int i44 = i28;
                                        jArr3[i38] = (((long) (i41 & 127)) << i39) | (jArr3[i38] & (~(j12 << i39)));
                                        jArr3[jArr3.length - 1] = (jArr3[i44] & 72057594037927935L) | Long.MIN_VALUE;
                                        i37++;
                                        i26 = i26;
                                        c11 = c12;
                                        i28 = i44;
                                    } else {
                                        int i45 = i26;
                                        int i46 = i28;
                                        int i47 = iM22443b2 >> 3;
                                        long j22 = jArr3[i47];
                                        int i48 = (iM22443b2 & 7) << 3;
                                        if (((j22 >> i48) & j12) == 128) {
                                            iArr = iArr3;
                                            iArr2 = iArr4;
                                            jArr3[i47] = ((~(j12 << i48)) & j22) | (((long) (i41 & 127)) << i48);
                                            jArr3[i38] = (jArr3[i38] & (~(j12 << i39))) | (128 << i39);
                                            iArr[iM22443b2] = iArr[i37];
                                            iArr[i37] = i46;
                                            iArr2[iM22443b2] = iArr2[i37];
                                            iArr2[i37] = i46;
                                        } else {
                                            iArr = iArr3;
                                            iArr2 = iArr4;
                                            jArr3[i47] = (((long) (i41 & 127)) << i48) | ((~(j12 << i48)) & j22);
                                            int i49 = iArr[iM22443b2];
                                            iArr[iM22443b2] = iArr[i37];
                                            iArr[i37] = i49;
                                            int i51 = iArr2[iM22443b2];
                                            iArr2[iM22443b2] = iArr2[i37];
                                            iArr2[i37] = i51;
                                            i37--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[i46] & 72057594037927935L) | Long.MIN_VALUE;
                                        i37++;
                                        i26 = i45;
                                        c11 = c12;
                                        i28 = i46;
                                        iArr3 = iArr;
                                        iArr4 = iArr2;
                                    }
                                } else {
                                    i37++;
                                }
                            }
                            i13 = i26;
                            i14 = i28;
                            this.f47876f = AbstractC12934d0.m22419a(this.f47874d) - this.f47875e;
                        }
                        iM22443b = m22443b(i18);
                    } else {
                        j13 = 128;
                    }
                    j11 = j15;
                    j12 = 255;
                    i13 = 1;
                    i14 = 0;
                    int iM22420b = AbstractC12934d0.m22420b(this.f47874d);
                    long[] jArr4 = this.f47871a;
                    int[] iArr5 = this.f47872b;
                    int[] iArr6 = this.f47873c;
                    int i52 = this.f47874d;
                    m22445d(iM22420b);
                    long[] jArr5 = this.f47871a;
                    int[] iArr7 = this.f47872b;
                    int[] iArr8 = this.f47873c;
                    int i53 = this.f47874d;
                    int i54 = 0;
                    while (i54 < i52) {
                        if (((jArr4[i54 >> 3] >> ((i54 & 7) << 3)) & 255) < j13) {
                            int i55 = iArr5[i54];
                            int iHashCode3 = Integer.hashCode(i55) * i31;
                            int i56 = iHashCode3 ^ (iHashCode3 << 16);
                            int iM22443b3 = m22443b(i56 >>> 7);
                            jArr = jArr5;
                            long j23 = i56 & 127;
                            int i57 = iM22443b3 >> 3;
                            int i58 = (iM22443b3 & 7) << 3;
                            long j24 = (jArr[i57] & (~(255 << i58))) | (j23 << i58);
                            jArr[i57] = j24;
                            jArr[(((iM22443b3 - 7) & i53) + (i53 & 7)) >> 3] = j24;
                            iArr7[iM22443b3] = i55;
                            iArr8[iM22443b3] = iArr6[i54];
                        } else {
                            jArr = jArr5;
                        }
                        i54++;
                        jArr5 = jArr;
                    }
                    iM22443b = m22443b(i18);
                }
                this.f47875e++;
                int i59 = this.f47876f;
                long[] jArr6 = this.f47871a;
                int i60 = iM22443b >> 3;
                long j25 = jArr6[i60];
                int i61 = (iM22443b & 7) << 3;
                if (((j25 >> i61) & j12) == j13) {
                    i14 = i13;
                }
                this.f47876f = i59 - i14;
                int i62 = this.f47874d;
                long j26 = (j25 & (~(j12 << i61))) | (j11 << i61);
                jArr6[i60] = j26;
                jArr6[(((iM22443b - 7) & i62) + (i62 & 7)) >> 3] = j26;
                iNumberOfTrailingZeros = ~iM22443b;
                break;
            }
            i23 = i27 + 8;
            i22 = (i22 + i23) & i21;
            i15 = i11;
            i16 = i31;
        }
        if (iNumberOfTrailingZeros < 0) {
            iNumberOfTrailingZeros = ~iNumberOfTrailingZeros;
        }
        this.f47872b[iNumberOfTrailingZeros] = i11;
        this.f47873c[iNumberOfTrailingZeros] = i12;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0064 A[LOOP:0: B:14:0x0023->B:28:0x0064, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x0067 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C12947n)) {
            return false;
        }
        C12947n c12947n = (C12947n) obj;
        if (c12947n.f47875e != this.f47875e) {
            return false;
        }
        int[] iArr = this.f47872b;
        int[] iArr2 = this.f47873c;
        long[] jArr = this.f47871a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            loop0: while (true) {
                long j11 = jArr[i11];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j11) < 128) {
                            int i14 = (i11 << 3) + i13;
                            int i15 = iArr[i14];
                            int i16 = iArr2[i14];
                            int iM22444c = c12947n.m22444c(i15);
                            if (iM22444c < 0 || i16 != c12947n.f47873c[iM22444c]) {
                                break loop0;
                            }
                        }
                        j11 >>= 8;
                    }
                    if (i12 == 8) {
                        if (i11 != length) {
                            i11++;
                        }
                    }
                } else if (i11 != length) {
                    i11++;
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int[] iArr = this.f47872b;
        int[] iArr2 = this.f47873c;
        long[] jArr = this.f47871a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i11 = 0;
        int iHashCode = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        int i14 = (i11 << 3) + i13;
                        int i15 = iArr[i14];
                        iHashCode += Integer.hashCode(iArr2[i14]) ^ Integer.hashCode(i15);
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

    /* JADX WARN: Code duplicated, block: B:20:0x0066 A[DONT_INVERT, PHI: r8
      0x0066: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:19:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0068 A[LOOP:0: B:9:0x001e->B:21:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x006b A[EDGE_INSN: B:25:0x006b->B:22:0x006b BREAK  A[LOOP:0: B:9:0x001e->B:21:0x0068], SYNTHETIC] */
    public final String toString() {
        if (this.f47875e == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder("{");
        int[] iArr = this.f47872b;
        int[] iArr2 = this.f47873c;
        long[] jArr = this.f47871a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            int i12 = 0;
            while (true) {
                long j11 = jArr[i11];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i11 != length) {
                        break;
                        break;
                    }
                    i11++;
                } else {
                    int i13 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i14 = 0; i14 < i13; i14++) {
                        if ((255 & j11) < 128) {
                            int i15 = (i11 << 3) + i14;
                            int i16 = iArr[i15];
                            int i17 = iArr2[i15];
                            sb2.append(i16);
                            sb2.append("=");
                            sb2.append(i17);
                            i12++;
                            if (i12 < this.f47875e) {
                                sb2.append(ArcCommonLog.TAG_COMMA);
                            }
                        }
                        j11 >>= 8;
                    }
                    if (i13 != 8) {
                        break;
                    }
                    if (i11 != length) {
                        break;
                    }
                    i11++;
                }
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }
}
