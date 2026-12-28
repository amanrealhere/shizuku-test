package com.google.protobuf;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.protobuf.p */
/* JADX INFO: loaded from: classes.dex */
public final class C1933p extends AbstractC1957r {

    /* JADX INFO: renamed from: d */
    public final Iterator f7905d;

    /* JADX INFO: renamed from: e */
    public ByteBuffer f7906e;

    /* JADX INFO: renamed from: f */
    public int f7907f;

    /* JADX INFO: renamed from: g */
    public int f7908g;

    /* JADX INFO: renamed from: i */
    public int f7910i;

    /* JADX INFO: renamed from: k */
    public long f7912k;

    /* JADX INFO: renamed from: l */
    public long f7913l;

    /* JADX INFO: renamed from: m */
    public long f7914m;

    /* JADX INFO: renamed from: h */
    public int f7909h = EnumC1814f0.EDITION_MAX_VALUE;

    /* JADX INFO: renamed from: j */
    public int f7911j = 0;

    public C1933p(int i11, ArrayList arrayList) {
        this.f7907f = i11;
        this.f7905d = arrayList.iterator();
        if (i11 != 0) {
            m4414R();
            return;
        }
        this.f7906e = AbstractC2048y6.f8321d;
        this.f7912k = 0L;
        this.f7913l = 0L;
        this.f7914m = 0L;
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: A */
    public final long mo4355A() {
        return AbstractC1957r.m4543d(m4410N());
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: B */
    public final String mo4356B() throws C1760a7 {
        int iMo4386w = mo4386w();
        if (iMo4386w > 0) {
            long j11 = iMo4386w;
            long j12 = this.f7914m;
            long j13 = this.f7912k;
            if (j11 <= j12 - j13) {
                byte[] bArr = new byte[iMo4386w];
                AbstractC1896la.f7806c.mo4143c(j13, bArr, 0L, j11);
                String str = new String(bArr, AbstractC2048y6.f8318a);
                this.f7912k += j11;
                return str;
            }
        }
        if (iMo4386w > 0 && iMo4386w <= m4412P()) {
            byte[] bArr2 = new byte[iMo4386w];
            m4407K(iMo4386w, bArr2);
            return new String(bArr2, AbstractC2048y6.f8318a);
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
            long j11 = iMo4386w;
            long j12 = this.f7914m;
            long j13 = this.f7912k;
            if (j11 <= j12 - j13) {
                String strM4401b = AbstractC1932oa.m4401b(this.f7906e, (int) (j13 - this.f7913l), iMo4386w);
                this.f7912k += j11;
                return strM4401b;
            }
        }
        if (iMo4386w >= 0 && iMo4386w <= m4412P()) {
            byte[] bArr = new byte[iMo4386w];
            m4407K(iMo4386w, bArr);
            return AbstractC1932oa.f7904a.m4313a(0, iMo4386w, bArr);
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
            this.f7910i = 0;
            return 0;
        }
        int iMo4386w = mo4386w();
        this.f7910i = iMo4386w;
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
        return m4410N();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: G */
    public final boolean mo4361G(int i11) throws C1760a7 {
        int i12 = i11 & 7;
        if (i12 == 0) {
            for (int i13 = 0; i13 < 10; i13++) {
                if (m4406J() >= 0) {
                    return true;
                }
            }
            throw C1760a7.m3915e();
        }
        if (i12 == 1) {
            m4413Q(8);
            return true;
        }
        if (i12 == 2) {
            m4413Q(mo4386w());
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
        m4413Q(4);
        return true;
    }

    /* JADX INFO: renamed from: I */
    public final long m4405I() {
        return this.f7914m - this.f7912k;
    }

    /* JADX INFO: renamed from: J */
    public final byte m4406J() throws C1760a7 {
        if (m4405I() == 0) {
            if (!this.f7905d.hasNext()) {
                throw C1760a7.m3918h();
            }
            m4414R();
        }
        long j11 = this.f7912k;
        this.f7912k = 1 + j11;
        return AbstractC1896la.f7806c.mo4145e(j11);
    }

    /* JADX INFO: renamed from: K */
    public final void m4407K(int i11, byte[] bArr) throws C1760a7 {
        if (i11 < 0 || i11 > m4412P()) {
            if (i11 > 0) {
                throw C1760a7.m3918h();
            }
            if (i11 != 0) {
                throw C1760a7.m3916f();
            }
            return;
        }
        int i12 = i11;
        while (i12 > 0) {
            if (m4405I() == 0) {
                if (!this.f7905d.hasNext()) {
                    throw C1760a7.m3918h();
                }
                m4414R();
            }
            int iMin = Math.min(i12, (int) m4405I());
            long j11 = iMin;
            AbstractC1896la.f7806c.mo4143c(this.f7912k, bArr, i11 - i12, j11);
            i12 -= iMin;
            this.f7912k += j11;
        }
    }

    /* JADX INFO: renamed from: L */
    public final int m4408L() {
        if (m4405I() < 4) {
            return ((m4406J() & 255) << 24) | (m4406J() & 255) | ((m4406J() & 255) << 8) | ((m4406J() & 255) << 16);
        }
        long j11 = this.f7912k;
        this.f7912k = 4 + j11;
        AbstractC1884ka abstractC1884ka = AbstractC1896la.f7806c;
        return ((abstractC1884ka.mo4145e(j11 + 3) & 255) << 24) | (abstractC1884ka.mo4145e(j11) & 255) | ((abstractC1884ka.mo4145e(1 + j11) & 255) << 8) | ((abstractC1884ka.mo4145e(2 + j11) & 255) << 16);
    }

    /* JADX INFO: renamed from: M */
    public final long m4409M() throws C1760a7 {
        char c11;
        long jM4406J;
        byte bM4406J;
        if (m4405I() >= 8) {
            long j11 = this.f7912k;
            this.f7912k = 8 + j11;
            AbstractC1884ka abstractC1884ka = AbstractC1896la.f7806c;
            c11 = '8';
            jM4406J = (((long) abstractC1884ka.mo4145e(j11)) & 255) | ((((long) abstractC1884ka.mo4145e(j11 + 1)) & 255) << 8) | ((((long) abstractC1884ka.mo4145e(j11 + 2)) & 255) << 16) | ((((long) abstractC1884ka.mo4145e(3 + j11)) & 255) << 24) | ((((long) abstractC1884ka.mo4145e(4 + j11)) & 255) << 32) | ((((long) abstractC1884ka.mo4145e(5 + j11)) & 255) << 40) | ((((long) abstractC1884ka.mo4145e(6 + j11)) & 255) << 48);
            bM4406J = abstractC1884ka.mo4145e(j11 + 7);
        } else {
            c11 = '8';
            jM4406J = (((long) m4406J()) & 255) | ((((long) m4406J()) & 255) << 8) | ((((long) m4406J()) & 255) << 16) | ((((long) m4406J()) & 255) << 24) | ((((long) m4406J()) & 255) << 32) | ((((long) m4406J()) & 255) << 40) | ((((long) m4406J()) & 255) << 48);
            bM4406J = m4406J();
        }
        return jM4406J | ((((long) bM4406J) & 255) << c11);
    }

    /* JADX INFO: renamed from: N */
    public final long m4410N() {
        long j11;
        long j12;
        long j13;
        long j14 = this.f7912k;
        if (this.f7914m != j14) {
            long j15 = j14 + 1;
            AbstractC1884ka abstractC1884ka = AbstractC1896la.f7806c;
            byte bMo4145e = abstractC1884ka.mo4145e(j14);
            if (bMo4145e >= 0) {
                this.f7912k++;
                return bMo4145e;
            }
            if (this.f7914m - this.f7912k >= 10) {
                long j16 = 2 + j14;
                int iMo4145e = (abstractC1884ka.mo4145e(j15) << 7) ^ bMo4145e;
                if (iMo4145e < 0) {
                    j11 = iMo4145e ^ (-128);
                } else {
                    long j17 = 3 + j14;
                    int iMo4145e2 = (abstractC1884ka.mo4145e(j16) << 14) ^ iMo4145e;
                    if (iMo4145e2 >= 0) {
                        j11 = iMo4145e2 ^ 16256;
                    } else {
                        long j18 = 4 + j14;
                        int iMo4145e3 = iMo4145e2 ^ (abstractC1884ka.mo4145e(j17) << 21);
                        if (iMo4145e3 < 0) {
                            j11 = (-2080896) ^ iMo4145e3;
                            j16 = j18;
                        } else {
                            long j19 = 5 + j14;
                            long jMo4145e = (((long) abstractC1884ka.mo4145e(j18)) << 28) ^ ((long) iMo4145e3);
                            if (jMo4145e >= 0) {
                                j13 = 266354560;
                            } else {
                                j17 = 6 + j14;
                                long jMo4145e2 = jMo4145e ^ (((long) abstractC1884ka.mo4145e(j19)) << 35);
                                if (jMo4145e2 < 0) {
                                    j12 = -34093383808L;
                                } else {
                                    j19 = 7 + j14;
                                    jMo4145e = jMo4145e2 ^ (((long) abstractC1884ka.mo4145e(j17)) << 42);
                                    if (jMo4145e >= 0) {
                                        j13 = 4363953127296L;
                                    } else {
                                        j17 = 8 + j14;
                                        jMo4145e2 = jMo4145e ^ (((long) abstractC1884ka.mo4145e(j19)) << 49);
                                        if (jMo4145e2 < 0) {
                                            j12 = -558586000294016L;
                                        } else {
                                            j19 = 9 + j14;
                                            long jMo4145e3 = (jMo4145e2 ^ (((long) abstractC1884ka.mo4145e(j17)) << 56)) ^ 71499008037633920L;
                                            if (jMo4145e3 < 0) {
                                                long j21 = j14 + 10;
                                                if (abstractC1884ka.mo4145e(j19) >= 0) {
                                                    j16 = j21;
                                                    j11 = jMo4145e3;
                                                }
                                            } else {
                                                j11 = jMo4145e3;
                                                j16 = j19;
                                            }
                                        }
                                    }
                                }
                                j11 = j12 ^ jMo4145e2;
                            }
                            j11 = j13 ^ jMo4145e;
                            j16 = j19;
                        }
                    }
                    j16 = j17;
                }
                this.f7912k = j16;
                return j11;
            }
        }
        return m4411O();
    }

    /* JADX INFO: renamed from: O */
    public final long m4411O() throws C1760a7 {
        long j11 = 0;
        for (int i11 = 0; i11 < 64; i11 += 7) {
            byte bM4406J = m4406J();
            j11 |= ((long) (bM4406J & 127)) << i11;
            if ((bM4406J & 128) == 0) {
                return j11;
            }
        }
        throw C1760a7.m3915e();
    }

    /* JADX INFO: renamed from: P */
    public final int m4412P() {
        return (int) ((((long) (this.f7907f - this.f7911j)) - this.f7912k) + this.f7913l);
    }

    /* JADX INFO: renamed from: Q */
    public final void m4413Q(int i11) throws C1760a7 {
        if (i11 < 0 || i11 > (((long) (this.f7907f - this.f7911j)) - this.f7912k) + this.f7913l) {
            if (i11 >= 0) {
                throw C1760a7.m3918h();
            }
            throw C1760a7.m3916f();
        }
        while (i11 > 0) {
            if (m4405I() == 0) {
                if (!this.f7905d.hasNext()) {
                    throw C1760a7.m3918h();
                }
                m4414R();
            }
            int iMin = Math.min(i11, (int) m4405I());
            i11 -= iMin;
            this.f7912k += (long) iMin;
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m4414R() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f7905d.next();
        this.f7906e = byteBuffer;
        this.f7911j += (int) (this.f7912k - this.f7913l);
        long jPosition = byteBuffer.position();
        this.f7912k = jPosition;
        this.f7913l = jPosition;
        this.f7914m = this.f7906e.limit();
        long jM4234j = AbstractC1896la.f7806c.m4234j(AbstractC1896la.f7810g, this.f7906e);
        this.f7912k += jM4234j;
        this.f7913l += jM4234j;
        this.f7914m += jM4234j;
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: a */
    public final void mo4368a(int i11) throws C1760a7 {
        if (this.f7910i != i11) {
            throw C1760a7.m3911a();
        }
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: e */
    public final int mo4369e() {
        int i11 = this.f7909h;
        if (i11 == Integer.MAX_VALUE) {
            return -1;
        }
        return i11 - mo4370f();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: f */
    public final int mo4370f() {
        return (int) ((((long) this.f7911j) + this.f7912k) - this.f7913l);
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: g */
    public final boolean mo4371g() {
        return (((long) this.f7911j) + this.f7912k) - this.f7913l == ((long) this.f7907f);
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: i */
    public final void mo4372i(int i11) {
        this.f7909h = i11;
        int i12 = this.f7907f + this.f7908g;
        this.f7907f = i12;
        if (i12 <= i11) {
            this.f7908g = 0;
            return;
        }
        int i13 = i12 - i11;
        this.f7908g = i13;
        this.f7907f = i12 - i13;
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: j */
    public final int mo4373j(int i11) throws C1760a7 {
        if (i11 < 0) {
            throw C1760a7.m3916f();
        }
        int iMo4370f = mo4370f() + i11;
        int i12 = this.f7909h;
        if (iMo4370f > i12) {
            throw C1760a7.m3918h();
        }
        this.f7909h = iMo4370f;
        int i13 = this.f7907f + this.f7908g;
        this.f7907f = i13;
        if (i13 <= iMo4370f) {
            this.f7908g = 0;
            return i12;
        }
        int i14 = i13 - iMo4370f;
        this.f7908g = i14;
        this.f7907f = i13 - i14;
        return i12;
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: k */
    public final boolean mo4374k() {
        return m4410N() != 0;
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: l */
    public final C1897m mo4375l() throws C1760a7 {
        int iMo4386w = mo4386w();
        if (iMo4386w > 0) {
            long j11 = iMo4386w;
            long j12 = this.f7914m;
            long j13 = this.f7912k;
            if (j11 <= j12 - j13) {
                byte[] bArr = new byte[iMo4386w];
                AbstractC1896la.f7806c.mo4143c(j13, bArr, 0L, j11);
                this.f7912k += j11;
                C1897m c1897m = ByteString.f7388b;
                return new C1897m(bArr);
            }
        }
        if (iMo4386w > 0 && iMo4386w <= m4412P()) {
            byte[] bArr2 = new byte[iMo4386w];
            m4407K(iMo4386w, bArr2);
            C1897m c1897m2 = ByteString.f7388b;
            return new C1897m(bArr2);
        }
        if (iMo4386w == 0) {
            return ByteString.f7388b;
        }
        if (iMo4386w < 0) {
            throw C1760a7.m3916f();
        }
        throw C1760a7.m3918h();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: m */
    public final double mo4376m() {
        return Double.longBitsToDouble(m4409M());
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: n */
    public final int mo4377n() {
        return mo4386w();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: o */
    public final int mo4378o() {
        return m4408L();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: p */
    public final long mo4379p() {
        return m4409M();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: q */
    public final float mo4380q() {
        return Float.intBitsToFloat(m4408L());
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
        return m4410N();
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
        long j11 = this.f7912k;
        if (this.f7914m != j11) {
            long j12 = j11 + 1;
            AbstractC1884ka abstractC1884ka = AbstractC1896la.f7806c;
            byte bMo4145e = abstractC1884ka.mo4145e(j11);
            if (bMo4145e >= 0) {
                this.f7912k++;
                return bMo4145e;
            }
            if (this.f7914m - this.f7912k >= 10) {
                long j13 = 2 + j11;
                int iMo4145e = (abstractC1884ka.mo4145e(j12) << 7) ^ bMo4145e;
                if (iMo4145e < 0) {
                    i11 = iMo4145e ^ (-128);
                } else {
                    long j14 = 3 + j11;
                    int iMo4145e2 = (abstractC1884ka.mo4145e(j13) << 14) ^ iMo4145e;
                    if (iMo4145e2 >= 0) {
                        i11 = iMo4145e2 ^ 16256;
                    } else {
                        long j15 = 4 + j11;
                        int iMo4145e3 = iMo4145e2 ^ (abstractC1884ka.mo4145e(j14) << 21);
                        if (iMo4145e3 < 0) {
                            i11 = (-2080896) ^ iMo4145e3;
                        } else {
                            j14 = 5 + j11;
                            byte bMo4145e2 = abstractC1884ka.mo4145e(j15);
                            int i12 = (iMo4145e3 ^ (bMo4145e2 << 28)) ^ 266354560;
                            if (bMo4145e2 < 0) {
                                j15 = 6 + j11;
                                if (abstractC1884ka.mo4145e(j14) < 0) {
                                    j14 = 7 + j11;
                                    if (abstractC1884ka.mo4145e(j15) < 0) {
                                        j15 = 8 + j11;
                                        if (abstractC1884ka.mo4145e(j14) < 0) {
                                            j14 = 9 + j11;
                                            if (abstractC1884ka.mo4145e(j15) < 0) {
                                                long j16 = j11 + 10;
                                                if (abstractC1884ka.mo4145e(j14) >= 0) {
                                                    i11 = i12;
                                                    j13 = j16;
                                                }
                                            }
                                        }
                                    }
                                }
                                i11 = i12;
                            }
                            i11 = i12;
                        }
                        j13 = j15;
                    }
                    j13 = j14;
                }
                this.f7912k = j13;
                return i11;
            }
        }
        return (int) m4411O();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: x */
    public final int mo4387x() {
        return m4408L();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: y */
    public final long mo4388y() {
        return m4409M();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: z */
    public final int mo4389z() {
        return AbstractC1957r.m4542c(mo4386w());
    }
}
