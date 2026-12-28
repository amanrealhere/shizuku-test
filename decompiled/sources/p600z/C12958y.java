package p600z;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p001a0.AbstractC0001a;

/* JADX INFO: renamed from: z.y */
/* JADX INFO: loaded from: classes.dex */
public final class C12958y {

    /* JADX INFO: renamed from: a */
    public long[] f47927a;

    /* JADX INFO: renamed from: b */
    public Object[] f47928b;

    /* JADX INFO: renamed from: c */
    public int f47929c;

    /* JADX INFO: renamed from: d */
    public int f47930d;

    /* JADX INFO: renamed from: e */
    public int f47931e;

    public C12958y(int i11) {
        this.f47927a = AbstractC12934d0.f47848a;
        this.f47928b = AbstractC0001a.f2c;
        if (i11 >= 0) {
            m22500f(AbstractC12934d0.m22422d(i11));
        } else {
            AbstractC0001a.m5c("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m22495a(Object obj) {
        int i11 = this.f47930d;
        this.f47928b[m22498d(obj)] = obj;
        return this.f47930d != i11;
    }

    /* JADX INFO: renamed from: b */
    public final void m22496b() {
        this.f47930d = 0;
        long[] jArr = this.f47927a;
        if (jArr != AbstractC12934d0.f47848a) {
            AbstractC7329l.m15702s(jArr);
            long[] jArr2 = this.f47927a;
            int i11 = this.f47929c;
            int i12 = i11 >> 3;
            long j11 = 255 << ((i11 & 7) << 3);
            jArr2[i12] = (jArr2[i12] & (~j11)) | j11;
        }
        AbstractC7329l.m15700q(0, this.f47929c, null, this.f47928b);
        this.f47931e = AbstractC12934d0.m22419a(this.f47929c) - this.f47930d;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m22497c(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.f47929c;
        int i14 = (i11 >>> 7) & i13;
        int i15 = 0;
        loop0: while (true) {
            long[] jArr = this.f47927a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j11 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j12 = (((long) i12) * 72340172838076673L) ^ j11;
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i14) & i13;
                if (AbstractC6405j.m14274b(this.f47928b[iNumberOfTrailingZeros], obj)) {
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

    /* JADX INFO: renamed from: d */
    public final int m22498d(Object obj) {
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
        int i15 = this.f47929c;
        int i16 = i13 & i15;
        int i17 = 0;
        while (true) {
            long[] jArr2 = this.f47927a;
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
                if (AbstractC6405j.m14274b(this.f47928b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
                j17 &= j17 - 1;
                i11 = i22;
            }
            int i23 = i11;
            if ((((~j14) << 6) & j14 & (-9187201950435737472L)) != 0) {
                int iM22499e = m22499e(i13);
                long j18 = 255;
                if (this.f47931e != 0 || ((this.f47927a[iM22499e >> 3] >> ((iM22499e & 7) << 3)) & 255) == 254) {
                    j11 = 255;
                    j12 = j15;
                    j13 = 128;
                } else {
                    int i24 = this.f47929c;
                    if (i24 > 8) {
                        int i25 = 8;
                        if (Long.compareUnsigned(((long) this.f47930d) * 32, ((long) i24) * 25) <= 0) {
                            long[] jArr3 = this.f47927a;
                            int i26 = this.f47929c;
                            Object[] objArr2 = this.f47928b;
                            int i27 = (i26 + 7) >> 3;
                            int i28 = 0;
                            j13 = 128;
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
                                    int iM22499e2 = m22499e(i36);
                                    int i37 = i36 & i26;
                                    if (((iM22499e2 - i37) & i26) / i29 == ((i32 - i37) & i26) / i29) {
                                        long j24 = j22;
                                        jArr3[i33] = (((long) (i35 & 127)) << i34) | ((~(j11 << i34)) & jArr3[i33]);
                                        jArr3[jArr3.length - 1] = (jArr3[0] & j24) | Long.MIN_VALUE;
                                        i32++;
                                        j22 = j24;
                                    } else {
                                        long j25 = j22;
                                        int i38 = iM22499e2 >> 3;
                                        long j26 = jArr3[i38];
                                        int i39 = (iM22499e2 & 7) << 3;
                                        if (((j26 >> i39) & j11) == 128) {
                                            objArr = objArr2;
                                            jArr3[i38] = ((~(j11 << i39)) & j26) | (((long) (i35 & 127)) << i39);
                                            jArr3[i33] = (jArr3[i33] & (~(j11 << i34))) | (128 << i34);
                                            objArr[iM22499e2] = objArr[i32];
                                            objArr[i32] = null;
                                        } else {
                                            objArr = objArr2;
                                            jArr3[i38] = (((long) (i35 & 127)) << i39) | ((~(j11 << i39)) & j26);
                                            Object obj3 = objArr[iM22499e2];
                                            objArr[iM22499e2] = objArr[i32];
                                            objArr[i32] = obj3;
                                            i32--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[0] & j25) | Long.MIN_VALUE;
                                        i32++;
                                        j22 = j25;
                                        i29 = i29;
                                        i26 = i26;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    i32++;
                                }
                            }
                            this.f47931e = AbstractC12934d0.m22419a(this.f47929c) - this.f47930d;
                        }
                        iM22499e = m22499e(i13);
                    }
                    j11 = 255;
                    j12 = j15;
                    j13 = 128;
                    int iM22420b = AbstractC12934d0.m22420b(this.f47929c);
                    long[] jArr4 = this.f47927a;
                    Object[] objArr3 = this.f47928b;
                    int i41 = this.f47929c;
                    m22500f(iM22420b);
                    long[] jArr5 = this.f47927a;
                    Object[] objArr4 = this.f47928b;
                    int i42 = this.f47929c;
                    int i43 = 0;
                    while (i43 < i41) {
                        if (((jArr4[i43 >> 3] >> ((i43 & 7) << 3)) & 255) < 128) {
                            Object obj4 = objArr3[i43];
                            int iHashCode3 = (obj4 != null ? obj4.hashCode() : 0) * i23;
                            int i44 = iHashCode3 ^ (iHashCode3 << 16);
                            int iM22499e3 = m22499e(i44 >>> 7);
                            long j27 = i44 & 127;
                            int i45 = iM22499e3 >> 3;
                            int i46 = (iM22499e3 & 7) << 3;
                            jArr = jArr5;
                            long j28 = (jArr5[i45] & (~(255 << i46))) | (j27 << i46);
                            jArr[i45] = j28;
                            jArr[(((iM22499e3 - 7) & i42) + (i42 & 7)) >> 3] = j28;
                            objArr4[iM22499e3] = obj4;
                        } else {
                            jArr = jArr5;
                        }
                        i43++;
                        jArr4 = jArr4;
                        jArr5 = jArr;
                    }
                    iM22499e = m22499e(i13);
                }
                this.f47930d++;
                int i47 = this.f47931e;
                long[] jArr6 = this.f47927a;
                int i48 = iM22499e >> 3;
                long j29 = jArr6[i48];
                int i49 = (iM22499e & 7) << 3;
                this.f47931e = i47 - (((j29 >> i49) & j11) == j13 ? 1 : 0);
                int i51 = this.f47929c;
                long j31 = (j29 & (~(j11 << i49))) | (j12 << i49);
                jArr6[i48] = j31;
                jArr6[(((iM22499e - 7) & i51) + (i51 & 7)) >> 3] = j31;
                return iM22499e;
            }
            i17 += 8;
            i16 = (i16 + i17) & i15;
            i14 = i21;
            i11 = i23;
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m22499e(int i11) {
        int i12 = this.f47929c;
        int i13 = i11 & i12;
        int i14 = 0;
        while (true) {
            long[] jArr = this.f47927a;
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

    /* JADX WARN: Code duplicated, block: B:25:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0056 A[LOOP:0: B:14:0x001d->B:26:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0059 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C12958y)) {
            return false;
        }
        C12958y c12958y = (C12958y) obj;
        if (c12958y.f47930d != this.f47930d) {
            return false;
        }
        Object[] objArr = this.f47928b;
        long[] jArr = this.f47927a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j11 = jArr[i11];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j11) < 128 && !c12958y.m22497c(objArr[(i11 << 3) + i13])) {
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
    public final void m22500f(int i11) {
        long[] jArr;
        int iMax = i11 > 0 ? Math.max(7, AbstractC12934d0.m22421c(i11)) : 0;
        this.f47929c = iMax;
        if (iMax == 0) {
            jArr = AbstractC12934d0.f47848a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC7329l.m15702s(jArr);
        }
        this.f47927a = jArr;
        int i12 = iMax >> 3;
        long j11 = 255 << ((iMax & 7) << 3);
        jArr[i12] = (jArr[i12] & (~j11)) | j11;
        this.f47931e = AbstractC12934d0.m22419a(this.f47929c) - this.f47930d;
        this.f47928b = iMax == 0 ? AbstractC0001a.f2c : new Object[iMax];
    }

    /* JADX INFO: renamed from: g */
    public final boolean m22501g() {
        return this.f47930d == 0;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m22502h() {
        return this.f47930d != 0;
    }

    public final int hashCode() {
        int iHashCode = (this.f47929c * 31) + this.f47930d;
        Object[] objArr = this.f47928b;
        long[] jArr = this.f47927a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j11 = jArr[i11];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j11) < 128) {
                            Object obj = objArr[(i11 << 3) + i13];
                            if (!AbstractC6405j.m14274b(obj, this)) {
                                iHashCode += obj != null ? obj.hashCode() : 0;
                            }
                        }
                        j11 >>= 8;
                    }
                    if (i12 != 8) {
                        return iHashCode;
                    }
                }
                if (i11 != length) {
                    i11++;
                }
            }
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final void m22503i(C12958y elements) {
        AbstractC6405j.m14278f(elements, "elements");
        Object[] objArr = elements.f47928b;
        long[] jArr = elements.f47927a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        Object obj = objArr[(i11 << 3) + i13];
                        this.f47928b[m22498d(obj)] = obj;
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m22504j(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.f47929c;
        int i14 = (i11 >>> 7) & i13;
        int i15 = 0;
        loop0: while (true) {
            long[] jArr = this.f47927a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j11 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j12 = (((long) i12) * 72340172838076673L) ^ j11;
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i14) & i13;
                if (AbstractC6405j.m14274b(this.f47928b[iNumberOfTrailingZeros], obj)) {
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
        boolean z9 = iNumberOfTrailingZeros >= 0;
        if (z9) {
            m22505k(iNumberOfTrailingZeros);
        }
        return z9;
    }

    /* JADX INFO: renamed from: k */
    public final void m22505k(int i11) {
        this.f47930d--;
        long[] jArr = this.f47927a;
        int i12 = this.f47929c;
        int i13 = i11 >> 3;
        int i14 = (i11 & 7) << 3;
        long j11 = (jArr[i13] & (~(255 << i14))) | (254 << i14);
        jArr[i13] = j11;
        jArr[(((i11 - 7) & i12) + (i12 & 7)) >> 3] = j11;
        this.f47928b[i11] = null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066 A[DONT_INVERT, PHI: r7
      0x0066: PHI (r7v2 int) = (r7v1 int), (r7v3 int) binds: [B:6:0x0026, B:21:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[LOOP:0: B:5:0x0018->B:23:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006b A[SYNTHETIC] */
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "[");
        Object[] objArr = this.f47928b;
        long[] jArr = this.f47927a;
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
                        Object obj = objArr[(i11 << 3) + i14];
                        if (i12 == -1) {
                            sb2.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i12 != 0) {
                            sb2.append((CharSequence) ArcCommonLog.TAG_COMMA);
                        }
                        sb2.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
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

    public /* synthetic */ C12958y() {
        this(6);
    }
}
