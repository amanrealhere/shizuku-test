package com.sec.spac.shaded.google.protobuf;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C3466k extends AbstractC3474m {

    /* JADX INFO: renamed from: f */
    public final InputStream f19226f;

    /* JADX INFO: renamed from: g */
    public final byte[] f19227g;

    /* JADX INFO: renamed from: h */
    public int f19228h;

    /* JADX INFO: renamed from: i */
    public int f19229i;

    /* JADX INFO: renamed from: j */
    public int f19230j;

    /* JADX INFO: renamed from: k */
    public int f19231k;

    /* JADX INFO: renamed from: l */
    public int f19232l;

    /* JADX INFO: renamed from: m */
    public int f19233m = EnumC1814f0.EDITION_MAX_VALUE;

    public C3466k(InputStream inputStream) {
        byte[] bArr = AbstractC3487p0.f19263a;
        this.f19226f = inputStream;
        this.f19227g = new byte[SpenSettingSelectionInfo.FIND_TYPE_WEB];
        this.f19228h = 0;
        this.f19230j = 0;
        this.f19232l = 0;
    }

    /* JADX INFO: renamed from: C */
    public static boolean m10625C(int i11, int i12, int i13) {
        return i13 < i11 || i12 > i13 - i11;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: A */
    public final boolean mo10589A(int i11) throws C3499s0 {
        int i12 = i11 & 7;
        int i13 = 0;
        if (i12 != 0) {
            if (i12 == 1) {
                m10636N(8);
                return true;
            }
            if (i12 == 2) {
                m10636N(m10631I());
                return true;
            }
            if (i12 == 3) {
                m10643B();
                mo10600a(((i11 >>> 3) << 3) | 4);
                return true;
            }
            if (i12 == 4) {
                if (this.f19244b == 0) {
                    mo10600a(0);
                }
                return false;
            }
            if (i12 != 5) {
                throw C3499s0.m10733c();
            }
            m10636N(4);
            return true;
        }
        int i14 = this.f19228h - this.f19230j;
        byte[] bArr = this.f19227g;
        if (i14 >= 10) {
            while (i13 < 10) {
                int i15 = this.f19230j;
                this.f19230j = i15 + 1;
                if (bArr[i15] < 0) {
                    i13++;
                }
            }
            throw C3499s0.m10734d();
        }
        while (i13 < 10) {
            if (this.f19230j == this.f19228h) {
                m10635M(1);
            }
            int i16 = this.f19230j;
            this.f19230j = i16 + 1;
            if (bArr[i16] < 0) {
                i13++;
            }
        }
        throw C3499s0.m10734d();
        return true;
    }

    /* JADX INFO: renamed from: D */
    public final byte[] m10626D(int i11) throws IOException {
        byte[] bArrM10627E = m10627E(i11);
        if (bArrM10627E != null) {
            return bArrM10627E;
        }
        int i12 = this.f19230j;
        int i13 = this.f19228h;
        int length = i13 - i12;
        this.f19232l += i13;
        this.f19230j = 0;
        this.f19228h = 0;
        ArrayList<byte[]> arrayListM10628F = m10628F(i11 - length);
        byte[] bArr = new byte[i11];
        System.arraycopy(this.f19227g, i12, bArr, 0, length);
        for (byte[] bArr2 : arrayListM10628F) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: E */
    public final byte[] m10627E(int i11) throws IOException {
        if (i11 == 0) {
            return AbstractC3487p0.f19263a;
        }
        if (i11 < 0) {
            throw C3499s0.m10735e();
        }
        int i12 = this.f19232l + this.f19230j;
        if (m10625C(i12, i11, EnumC1814f0.EDITION_MAX_VALUE)) {
            throw new C3499s0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        if (m10625C(i12, i11, this.f19233m)) {
            int i13 = this.f19233m;
            if (i13 >= i12) {
                m10636N(i13 - i12);
            }
            throw C3499s0.m10737g();
        }
        int i14 = this.f19228h - this.f19230j;
        int i15 = i11 - i14;
        InputStream inputStream = this.f19226f;
        if (i15 >= 4096) {
            try {
                if (i15 > inputStream.available()) {
                    return null;
                }
            } catch (C3499s0 e2) {
                e2.f19275a = true;
                throw e2;
            }
        }
        byte[] bArr = new byte[i11];
        System.arraycopy(this.f19227g, this.f19230j, bArr, 0, i14);
        this.f19232l += this.f19228h;
        this.f19230j = 0;
        this.f19228h = 0;
        while (i14 < i11) {
            try {
                int i16 = inputStream.read(bArr, i14, i11 - i14);
                if (i16 == -1) {
                    throw C3499s0.m10737g();
                }
                this.f19232l += i16;
                i14 += i16;
            } catch (C3499s0 e11) {
                e11.f19275a = true;
                throw e11;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: F */
    public final ArrayList m10628F(int i11) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i11 > 0) {
            int iMin = Math.min(i11, SpenSettingSelectionInfo.FIND_TYPE_WEB);
            byte[] bArr = new byte[iMin];
            int i12 = 0;
            while (i12 < iMin) {
                try {
                    int i13 = this.f19226f.read(bArr, i12, iMin - i12);
                    if (i13 == -1) {
                        throw C3499s0.m10737g();
                    }
                    this.f19232l += i13;
                    i12 += i13;
                } catch (C3499s0 e2) {
                    e2.f19275a = true;
                    throw e2;
                }
            }
            i11 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: G */
    public final int m10629G() throws C3499s0 {
        int i11 = this.f19230j;
        if (this.f19228h - i11 < 4) {
            m10635M(4);
            i11 = this.f19230j;
        }
        this.f19230j = i11 + 4;
        byte[] bArr = this.f19227g;
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: H */
    public final long m10630H() throws C3499s0 {
        int i11 = this.f19230j;
        if (this.f19228h - i11 < 8) {
            m10635M(8);
            i11 = this.f19230j;
        }
        this.f19230j = i11 + 8;
        byte[] bArr = this.f19227g;
        return ((((long) bArr[i11 + 1]) & 255) << 8) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48) | ((((long) bArr[i11 + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: I */
    public final int m10631I() {
        int i11;
        int i12 = this.f19230j;
        int i13 = this.f19228h;
        if (i13 != i12) {
            int i14 = i12 + 1;
            byte[] bArr = this.f19227g;
            byte b9 = bArr[i12];
            if (b9 >= 0) {
                this.f19230j = i14;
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
                this.f19230j = i15;
                return i11;
            }
        }
        return (int) m10633K();
    }

    /* JADX INFO: renamed from: J */
    public final long m10632J() {
        long j11;
        long j12;
        long j13;
        long j14;
        int i11 = this.f19230j;
        int i12 = this.f19228h;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f19227g;
            byte b9 = bArr[i11];
            if (b9 >= 0) {
                this.f19230j = i13;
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
                                j12 = 266354560;
                            } else {
                                i18 = i11 + 6;
                                long j17 = j16 ^ (((long) bArr[i14]) << 35);
                                if (j17 < 0) {
                                    j13 = -34093383808L;
                                } else {
                                    i14 = i11 + 7;
                                    j16 = j17 ^ (((long) bArr[i18]) << 42);
                                    if (j16 >= 0) {
                                        j12 = 4363953127296L;
                                    } else {
                                        i18 = i11 + 8;
                                        j17 = j16 ^ (((long) bArr[i14]) << 49);
                                        if (j17 < 0) {
                                            j13 = -558586000294016L;
                                        } else {
                                            i14 = i11 + 9;
                                            j16 = j17 ^ (((long) bArr[i18]) << 56);
                                            if (j16 >= 0) {
                                                j12 = 71499008037633920L;
                                            } else {
                                                int i21 = i11 + 10;
                                                long j18 = (((long) bArr[i14]) << 63) ^ j16;
                                                if (j18 >= 0) {
                                                    j11 = j18 ^ (-9151873028817141888L);
                                                    i14 = i21;
                                                }
                                            }
                                        }
                                    }
                                }
                                j14 = j13 ^ j17;
                            }
                            j11 = j12 ^ j16;
                        }
                        i14 = i18;
                        j11 = j14;
                    }
                }
                this.f19230j = i14;
                return j11;
            }
        }
        return m10633K();
    }

    /* JADX INFO: renamed from: K */
    public final long m10633K() throws C3499s0 {
        long j11 = 0;
        for (int i11 = 0; i11 < 64; i11 += 7) {
            if (this.f19230j == this.f19228h) {
                m10635M(1);
            }
            int i12 = this.f19230j;
            this.f19230j = i12 + 1;
            byte b9 = this.f19227g[i12];
            j11 |= ((long) (b9 & 127)) << i11;
            if ((b9 & 128) == 0) {
                return j11;
            }
        }
        throw C3499s0.m10734d();
    }

    /* JADX INFO: renamed from: L */
    public final void m10634L() {
        int i11 = this.f19228h + this.f19229i;
        this.f19228h = i11;
        int i12 = this.f19232l + i11;
        int i13 = this.f19233m;
        if (i12 <= i13) {
            this.f19229i = 0;
            return;
        }
        int i14 = i12 - i13;
        this.f19229i = i14;
        this.f19228h = i11 - i14;
    }

    /* JADX INFO: renamed from: M */
    public final void m10635M(int i11) throws C3499s0 {
        if (m10637O(i11)) {
            return;
        }
        if (i11 <= (EnumC1814f0.EDITION_MAX_VALUE - this.f19232l) - this.f19230j) {
            throw C3499s0.m10737g();
        }
        throw new C3499s0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    }

    /* JADX INFO: renamed from: N */
    public final void m10636N(int i11) throws C3499s0 {
        int i12 = this.f19228h;
        int i13 = this.f19230j;
        if (i11 <= i12 - i13 && i11 >= 0) {
            this.f19230j = i13 + i11;
            return;
        }
        InputStream inputStream = this.f19226f;
        if (i11 < 0) {
            throw C3499s0.m10735e();
        }
        int i14 = this.f19232l + i13;
        if (m10625C(i14, i11, EnumC1814f0.EDITION_MAX_VALUE)) {
            throw new C3499s0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        if (m10625C(i14, i11, this.f19233m)) {
            int i15 = this.f19233m;
            if (i15 >= i14) {
                m10636N(i15 - i14);
            }
            throw C3499s0.m10737g();
        }
        int i16 = this.f19232l;
        int i17 = this.f19230j;
        this.f19232l = i16 + i17;
        int i18 = this.f19228h - i17;
        this.f19228h = 0;
        this.f19230j = 0;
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
                } catch (C3499s0 e2) {
                    e2.f19275a = true;
                    throw e2;
                }
            } catch (Throwable th2) {
                this.f19232l += i18;
                m10634L();
                throw th2;
            }
        }
        this.f19232l += i18;
        m10634L();
        if (i18 >= i11) {
            return;
        }
        int i19 = this.f19228h;
        int i21 = i19 - this.f19230j;
        this.f19230j = i19;
        m10635M(1);
        while (true) {
            int i22 = i11 - i21;
            int i23 = this.f19228h;
            if (i22 <= i23) {
                this.f19230j = i22;
                return;
            } else {
                i21 += i23;
                this.f19230j = i23;
                m10635M(1);
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public final boolean m10637O(int i11) throws IOException {
        InputStream inputStream = this.f19226f;
        int i12 = this.f19230j;
        if (i12 + i11 <= this.f19228h) {
            throw new IllegalStateException(AbstractC8471a.m17546g(i11, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i13 = this.f19232l + i12;
        if (!m10625C(i13, i11, EnumC1814f0.EDITION_MAX_VALUE) && !m10625C(i13, i11, this.f19233m)) {
            int i14 = this.f19230j;
            byte[] bArr = this.f19227g;
            if (i14 > 0) {
                int i15 = this.f19228h;
                if (i15 > i14) {
                    System.arraycopy(bArr, i14, bArr, 0, i15 - i14);
                }
                this.f19232l += i14;
                this.f19228h -= i14;
                this.f19230j = 0;
            }
            int i16 = this.f19228h;
            try {
                int i17 = inputStream.read(bArr, i16, Math.min(bArr.length - i16, (EnumC1814f0.EDITION_MAX_VALUE - this.f19232l) - i16));
                if (i17 == 0 || i17 < -1 || i17 > bArr.length) {
                    throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + i17 + "\nThe InputStream implementation is buggy.");
                }
                if (i17 > 0) {
                    this.f19228h += i17;
                    m10634L();
                    if (this.f19228h >= i11 || m10637O(i11)) {
                        return true;
                    }
                }
            } catch (C3499s0 e2) {
                e2.f19275a = true;
                throw e2;
            }
        }
        return false;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: a */
    public final void mo10600a(int i11) throws C3499s0 {
        if (this.f19231k != i11) {
            throw new C3499s0("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: d */
    public final int mo10601d() {
        return this.f19232l + this.f19230j;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: e */
    public final boolean mo10602e() {
        return this.f19230j == this.f19228h && !m10637O(1);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: g */
    public final void mo10603g(int i11) {
        this.f19233m = i11;
        m10634L();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: h */
    public final int mo10604h(int i11) throws C3499s0 {
        if (i11 < 0) {
            throw C3499s0.m10735e();
        }
        int i12 = this.f19232l + this.f19230j;
        if (i11 > EnumC1814f0.EDITION_MAX_VALUE - i12) {
            throw new C3499s0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        if (m10625C(i12, i11, this.f19233m)) {
            throw C3499s0.m10737g();
        }
        int i13 = this.f19233m;
        this.f19233m = i12 + i11;
        m10634L();
        return i13;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: i */
    public final boolean mo10605i() {
        return m10632J() != 0;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: j */
    public final C3454h mo10606j() throws IOException {
        int iM10631I = m10631I();
        int i11 = this.f19228h;
        int i12 = this.f19230j;
        int i13 = i11 - i12;
        byte[] bArr = this.f19227g;
        if (iM10631I <= i13 && iM10631I > 0) {
            C3454h c3454hM10583j = AbstractC3458i.m10583j(i12, iM10631I, bArr);
            this.f19230j += iM10631I;
            return c3454hM10583j;
        }
        if (iM10631I == 0) {
            return AbstractC3458i.f19210b;
        }
        if (iM10631I < 0) {
            throw C3499s0.m10735e();
        }
        byte[] bArrM10627E = m10627E(iM10631I);
        if (bArrM10627E != null) {
            return AbstractC3458i.m10583j(0, bArrM10627E.length, bArrM10627E);
        }
        int i14 = this.f19230j;
        int i15 = this.f19228h;
        int length = i15 - i14;
        this.f19232l += i15;
        this.f19230j = 0;
        this.f19228h = 0;
        ArrayList<byte[]> arrayListM10628F = m10628F(iM10631I - length);
        byte[] bArr2 = new byte[iM10631I];
        System.arraycopy(bArr, i14, bArr2, 0, length);
        for (byte[] bArr3 : arrayListM10628F) {
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        try {
            C3454h c3454h = AbstractC3458i.f19210b;
            return iM10631I == 0 ? AbstractC3458i.f19210b : new C3454h(bArr2);
        } catch (C3499s0 e2) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e2);
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: k */
    public final double mo10607k() {
        return Double.longBitsToDouble(m10630H());
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: l */
    public final int mo10608l() {
        return m10631I();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: m */
    public final int mo10609m() {
        return m10629G();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: n */
    public final long mo10610n() {
        return m10630H();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: o */
    public final float mo10611o() {
        return Float.intBitsToFloat(m10629G());
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: p */
    public final int mo10612p() {
        return m10631I();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: q */
    public final long mo10613q() {
        return m10632J();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: r */
    public final int mo10614r() {
        return m10629G();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: s */
    public final long mo10615s() {
        return m10630H();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: t */
    public final int mo10616t() {
        return AbstractC3474m.m10640b(m10631I());
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: u */
    public final long mo10617u() {
        return AbstractC3474m.m10641c(m10632J());
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: v */
    public final String mo10618v() throws C3499s0 {
        int iM10631I = m10631I();
        byte[] bArr = this.f19227g;
        if (iM10631I > 0) {
            int i11 = this.f19228h;
            int i12 = this.f19230j;
            if (iM10631I <= i11 - i12) {
                String str = new String(bArr, i12, iM10631I, StandardCharsets.UTF_8);
                this.f19230j += iM10631I;
                return str;
            }
        }
        if (iM10631I == 0) {
            return "";
        }
        if (iM10631I < 0) {
            throw C3499s0.m10735e();
        }
        if (iM10631I > this.f19228h) {
            return new String(m10626D(iM10631I), StandardCharsets.UTF_8);
        }
        m10635M(iM10631I);
        String str2 = new String(bArr, this.f19230j, iM10631I, StandardCharsets.UTF_8);
        this.f19230j += iM10631I;
        return str2;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: w */
    public final String mo10619w() throws IOException {
        int iM10631I = m10631I();
        int i11 = this.f19230j;
        int i12 = this.f19228h;
        int i13 = i12 - i11;
        byte[] bArrM10626D = this.f19227g;
        if (iM10631I <= i13 && iM10631I > 0) {
            this.f19230j = i11 + iM10631I;
        } else {
            if (iM10631I == 0) {
                return "";
            }
            if (iM10631I < 0) {
                throw C3499s0.m10735e();
            }
            i11 = 0;
            if (iM10631I <= i12) {
                m10635M(iM10631I);
                this.f19230j = iM10631I;
            } else {
                bArrM10626D = m10626D(iM10631I);
            }
        }
        if (iM10631I != 0) {
            return AbstractC3465j2.f19225a.m10564g(i11, iM10631I, bArrM10626D);
        }
        C3453g2 c3453g2 = AbstractC3465j2.f19225a;
        return "";
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: x */
    public final int mo10620x() throws C3499s0 {
        if (mo10602e()) {
            this.f19231k = 0;
            return 0;
        }
        int iM10631I = m10631I();
        this.f19231k = iM10631I;
        if ((iM10631I >>> 3) != 0) {
            return iM10631I;
        }
        throw C3499s0.m10731a();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: y */
    public final int mo10621y() {
        return m10631I();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: z */
    public final long mo10622z() {
        return m10632J();
    }
}
