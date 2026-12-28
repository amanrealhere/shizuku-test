package j20;

import java.math.BigInteger;
import java.util.Arrays;

/* JADX INFO: renamed from: j20.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C6008k extends AbstractC6006i {

    /* JADX INFO: renamed from: H */
    public final int[] f26898H;

    /* JADX INFO: renamed from: L */
    public final C6017t f26899L;

    /* JADX INFO: renamed from: f */
    public final int f26900f;

    /* JADX INFO: renamed from: s */
    public final int f26901s;

    public C6008k(int i11, int[] iArr, C6017t c6017t) {
        super(4);
        this.f26901s = i11;
        this.f26900f = iArr.length == 1 ? 2 : 3;
        this.f26898H = iArr;
        this.f26899L = c6017t;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: B */
    public final AbstractC5996a0 mo13722B() {
        return this;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: E */
    public final AbstractC5996a0 mo13723E() {
        C6017t c6017t = this.f26899L;
        for (long j11 : c6017t.f26923a) {
            if (j11 != 0) {
                if (c6017t.m13832o()) {
                    break;
                }
                return mo13726H(this.f26901s - 1);
            }
        }
        return this;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: F */
    public final AbstractC5996a0 mo13724F() {
        C6017t c6017t = this.f26899L;
        int iM13831m = c6017t.m13831m();
        int i11 = this.f26901s;
        int[] iArr = this.f26898H;
        if (iM13831m != 0) {
            int i12 = iM13831m << 1;
            long[] jArr = new long[i12];
            int i13 = 0;
            while (i13 < i12) {
                long j11 = c6017t.f26923a[i13 >>> 1];
                int i14 = i13 + 1;
                jArr[i13] = C6017t.m13823n((int) j11);
                i13 += 2;
                jArr[i14] = C6017t.m13823n((int) (j11 >>> 32));
            }
            c6017t = new C6017t(jArr, C6017t.m13825u(jArr, i12, i11, iArr));
        }
        return new C6008k(i11, iArr, c6017t);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: G */
    public final AbstractC5996a0 mo13725G(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        C6017t c6017t;
        C6017t c6017t2 = ((C6008k) abstractC5996a0).f26899L;
        C6017t c6017t3 = ((C6008k) abstractC5996a1).f26899L;
        C6017t c6017t4 = this.f26899L;
        int iM13831m = c6017t4.m13831m();
        if (iM13831m == 0) {
            c6017t = c6017t4;
        } else {
            int i11 = iM13831m << 1;
            long[] jArr = new long[i11];
            int i12 = 0;
            while (i12 < i11) {
                long j11 = c6017t4.f26923a[i12 >>> 1];
                int i13 = i12 + 1;
                jArr[i12] = C6017t.m13823n((int) j11);
                i12 += 2;
                jArr[i13] = C6017t.m13823n((int) (j11 >>> 32));
            }
            c6017t = new C6017t(jArr, i11);
        }
        C6017t c6017tM13833p = c6017t2.m13833p(c6017t3);
        if (c6017t == c6017t4) {
            c6017t = (C6017t) c6017t.clone();
        }
        c6017t.m13828c(c6017tM13833p);
        long[] jArr2 = c6017t.f26923a;
        int length = jArr2.length;
        int i14 = this.f26901s;
        int[] iArr = this.f26898H;
        int iM13825u = C6017t.m13825u(jArr2, length, i14, iArr);
        if (iM13825u < jArr2.length) {
            long[] jArr3 = new long[iM13825u];
            c6017t.f26923a = jArr3;
            System.arraycopy(jArr2, 0, jArr3, 0, iM13825u);
        }
        return new C6008k(i14, iArr, c6017t);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: H */
    public final AbstractC5996a0 mo13726H(int i11) {
        if (i11 < 1) {
            return this;
        }
        C6017t c6017t = this.f26899L;
        int iM13831m = c6017t.m13831m();
        int i12 = this.f26901s;
        int[] iArr = this.f26898H;
        if (iM13831m != 0) {
            int i13 = ((i12 + 63) >>> 6) << 1;
            long[] jArr = new long[i13];
            System.arraycopy(c6017t.f26923a, 0, jArr, 0, iM13831m);
            while (true) {
                i11--;
                if (i11 < 0) {
                    break;
                }
                int i14 = iM13831m << 1;
                while (true) {
                    iM13831m--;
                    if (iM13831m >= 0) {
                        long j11 = jArr[iM13831m];
                        jArr[i14 - 1] = C6017t.m13823n((int) (j11 >>> 32));
                        i14 -= 2;
                        jArr[i14] = C6017t.m13823n((int) j11);
                    }
                }
                iM13831m = C6017t.m13825u(jArr, i13, i12, iArr);
            }
            c6017t = new C6017t(jArr, iM13831m);
        }
        return new C6008k(i12, iArr, c6017t);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: K */
    public final boolean mo13728K() {
        long[] jArr = this.f26899L.f26923a;
        return jArr.length > 0 && (jArr[0] & 1) != 0;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: L */
    public final BigInteger mo13729L() {
        C6017t c6017t = this.f26899L;
        int iM13831m = c6017t.m13831m();
        if (iM13831m == 0) {
            return InterfaceC5995a.f26859x0;
        }
        int i11 = iM13831m - 1;
        long j11 = c6017t.f26923a[i11];
        byte[] bArr = new byte[8];
        int i12 = 0;
        boolean z9 = false;
        for (int i13 = 7; i13 >= 0; i13--) {
            byte b9 = (byte) (j11 >>> (i13 * 8));
            if (z9 || b9 != 0) {
                bArr[i12] = b9;
                i12++;
                z9 = true;
            }
        }
        byte[] bArr2 = new byte[(i11 * 8) + i12];
        for (int i14 = 0; i14 < i12; i14++) {
            bArr2[i14] = bArr[i14];
        }
        for (int i15 = iM13831m - 2; i15 >= 0; i15--) {
            long j12 = c6017t.f26923a[i15];
            int i16 = 7;
            while (i16 >= 0) {
                bArr2[i12] = (byte) (j12 >>> (i16 * 8));
                i16--;
                i12++;
            }
        }
        return new BigInteger(1, bArr2);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: a */
    public final AbstractC5996a0 mo13730a(AbstractC5996a0 abstractC5996a0) {
        C6017t c6017t = (C6017t) this.f26899L.clone();
        c6017t.m13828c(((C6008k) abstractC5996a0).f26899L);
        return new C6008k(this.f26901s, this.f26898H, c6017t);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13731b() {
        C6017t c6017t;
        C6017t c6017t2 = this.f26899L;
        if (c6017t2.f26923a.length == 0) {
            c6017t = new C6017t(new long[]{1});
        } else {
            int iMax = Math.max(1, c6017t2.m13831m());
            long[] jArr = new long[iMax];
            long[] jArr2 = c6017t2.f26923a;
            System.arraycopy(jArr2, 0, jArr, 0, Math.min(jArr2.length, iMax));
            jArr[0] = jArr[0] ^ 1;
            c6017t = new C6017t(jArr);
        }
        return new C6008k(this.f26901s, this.f26898H, c6017t);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: c */
    public final int mo13732c() {
        return this.f26899L.m13829e();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6008k)) {
            return false;
        }
        C6008k c6008k = (C6008k) obj;
        return this.f26901s == c6008k.f26901s && this.f26900f == c6008k.f26900f && Arrays.equals(this.f26898H, c6008k.f26898H) && this.f26899L.equals(c6008k.f26899L);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: f */
    public final AbstractC5996a0 mo13733f(AbstractC5996a0 abstractC5996a0) {
        return mo13744x(abstractC5996a0.mo13738q());
    }

    public final int hashCode() {
        int iHashCode = this.f26899L.hashCode() ^ this.f26901s;
        int[] iArr = this.f26898H;
        int length = iArr.length;
        int i11 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return iHashCode ^ i11;
            }
            i11 = (i11 * 257) ^ iArr[length];
        }
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: k */
    public final int mo13736k() {
        return this.f26901s;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: q */
    public final AbstractC5996a0 mo13738q() {
        int i11;
        C6017t c6017t = this.f26899L;
        int iM13829e = c6017t.m13829e();
        if (iM13829e == 0) {
            throw new IllegalStateException();
        }
        int i12 = this.f26901s;
        int[] iArr = this.f26898H;
        int i13 = 1;
        if (iM13829e != 1) {
            C6017t c6017t2 = (C6017t) c6017t.clone();
            int i14 = (i12 + 63) >>> 6;
            C6017t c6017t3 = new C6017t(i14);
            long[] jArr = c6017t3.f26923a;
            C6017t.m13820g(jArr, i12);
            int length = iArr.length;
            while (true) {
                length--;
                if (length < 0) {
                    break;
                }
                C6017t.m13820g(jArr, iArr[length]);
            }
            int iM13830f = 0;
            C6017t.m13820g(jArr, 0);
            C6017t c6017t4 = new C6017t(i14);
            c6017t4.f26923a[0] = 1;
            C6017t c6017t5 = new C6017t(i14);
            int[] iArr2 = new int[2];
            iArr2[0] = iM13829e;
            iArr2[1] = i12 + 1;
            C6017t[] c6017tArr = {c6017t2, c6017t3};
            int[] iArr3 = new int[2];
            iArr3[0] = 1;
            iArr3[1] = 0;
            C6017t[] c6017tArr2 = {c6017t4, c6017t5};
            int i15 = iArr2[1];
            int i16 = i15 - iArr2[0];
            while (true) {
                if (i16 < 0) {
                    i16 = -i16;
                    iArr2[i13] = i15;
                    iArr3[i13] = iM13830f;
                    i13 = 1 - i13;
                    i15 = iArr2[i13];
                    iM13830f = iArr3[i13];
                }
                i11 = 1 - i13;
                c6017tArr[i13].m13827b(c6017tArr[i11], iArr2[i11], i16);
                int iM13830f2 = c6017tArr[i13].m13830f(i15);
                if (iM13830f2 == 0) {
                    break;
                }
                int i17 = iArr3[i11];
                c6017tArr2[i13].m13827b(c6017tArr2[i11], i17, i16);
                int i18 = i17 + i16;
                if (i18 > iM13830f) {
                    iM13830f = i18;
                } else if (i18 == iM13830f) {
                    iM13830f = c6017tArr2[i13].m13830f(iM13830f);
                }
                i16 += iM13830f2 - i15;
                i15 = iM13830f2;
            }
            c6017t = c6017tArr2[i11];
        }
        return new C6008k(i12, iArr, c6017t);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: s */
    public final boolean mo13739s() {
        return this.f26899L.m13832o();
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: t */
    public final boolean mo13740t() {
        for (long j11 : this.f26899L.f26923a) {
            if (j11 != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: x */
    public final AbstractC5996a0 mo13744x(AbstractC5996a0 abstractC5996a0) {
        int i11;
        long[] jArr;
        int i12;
        C6017t c6017t = ((C6008k) abstractC5996a0).f26899L;
        C6017t c6017t2 = this.f26899L;
        int iM13829e = c6017t2.m13829e();
        int i13 = this.f26901s;
        int[] iArr = this.f26898H;
        if (iM13829e != 0) {
            int iM13829e2 = c6017t.m13829e();
            if (iM13829e2 != 0) {
                if (iM13829e > iM13829e2) {
                    c6017t2 = c6017t;
                    c6017t = c6017t2;
                    iM13829e2 = iM13829e;
                    iM13829e = iM13829e2;
                }
                int i14 = (iM13829e + 63) >>> 6;
                int i15 = (iM13829e2 + 63) >>> 6;
                int i16 = ((iM13829e + iM13829e2) + 62) >>> 6;
                if (i14 == 1) {
                    long j11 = c6017t2.f26923a[0];
                    if (j11 != 1) {
                        long[] jArr2 = new long[i16];
                        C6017t.m13824q(j11, c6017t.f26923a, i15, jArr2);
                        c6017t2 = new C6017t(jArr2, C6017t.m13825u(jArr2, i16, i13, iArr));
                        c6017t = c6017t2;
                    }
                    i11 = i13;
                } else {
                    int i17 = (iM13829e2 + 70) >>> 6;
                    int[] iArr2 = new int[16];
                    int i18 = i17 << 4;
                    long[] jArr3 = new long[i18];
                    iArr2[1] = i17;
                    System.arraycopy(c6017t.f26923a, 0, jArr3, i17, i15);
                    int i19 = 2;
                    int i21 = i17;
                    while (i19 < 16) {
                        int i22 = i21 + i17;
                        iArr2[i19] = i22;
                        if ((i19 & 1) == 0) {
                            C6017t.m13826v(jArr3, i22 >>> 1, jArr3, i22, i17, 1);
                        } else {
                            int i23 = i22 - i17;
                            for (int i24 = 0; i24 < i17; i24++) {
                                jArr3[i22 + i24] = jArr3[i17 + i24] ^ jArr3[i23 + i24];
                            }
                        }
                        i19++;
                        i21 = i22;
                    }
                    long[] jArr4 = new long[i18];
                    C6017t.m13826v(jArr3, 0, jArr4, 0, i18, 4);
                    long[] jArr5 = c6017t2.f26923a;
                    int i25 = i16 << 3;
                    long[] jArr6 = new long[i25];
                    int i26 = 0;
                    while (i26 < i14) {
                        int i27 = i13;
                        int i28 = i26;
                        long j12 = jArr5[i26];
                        while (true) {
                            jArr = jArr5;
                            i12 = i25;
                            int i29 = iArr2[((int) j12) & 15];
                            int i31 = iArr2[((int) (j12 >>> 4)) & 15];
                            for (int i32 = 0; i32 < i17; i32++) {
                                int i33 = i28 + i32;
                                jArr6[i33] = jArr6[i33] ^ (jArr3[i29 + i32] ^ jArr4[i31 + i32]);
                            }
                            j12 >>>= 8;
                            if (j12 == 0) {
                                break;
                            }
                            i28 += i16;
                            i25 = i12;
                            jArr5 = jArr;
                        }
                        i26++;
                        i25 = i12;
                        i13 = i27;
                        jArr5 = jArr;
                    }
                    i11 = i13;
                    while (true) {
                        int i34 = i25 - i16;
                        if (i34 == 0) {
                            break;
                        }
                        C6017t.m13819d(jArr6, i34 - i16, jArr6, i34, i16, 8);
                        i25 = i34;
                    }
                    c6017t = new C6017t(jArr6, C6017t.m13825u(jArr6, i16, i11, iArr));
                }
            } else {
                i11 = i13;
            }
        } else {
            c6017t = c6017t2;
            i11 = i13;
        }
        return new C6008k(i11, iArr, c6017t);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: y */
    public final AbstractC5996a0 mo13745y(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        return mo13746z(abstractC5996a0, abstractC5996a1, abstractC5996a2);
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: z */
    public final AbstractC5996a0 mo13746z(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        C6017t c6017t = ((C6008k) abstractC5996a0).f26899L;
        C6017t c6017t2 = ((C6008k) abstractC5996a1).f26899L;
        C6017t c6017t3 = ((C6008k) abstractC5996a2).f26899L;
        C6017t c6017t4 = this.f26899L;
        C6017t c6017tM13833p = c6017t4.m13833p(c6017t);
        C6017t c6017tM13833p2 = c6017t2.m13833p(c6017t3);
        if (c6017tM13833p == c6017t4 || c6017tM13833p == c6017t) {
            c6017tM13833p = (C6017t) c6017tM13833p.clone();
        }
        c6017tM13833p.m13828c(c6017tM13833p2);
        long[] jArr = c6017tM13833p.f26923a;
        int length = jArr.length;
        int i11 = this.f26901s;
        int[] iArr = this.f26898H;
        int iM13825u = C6017t.m13825u(jArr, length, i11, iArr);
        if (iM13825u < jArr.length) {
            long[] jArr2 = new long[iM13825u];
            c6017tM13833p.f26923a = jArr2;
            System.arraycopy(jArr, 0, jArr2, 0, iM13825u);
        }
        return new C6008k(i11, iArr, c6017tM13833p);
    }
}
