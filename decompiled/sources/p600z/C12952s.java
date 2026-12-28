package p600z;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p001a0.AbstractC0001a;

/* JADX INFO: renamed from: z.s */
/* JADX INFO: loaded from: classes.dex */
public final class C12952s {

    /* JADX INFO: renamed from: a */
    public long[] f47896a = AbstractC12934d0.f47848a;

    /* JADX INFO: renamed from: b */
    public long[] f47897b = AbstractC12945l.f47867a;

    /* JADX INFO: renamed from: c */
    public int f47898c;

    /* JADX INFO: renamed from: d */
    public int f47899d;

    /* JADX INFO: renamed from: e */
    public int f47900e;

    public C12952s(int i11) {
        if (i11 >= 0) {
            m22469c(AbstractC12934d0.m22422d(i11));
        } else {
            AbstractC0001a.m5c("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m22467a(long j11) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j11) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.f47898c;
        int i14 = (i11 >>> 7) & i13;
        int i15 = 0;
        loop0: while (true) {
            long[] jArr = this.f47896a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j12 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j13 = (((long) i12) * 72340172838076673L) ^ j12;
            for (long j14 = (~j13) & (j13 - 72340172838076673L) & (-9187201950435737472L); j14 != 0; j14 &= j14 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j14) >> 3) + i14) & i13;
                if (this.f47897b[iNumberOfTrailingZeros] == j11) {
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
        return iNumberOfTrailingZeros >= 0;
    }

    /* JADX INFO: renamed from: b */
    public final int m22468b(int i11) {
        int i12 = this.f47898c;
        int i13 = i11 & i12;
        int i14 = 0;
        while (true) {
            long[] jArr = this.f47896a;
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
    public final void m22469c(int i11) {
        long[] jArr;
        int iMax = i11 > 0 ? Math.max(7, AbstractC12934d0.m22421c(i11)) : 0;
        this.f47898c = iMax;
        if (iMax == 0) {
            jArr = AbstractC12934d0.f47848a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC7329l.m15702s(jArr);
        }
        this.f47896a = jArr;
        int i12 = iMax >> 3;
        long j11 = 255 << ((iMax & 7) << 3);
        jArr[i12] = (jArr[i12] & (~j11)) | j11;
        this.f47900e = AbstractC12934d0.m22419a(this.f47898c) - this.f47899d;
        this.f47897b = new long[iMax];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0056 A[LOOP:0: B:14:0x001d->B:26:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0059 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C12952s)) {
            return false;
        }
        C12952s c12952s = (C12952s) obj;
        if (c12952s.f47899d != this.f47899d) {
            return false;
        }
        long[] jArr = this.f47897b;
        long[] jArr2 = this.f47896a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j11 = jArr2[i11];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j11) < 128 && !c12952s.m22467a(jArr[(i11 << 3) + i13])) {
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

    public final int hashCode() {
        long[] jArr = this.f47897b;
        long[] jArr2 = this.f47896a;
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
                        iHashCode = Long.hashCode(jArr[(i11 << 3) + i13]) + iHashCode;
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
        long[] jArr = this.f47897b;
        long[] jArr2 = this.f47896a;
        int length = jArr2.length - 2;
        if (length < 0) {
            sb2.append((CharSequence) "]");
            break;
        }
        int i11 = 0;
        int i12 = 0;
        loop0: while (true) {
            long j11 = jArr2[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8 - ((~(i11 - length)) >>> 31);
                for (int i14 = 0; i14 < i13; i14++) {
                    if ((255 & j11) < 128) {
                        long j12 = jArr[(i11 << 3) + i14];
                        if (i12 == -1) {
                            sb2.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i12 != 0) {
                            sb2.append((CharSequence) ArcCommonLog.TAG_COMMA);
                        }
                        sb2.append(j12);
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
}
