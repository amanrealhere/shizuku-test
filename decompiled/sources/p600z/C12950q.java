package p600z;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p001a0.AbstractC0001a;

/* JADX INFO: renamed from: z.q */
/* JADX INFO: loaded from: classes.dex */
public final class C12950q {

    /* JADX INFO: renamed from: a */
    public long[] f47885a;

    /* JADX INFO: renamed from: b */
    public int[] f47886b;

    /* JADX INFO: renamed from: c */
    public int f47887c;

    /* JADX INFO: renamed from: d */
    public int f47888d;

    /* JADX INFO: renamed from: e */
    public int f47889e;

    public C12950q(int i11) {
        this.f47885a = AbstractC12934d0.f47848a;
        this.f47886b = AbstractC12944k.f47866a;
        if (i11 >= 0) {
            m22461e(AbstractC12934d0.m22422d(i11));
        } else {
            AbstractC0001a.m5c("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v9, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [int] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX INFO: renamed from: a */
    public final boolean m22457a(int i11) {
        long j11;
        boolean z9;
        long j12;
        int iNumberOfTrailingZeros;
        long[] jArr;
        int[] iArr;
        int i12;
        int i13 = this.f47888d;
        int i14 = -862048943;
        int iHashCode = Integer.hashCode(i11) * (-862048943);
        int i15 = iHashCode ^ (iHashCode << 16);
        int i16 = i15 >>> 7;
        int i17 = i15 & 127;
        int i18 = this.f47887c;
        int i19 = i16 & i18;
        int i21 = 0;
        loop0: while (true) {
            long[] jArr2 = this.f47885a;
            int i22 = i19 >> 3;
            int i23 = (i19 & 7) << 3;
            boolean z11 = true;
            int i24 = i21;
            long j13 = (((-i23) >> 63) & (jArr2[i22 + 1] << (64 - i23))) | (jArr2[i22] >>> i23);
            long j14 = i17;
            long j15 = j13 ^ (j14 * 72340172838076673L);
            long j16 = (j15 - 72340172838076673L) & (~j15) & (-9187201950435737472L);
            while (j16 != 0) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j16) >> 3) + i19) & i18;
                int i25 = i14;
                if (this.f47886b[iNumberOfTrailingZeros] == i11) {
                    z9 = true;
                    break loop0;
                }
                j16 &= j16 - 1;
                i14 = i25;
            }
            int i26 = i14;
            long j17 = j13 & ((~j13) << 6) & (-9187201950435737472L);
            char c11 = '\b';
            if (j17 != 0) {
                int iM22460d = m22460d(i16);
                long j18 = 255;
                if (this.f47889e != 0 || ((this.f47885a[iM22460d >> 3] >> ((iM22460d & 7) << 3)) & 255) == 254) {
                    j11 = 255;
                    z9 = true;
                    j12 = 128;
                } else {
                    int i27 = this.f47887c;
                    if (i27 > 8) {
                        j12 = 128;
                        if (Long.compareUnsigned(((long) this.f47888d) * 32, ((long) i27) * 25) <= 0) {
                            long[] jArr3 = this.f47885a;
                            int i28 = this.f47887c;
                            int[] iArr2 = this.f47886b;
                            int i29 = (i28 + 7) >> 3;
                            int i31 = 0;
                            while (i31 < i29) {
                                char c12 = c11;
                                long j19 = jArr3[i31] & (-9187201950435737472L);
                                jArr3[i31] = (-72340172838076674L) & ((~j19) + (j19 >>> 7));
                                i31++;
                                j18 = j18;
                                c11 = c12;
                            }
                            j11 = j18;
                            int iM15707x = AbstractC7329l.m15707x(jArr3);
                            int i32 = iM15707x - 1;
                            jArr3[i32] = (jArr3[i32] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iM15707x] = jArr3[0];
                            int i33 = 0;
                            while (i33 != i28) {
                                int i34 = i33 >> 3;
                                int i35 = (i33 & 7) << 3;
                                long j21 = (jArr3[i34] >> i35) & j11;
                                if (j21 != 128 && j21 == 254) {
                                    int iHashCode2 = Integer.hashCode(iArr2[i33]) * i26;
                                    int i36 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i37 = i36 >>> 7;
                                    int iM22460d2 = m22460d(i37);
                                    int i38 = i37 & i28;
                                    boolean z12 = z11;
                                    if (((iM22460d2 - i38) & i28) / 8 == ((i33 - i38) & i28) / 8) {
                                        iArr = iArr2;
                                        jArr3[i34] = ((~(j11 << i35)) & jArr3[i34]) | (((long) (i36 & 127)) << i35);
                                        jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i33++;
                                    } else {
                                        iArr = iArr2;
                                        int i39 = i33;
                                        int i41 = iM22460d2 >> 3;
                                        long j22 = jArr3[i41];
                                        int i42 = (iM22460d2 & 7) << 3;
                                        if (((j22 >> i42) & j11) == 128) {
                                            jArr3[i41] = (j22 & (~(j11 << i42))) | (((long) (i36 & 127)) << i42);
                                            jArr3[i34] = (jArr3[i34] & (~(j11 << i35))) | (128 << i35);
                                            iArr[iM22460d2] = iArr[i39];
                                            iArr[i39] = 0;
                                            i12 = i39;
                                        } else {
                                            jArr3[i41] = (((long) (i36 & 127)) << i42) | (j22 & (~(j11 << i42)));
                                            int i43 = iArr[iM22460d2];
                                            iArr[iM22460d2] = iArr[i39];
                                            iArr[i39] = i43;
                                            i12 = i39 - 1;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i33 = i12 + 1;
                                    }
                                    iArr2 = iArr;
                                    z11 = z12;
                                } else {
                                    i33++;
                                }
                            }
                            z9 = z11;
                            this.f47889e = AbstractC12934d0.m22419a(this.f47887c) - this.f47888d;
                        }
                        iM22460d = m22460d(i16);
                    } else {
                        j12 = 128;
                    }
                    j11 = 255;
                    z9 = true;
                    int iM22420b = AbstractC12934d0.m22420b(this.f47887c);
                    long[] jArr4 = this.f47885a;
                    int[] iArr3 = this.f47886b;
                    int i44 = this.f47887c;
                    m22461e(iM22420b);
                    long[] jArr5 = this.f47885a;
                    int[] iArr4 = this.f47886b;
                    int i45 = this.f47887c;
                    int i46 = 0;
                    while (i46 < i44) {
                        if (((jArr4[i46 >> 3] >> ((i46 & 7) << 3)) & 255) < j12) {
                            int i47 = iArr3[i46];
                            int iHashCode3 = Integer.hashCode(i47) * i26;
                            int i48 = iHashCode3 ^ (iHashCode3 << 16);
                            int iM22460d3 = m22460d(i48 >>> 7);
                            jArr = jArr5;
                            long j23 = i48 & 127;
                            int i49 = iM22460d3 >> 3;
                            int i51 = (iM22460d3 & 7) << 3;
                            long j24 = (jArr[i49] & (~(255 << i51))) | (j23 << i51);
                            jArr[i49] = j24;
                            jArr[(((iM22460d3 - 7) & i45) + (i45 & 7)) >> 3] = j24;
                            iArr4[iM22460d3] = i47;
                        } else {
                            jArr = jArr5;
                        }
                        i46++;
                        jArr4 = jArr4;
                        jArr5 = jArr;
                    }
                    iM22460d = m22460d(i16);
                }
                iNumberOfTrailingZeros = iM22460d;
                this.f47888d++;
                int i52 = this.f47889e;
                long[] jArr6 = this.f47885a;
                int i53 = iNumberOfTrailingZeros >> 3;
                long j25 = jArr6[i53];
                int i54 = (iNumberOfTrailingZeros & 7) << 3;
                this.f47889e = i52 - (((j25 >> i54) & j11) == j12 ? z9 : 0);
                int i55 = this.f47887c;
                long j26 = (j25 & (~(j11 << i54))) | (j14 << i54);
                jArr6[i53] = j26;
                jArr6[(((iNumberOfTrailingZeros - 7) & i55) + (i55 & 7)) >> 3] = j26;
                break;
            }
            i21 = i24 + 8;
            i19 = (i19 + i21) & i18;
            i14 = i26;
        }
        this.f47886b[iNumberOfTrailingZeros] = i11;
        if (this.f47888d != i13) {
            return z9;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m22458b() {
        this.f47888d = 0;
        long[] jArr = this.f47885a;
        if (jArr != AbstractC12934d0.f47848a) {
            AbstractC7329l.m15702s(jArr);
            long[] jArr2 = this.f47885a;
            int i11 = this.f47887c;
            int i12 = i11 >> 3;
            long j11 = 255 << ((i11 & 7) << 3);
            jArr2[i12] = (jArr2[i12] & (~j11)) | j11;
        }
        this.f47889e = AbstractC12934d0.m22419a(this.f47887c) - this.f47888d;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m22459c(int i11) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i11) * (-862048943);
        int i12 = iHashCode ^ (iHashCode << 16);
        int i13 = i12 & 127;
        int i14 = this.f47887c;
        int i15 = (i12 >>> 7) & i14;
        int i16 = 0;
        loop0: while (true) {
            long[] jArr = this.f47885a;
            int i17 = i15 >> 3;
            int i18 = (i15 & 7) << 3;
            long j11 = ((jArr[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr[i17] >>> i18);
            long j12 = (((long) i13) * 72340172838076673L) ^ j11;
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i15) & i14;
                if (this.f47886b[iNumberOfTrailingZeros] == i11) {
                    break loop0;
                }
            }
            if ((j11 & ((~j11) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i16 += 8;
            i15 = (i15 + i16) & i14;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m22460d(int i11) {
        int i12 = this.f47887c;
        int i13 = i11 & i12;
        int i14 = 0;
        while (true) {
            long[] jArr = this.f47885a;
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

    /* JADX INFO: renamed from: e */
    public final void m22461e(int i11) {
        long[] jArr;
        int iMax = i11 > 0 ? Math.max(7, AbstractC12934d0.m22421c(i11)) : 0;
        this.f47887c = iMax;
        if (iMax == 0) {
            jArr = AbstractC12934d0.f47848a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC7329l.m15702s(jArr);
        }
        this.f47885a = jArr;
        int i12 = iMax >> 3;
        long j11 = 255 << ((iMax & 7) << 3);
        jArr[i12] = (jArr[i12] & (~j11)) | j11;
        this.f47889e = AbstractC12934d0.m22419a(this.f47887c) - this.f47888d;
        this.f47886b = new int[iMax];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0056 A[LOOP:0: B:14:0x001d->B:26:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0059 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C12950q)) {
            return false;
        }
        C12950q c12950q = (C12950q) obj;
        if (c12950q.f47888d != this.f47888d) {
            return false;
        }
        int[] iArr = this.f47886b;
        long[] jArr = this.f47885a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j11 = jArr[i11];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j11) < 128 && !c12950q.m22459c(iArr[(i11 << 3) + i13])) {
                            return false;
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
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m22462f(int i11) {
        this.f47888d--;
        long[] jArr = this.f47885a;
        int i12 = this.f47887c;
        int i13 = i11 >> 3;
        int i14 = (i11 & 7) << 3;
        long j11 = (jArr[i13] & (~(255 << i14))) | (254 << i14);
        jArr[i13] = j11;
        jArr[(((i11 - 7) & i12) + (i12 & 7)) >> 3] = j11;
    }

    public final int hashCode() {
        int[] iArr = this.f47886b;
        long[] jArr = this.f47885a;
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
                        iHashCode = Integer.hashCode(iArr[(i11 << 3) + i13]) + iHashCode;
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

    /* JADX WARN: Code duplicated, block: B:19:0x005b A[DONT_INVERT, PHI: r5
      0x005b: PHI (r5v2 int) = (r5v1 int), (r5v3 int) binds: [B:6:0x0024, B:18:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x005d A[LOOP:0: B:5:0x0016->B:20:0x005d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0060 A[SYNTHETIC] */
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "[");
        int[] iArr = this.f47886b;
        long[] jArr = this.f47885a;
        int length = jArr.length - 2;
        if (length < 0) {
            sb2.append((CharSequence) "]");
            break;
        }
        int i11 = 0;
        int i12 = 0;
        loop0: while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8 - ((~(i11 - length)) >>> 31);
                for (int i14 = 0; i14 < i13; i14++) {
                    if ((255 & j11) < 128) {
                        int i15 = iArr[(i11 << 3) + i14];
                        if (i12 == -1) {
                            sb2.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i12 != 0) {
                            sb2.append((CharSequence) ArcCommonLog.TAG_COMMA);
                        }
                        sb2.append(i15);
                        i12++;
                    }
                    j11 >>= 8;
                }
                if (i13 == 8) {
                    if (i11 == length) {
                        i11++;
                    }
                }
                sb2.append((CharSequence) "]");
                break;
            }
            if (i11 == length) {
                sb2.append((CharSequence) "]");
                break;
            }
            i11++;
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    public /* synthetic */ C12950q() {
        this(6);
    }
}
