package p600z;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p001a0.AbstractC0001a;

/* JADX INFO: renamed from: z.u */
/* JADX INFO: loaded from: classes.dex */
public final class C12954u {

    /* JADX INFO: renamed from: a */
    public long[] f47907a;

    /* JADX INFO: renamed from: b */
    public Object[] f47908b;

    /* JADX INFO: renamed from: c */
    public int[] f47909c;

    /* JADX INFO: renamed from: d */
    public int f47910d;

    /* JADX INFO: renamed from: e */
    public int f47911e;

    /* JADX INFO: renamed from: f */
    public int f47912f;

    public C12954u(int i11) {
        this.f47907a = AbstractC12934d0.f47848a;
        this.f47908b = AbstractC0001a.f2c;
        this.f47909c = AbstractC12944k.f47866a;
        if (i11 >= 0) {
            m22477d(AbstractC12934d0.m22422d(i11));
        } else {
            AbstractC0001a.m5c("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m22474a(int i11) {
        int i12 = this.f47910d;
        int i13 = i11 & i12;
        int i14 = 0;
        while (true) {
            long[] jArr = this.f47907a;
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
    public final int m22475b(Object obj) {
        long j11;
        long j12;
        long j13;
        long[] jArr;
        Object[] objArr;
        int i11 = -862048943;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i12 = iHashCode ^ (iHashCode << 16);
        int i13 = i12 >>> 7;
        int i14 = i12 & 127;
        int i15 = this.f47910d;
        int i16 = i13 & i15;
        int i17 = 0;
        while (true) {
            long[] jArr2 = this.f47907a;
            int i18 = i16 >> 3;
            int i19 = (i16 & 7) << 3;
            long j14 = ((jArr2[i18 + 1] << (64 - i19)) & ((-i19) >> 63)) | (jArr2[i18] >>> i19);
            long j15 = i14;
            int i21 = i14;
            long j16 = j14 ^ (j15 * 72340172838076673L);
            long j17 = (~j16) & (j16 - 72340172838076673L) & (-9187201950435737472L);
            while (j17 != 0) {
                int iNumberOfTrailingZeros = (i16 + (Long.numberOfTrailingZeros(j17) >> 3)) & i15;
                int i22 = i11;
                if (AbstractC6405j.m14274b(this.f47908b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
                j17 &= j17 - 1;
                i11 = i22;
            }
            int i23 = i11;
            if ((((~j14) << 6) & j14 & (-9187201950435737472L)) != 0) {
                int iM22474a = m22474a(i13);
                long j18 = 255;
                if (this.f47912f != 0 || ((this.f47907a[iM22474a >> 3] >> ((iM22474a & 7) << 3)) & 255) == 254) {
                    j11 = 255;
                    j12 = j15;
                    j13 = 128;
                } else {
                    int i24 = this.f47910d;
                    if (i24 > 8) {
                        int i25 = 8;
                        if (Long.compareUnsigned(((long) this.f47911e) * 32, ((long) i24) * 25) <= 0) {
                            long[] jArr3 = this.f47907a;
                            int i26 = this.f47910d;
                            Object[] objArr2 = this.f47908b;
                            int[] iArr = this.f47909c;
                            j13 = 128;
                            int i27 = (i26 + 7) >> 3;
                            int i28 = 0;
                            while (i28 < i27) {
                                long j19 = j18;
                                long j21 = jArr3[i28] & (-9187201950435737472L);
                                jArr3[i28] = (-72340172838076674L) & ((~j21) + (j21 >>> 7));
                                i28++;
                                i25 = i25;
                                j15 = j15;
                                j18 = j19;
                            }
                            j11 = j18;
                            j12 = j15;
                            int i29 = i25;
                            int iM15707x = AbstractC7329l.m15707x(jArr3);
                            int i31 = iM15707x - 1;
                            long j22 = 72057594037927935L;
                            jArr3[i31] = (jArr3[i31] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iM15707x] = jArr3[0];
                            int i32 = 0;
                            while (i32 != i26) {
                                int i33 = i32 >> 3;
                                int i34 = (i32 & 7) << 3;
                                long j23 = (jArr3[i33] >> i34) & j11;
                                if (j23 != 128 && j23 == 254) {
                                    Object obj2 = objArr2[i32];
                                    int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * i23;
                                    int i35 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i36 = i35 >>> 7;
                                    int iM22474a2 = m22474a(i36);
                                    int i37 = i36 & i26;
                                    long j24 = j22;
                                    if (((iM22474a2 - i37) & i26) / 8 == ((i32 - i37) & i26) / i29) {
                                        jArr3[i33] = (((long) (i35 & 127)) << i34) | (jArr3[i33] & (~(j11 << i34)));
                                        jArr3[jArr3.length - 1] = (jArr3[0] & j24) | Long.MIN_VALUE;
                                        i32++;
                                        i29 = i29;
                                        j22 = j24;
                                    } else {
                                        int i38 = i29;
                                        int i39 = iM22474a2 >> 3;
                                        long j25 = jArr3[i39];
                                        int i41 = (iM22474a2 & 7) << 3;
                                        if (((j25 >> i41) & j11) == 128) {
                                            objArr = objArr2;
                                            jArr3[i39] = ((~(j11 << i41)) & j25) | (((long) (i35 & 127)) << i41);
                                            jArr3[i33] = (jArr3[i33] & (~(j11 << i34))) | (128 << i34);
                                            objArr[iM22474a2] = objArr[i32];
                                            objArr[i32] = null;
                                            iArr[iM22474a2] = iArr[i32];
                                            iArr[i32] = 0;
                                        } else {
                                            objArr = objArr2;
                                            jArr3[i39] = (((long) (i35 & 127)) << i41) | ((~(j11 << i41)) & j25);
                                            Object obj3 = objArr[iM22474a2];
                                            objArr[iM22474a2] = objArr[i32];
                                            objArr[i32] = obj3;
                                            int i42 = iArr[iM22474a2];
                                            iArr[iM22474a2] = iArr[i32];
                                            iArr[i32] = i42;
                                            i32--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[0] & j24) | Long.MIN_VALUE;
                                        i32++;
                                        i26 = i26;
                                        i29 = i38;
                                        j22 = j24;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    i32++;
                                }
                            }
                            this.f47912f = AbstractC12934d0.m22419a(this.f47910d) - this.f47911e;
                        }
                        iM22474a = m22474a(i13);
                    }
                    j11 = 255;
                    j12 = j15;
                    j13 = 128;
                    int iM22420b = AbstractC12934d0.m22420b(this.f47910d);
                    long[] jArr4 = this.f47907a;
                    Object[] objArr3 = this.f47908b;
                    int[] iArr2 = this.f47909c;
                    int i43 = this.f47910d;
                    m22477d(iM22420b);
                    long[] jArr5 = this.f47907a;
                    Object[] objArr4 = this.f47908b;
                    int[] iArr3 = this.f47909c;
                    int i44 = this.f47910d;
                    int i45 = 0;
                    while (i45 < i43) {
                        if (((jArr4[i45 >> 3] >> ((i45 & 7) << 3)) & 255) < 128) {
                            Object obj4 = objArr3[i45];
                            int iHashCode3 = (obj4 != null ? obj4.hashCode() : 0) * i23;
                            int i46 = iHashCode3 ^ (iHashCode3 << 16);
                            int iM22474a3 = m22474a(i46 >>> 7);
                            jArr = jArr5;
                            long j26 = i46 & 127;
                            int i47 = iM22474a3 >> 3;
                            int i48 = (iM22474a3 & 7) << 3;
                            long j27 = (jArr[i47] & (~(255 << i48))) | (j26 << i48);
                            jArr[i47] = j27;
                            jArr[(((iM22474a3 - 7) & i44) + (i44 & 7)) >> 3] = j27;
                            objArr4[iM22474a3] = obj4;
                            iArr3[iM22474a3] = iArr2[i45];
                        } else {
                            jArr = jArr5;
                        }
                        i45++;
                        jArr4 = jArr4;
                        jArr5 = jArr;
                    }
                    iM22474a = m22474a(i13);
                }
                this.f47911e++;
                int i49 = this.f47912f;
                long[] jArr6 = this.f47907a;
                int i51 = iM22474a >> 3;
                long j28 = jArr6[i51];
                int i52 = (iM22474a & 7) << 3;
                this.f47912f = i49 - (((j28 >> i52) & j11) == j13 ? 1 : 0);
                int i53 = this.f47910d;
                long j29 = (j28 & (~(j11 << i52))) | (j12 << i52);
                jArr6[i51] = j29;
                jArr6[(((iM22474a - 7) & i53) + (i53 & 7)) >> 3] = j29;
                return ~iM22474a;
            }
            i17 += 8;
            i16 = (i16 + i17) & i15;
            i14 = i21;
            i11 = i23;
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m22476c(Object obj) {
        int i11 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i12 = iHashCode ^ (iHashCode << 16);
        int i13 = i12 & 127;
        int i14 = this.f47910d;
        int i15 = i12 >>> 7;
        while (true) {
            int i16 = i15 & i14;
            long[] jArr = this.f47907a;
            int i17 = i16 >> 3;
            int i18 = (i16 & 7) << 3;
            long j11 = ((jArr[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr[i17] >>> i18);
            long j12 = (((long) i13) * 72340172838076673L) ^ j11;
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i16) & i14;
                if (AbstractC6405j.m14274b(this.f47908b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j11 & ((~j11) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i11 += 8;
            i15 = i16 + i11;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m22477d(int i11) {
        long[] jArr;
        int iMax = i11 > 0 ? Math.max(7, AbstractC12934d0.m22421c(i11)) : 0;
        this.f47910d = iMax;
        if (iMax == 0) {
            jArr = AbstractC12934d0.f47848a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC7329l.m15702s(jArr);
        }
        this.f47907a = jArr;
        int i12 = iMax >> 3;
        long j11 = 255 << ((iMax & 7) << 3);
        jArr[i12] = (jArr[i12] & (~j11)) | j11;
        this.f47912f = AbstractC12934d0.m22419a(this.f47910d) - this.f47911e;
        this.f47908b = new Object[iMax];
        this.f47909c = new int[iMax];
    }

    /* JADX INFO: renamed from: e */
    public final void m22478e(int i11) {
        this.f47911e--;
        long[] jArr = this.f47907a;
        int i12 = this.f47910d;
        int i13 = i11 >> 3;
        int i14 = (i11 & 7) << 3;
        long j11 = (jArr[i13] & (~(255 << i14))) | (254 << i14);
        jArr[i13] = j11;
        jArr[(((i11 - 7) & i12) + (i12 & 7)) >> 3] = j11;
        this.f47908b[i11] = null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0064 A[LOOP:0: B:14:0x0023->B:28:0x0064, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x0067 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C12954u)) {
            return false;
        }
        C12954u c12954u = (C12954u) obj;
        if (c12954u.f47911e != this.f47911e) {
            return false;
        }
        Object[] objArr = this.f47908b;
        int[] iArr = this.f47909c;
        long[] jArr = this.f47907a;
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
                            Object obj2 = objArr[i14];
                            int i15 = iArr[i14];
                            int iM22476c = c12954u.m22476c(obj2);
                            if (iM22476c < 0 || i15 != c12954u.f47909c[iM22476c]) {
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

    /* JADX INFO: renamed from: f */
    public final void m22479f(int i11, Object obj) {
        int iM22475b = m22475b(obj);
        if (iM22475b < 0) {
            iM22475b = ~iM22475b;
        }
        this.f47908b[iM22475b] = obj;
        this.f47909c[iM22475b] = i11;
    }

    public final int hashCode() {
        Object[] objArr = this.f47908b;
        int[] iArr = this.f47909c;
        long[] jArr = this.f47907a;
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
                        Object obj = objArr[i14];
                        iHashCode += Integer.hashCode(iArr[i14]) ^ (obj != null ? obj.hashCode() : 0);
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
        if (this.f47911e == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder("{");
        Object[] objArr = this.f47908b;
        int[] iArr = this.f47909c;
        long[] jArr = this.f47907a;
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
                            Object obj = objArr[i15];
                            int i16 = iArr[i15];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb2.append(obj);
                            sb2.append("=");
                            sb2.append(i16);
                            i12++;
                            if (i12 < this.f47911e) {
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

    public /* synthetic */ C12954u() {
        this(6);
    }
}
