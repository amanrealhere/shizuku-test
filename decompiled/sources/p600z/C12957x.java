package p600z;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p001a0.AbstractC0001a;

/* JADX INFO: renamed from: z.x */
/* JADX INFO: loaded from: classes.dex */
public final class C12957x {

    /* JADX INFO: renamed from: a */
    public long[] f47921a;

    /* JADX INFO: renamed from: b */
    public Object[] f47922b;

    /* JADX INFO: renamed from: c */
    public Object[] f47923c;

    /* JADX INFO: renamed from: d */
    public int f47924d;

    /* JADX INFO: renamed from: e */
    public int f47925e;

    /* JADX INFO: renamed from: f */
    public int f47926f;

    public C12957x(int i11) {
        this.f47921a = AbstractC12934d0.f47848a;
        Object[] objArr = AbstractC0001a.f2c;
        this.f47922b = objArr;
        this.f47923c = objArr;
        if (i11 >= 0) {
            m22491f(AbstractC12934d0.m22422d(i11));
        } else {
            AbstractC0001a.m5c("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m22486a() {
        this.f47925e = 0;
        long[] jArr = this.f47921a;
        if (jArr != AbstractC12934d0.f47848a) {
            AbstractC7329l.m15702s(jArr);
            long[] jArr2 = this.f47921a;
            int i11 = this.f47924d;
            int i12 = i11 >> 3;
            long j11 = 255 << ((i11 & 7) << 3);
            jArr2[i12] = (jArr2[i12] & (~j11)) | j11;
        }
        AbstractC7329l.m15700q(0, this.f47924d, null, this.f47923c);
        AbstractC7329l.m15700q(0, this.f47924d, null, this.f47922b);
        this.f47926f = AbstractC12934d0.m22419a(this.f47924d) - this.f47925e;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m22487b(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.f47924d;
        int i14 = (i11 >>> 7) & i13;
        int i15 = 0;
        loop0: while (true) {
            long[] jArr = this.f47921a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j11 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j12 = (((long) i12) * 72340172838076673L) ^ j11;
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i14) & i13;
                if (AbstractC6405j.m14274b(this.f47922b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j11 & ((~j11) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    /* JADX INFO: renamed from: c */
    public final int m22488c(int i11) {
        int i12 = this.f47924d;
        int i13 = i11 & i12;
        int i14 = 0;
        while (true) {
            long[] jArr = this.f47921a;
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
    public final int m22489d(Object obj) {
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
        int i15 = this.f47924d;
        int i16 = i13 & i15;
        int i17 = 0;
        while (true) {
            long[] jArr2 = this.f47921a;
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
                if (AbstractC6405j.m14274b(this.f47922b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
                j17 &= j17 - 1;
                i11 = i22;
            }
            int i23 = i11;
            if ((((~j14) << 6) & j14 & (-9187201950435737472L)) != 0) {
                int iM22488c = m22488c(i13);
                long j18 = 255;
                if (this.f47926f != 0 || ((this.f47921a[iM22488c >> 3] >> ((iM22488c & 7) << 3)) & 255) == 254) {
                    j11 = 255;
                    j12 = j15;
                    j13 = 128;
                } else {
                    int i24 = this.f47924d;
                    if (i24 > 8) {
                        int i25 = 8;
                        if (Long.compareUnsigned(((long) this.f47925e) * 32, ((long) i24) * 25) <= 0) {
                            long[] jArr3 = this.f47921a;
                            int i26 = this.f47924d;
                            Object[] objArr2 = this.f47922b;
                            Object[] objArr3 = this.f47923c;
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
                            jArr3[i31] = (jArr3[i31] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iM15707x] = jArr3[0];
                            int i32 = 0;
                            while (i32 != i26) {
                                int i33 = i32 >> 3;
                                int i34 = (i32 & 7) << 3;
                                long j22 = (jArr3[i33] >> i34) & j11;
                                if (j22 != 128 && j22 == 254) {
                                    Object obj2 = objArr2[i32];
                                    int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * i23;
                                    int i35 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i36 = i35 >>> 7;
                                    int iM22488c2 = m22488c(i36);
                                    int i37 = i36 & i26;
                                    if (((iM22488c2 - i37) & i26) / i29 == ((i32 - i37) & i26) / i29) {
                                        jArr3[i33] = (((long) (i35 & 127)) << i34) | (jArr3[i33] & (~(j11 << i34)));
                                        jArr3[jArr3.length - 1] = jArr3[0];
                                        i32++;
                                        i29 = i29;
                                    } else {
                                        int i38 = i29;
                                        int i39 = iM22488c2 >> 3;
                                        long j23 = jArr3[i39];
                                        int i41 = (iM22488c2 & 7) << 3;
                                        if (((j23 >> i41) & j11) == 128) {
                                            objArr = objArr2;
                                            jArr3[i39] = ((~(j11 << i41)) & j23) | (((long) (i35 & 127)) << i41);
                                            jArr3[i33] = (jArr3[i33] & (~(j11 << i34))) | (128 << i34);
                                            objArr[iM22488c2] = objArr[i32];
                                            objArr[i32] = null;
                                            objArr3[iM22488c2] = objArr3[i32];
                                            objArr3[i32] = null;
                                        } else {
                                            objArr = objArr2;
                                            jArr3[i39] = (((long) (i35 & 127)) << i41) | ((~(j11 << i41)) & j23);
                                            Object obj3 = objArr[iM22488c2];
                                            objArr[iM22488c2] = objArr[i32];
                                            objArr[i32] = obj3;
                                            Object obj4 = objArr3[iM22488c2];
                                            objArr3[iM22488c2] = objArr3[i32];
                                            objArr3[i32] = obj4;
                                            i32--;
                                        }
                                        jArr3[jArr3.length - 1] = jArr3[0];
                                        i32++;
                                        i29 = i38;
                                        i26 = i26;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    i32++;
                                }
                            }
                            this.f47926f = AbstractC12934d0.m22419a(this.f47924d) - this.f47925e;
                        }
                        iM22488c = m22488c(i13);
                    }
                    j11 = 255;
                    j12 = j15;
                    j13 = 128;
                    int iM22420b = AbstractC12934d0.m22420b(this.f47924d);
                    long[] jArr4 = this.f47921a;
                    Object[] objArr4 = this.f47922b;
                    Object[] objArr5 = this.f47923c;
                    int i42 = this.f47924d;
                    m22491f(iM22420b);
                    long[] jArr5 = this.f47921a;
                    Object[] objArr6 = this.f47922b;
                    Object[] objArr7 = this.f47923c;
                    int i43 = this.f47924d;
                    int i44 = 0;
                    while (i44 < i42) {
                        if (((jArr4[i44 >> 3] >> ((i44 & 7) << 3)) & 255) < 128) {
                            Object obj5 = objArr4[i44];
                            int iHashCode3 = (obj5 != null ? obj5.hashCode() : 0) * i23;
                            int i45 = iHashCode3 ^ (iHashCode3 << 16);
                            int iM22488c3 = m22488c(i45 >>> 7);
                            jArr = jArr5;
                            long j24 = i45 & 127;
                            int i46 = iM22488c3 >> 3;
                            int i47 = (iM22488c3 & 7) << 3;
                            long j25 = (jArr[i46] & (~(255 << i47))) | (j24 << i47);
                            jArr[i46] = j25;
                            jArr[(((iM22488c3 - 7) & i43) + (i43 & 7)) >> 3] = j25;
                            objArr6[iM22488c3] = obj5;
                            objArr7[iM22488c3] = objArr5[i44];
                        } else {
                            jArr = jArr5;
                        }
                        i44++;
                        jArr4 = jArr4;
                        jArr5 = jArr;
                    }
                    iM22488c = m22488c(i13);
                }
                this.f47925e++;
                int i48 = this.f47926f;
                long[] jArr6 = this.f47921a;
                int i49 = iM22488c >> 3;
                long j26 = jArr6[i49];
                int i51 = (iM22488c & 7) << 3;
                this.f47926f = i48 - (((j26 >> i51) & j11) == j13 ? 1 : 0);
                int i52 = this.f47924d;
                long j27 = (j26 & (~(j11 << i51))) | (j12 << i51);
                jArr6[i49] = j27;
                jArr6[(((iM22488c - 7) & i52) + (i52 & 7)) >> 3] = j27;
                return ~iM22488c;
            }
            i17 += 8;
            i16 = (i16 + i17) & i15;
            i14 = i21;
            i11 = i23;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Object m22490e(Object obj) {
        int iNumberOfTrailingZeros;
        int i11 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i12 = iHashCode ^ (iHashCode << 16);
        int i13 = i12 & 127;
        int i14 = this.f47924d;
        int i15 = i12 >>> 7;
        loop0: while (true) {
            int i16 = i15 & i14;
            long[] jArr = this.f47921a;
            int i17 = i16 >> 3;
            int i18 = (i16 & 7) << 3;
            long j11 = ((jArr[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr[i17] >>> i18);
            long j12 = (((long) i13) * 72340172838076673L) ^ j11;
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i16) & i14;
                if (AbstractC6405j.m14274b(this.f47922b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j11 & ((~j11) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i11 += 8;
            i15 = i16 + i11;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.f47923c[iNumberOfTrailingZeros];
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[LOOP:0: B:14:0x0023->B:33:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[EDGE_INSN: B:35:0x0074->B:34:0x0074 BREAK  A[LOOP:0: B:14:0x0023->B:33:0x0071], SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C12957x)) {
            return false;
        }
        C12957x c12957x = (C12957x) obj;
        if (c12957x.f47925e != this.f47925e) {
            return false;
        }
        Object[] objArr = this.f47922b;
        Object[] objArr2 = this.f47923c;
        long[] jArr = this.f47921a;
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
                            Object obj2 = objArr[i14];
                            Object obj3 = objArr2[i14];
                            if (obj3 == null) {
                                if (c12957x.m22490e(obj2) != null || !c12957x.m22487b(obj2)) {
                                    return false;
                                }
                            } else if (!obj3.equals(c12957x.m22490e(obj2))) {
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
    public final void m22491f(int i11) {
        long[] jArr;
        int iMax = i11 > 0 ? Math.max(7, AbstractC12934d0.m22421c(i11)) : 0;
        this.f47924d = iMax;
        if (iMax == 0) {
            jArr = AbstractC12934d0.f47848a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC7329l.m15702s(jArr);
            int i12 = iMax >> 3;
            long j11 = 255 << ((iMax & 7) << 3);
            jArr[i12] = (jArr[i12] & (~j11)) | j11;
        }
        this.f47921a = jArr;
        this.f47926f = AbstractC12934d0.m22419a(this.f47924d) - this.f47925e;
        Object[] objArr = AbstractC0001a.f2c;
        this.f47922b = iMax == 0 ? objArr : new Object[iMax];
        if (iMax != 0) {
            objArr = new Object[iMax];
        }
        this.f47923c = objArr;
    }

    /* JADX INFO: renamed from: g */
    public final Object m22492g(Object obj) {
        int iNumberOfTrailingZeros;
        int i11 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i12 = iHashCode ^ (iHashCode << 16);
        int i13 = i12 & 127;
        int i14 = this.f47924d;
        int i15 = i12 >>> 7;
        loop0: while (true) {
            int i16 = i15 & i14;
            long[] jArr = this.f47921a;
            int i17 = i16 >> 3;
            int i18 = (i16 & 7) << 3;
            long j11 = ((jArr[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr[i17] >>> i18);
            long j12 = (((long) i13) * 72340172838076673L) ^ j11;
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i16) & i14;
                if (AbstractC6405j.m14274b(this.f47922b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j11 & ((~j11) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i11 += 8;
            i15 = i16 + i11;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return m22493h(iNumberOfTrailingZeros);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final Object m22493h(int i11) {
        this.f47925e--;
        long[] jArr = this.f47921a;
        int i12 = this.f47924d;
        int i13 = i11 >> 3;
        int i14 = (i11 & 7) << 3;
        long j11 = (jArr[i13] & (~(255 << i14))) | (254 << i14);
        jArr[i13] = j11;
        jArr[(((i11 - 7) & i12) + (i12 & 7)) >> 3] = j11;
        this.f47922b[i11] = null;
        Object[] objArr = this.f47923c;
        Object obj = objArr[i11];
        objArr[i11] = null;
        return obj;
    }

    public final int hashCode() {
        Object[] objArr = this.f47922b;
        Object[] objArr2 = this.f47923c;
        long[] jArr = this.f47921a;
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
                        Object obj2 = objArr2[i14];
                        iHashCode += (obj2 != null ? obj2.hashCode() : 0) ^ (obj != null ? obj.hashCode() : 0);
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

    /* JADX INFO: renamed from: i */
    public final void m22494i(Object obj, Object obj2) {
        int iM22489d = m22489d(obj);
        if (iM22489d < 0) {
            iM22489d = ~iM22489d;
        }
        this.f47922b[iM22489d] = obj;
        this.f47923c[iM22489d] = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070 A[DONT_INVERT, PHI: r8
      0x0070: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:25:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0072 A[LOOP:0: B:9:0x001e->B:27:0x0072, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0075 A[EDGE_INSN: B:31:0x0075->B:28:0x0075 BREAK  A[LOOP:0: B:9:0x001e->B:27:0x0072], SYNTHETIC] */
    public final String toString() {
        if (this.f47925e == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder("{");
        Object[] objArr = this.f47922b;
        Object[] objArr2 = this.f47923c;
        long[] jArr = this.f47921a;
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
                            Object obj2 = objArr2[i15];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb2.append(obj);
                            sb2.append("=");
                            if (obj2 == this) {
                                obj2 = "(this)";
                            }
                            sb2.append(obj2);
                            i12++;
                            if (i12 < this.f47925e) {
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

    public /* synthetic */ C12957x() {
        this(6);
    }
}
