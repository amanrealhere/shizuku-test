package com.google.protobuf;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.protobuf.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1921o extends AbstractC1957r {

    /* JADX INFO: renamed from: d */
    public final byte[] f7870d;

    /* JADX INFO: renamed from: e */
    public int f7871e;

    /* JADX INFO: renamed from: f */
    public int f7872f;

    /* JADX INFO: renamed from: g */
    public int f7873g;

    /* JADX INFO: renamed from: h */
    public final int f7874h;

    /* JADX INFO: renamed from: i */
    public int f7875i;

    /* JADX INFO: renamed from: j */
    public int f7876j = EnumC1814f0.EDITION_MAX_VALUE;

    public C1921o(byte[] bArr, int i11, int i12, boolean z9) {
        this.f7870d = bArr;
        this.f7871e = i12 + i11;
        this.f7873g = i11;
        this.f7874h = i11;
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: A */
    public final long mo4355A() {
        return AbstractC1957r.m4543d(m4364K());
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: B */
    public final String mo4356B() throws C1760a7 {
        int iMo4386w = mo4386w();
        if (iMo4386w > 0) {
            int i11 = this.f7871e;
            int i12 = this.f7873g;
            if (iMo4386w <= i11 - i12) {
                String str = new String(this.f7870d, i12, iMo4386w, AbstractC2048y6.f8318a);
                this.f7873g += iMo4386w;
                return str;
            }
        }
        if (iMo4386w == 0) {
            return "";
        }
        if (iMo4386w < 0) {
            throw C1760a7.m3916f();
        }
        throw C1760a7.m3918h();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: C */
    public final String mo4357C() throws C1760a7 {
        int iMo4386w = mo4386w();
        if (iMo4386w > 0) {
            int i11 = this.f7871e;
            int i12 = this.f7873g;
            if (iMo4386w <= i11 - i12) {
                String strM4313a = AbstractC1932oa.f7904a.m4313a(i12, iMo4386w, this.f7870d);
                this.f7873g += iMo4386w;
                return strM4313a;
            }
        }
        if (iMo4386w == 0) {
            return "";
        }
        if (iMo4386w <= 0) {
            throw C1760a7.m3916f();
        }
        throw C1760a7.m3918h();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: D */
    public final int mo4358D() throws C1760a7 {
        if (mo4371g()) {
            this.f7875i = 0;
            return 0;
        }
        int iMo4386w = mo4386w();
        this.f7875i = iMo4386w;
        if ((iMo4386w >>> 3) != 0) {
            return iMo4386w;
        }
        throw C1760a7.m3912b();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: E */
    public final int mo4359E() {
        return mo4386w();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: F */
    public final long mo4360F() {
        return m4364K();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: G */
    public final boolean mo4361G(int i11) throws C1760a7 {
        int i12 = i11 & 7;
        int i13 = 0;
        if (i12 != 0) {
            if (i12 == 1) {
                m4367N(8);
                return true;
            }
            if (i12 == 2) {
                m4367N(mo4386w());
                return true;
            }
            if (i12 == 3) {
                m4545H();
                mo4368a(((i11 >>> 3) << 3) | 4);
                return true;
            }
            if (i12 == 4) {
                return false;
            }
            if (i12 != 5) {
                throw C1760a7.m3914d();
            }
            m4367N(4);
            return true;
        }
        int i14 = this.f7871e - this.f7873g;
        byte[] bArr = this.f7870d;
        if (i14 >= 10) {
            while (i13 < 10) {
                int i15 = this.f7873g;
                this.f7873g = i15 + 1;
                if (bArr[i15] < 0) {
                    i13++;
                }
            }
            throw C1760a7.m3915e();
        }
        while (i13 < 10) {
            int i16 = this.f7873g;
            if (i16 == this.f7871e) {
                throw C1760a7.m3918h();
            }
            this.f7873g = i16 + 1;
            if (bArr[i16] < 0) {
                i13++;
            }
        }
        throw C1760a7.m3915e();
        return true;
    }

    /* JADX INFO: renamed from: I */
    public final int m4362I() throws C1760a7 {
        int i11 = this.f7873g;
        if (this.f7871e - i11 < 4) {
            throw C1760a7.m3918h();
        }
        this.f7873g = i11 + 4;
        byte[] bArr = this.f7870d;
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: J */
    public final long m4363J() throws C1760a7 {
        int i11 = this.f7873g;
        if (this.f7871e - i11 < 8) {
            throw C1760a7.m3918h();
        }
        this.f7873g = i11 + 8;
        byte[] bArr = this.f7870d;
        return ((((long) bArr[i11 + 1]) & 255) << 8) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48) | ((((long) bArr[i11 + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: K */
    public final long m4364K() {
        long j11;
        long j12;
        long j13;
        long j14;
        int i11 = this.f7873g;
        int i12 = this.f7871e;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f7870d;
            byte b9 = bArr[i11];
            if (b9 >= 0) {
                this.f7873g = i13;
                return b9;
            }
            if (i12 - i13 >= 9) {
                int i14 = i11 + 2;
                int i15 = (bArr[i13] << 7) ^ b9;
                if (i15 < 0) {
                    j11 = i15 ^ (-128);
                } else {
                    int i16 = i11 + 3;
                    int i17 = (bArr[i14] << 14) ^ i15;
                    if (i17 >= 0) {
                        j11 = i17 ^ 16256;
                        i14 = i16;
                    } else {
                        int i18 = i11 + 4;
                        int i19 = i17 ^ (bArr[i16] << 21);
                        if (i19 < 0) {
                            j14 = (-2080896) ^ i19;
                        } else {
                            long j15 = i19;
                            i14 = i11 + 5;
                            long j16 = j15 ^ (((long) bArr[i18]) << 28);
                            if (j16 >= 0) {
                                j13 = 266354560;
                            } else {
                                i18 = i11 + 6;
                                long j17 = j16 ^ (((long) bArr[i14]) << 35);
                                if (j17 < 0) {
                                    j12 = -34093383808L;
                                } else {
                                    i14 = i11 + 7;
                                    j16 = j17 ^ (((long) bArr[i18]) << 42);
                                    if (j16 >= 0) {
                                        j13 = 4363953127296L;
                                    } else {
                                        i18 = i11 + 8;
                                        j17 = j16 ^ (((long) bArr[i14]) << 49);
                                        if (j17 < 0) {
                                            j12 = -558586000294016L;
                                        } else {
                                            i14 = i11 + 9;
                                            long j18 = (j17 ^ (((long) bArr[i18]) << 56)) ^ 71499008037633920L;
                                            if (j18 < 0) {
                                                int i21 = i11 + 10;
                                                if (bArr[i14] >= 0) {
                                                    i14 = i21;
                                                }
                                            }
                                            j11 = j18;
                                        }
                                    }
                                }
                                j14 = j12 ^ j17;
                            }
                            j11 = j13 ^ j16;
                        }
                        i14 = i18;
                        j11 = j14;
                    }
                }
                this.f7873g = i14;
                return j11;
            }
        }
        return m4365L();
    }

    /* JADX INFO: renamed from: L */
    public final long m4365L() throws C1760a7 {
        long j11 = 0;
        for (int i11 = 0; i11 < 64; i11 += 7) {
            int i12 = this.f7873g;
            if (i12 == this.f7871e) {
                throw C1760a7.m3918h();
            }
            this.f7873g = i12 + 1;
            byte b9 = this.f7870d[i12];
            j11 |= ((long) (b9 & 127)) << i11;
            if ((b9 & 128) == 0) {
                return j11;
            }
        }
        throw C1760a7.m3915e();
    }

    /* JADX INFO: renamed from: M */
    public final void m4366M() {
        int i11 = this.f7871e + this.f7872f;
        this.f7871e = i11;
        int i12 = i11 - this.f7874h;
        int i13 = this.f7876j;
        if (i12 <= i13) {
            this.f7872f = 0;
            return;
        }
        int i14 = i12 - i13;
        this.f7872f = i14;
        this.f7871e = i11 - i14;
    }

    /* JADX INFO: renamed from: N */
    public final void m4367N(int i11) throws C1760a7 {
        if (i11 >= 0) {
            int i12 = this.f7871e;
            int i13 = this.f7873g;
            if (i11 <= i12 - i13) {
                this.f7873g = i13 + i11;
                return;
            }
        }
        if (i11 >= 0) {
            throw C1760a7.m3918h();
        }
        throw C1760a7.m3916f();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: a */
    public final void mo4368a(int i11) throws C1760a7 {
        if (this.f7875i != i11) {
            throw C1760a7.m3911a();
        }
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: e */
    public final int mo4369e() {
        int i11 = this.f7876j;
        if (i11 == Integer.MAX_VALUE) {
            return -1;
        }
        return i11 - mo4370f();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: f */
    public final int mo4370f() {
        return this.f7873g - this.f7874h;
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: g */
    public final boolean mo4371g() {
        return this.f7873g == this.f7871e;
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: i */
    public final void mo4372i(int i11) {
        this.f7876j = i11;
        m4366M();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: j */
    public final int mo4373j(int i11) throws C1760a7 {
        if (i11 < 0) {
            throw C1760a7.m3916f();
        }
        int iMo4370f = mo4370f() + i11;
        if (iMo4370f < 0) {
            throw C1760a7.m3917g();
        }
        int i12 = this.f7876j;
        if (iMo4370f > i12) {
            throw C1760a7.m3918h();
        }
        this.f7876j = iMo4370f;
        m4366M();
        return i12;
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: k */
    public final boolean mo4374k() {
        return m4364K() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: l */
    public final C1897m mo4375l() throws C1760a7 {
        byte[] bArrCopyOfRange;
        int iMo4386w = mo4386w();
        byte[] bArr = this.f7870d;
        if (iMo4386w > 0) {
            int i11 = this.f7871e;
            int i12 = this.f7873g;
            if (iMo4386w <= i11 - i12) {
                C1897m c1897mM3832l = ByteString.m3832l(i12, iMo4386w, bArr);
                this.f7873g += iMo4386w;
                return c1897mM3832l;
            }
        }
        if (iMo4386w == 0) {
            return ByteString.f7388b;
        }
        if (iMo4386w > 0) {
            int i13 = this.f7871e;
            int i14 = this.f7873g;
            if (iMo4386w <= i13 - i14) {
                int i15 = iMo4386w + i14;
                this.f7873g = i15;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i14, i15);
            } else {
                if (iMo4386w <= 0) {
                    throw C1760a7.m3918h();
                }
                if (iMo4386w == 0) {
                    throw C1760a7.m3916f();
                }
                bArrCopyOfRange = AbstractC2048y6.f8320c;
            }
        } else {
            if (iMo4386w <= 0) {
                throw C1760a7.m3918h();
            }
            if (iMo4386w == 0) {
                throw C1760a7.m3916f();
            }
            bArrCopyOfRange = AbstractC2048y6.f8320c;
        }
        C1897m c1897m = ByteString.f7388b;
        return new C1897m(bArrCopyOfRange);
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: m */
    public final double mo4376m() {
        return Double.longBitsToDouble(m4363J());
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: n */
    public final int mo4377n() {
        return mo4386w();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: o */
    public final int mo4378o() {
        return m4362I();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: p */
    public final long mo4379p() {
        return m4363J();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: q */
    public final float mo4380q() {
        return Float.intBitsToFloat(m4362I());
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: r */
    public final void mo4381r(int i11, InterfaceC1858i8 interfaceC1858i8, C1795d5 c1795d5) throws C1760a7 {
        m4546b();
        this.f8021a++;
        interfaceC1858i8.mo3872s(this, c1795d5);
        mo4368a((i11 << 3) | 4);
        this.f8021a--;
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: s */
    public final int mo4382s() {
        return mo4386w();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: t */
    public final long mo4383t() {
        return m4364K();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: u */
    public final InterfaceC1870j8 mo4384u(InterfaceC2026w8 interfaceC2026w8, C1795d5 c1795d5) throws C1760a7 {
        int iMo4386w = mo4386w();
        m4546b();
        int iMo4373j = mo4373j(iMo4386w);
        this.f8021a++;
        InterfaceC1870j8 interfaceC1870j8 = (InterfaceC1870j8) interfaceC2026w8.mo3897c(this, c1795d5);
        mo4368a(0);
        this.f8021a--;
        if (mo4369e() != 0) {
            throw C1760a7.m3918h();
        }
        mo4372i(iMo4373j);
        return interfaceC1870j8;
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: v */
    public final void mo4385v(InterfaceC1858i8 interfaceC1858i8, C1795d5 c1795d5) throws C1760a7 {
        int iMo4386w = mo4386w();
        m4546b();
        int iMo4373j = mo4373j(iMo4386w);
        this.f8021a++;
        interfaceC1858i8.mo3872s(this, c1795d5);
        mo4368a(0);
        this.f8021a--;
        if (mo4369e() != 0) {
            throw C1760a7.m3918h();
        }
        mo4372i(iMo4373j);
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: w */
    public final int mo4386w() {
        int i11;
        int i12 = this.f7873g;
        int i13 = this.f7871e;
        if (i13 != i12) {
            int i14 = i12 + 1;
            byte[] bArr = this.f7870d;
            byte b9 = bArr[i12];
            if (b9 >= 0) {
                this.f7873g = i14;
                return b9;
            }
            if (i13 - i14 >= 9) {
                int i15 = i12 + 2;
                int i16 = (bArr[i14] << 7) ^ b9;
                if (i16 < 0) {
                    i11 = i16 ^ (-128);
                } else {
                    int i17 = i12 + 3;
                    int i18 = (bArr[i15] << 14) ^ i16;
                    if (i18 >= 0) {
                        i11 = i18 ^ 16256;
                    } else {
                        int i19 = i12 + 4;
                        int i21 = i18 ^ (bArr[i17] << 21);
                        if (i21 < 0) {
                            i11 = (-2080896) ^ i21;
                        } else {
                            i17 = i12 + 5;
                            byte b11 = bArr[i19];
                            int i22 = (i21 ^ (b11 << 28)) ^ 266354560;
                            if (b11 < 0) {
                                i19 = i12 + 6;
                                if (bArr[i17] < 0) {
                                    i17 = i12 + 7;
                                    if (bArr[i19] < 0) {
                                        i19 = i12 + 8;
                                        if (bArr[i17] < 0) {
                                            i17 = i12 + 9;
                                            if (bArr[i19] < 0) {
                                                int i23 = i12 + 10;
                                                if (bArr[i17] >= 0) {
                                                    i15 = i23;
                                                    i11 = i22;
                                                }
                                            }
                                        }
                                    }
                                }
                                i11 = i22;
                            }
                            i11 = i22;
                        }
                        i15 = i19;
                    }
                    i15 = i17;
                }
                this.f7873g = i15;
                return i11;
            }
        }
        return (int) m4365L();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: x */
    public final int mo4387x() {
        return m4362I();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: y */
    public final long mo4388y() {
        return m4363J();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: z */
    public final int mo4389z() {
        return AbstractC1957r.m4542c(mo4386w());
    }
}
