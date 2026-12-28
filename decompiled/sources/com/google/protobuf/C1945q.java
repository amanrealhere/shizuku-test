package com.google.protobuf;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.q */
/* JADX INFO: loaded from: classes.dex */
public final class C1945q extends AbstractC1957r {

    /* JADX INFO: renamed from: d */
    public final InputStream f7958d;

    /* JADX INFO: renamed from: e */
    public final byte[] f7959e;

    /* JADX INFO: renamed from: f */
    public int f7960f;

    /* JADX INFO: renamed from: g */
    public int f7961g;

    /* JADX INFO: renamed from: h */
    public int f7962h;

    /* JADX INFO: renamed from: i */
    public int f7963i;

    /* JADX INFO: renamed from: j */
    public int f7964j;

    /* JADX INFO: renamed from: k */
    public int f7965k = EnumC1814f0.EDITION_MAX_VALUE;

    public C1945q(InputStream inputStream) {
        Charset charset = AbstractC2048y6.f8318a;
        this.f7958d = inputStream;
        this.f7959e = new byte[SpenSettingSelectionInfo.FIND_TYPE_WEB];
        this.f7960f = 0;
        this.f7962h = 0;
        this.f7964j = 0;
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: A */
    public final long mo4355A() {
        return AbstractC1957r.m4543d(m4473N());
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: B */
    public final String mo4356B() throws C1760a7 {
        int iMo4386w = mo4386w();
        byte[] bArr = this.f7959e;
        if (iMo4386w > 0) {
            int i11 = this.f7960f;
            int i12 = this.f7962h;
            if (iMo4386w <= i11 - i12) {
                String str = new String(bArr, i12, iMo4386w, AbstractC2048y6.f8318a);
                this.f7962h += iMo4386w;
                return str;
            }
        }
        if (iMo4386w == 0) {
            return "";
        }
        if (iMo4386w < 0) {
            throw C1760a7.m3916f();
        }
        if (iMo4386w > this.f7960f) {
            return new String(m4468I(iMo4386w), AbstractC2048y6.f8318a);
        }
        m4476Q(iMo4386w);
        String str2 = new String(bArr, this.f7962h, iMo4386w, AbstractC2048y6.f8318a);
        this.f7962h += iMo4386w;
        return str2;
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: C */
    public final String mo4357C() throws IOException {
        int iMo4386w = mo4386w();
        int i11 = this.f7962h;
        int i12 = this.f7960f;
        int i13 = i12 - i11;
        byte[] bArrM4468I = this.f7959e;
        if (iMo4386w <= i13 && iMo4386w > 0) {
            this.f7962h = i11 + iMo4386w;
        } else {
            if (iMo4386w == 0) {
                return "";
            }
            if (iMo4386w < 0) {
                throw C1760a7.m3916f();
            }
            i11 = 0;
            if (iMo4386w <= i12) {
                m4476Q(iMo4386w);
                this.f7962h = iMo4386w;
            } else {
                bArrM4468I = m4468I(iMo4386w);
            }
        }
        return AbstractC1932oa.f7904a.m4313a(i11, iMo4386w, bArrM4468I);
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: D */
    public final int mo4358D() throws C1760a7 {
        if (mo4371g()) {
            this.f7963i = 0;
            return 0;
        }
        int iMo4386w = mo4386w();
        this.f7963i = iMo4386w;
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
        return m4473N();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: G */
    public final boolean mo4361G(int i11) throws C1760a7 {
        int i12 = i11 & 7;
        int i13 = 0;
        if (i12 != 0) {
            if (i12 == 1) {
                m4477R(8);
                return true;
            }
            if (i12 == 2) {
                m4477R(mo4386w());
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
            m4477R(4);
            return true;
        }
        int i14 = this.f7960f - this.f7962h;
        byte[] bArr = this.f7959e;
        if (i14 >= 10) {
            while (i13 < 10) {
                int i15 = this.f7962h;
                this.f7962h = i15 + 1;
                if (bArr[i15] < 0) {
                    i13++;
                }
            }
            throw C1760a7.m3915e();
        }
        while (i13 < 10) {
            if (this.f7962h == this.f7960f) {
                m4476Q(1);
            }
            int i16 = this.f7962h;
            this.f7962h = i16 + 1;
            if (bArr[i16] < 0) {
                i13++;
            }
        }
        throw C1760a7.m3915e();
        return true;
    }

    /* JADX INFO: renamed from: I */
    public final byte[] m4468I(int i11) throws IOException {
        byte[] bArrM4469J = m4469J(i11);
        if (bArrM4469J != null) {
            return bArrM4469J;
        }
        int i12 = this.f7962h;
        int i13 = this.f7960f;
        int length = i13 - i12;
        this.f7964j += i13;
        this.f7962h = 0;
        this.f7960f = 0;
        ArrayList<byte[]> arrayListM4470K = m4470K(i11 - length);
        byte[] bArr = new byte[i11];
        System.arraycopy(this.f7959e, i12, bArr, 0, length);
        for (byte[] bArr2 : arrayListM4470K) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: J */
    public final byte[] m4469J(int i11) throws IOException {
        if (i11 == 0) {
            return AbstractC2048y6.f8320c;
        }
        if (i11 < 0) {
            throw C1760a7.m3916f();
        }
        int i12 = this.f7964j;
        int i13 = this.f7962h;
        int i14 = i12 + i13 + i11;
        if (i14 - EnumC1814f0.EDITION_MAX_VALUE > 0) {
            throw new C1760a7("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i15 = this.f7965k;
        if (i14 > i15) {
            m4477R((i15 - i12) - i13);
            throw C1760a7.m3918h();
        }
        int i16 = this.f7960f - i13;
        int i17 = i11 - i16;
        InputStream inputStream = this.f7958d;
        if (i17 >= 4096) {
            try {
                if (i17 > inputStream.available()) {
                    return null;
                }
            } catch (C1760a7 e2) {
                e2.f7420a = true;
                throw e2;
            }
        }
        byte[] bArr = new byte[i11];
        System.arraycopy(this.f7959e, this.f7962h, bArr, 0, i16);
        this.f7964j += this.f7960f;
        this.f7962h = 0;
        this.f7960f = 0;
        while (i16 < i11) {
            try {
                int i18 = inputStream.read(bArr, i16, i11 - i16);
                if (i18 == -1) {
                    throw C1760a7.m3918h();
                }
                this.f7964j += i18;
                i16 += i18;
            } catch (C1760a7 e11) {
                e11.f7420a = true;
                throw e11;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: K */
    public final ArrayList m4470K(int i11) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i11 > 0) {
            int iMin = Math.min(i11, SpenSettingSelectionInfo.FIND_TYPE_WEB);
            byte[] bArr = new byte[iMin];
            int i12 = 0;
            while (i12 < iMin) {
                int i13 = this.f7958d.read(bArr, i12, iMin - i12);
                if (i13 == -1) {
                    throw C1760a7.m3918h();
                }
                this.f7964j += i13;
                i12 += i13;
            }
            i11 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: L */
    public final int m4471L() throws C1760a7 {
        int i11 = this.f7962h;
        if (this.f7960f - i11 < 4) {
            m4476Q(4);
            i11 = this.f7962h;
        }
        this.f7962h = i11 + 4;
        byte[] bArr = this.f7959e;
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: M */
    public final long m4472M() throws C1760a7 {
        int i11 = this.f7962h;
        if (this.f7960f - i11 < 8) {
            m4476Q(8);
            i11 = this.f7962h;
        }
        this.f7962h = i11 + 8;
        byte[] bArr = this.f7959e;
        return ((((long) bArr[i11 + 1]) & 255) << 8) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48) | ((((long) bArr[i11 + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: N */
    public final long m4473N() {
        long j11;
        long j12;
        long j13;
        long j14;
        int i11 = this.f7962h;
        int i12 = this.f7960f;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f7959e;
            byte b9 = bArr[i11];
            if (b9 >= 0) {
                this.f7962h = i13;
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
                this.f7962h = i14;
                return j11;
            }
        }
        return m4474O();
    }

    /* JADX INFO: renamed from: O */
    public final long m4474O() throws C1760a7 {
        long j11 = 0;
        for (int i11 = 0; i11 < 64; i11 += 7) {
            if (this.f7962h == this.f7960f) {
                m4476Q(1);
            }
            int i12 = this.f7962h;
            this.f7962h = i12 + 1;
            byte b9 = this.f7959e[i12];
            j11 |= ((long) (b9 & 127)) << i11;
            if ((b9 & 128) == 0) {
                return j11;
            }
        }
        throw C1760a7.m3915e();
    }

    /* JADX INFO: renamed from: P */
    public final void m4475P() {
        int i11 = this.f7960f + this.f7961g;
        this.f7960f = i11;
        int i12 = this.f7964j + i11;
        int i13 = this.f7965k;
        if (i12 <= i13) {
            this.f7961g = 0;
            return;
        }
        int i14 = i12 - i13;
        this.f7961g = i14;
        this.f7960f = i11 - i14;
    }

    /* JADX INFO: renamed from: Q */
    public final void m4476Q(int i11) throws C1760a7 {
        if (m4478S(i11)) {
            return;
        }
        if (i11 <= (EnumC1814f0.EDITION_MAX_VALUE - this.f7964j) - this.f7962h) {
            throw C1760a7.m3918h();
        }
        throw new C1760a7("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* JADX INFO: renamed from: R */
    public final void m4477R(int i11) throws C1760a7 {
        int i12 = this.f7960f;
        int i13 = this.f7962h;
        if (i11 <= i12 - i13 && i11 >= 0) {
            this.f7962h = i13 + i11;
            return;
        }
        InputStream inputStream = this.f7958d;
        if (i11 < 0) {
            throw C1760a7.m3916f();
        }
        int i14 = this.f7964j;
        int i15 = i14 + i13;
        int i16 = i15 + i11;
        int i17 = this.f7965k;
        if (i16 > i17) {
            m4477R((i17 - i14) - i13);
            throw C1760a7.m3918h();
        }
        this.f7964j = i15;
        int i18 = i12 - i13;
        this.f7960f = 0;
        this.f7962h = 0;
        while (i18 < i11) {
            long j11 = i11 - i18;
            try {
                try {
                    long jSkip = inputStream.skip(j11);
                    if (jSkip < 0 || jSkip > j11) {
                        throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i18 += (int) jSkip;
                    }
                } catch (C1760a7 e2) {
                    e2.f7420a = true;
                    throw e2;
                }
            } catch (Throwable th2) {
                this.f7964j += i18;
                m4475P();
                throw th2;
            }
        }
        this.f7964j += i18;
        m4475P();
        if (i18 >= i11) {
            return;
        }
        int i19 = this.f7960f;
        int i21 = i19 - this.f7962h;
        this.f7962h = i19;
        m4476Q(1);
        while (true) {
            int i22 = i11 - i21;
            int i23 = this.f7960f;
            if (i22 <= i23) {
                this.f7962h = i22;
                return;
            } else {
                i21 += i23;
                this.f7962h = i23;
                m4476Q(1);
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public final boolean m4478S(int i11) throws IOException {
        InputStream inputStream = this.f7958d;
        int i12 = this.f7962h;
        int i13 = i12 + i11;
        int i14 = this.f7960f;
        if (i13 <= i14) {
            throw new IllegalStateException(AbstractC8471a.m17546g(i11, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i15 = this.f7964j;
        if (i11 <= (EnumC1814f0.EDITION_MAX_VALUE - i15) - i12 && i15 + i12 + i11 <= this.f7965k) {
            byte[] bArr = this.f7959e;
            if (i12 > 0) {
                if (i14 > i12) {
                    System.arraycopy(bArr, i12, bArr, 0, i14 - i12);
                }
                this.f7964j += i12;
                this.f7960f -= i12;
                this.f7962h = 0;
            }
            int i16 = this.f7960f;
            try {
                int i17 = inputStream.read(bArr, i16, Math.min(bArr.length - i16, (EnumC1814f0.EDITION_MAX_VALUE - this.f7964j) - i16));
                if (i17 == 0 || i17 < -1 || i17 > bArr.length) {
                    throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + i17 + "\nThe InputStream implementation is buggy.");
                }
                if (i17 > 0) {
                    this.f7960f += i17;
                    m4475P();
                    if (this.f7960f >= i11) {
                        return true;
                    }
                    return m4478S(i11);
                }
            } catch (C1760a7 e2) {
                e2.f7420a = true;
                throw e2;
            }
        }
        return false;
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: a */
    public final void mo4368a(int i11) throws C1760a7 {
        if (this.f7963i != i11) {
            throw C1760a7.m3911a();
        }
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: e */
    public final int mo4369e() {
        int i11 = this.f7965k;
        if (i11 == Integer.MAX_VALUE) {
            return -1;
        }
        return i11 - (this.f7964j + this.f7962h);
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: f */
    public final int mo4370f() {
        return this.f7964j + this.f7962h;
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: g */
    public final boolean mo4371g() {
        return this.f7962h == this.f7960f && !m4478S(1);
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: i */
    public final void mo4372i(int i11) {
        this.f7965k = i11;
        m4475P();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: j */
    public final int mo4373j(int i11) throws C1760a7 {
        if (i11 < 0) {
            throw C1760a7.m3916f();
        }
        int i12 = this.f7964j + this.f7962h + i11;
        if (i12 < 0) {
            throw C1760a7.m3917g();
        }
        int i13 = this.f7965k;
        if (i12 > i13) {
            throw C1760a7.m3918h();
        }
        this.f7965k = i12;
        m4475P();
        return i13;
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: k */
    public final boolean mo4374k() {
        return m4473N() != 0;
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: l */
    public final C1897m mo4375l() throws IOException {
        int iMo4386w = mo4386w();
        int i11 = this.f7960f;
        int i12 = this.f7962h;
        int i13 = i11 - i12;
        byte[] bArr = this.f7959e;
        if (iMo4386w <= i13 && iMo4386w > 0) {
            C1897m c1897mM3832l = ByteString.m3832l(i12, iMo4386w, bArr);
            this.f7962h += iMo4386w;
            return c1897mM3832l;
        }
        if (iMo4386w == 0) {
            return ByteString.f7388b;
        }
        if (iMo4386w < 0) {
            throw C1760a7.m3916f();
        }
        byte[] bArrM4469J = m4469J(iMo4386w);
        if (bArrM4469J != null) {
            return ByteString.m3832l(0, bArrM4469J.length, bArrM4469J);
        }
        int i14 = this.f7962h;
        int i15 = this.f7960f;
        int length = i15 - i14;
        this.f7964j += i15;
        this.f7962h = 0;
        this.f7960f = 0;
        ArrayList<byte[]> arrayListM4470K = m4470K(iMo4386w - length);
        byte[] bArr2 = new byte[iMo4386w];
        System.arraycopy(bArr, i14, bArr2, 0, length);
        for (byte[] bArr3 : arrayListM4470K) {
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        C1897m c1897m = ByteString.f7388b;
        return new C1897m(bArr2);
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: m */
    public final double mo4376m() {
        return Double.longBitsToDouble(m4472M());
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: n */
    public final int mo4377n() {
        return mo4386w();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: o */
    public final int mo4378o() {
        return m4471L();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: p */
    public final long mo4379p() {
        return m4472M();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: q */
    public final float mo4380q() {
        return Float.intBitsToFloat(m4471L());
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
        return m4473N();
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
        int i12 = this.f7962h;
        int i13 = this.f7960f;
        if (i13 != i12) {
            int i14 = i12 + 1;
            byte[] bArr = this.f7959e;
            byte b9 = bArr[i12];
            if (b9 >= 0) {
                this.f7962h = i14;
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
                this.f7962h = i15;
                return i11;
            }
        }
        return (int) m4474O();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: x */
    public final int mo4387x() {
        return m4471L();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: y */
    public final long mo4388y() {
        return m4472M();
    }

    @Override // com.google.protobuf.AbstractC1957r
    /* JADX INFO: renamed from: z */
    public final int mo4389z() {
        return AbstractC1957r.m4542c(mo4386w());
    }
}
