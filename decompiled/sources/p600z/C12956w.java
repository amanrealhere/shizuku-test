package p600z;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p001a0.AbstractC0001a;

/* JADX INFO: renamed from: z.w */
/* JADX INFO: loaded from: classes.dex */
public final class C12956w {

    /* JADX INFO: renamed from: a */
    public long[] f47915a = AbstractC12934d0.f47848a;

    /* JADX INFO: renamed from: b */
    public Object[] f47916b = AbstractC0001a.f2c;

    /* JADX INFO: renamed from: c */
    public long[] f47917c = AbstractC12945l.f47867a;

    /* JADX INFO: renamed from: d */
    public int f47918d;

    /* JADX INFO: renamed from: e */
    public int f47919e;

    /* JADX INFO: renamed from: f */
    public int f47920f;

    public C12956w(int i11) {
        if (i11 >= 0) {
            m22484d(AbstractC12934d0.m22422d(i11));
        } else {
            AbstractC0001a.m5c("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m22481a(int i11) {
        int i12 = this.f47918d;
        int i13 = i11 & i12;
        int i14 = 0;
        while (true) {
            long[] jArr = this.f47915a;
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
    public final int m22482b(Object obj) {
        int i11 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i12 = iHashCode ^ (iHashCode << 16);
        int i13 = i12 & 127;
        int i14 = this.f47918d;
        int i15 = i12 >>> 7;
        while (true) {
            int i16 = i15 & i14;
            long[] jArr = this.f47915a;
            int i17 = i16 >> 3;
            int i18 = (i16 & 7) << 3;
            long j11 = ((jArr[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr[i17] >>> i18);
            long j12 = (((long) i13) * 72340172838076673L) ^ j11;
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i16) & i14;
                if (AbstractC6405j.m14274b(this.f47916b[iNumberOfTrailingZeros], obj)) {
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

    /* JADX INFO: renamed from: c */
    public final long m22483c(Object obj) {
        int iM22482b = m22482b(obj);
        if (iM22482b >= 0) {
            return this.f47917c[iM22482b];
        }
        String message = "There is no key " + obj + " in the map";
        AbstractC6405j.m14278f(message, "message");
        throw new NoSuchElementException(message);
    }

    /* JADX INFO: renamed from: d */
    public final void m22484d(int i11) {
        long[] jArr;
        int iMax = i11 > 0 ? Math.max(7, AbstractC12934d0.m22421c(i11)) : 0;
        this.f47918d = iMax;
        if (iMax == 0) {
            jArr = AbstractC12934d0.f47848a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC7329l.m15702s(jArr);
        }
        this.f47915a = jArr;
        int i12 = iMax >> 3;
        long j11 = 255 << ((iMax & 7) << 3);
        jArr[i12] = (jArr[i12] & (~j11)) | j11;
        this.f47920f = AbstractC12934d0.m22419a(this.f47918d) - this.f47919e;
        this.f47916b = new Object[iMax];
        this.f47917c = new long[iMax];
    }

    /* JADX INFO: renamed from: e */
    public final void m22485e(long j11, Object obj) {
        long j12;
        long j13;
        int i11;
        int i12;
        long j14;
        int iNumberOfTrailingZeros;
        long[] jArr;
        Object[] objArr;
        long[] jArr2;
        Object obj2 = obj;
        int i13 = -862048943;
        int iHashCode = obj2.hashCode() * (-862048943);
        int i14 = iHashCode ^ (iHashCode << 16);
        int i15 = i14 >>> 7;
        int i16 = i14 & 127;
        int i17 = this.f47918d;
        int i18 = i15 & i17;
        int i19 = 0;
        loop0: while (true) {
            long[] jArr3 = this.f47915a;
            int i21 = i18 >> 3;
            int i22 = (i18 & 7) << 3;
            int i23 = 1;
            int i24 = i19;
            int i25 = 0;
            long j15 = (((-i22) >> 63) & (jArr3[i21 + 1] << (64 - i22))) | (jArr3[i21] >>> i22);
            long j16 = i16;
            long j17 = j15 ^ (j16 * 72340172838076673L);
            long j18 = (j17 - 72340172838076673L) & (~j17) & (-9187201950435737472L);
            while (j18 != 0) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j18) >> 3) + i18) & i17;
                int i26 = i13;
                if (AbstractC6405j.m14274b(this.f47916b[iNumberOfTrailingZeros], obj2)) {
                    break loop0;
                }
                j18 &= j18 - 1;
                i13 = i26;
            }
            int i27 = i13;
            if ((j15 & ((~j15) << 6) & (-9187201950435737472L)) != 0) {
                int iM22481a = m22481a(i15);
                long j19 = 255;
                if (this.f47920f != 0 || ((this.f47915a[iM22481a >> 3] >> ((iM22481a & 7) << 3)) & 255) == 254) {
                    j12 = j16;
                    j13 = 255;
                    i11 = 1;
                    i12 = 0;
                    j14 = 128;
                } else {
                    int i28 = this.f47918d;
                    if (i28 > 8) {
                        j14 = 128;
                        if (Long.compareUnsigned(((long) this.f47919e) * 32, ((long) i28) * 25) <= 0) {
                            long[] jArr4 = this.f47915a;
                            int i29 = this.f47918d;
                            Object[] objArr2 = this.f47916b;
                            long[] jArr5 = this.f47917c;
                            int i31 = (i29 + 7) >> 3;
                            int i32 = 0;
                            while (i32 < i31) {
                                long j21 = jArr4[i32] & (-9187201950435737472L);
                                jArr4[i32] = (-72340172838076674L) & ((~j21) + (j21 >>> 7));
                                i32++;
                                j19 = j19;
                                j16 = j16;
                            }
                            j12 = j16;
                            j13 = j19;
                            char c11 = 7;
                            int iM15707x = AbstractC7329l.m15707x(jArr4);
                            int i33 = iM15707x - 1;
                            jArr4[i33] = (jArr4[i33] & 72057594037927935L) | (-72057594037927936L);
                            jArr4[iM15707x] = jArr4[0];
                            int i34 = 0;
                            while (i34 != i29) {
                                int i35 = i34 >> 3;
                                int i36 = (i34 & 7) << 3;
                                long j22 = (jArr4[i35] >> i36) & j13;
                                if (j22 != 128 && j22 == 254) {
                                    Object obj3 = objArr2[i34];
                                    int iHashCode2 = (obj3 != null ? obj3.hashCode() : i25) * i27;
                                    int i37 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i38 = i37 >>> 7;
                                    int iM22481a2 = m22481a(i38);
                                    int i39 = i38 & i29;
                                    char c12 = c11;
                                    if (((iM22481a2 - i39) & i29) / 8 == ((i34 - i39) & i29) / 8) {
                                        int i41 = i25;
                                        jArr4[i35] = (((long) (i37 & 127)) << i36) | (jArr4[i35] & (~(j13 << i36)));
                                        jArr4[jArr4.length - 1] = (jArr4[i41] & 72057594037927935L) | Long.MIN_VALUE;
                                        i34++;
                                        i23 = i23;
                                        c11 = c12;
                                        i25 = i41;
                                    } else {
                                        int i42 = i23;
                                        int i43 = i25;
                                        int i44 = iM22481a2 >> 3;
                                        long j23 = jArr4[i44];
                                        int i45 = (iM22481a2 & 7) << 3;
                                        if (((j23 >> i45) & j13) == 128) {
                                            objArr = objArr2;
                                            jArr2 = jArr5;
                                            jArr4[i44] = ((~(j13 << i45)) & j23) | (((long) (i37 & 127)) << i45);
                                            jArr4[i35] = (jArr4[i35] & (~(j13 << i36))) | (128 << i36);
                                            objArr[iM22481a2] = objArr[i34];
                                            objArr[i34] = null;
                                            jArr2[iM22481a2] = jArr2[i34];
                                            jArr2[i34] = 0;
                                        } else {
                                            objArr = objArr2;
                                            jArr2 = jArr5;
                                            jArr4[i44] = (((long) (i37 & 127)) << i45) | ((~(j13 << i45)) & j23);
                                            Object obj4 = objArr[iM22481a2];
                                            objArr[iM22481a2] = objArr[i34];
                                            objArr[i34] = obj4;
                                            long j24 = jArr2[iM22481a2];
                                            jArr2[iM22481a2] = jArr2[i34];
                                            jArr2[i34] = j24;
                                            i34--;
                                        }
                                        jArr4[jArr4.length - 1] = (jArr4[i43] & 72057594037927935L) | Long.MIN_VALUE;
                                        i34++;
                                        i23 = i42;
                                        c11 = c12;
                                        i25 = i43;
                                        objArr2 = objArr;
                                        jArr5 = jArr2;
                                    }
                                } else {
                                    i34++;
                                }
                            }
                            i11 = i23;
                            i12 = i25;
                            this.f47920f = AbstractC12934d0.m22419a(this.f47918d) - this.f47919e;
                        }
                        iM22481a = m22481a(i15);
                    } else {
                        j14 = 128;
                    }
                    j12 = j16;
                    j13 = 255;
                    i11 = 1;
                    i12 = 0;
                    int iM22420b = AbstractC12934d0.m22420b(this.f47918d);
                    long[] jArr6 = this.f47915a;
                    Object[] objArr3 = this.f47916b;
                    long[] jArr7 = this.f47917c;
                    int i46 = this.f47918d;
                    m22484d(iM22420b);
                    long[] jArr8 = this.f47915a;
                    Object[] objArr4 = this.f47916b;
                    long[] jArr9 = this.f47917c;
                    int i47 = this.f47918d;
                    int i48 = 0;
                    while (i48 < i46) {
                        if (((jArr6[i48 >> 3] >> ((i48 & 7) << 3)) & 255) < j14) {
                            Object obj5 = objArr3[i48];
                            int iHashCode3 = (obj5 != null ? obj5.hashCode() : 0) * i27;
                            int i49 = iHashCode3 ^ (iHashCode3 << 16);
                            int iM22481a3 = m22481a(i49 >>> 7);
                            jArr = jArr8;
                            long j25 = i49 & 127;
                            int i51 = iM22481a3 >> 3;
                            int i52 = (iM22481a3 & 7) << 3;
                            long j26 = (jArr[i51] & (~(255 << i52))) | (j25 << i52);
                            jArr[i51] = j26;
                            jArr[(((iM22481a3 - 7) & i47) + (i47 & 7)) >> 3] = j26;
                            objArr4[iM22481a3] = obj5;
                            jArr9[iM22481a3] = jArr7[i48];
                        } else {
                            jArr = jArr8;
                        }
                        i48++;
                        jArr8 = jArr;
                    }
                    iM22481a = m22481a(i15);
                }
                this.f47919e++;
                int i53 = this.f47920f;
                long[] jArr10 = this.f47915a;
                int i54 = iM22481a >> 3;
                long j27 = jArr10[i54];
                int i55 = (iM22481a & 7) << 3;
                if (((j27 >> i55) & j13) != j14) {
                    i11 = i12;
                }
                this.f47920f = i53 - i11;
                int i56 = this.f47918d;
                long j28 = (j27 & (~(j13 << i55))) | (j12 << i55);
                jArr10[i54] = j28;
                jArr10[(((iM22481a - 7) & i56) + (i56 & 7)) >> 3] = j28;
                iNumberOfTrailingZeros = ~iM22481a;
                break;
            }
            i19 = i24 + 8;
            i18 = (i18 + i19) & i17;
            obj2 = obj;
            i13 = i27;
        }
        if (iNumberOfTrailingZeros < 0) {
            iNumberOfTrailingZeros = ~iNumberOfTrailingZeros;
        }
        this.f47916b[iNumberOfTrailingZeros] = obj;
        this.f47917c[iNumberOfTrailingZeros] = j11;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0066 A[LOOP:0: B:14:0x0023->B:28:0x0066, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x0069 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C12956w)) {
            return false;
        }
        C12956w c12956w = (C12956w) obj;
        if (c12956w.f47919e != this.f47919e) {
            return false;
        }
        Object[] objArr = this.f47916b;
        long[] jArr = this.f47917c;
        long[] jArr2 = this.f47915a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i11 = 0;
            loop0: while (true) {
                long j11 = jArr2[i11];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j11) < 128) {
                            int i14 = (i11 << 3) + i13;
                            Object obj2 = objArr[i14];
                            long j12 = jArr[i14];
                            int iM22482b = c12956w.m22482b(obj2);
                            if (iM22482b < 0 || j12 != c12956w.f47917c[iM22482b]) {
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
        Object[] objArr = this.f47916b;
        long[] jArr = this.f47917c;
        long[] jArr2 = this.f47915a;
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
                        Object obj = objArr[i14];
                        iHashCode += (obj != null ? obj.hashCode() : 0) ^ Long.hashCode(jArr[i14]);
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
        if (this.f47919e == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder("{");
        Object[] objArr = this.f47916b;
        long[] jArr = this.f47917c;
        long[] jArr2 = this.f47915a;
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
                            Object obj = objArr[i17];
                            i12 = i13;
                            long j12 = jArr[i17];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb2.append(obj);
                            sb2.append("=");
                            sb2.append(j12);
                            i14++;
                            if (i14 < this.f47919e) {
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
