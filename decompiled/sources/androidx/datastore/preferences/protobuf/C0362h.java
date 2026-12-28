package androidx.datastore.preferences.protobuf;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0362h extends AbstractC0365i {

    /* JADX INFO: renamed from: c */
    public final FileInputStream f1653c;

    /* JADX INFO: renamed from: d */
    public final byte[] f1654d;

    /* JADX INFO: renamed from: e */
    public int f1655e;

    /* JADX INFO: renamed from: f */
    public int f1656f;

    /* JADX INFO: renamed from: g */
    public int f1657g;

    /* JADX INFO: renamed from: h */
    public int f1658h;

    /* JADX INFO: renamed from: i */
    public int f1659i;

    /* JADX INFO: renamed from: j */
    public int f1660j = EnumC1814f0.EDITION_MAX_VALUE;

    public C0362h(FileInputStream fileInputStream) {
        Charset charset = AbstractC0348c0.f1620a;
        this.f1653c = fileInputStream;
        this.f1654d = new byte[SpenSettingSelectionInfo.FIND_TYPE_WEB];
        this.f1655e = 0;
        this.f1657g = 0;
        this.f1659i = 0;
    }

    /* JADX INFO: renamed from: A */
    public final byte[] m996A(int i11) throws IOException {
        if (i11 == 0) {
            return AbstractC0348c0.f1621b;
        }
        if (i11 < 0) {
            throw C0354e0.m921d();
        }
        int i12 = this.f1659i;
        int i13 = this.f1657g;
        int i14 = i12 + i13 + i11;
        if (i14 - EnumC1814f0.EDITION_MAX_VALUE > 0) {
            throw new C0354e0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i15 = this.f1660j;
        if (i14 > i15) {
            m1005J((i15 - i12) - i13);
            throw C0354e0.m922e();
        }
        int i16 = this.f1655e - i13;
        int i17 = i11 - i16;
        FileInputStream fileInputStream = this.f1653c;
        if (i17 >= 4096) {
            try {
                if (i17 > fileInputStream.available()) {
                    return null;
                }
            } catch (C0354e0 e2) {
                e2.f1629a = true;
                throw e2;
            }
        }
        byte[] bArr = new byte[i11];
        System.arraycopy(this.f1654d, this.f1657g, bArr, 0, i16);
        this.f1659i += this.f1655e;
        this.f1657g = 0;
        this.f1655e = 0;
        while (i16 < i11) {
            try {
                int i18 = fileInputStream.read(bArr, i16, i11 - i16);
                if (i18 == -1) {
                    throw C0354e0.m922e();
                }
                this.f1659i += i18;
                i16 += i18;
            } catch (C0354e0 e11) {
                e11.f1629a = true;
                throw e11;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: B */
    public final ArrayList m997B(int i11) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i11 > 0) {
            int iMin = Math.min(i11, SpenSettingSelectionInfo.FIND_TYPE_WEB);
            byte[] bArr = new byte[iMin];
            int i12 = 0;
            while (i12 < iMin) {
                int i13 = this.f1653c.read(bArr, i12, iMin - i12);
                if (i13 == -1) {
                    throw C0354e0.m922e();
                }
                this.f1659i += i13;
                i12 += i13;
            }
            i11 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: C */
    public final int m998C() throws C0354e0 {
        int i11 = this.f1657g;
        if (this.f1655e - i11 < 4) {
            m1004I(4);
            i11 = this.f1657g;
        }
        this.f1657g = i11 + 4;
        byte[] bArr = this.f1654d;
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: D */
    public final long m999D() throws C0354e0 {
        int i11 = this.f1657g;
        if (this.f1655e - i11 < 8) {
            m1004I(8);
            i11 = this.f1657g;
        }
        this.f1657g = i11 + 8;
        byte[] bArr = this.f1654d;
        return ((((long) bArr[i11 + 1]) & 255) << 8) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48) | ((((long) bArr[i11 + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: E */
    public final int m1000E() {
        int i11;
        int i12 = this.f1657g;
        int i13 = this.f1655e;
        if (i13 != i12) {
            int i14 = i12 + 1;
            byte[] bArr = this.f1654d;
            byte b9 = bArr[i12];
            if (b9 >= 0) {
                this.f1657g = i14;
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
                this.f1657g = i15;
                return i11;
            }
        }
        return (int) m1002G();
    }

    /* JADX INFO: renamed from: F */
    public final long m1001F() {
        long j11;
        long j12;
        long j13;
        long j14;
        int i11 = this.f1657g;
        int i12 = this.f1655e;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f1654d;
            byte b9 = bArr[i11];
            if (b9 >= 0) {
                this.f1657g = i13;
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
                this.f1657g = i14;
                return j11;
            }
        }
        return m1002G();
    }

    /* JADX INFO: renamed from: G */
    public final long m1002G() throws C0354e0 {
        long j11 = 0;
        for (int i11 = 0; i11 < 64; i11 += 7) {
            if (this.f1657g == this.f1655e) {
                m1004I(1);
            }
            int i12 = this.f1657g;
            this.f1657g = i12 + 1;
            byte b9 = this.f1654d[i12];
            j11 |= ((long) (b9 & 127)) << i11;
            if ((b9 & 128) == 0) {
                return j11;
            }
        }
        throw C0354e0.m920c();
    }

    /* JADX INFO: renamed from: H */
    public final void m1003H() {
        int i11 = this.f1655e + this.f1656f;
        this.f1655e = i11;
        int i12 = this.f1659i + i11;
        int i13 = this.f1660j;
        if (i12 <= i13) {
            this.f1656f = 0;
            return;
        }
        int i14 = i12 - i13;
        this.f1656f = i14;
        this.f1655e = i11 - i14;
    }

    /* JADX INFO: renamed from: I */
    public final void m1004I(int i11) throws C0354e0 {
        if (m1006K(i11)) {
            return;
        }
        if (i11 <= (EnumC1814f0.EDITION_MAX_VALUE - this.f1659i) - this.f1657g) {
            throw C0354e0.m922e();
        }
        throw new C0354e0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* JADX INFO: renamed from: J */
    public final void m1005J(int i11) throws C0354e0 {
        int i12 = this.f1655e;
        int i13 = this.f1657g;
        int i14 = i12 - i13;
        if (i11 <= i14 && i11 >= 0) {
            this.f1657g = i13 + i11;
            return;
        }
        FileInputStream fileInputStream = this.f1653c;
        if (i11 < 0) {
            throw C0354e0.m921d();
        }
        int i15 = this.f1659i;
        int i16 = i15 + i13;
        int i17 = i16 + i11;
        int i18 = this.f1660j;
        if (i17 > i18) {
            m1005J((i18 - i15) - i13);
            throw C0354e0.m922e();
        }
        this.f1659i = i16;
        this.f1655e = 0;
        this.f1657g = 0;
        while (i14 < i11) {
            long j11 = i11 - i14;
            try {
                try {
                    long jSkip = fileInputStream.skip(j11);
                    if (jSkip < 0 || jSkip > j11) {
                        throw new IllegalStateException(fileInputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i14 += (int) jSkip;
                    }
                } catch (C0354e0 e2) {
                    e2.f1629a = true;
                    throw e2;
                }
            } catch (Throwable th2) {
                this.f1659i += i14;
                m1003H();
                throw th2;
            }
        }
        this.f1659i += i14;
        m1003H();
        if (i14 >= i11) {
            return;
        }
        int i19 = this.f1655e;
        int i21 = i19 - this.f1657g;
        this.f1657g = i19;
        m1004I(1);
        while (true) {
            int i22 = i11 - i21;
            int i23 = this.f1655e;
            if (i22 <= i23) {
                this.f1657g = i22;
                return;
            } else {
                i21 += i23;
                this.f1657g = i23;
                m1004I(1);
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public final boolean m1006K(int i11) throws IOException {
        FileInputStream fileInputStream = this.f1653c;
        int i12 = this.f1657g;
        int i13 = i12 + i11;
        int i14 = this.f1655e;
        if (i13 <= i14) {
            throw new IllegalStateException(AbstractC8471a.m17546g(i11, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i15 = this.f1659i;
        if (i11 <= (EnumC1814f0.EDITION_MAX_VALUE - i15) - i12 && i15 + i12 + i11 <= this.f1660j) {
            byte[] bArr = this.f1654d;
            if (i12 > 0) {
                if (i14 > i12) {
                    System.arraycopy(bArr, i12, bArr, 0, i14 - i12);
                }
                this.f1659i += i12;
                this.f1655e -= i12;
                this.f1657g = 0;
            }
            int i16 = this.f1655e;
            try {
                int i17 = fileInputStream.read(bArr, i16, Math.min(bArr.length - i16, (EnumC1814f0.EDITION_MAX_VALUE - this.f1659i) - i16));
                if (i17 == 0 || i17 < -1 || i17 > bArr.length) {
                    throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + i17 + "\nThe InputStream implementation is buggy.");
                }
                if (i17 > 0) {
                    this.f1655e += i17;
                    m1003H();
                    if (this.f1655e >= i11) {
                        return true;
                    }
                    return m1006K(i11);
                }
            } catch (C0354e0 e2) {
                e2.f1629a = true;
                throw e2;
            }
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: a */
    public final void mo970a(int i11) throws C0354e0 {
        if (this.f1658h != i11) {
            throw new C0354e0("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: b */
    public final int mo971b() {
        return this.f1659i + this.f1657g;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: c */
    public final boolean mo972c() {
        return this.f1657g == this.f1655e && !m1006K(1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: d */
    public final void mo973d(int i11) {
        this.f1660j = i11;
        m1003H();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: e */
    public final int mo974e(int i11) throws C0354e0 {
        if (i11 < 0) {
            throw C0354e0.m921d();
        }
        int i12 = this.f1659i + this.f1657g + i11;
        if (i12 < 0) {
            throw new C0354e0("Failed to parse the message.");
        }
        int i13 = this.f1660j;
        if (i12 > i13) {
            throw C0354e0.m922e();
        }
        this.f1660j = i12;
        m1003H();
        return i13;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: f */
    public final boolean mo975f() {
        return m1001F() != 0;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: g */
    public final C0356f mo976g() throws IOException {
        int iM1000E = m1000E();
        int i11 = this.f1655e;
        int i12 = this.f1657g;
        int i13 = i11 - i12;
        byte[] bArr = this.f1654d;
        if (iM1000E <= i13 && iM1000E > 0) {
            C0356f c0356fM954h = C0356f.m954h(i12, iM1000E, bArr);
            this.f1657g += iM1000E;
            return c0356fM954h;
        }
        if (iM1000E == 0) {
            return C0356f.f1633c;
        }
        if (iM1000E < 0) {
            throw C0354e0.m921d();
        }
        byte[] bArrM996A = m996A(iM1000E);
        if (bArrM996A != null) {
            return C0356f.m954h(0, bArrM996A.length, bArrM996A);
        }
        int i14 = this.f1657g;
        int i15 = this.f1655e;
        int length = i15 - i14;
        this.f1659i += i15;
        this.f1657g = 0;
        this.f1655e = 0;
        ArrayList<byte[]> arrayListM997B = m997B(iM1000E - length);
        byte[] bArr2 = new byte[iM1000E];
        System.arraycopy(bArr, i14, bArr2, 0, length);
        for (byte[] bArr3 : arrayListM997B) {
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        C0356f c0356f = C0356f.f1633c;
        return new C0356f(bArr2);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: h */
    public final double mo977h() {
        return Double.longBitsToDouble(m999D());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: i */
    public final int mo978i() {
        return m1000E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: j */
    public final int mo979j() {
        return m998C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: k */
    public final long mo980k() {
        return m999D();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: l */
    public final float mo981l() {
        return Float.intBitsToFloat(m998C());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: m */
    public final int mo982m() {
        return m1000E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: n */
    public final long mo983n() {
        return m1001F();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: o */
    public final int mo984o() {
        return m998C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: p */
    public final long mo985p() {
        return m999D();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: q */
    public final int mo986q() {
        int iM1000E = m1000E();
        return (-(iM1000E & 1)) ^ (iM1000E >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: r */
    public final long mo987r() {
        long jM1001F = m1001F();
        return (-(jM1001F & 1)) ^ (jM1001F >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: s */
    public final String mo988s() throws C0354e0 {
        int iM1000E = m1000E();
        byte[] bArr = this.f1654d;
        if (iM1000E > 0) {
            int i11 = this.f1655e;
            int i12 = this.f1657g;
            if (iM1000E <= i11 - i12) {
                String str = new String(bArr, i12, iM1000E, AbstractC0348c0.f1620a);
                this.f1657g += iM1000E;
                return str;
            }
        }
        if (iM1000E == 0) {
            return "";
        }
        if (iM1000E < 0) {
            throw C0354e0.m921d();
        }
        if (iM1000E > this.f1655e) {
            return new String(m1007z(iM1000E), AbstractC0348c0.f1620a);
        }
        m1004I(iM1000E);
        String str2 = new String(bArr, this.f1657g, iM1000E, AbstractC0348c0.f1620a);
        this.f1657g += iM1000E;
        return str2;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: t */
    public final String mo989t() throws IOException {
        int iM1000E = m1000E();
        int i11 = this.f1657g;
        int i12 = this.f1655e;
        int i13 = i12 - i11;
        byte[] bArrM1007z = this.f1654d;
        if (iM1000E <= i13 && iM1000E > 0) {
            this.f1657g = i11 + iM1000E;
        } else {
            if (iM1000E == 0) {
                return "";
            }
            if (iM1000E < 0) {
                throw C0354e0.m921d();
            }
            i11 = 0;
            if (iM1000E <= i12) {
                m1004I(iM1000E);
                this.f1657g = iM1000E;
            } else {
                bArrM1007z = m1007z(iM1000E);
            }
        }
        return AbstractC0400t1.f1743a.m1187a(i11, iM1000E, bArrM1007z);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: u */
    public final int mo990u() throws C0354e0 {
        if (mo972c()) {
            this.f1658h = 0;
            return 0;
        }
        int iM1000E = m1000E();
        this.f1658h = iM1000E;
        if ((iM1000E >>> 3) != 0) {
            return iM1000E;
        }
        throw new C0354e0("Protocol message contained an invalid tag (zero).");
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: v */
    public final int mo991v() {
        return m1000E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: w */
    public final long mo992w() {
        return m1001F();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: x */
    public final boolean mo993x(int i11) throws C0354e0 {
        int i12 = i11 & 7;
        int i13 = 0;
        if (i12 != 0) {
            if (i12 == 1) {
                m1005J(8);
                return true;
            }
            if (i12 == 2) {
                m1005J(m1000E());
                return true;
            }
            if (i12 == 3) {
                m1010y();
                mo970a(((i11 >>> 3) << 3) | 4);
                return true;
            }
            if (i12 == 4) {
                return false;
            }
            if (i12 != 5) {
                throw C0354e0.m919b();
            }
            m1005J(4);
            return true;
        }
        int i14 = this.f1655e - this.f1657g;
        byte[] bArr = this.f1654d;
        if (i14 >= 10) {
            while (i13 < 10) {
                int i15 = this.f1657g;
                this.f1657g = i15 + 1;
                if (bArr[i15] < 0) {
                    i13++;
                }
            }
            throw C0354e0.m920c();
        }
        while (i13 < 10) {
            if (this.f1657g == this.f1655e) {
                m1004I(1);
            }
            int i16 = this.f1657g;
            this.f1657g = i16 + 1;
            if (bArr[i16] < 0) {
                i13++;
            }
        }
        throw C0354e0.m920c();
        return true;
    }

    /* JADX INFO: renamed from: z */
    public final byte[] m1007z(int i11) throws IOException {
        byte[] bArrM996A = m996A(i11);
        if (bArrM996A != null) {
            return bArrM996A;
        }
        int i12 = this.f1657g;
        int i13 = this.f1655e;
        int length = i13 - i12;
        this.f1659i += i13;
        this.f1657g = 0;
        this.f1655e = 0;
        ArrayList<byte[]> arrayListM997B = m997B(i11 - length);
        byte[] bArr = new byte[i11];
        System.arraycopy(this.f1654d, i12, bArr, 0, length);
        for (byte[] bArr2 : arrayListM997B) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }
}
