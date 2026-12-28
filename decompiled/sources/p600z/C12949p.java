package p600z;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p001a0.AbstractC0001a;

/* JADX INFO: renamed from: z.p */
/* JADX INFO: loaded from: classes.dex */
public final class C12949p {

    /* JADX INFO: renamed from: a */
    public long[] f47879a;

    /* JADX INFO: renamed from: b */
    public int[] f47880b;

    /* JADX INFO: renamed from: c */
    public Object[] f47881c;

    /* JADX INFO: renamed from: d */
    public int f47882d;

    /* JADX INFO: renamed from: e */
    public int f47883e;

    /* JADX INFO: renamed from: f */
    public int f47884f;

    public C12949p(int i11) {
        this.f47879a = AbstractC12934d0.f47848a;
        this.f47880b = AbstractC12944k.f47866a;
        this.f47881c = AbstractC0001a.f2c;
        if (i11 >= 0) {
            m22454e(AbstractC12934d0.m22422d(i11));
        } else {
            AbstractC0001a.m5c("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m22450a() {
        this.f47883e = 0;
        long[] jArr = this.f47879a;
        if (jArr != AbstractC12934d0.f47848a) {
            AbstractC7329l.m15702s(jArr);
            long[] jArr2 = this.f47879a;
            int i11 = this.f47882d;
            int i12 = i11 >> 3;
            long j11 = 255 << ((i11 & 7) << 3);
            jArr2[i12] = (jArr2[i12] & (~j11)) | j11;
        }
        AbstractC7329l.m15700q(0, this.f47882d, null, this.f47881c);
        this.f47884f = AbstractC12934d0.m22419a(this.f47882d) - this.f47883e;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m22451b(int i11) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i11) * (-862048943);
        int i12 = iHashCode ^ (iHashCode << 16);
        int i13 = i12 & 127;
        int i14 = this.f47882d;
        int i15 = (i12 >>> 7) & i14;
        int i16 = 0;
        loop0: while (true) {
            long[] jArr = this.f47879a;
            int i17 = i15 >> 3;
            int i18 = (i15 & 7) << 3;
            long j11 = ((jArr[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr[i17] >>> i18);
            long j12 = (((long) i13) * 72340172838076673L) ^ j11;
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i15) & i14;
                if (this.f47880b[iNumberOfTrailingZeros] == i11) {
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

    /* JADX INFO: renamed from: c */
    public final int m22452c(int i11) {
        int i12 = this.f47882d;
        int i13 = i11 & i12;
        int i14 = 0;
        while (true) {
            long[] jArr = this.f47879a;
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

    /* JADX INFO: renamed from: d */
    public final Object m22453d(int i11) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i11) * (-862048943);
        int i12 = iHashCode ^ (iHashCode << 16);
        int i13 = i12 & 127;
        int i14 = this.f47882d;
        int i15 = (i12 >>> 7) & i14;
        int i16 = 0;
        loop0: while (true) {
            long[] jArr = this.f47879a;
            int i17 = i15 >> 3;
            int i18 = (i15 & 7) << 3;
            long j11 = ((jArr[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr[i17] >>> i18);
            long j12 = (((long) i13) * 72340172838076673L) ^ j11;
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i15) & i14;
                if (this.f47880b[iNumberOfTrailingZeros] == i11) {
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
        if (iNumberOfTrailingZeros >= 0) {
            return this.f47881c[iNumberOfTrailingZeros];
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m22454e(int i11) {
        long[] jArr;
        int iMax = i11 > 0 ? Math.max(7, AbstractC12934d0.m22421c(i11)) : 0;
        this.f47882d = iMax;
        if (iMax == 0) {
            jArr = AbstractC12934d0.f47848a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC7329l.m15702s(jArr);
        }
        this.f47879a = jArr;
        int i12 = iMax >> 3;
        long j11 = 255 << ((iMax & 7) << 3);
        jArr[i12] = (jArr[i12] & (~j11)) | j11;
        this.f47884f = AbstractC12934d0.m22419a(this.f47882d) - this.f47883e;
        this.f47880b = new int[iMax];
        this.f47881c = new Object[iMax];
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[LOOP:0: B:14:0x0023->B:33:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[EDGE_INSN: B:35:0x0074->B:34:0x0074 BREAK  A[LOOP:0: B:14:0x0023->B:33:0x0071], SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C12949p)) {
            return false;
        }
        C12949p c12949p = (C12949p) obj;
        if (c12949p.f47883e != this.f47883e) {
            return false;
        }
        int[] iArr = this.f47880b;
        Object[] objArr = this.f47881c;
        long[] jArr = this.f47879a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j11 = jArr[i11];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i11 != length) {
                        break;
                        break;
                    }
                    i11++;
                } else {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j11) < 128) {
                            int i14 = (i11 << 3) + i13;
                            int i15 = iArr[i14];
                            Object obj2 = objArr[i14];
                            if (obj2 == null) {
                                if (c12949p.m22453d(i15) != null || !c12949p.m22451b(i15)) {
                                    return false;
                                }
                            } else if (!obj2.equals(c12949p.m22453d(i15))) {
                                return false;
                            }
                        }
                        j11 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    }
                    if (i11 != length) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final Object m22455f(int i11) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i11) * (-862048943);
        int i12 = iHashCode ^ (iHashCode << 16);
        int i13 = i12 & 127;
        int i14 = this.f47882d;
        int i15 = (i12 >>> 7) & i14;
        int i16 = 0;
        loop0: while (true) {
            long[] jArr = this.f47879a;
            int i17 = i15 >> 3;
            int i18 = (i15 & 7) << 3;
            long j11 = ((jArr[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr[i17] >>> i18);
            long j12 = (((long) i13) * 72340172838076673L) ^ j11;
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i15) & i14;
                if (this.f47880b[iNumberOfTrailingZeros] == i11) {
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
        if (iNumberOfTrailingZeros < 0) {
            return null;
        }
        this.f47883e--;
        long[] jArr2 = this.f47879a;
        int i19 = this.f47882d;
        int i21 = iNumberOfTrailingZeros >> 3;
        int i22 = (iNumberOfTrailingZeros & 7) << 3;
        long j14 = (jArr2[i21] & (~(255 << i22))) | (254 << i22);
        jArr2[i21] = j14;
        jArr2[(((iNumberOfTrailingZeros - 7) & i19) + (i19 & 7)) >> 3] = j14;
        Object[] objArr = this.f47881c;
        Object obj = objArr[iNumberOfTrailingZeros];
        objArr[iNumberOfTrailingZeros] = null;
        return obj;
    }

    /* JADX INFO: renamed from: g */
    public final void m22456g(int i11, Object obj) {
        long j11;
        long j12;
        int i12;
        int i13;
        long j13;
        int iM22452c;
        long[] jArr;
        int[] iArr;
        Object[] objArr;
        int i14 = i11;
        int i15 = -862048943;
        int iHashCode = Integer.hashCode(i14) * (-862048943);
        int i16 = iHashCode ^ (iHashCode << 16);
        int i17 = i16 >>> 7;
        int i18 = i16 & 127;
        int i19 = this.f47882d;
        int i21 = i17 & i19;
        int i22 = 0;
        loop0: while (true) {
            long[] jArr2 = this.f47879a;
            int i23 = i21 >> 3;
            int i24 = (i21 & 7) << 3;
            int i25 = 1;
            int i26 = i22;
            int i27 = 0;
            long j14 = (((-i24) >> 63) & (jArr2[i23 + 1] << (64 - i24))) | (jArr2[i23] >>> i24);
            long j15 = i18;
            long j16 = j14 ^ (j15 * 72340172838076673L);
            long j17 = (j16 - 72340172838076673L) & (~j16) & (-9187201950435737472L);
            while (j17 != 0) {
                iM22452c = ((Long.numberOfTrailingZeros(j17) >> 3) + i21) & i19;
                int i28 = i15;
                if (this.f47880b[iM22452c] == i14) {
                    break loop0;
                }
                j17 &= j17 - 1;
                i15 = i28;
            }
            int i29 = i15;
            if ((j14 & ((~j14) << 6) & (-9187201950435737472L)) != 0) {
                int iM22452c2 = m22452c(i17);
                long j18 = 255;
                if (this.f47884f != 0 || ((this.f47879a[iM22452c2 >> 3] >> ((iM22452c2 & 7) << 3)) & 255) == 254) {
                    j11 = j15;
                    j12 = 255;
                    i12 = 1;
                    i13 = 0;
                    j13 = 128;
                    iM22452c = iM22452c2;
                } else {
                    int i31 = this.f47882d;
                    if (i31 > 8) {
                        j13 = 128;
                        if (Long.compareUnsigned(((long) this.f47883e) * 32, ((long) i31) * 25) <= 0) {
                            long[] jArr3 = this.f47879a;
                            int i32 = this.f47882d;
                            int[] iArr2 = this.f47880b;
                            Object[] objArr2 = this.f47881c;
                            int i33 = (i32 + 7) >> 3;
                            int i34 = 0;
                            while (i34 < i33) {
                                long j19 = jArr3[i34] & (-9187201950435737472L);
                                jArr3[i34] = (-72340172838076674L) & ((~j19) + (j19 >>> 7));
                                i34++;
                                j18 = j18;
                                j15 = j15;
                            }
                            j11 = j15;
                            j12 = j18;
                            char c11 = 7;
                            int iM15707x = AbstractC7329l.m15707x(jArr3);
                            int i35 = iM15707x - 1;
                            jArr3[i35] = (jArr3[i35] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iM15707x] = jArr3[0];
                            int i36 = 0;
                            while (i36 != i32) {
                                int i37 = i36 >> 3;
                                int i38 = (i36 & 7) << 3;
                                long j21 = (jArr3[i37] >> i38) & j12;
                                if (j21 != 128 && j21 == 254) {
                                    int iHashCode2 = Integer.hashCode(iArr2[i36]) * i29;
                                    int i39 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i41 = i39 >>> 7;
                                    int iM22452c3 = m22452c(i41);
                                    int i42 = i41 & i32;
                                    char c12 = c11;
                                    if (((iM22452c3 - i42) & i32) / 8 == ((i36 - i42) & i32) / 8) {
                                        int i43 = i27;
                                        jArr3[i37] = (((long) (i39 & 127)) << i38) | (jArr3[i37] & (~(j12 << i38)));
                                        jArr3[jArr3.length - 1] = (jArr3[i43] & 72057594037927935L) | Long.MIN_VALUE;
                                        i36++;
                                        i25 = i25;
                                        c11 = c12;
                                        i27 = i43;
                                    } else {
                                        int i44 = i25;
                                        int i45 = i27;
                                        int i46 = iM22452c3 >> 3;
                                        long j22 = jArr3[i46];
                                        int i47 = (iM22452c3 & 7) << 3;
                                        if (((j22 >> i47) & j12) == 128) {
                                            iArr = iArr2;
                                            objArr = objArr2;
                                            jArr3[i46] = ((~(j12 << i47)) & j22) | (((long) (i39 & 127)) << i47);
                                            jArr3[i37] = (jArr3[i37] & (~(j12 << i38))) | (128 << i38);
                                            iArr[iM22452c3] = iArr[i36];
                                            iArr[i36] = i45;
                                            objArr[iM22452c3] = objArr[i36];
                                            objArr[i36] = null;
                                        } else {
                                            iArr = iArr2;
                                            objArr = objArr2;
                                            jArr3[i46] = (((long) (i39 & 127)) << i47) | ((~(j12 << i47)) & j22);
                                            int i48 = iArr[iM22452c3];
                                            iArr[iM22452c3] = iArr[i36];
                                            iArr[i36] = i48;
                                            Object obj2 = objArr[iM22452c3];
                                            objArr[iM22452c3] = objArr[i36];
                                            objArr[i36] = obj2;
                                            i36--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[i45] & 72057594037927935L) | Long.MIN_VALUE;
                                        i36++;
                                        i25 = i44;
                                        c11 = c12;
                                        i27 = i45;
                                        iArr2 = iArr;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    i36++;
                                }
                            }
                            i12 = i25;
                            i13 = i27;
                            this.f47884f = AbstractC12934d0.m22419a(this.f47882d) - this.f47883e;
                        }
                        iM22452c = m22452c(i17);
                    } else {
                        j13 = 128;
                    }
                    j11 = j15;
                    j12 = 255;
                    i12 = 1;
                    i13 = 0;
                    int iM22420b = AbstractC12934d0.m22420b(this.f47882d);
                    long[] jArr4 = this.f47879a;
                    int[] iArr3 = this.f47880b;
                    Object[] objArr3 = this.f47881c;
                    int i49 = this.f47882d;
                    m22454e(iM22420b);
                    long[] jArr5 = this.f47879a;
                    int[] iArr4 = this.f47880b;
                    Object[] objArr4 = this.f47881c;
                    int i51 = this.f47882d;
                    int i52 = 0;
                    while (i52 < i49) {
                        if (((jArr4[i52 >> 3] >> ((i52 & 7) << 3)) & 255) < j13) {
                            int i53 = iArr3[i52];
                            int iHashCode3 = Integer.hashCode(i53) * i29;
                            int i54 = iHashCode3 ^ (iHashCode3 << 16);
                            int iM22452c4 = m22452c(i54 >>> 7);
                            jArr = jArr5;
                            long j23 = i54 & 127;
                            int i55 = iM22452c4 >> 3;
                            int i56 = (iM22452c4 & 7) << 3;
                            long j24 = (jArr[i55] & (~(255 << i56))) | (j23 << i56);
                            jArr[i55] = j24;
                            jArr[(((iM22452c4 - 7) & i51) + (i51 & 7)) >> 3] = j24;
                            iArr4[iM22452c4] = i53;
                            objArr4[iM22452c4] = objArr3[i52];
                        } else {
                            jArr = jArr5;
                        }
                        i52++;
                        jArr5 = jArr;
                    }
                    iM22452c = m22452c(i17);
                }
                this.f47883e++;
                int i57 = this.f47884f;
                long[] jArr6 = this.f47879a;
                int i58 = iM22452c >> 3;
                long j25 = jArr6[i58];
                int i59 = (iM22452c & 7) << 3;
                this.f47884f = i57 - (((j25 >> i59) & j12) == j13 ? i12 : i13);
                int i60 = this.f47882d;
                long j26 = (j25 & (~(j12 << i59))) | (j11 << i59);
                jArr6[i58] = j26;
                jArr6[(((iM22452c - 7) & i60) + (i60 & 7)) >> 3] = j26;
                break;
            }
            i22 = i26 + 8;
            i21 = (i21 + i22) & i19;
            i14 = i11;
            i15 = i29;
        }
        this.f47880b[iM22452c] = i11;
        this.f47881c[iM22452c] = obj;
    }

    public final int hashCode() {
        int[] iArr = this.f47880b;
        Object[] objArr = this.f47881c;
        long[] jArr = this.f47879a;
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
                        Object obj = objArr[i14];
                        iHashCode += (obj != null ? obj.hashCode() : 0) ^ Integer.hashCode(i15);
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

    /* JADX WARN: Code duplicated, block: B:23:0x006a A[DONT_INVERT, PHI: r8
      0x006a: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:22:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x006c A[LOOP:0: B:9:0x001e->B:24:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[EDGE_INSN: B:28:0x006f->B:25:0x006f BREAK  A[LOOP:0: B:9:0x001e->B:24:0x006c], SYNTHETIC] */
    public final String toString() {
        if (this.f47883e == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder("{");
        int[] iArr = this.f47880b;
        Object[] objArr = this.f47881c;
        long[] jArr = this.f47879a;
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
                            Object obj = objArr[i15];
                            sb2.append(i16);
                            sb2.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb2.append(obj);
                            i12++;
                            if (i12 < this.f47883e) {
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

    public /* synthetic */ C12949p() {
        this(6);
    }
}
