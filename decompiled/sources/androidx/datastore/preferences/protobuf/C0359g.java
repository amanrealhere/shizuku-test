package androidx.datastore.preferences.protobuf;

import com.google.protobuf.EnumC1814f0;
import java.util.Arrays;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0359g extends AbstractC0365i {

    /* JADX INFO: renamed from: c */
    public final byte[] f1643c;

    /* JADX INFO: renamed from: d */
    public int f1644d;

    /* JADX INFO: renamed from: e */
    public int f1645e;

    /* JADX INFO: renamed from: f */
    public int f1646f;

    /* JADX INFO: renamed from: g */
    public final int f1647g;

    /* JADX INFO: renamed from: h */
    public int f1648h;

    /* JADX INFO: renamed from: i */
    public int f1649i = EnumC1814f0.EDITION_MAX_VALUE;

    public C0359g(byte[] bArr, int i11, int i12, boolean z9) {
        this.f1643c = bArr;
        this.f1644d = i12 + i11;
        this.f1646f = i11;
        this.f1647g = i11;
    }

    /* JADX INFO: renamed from: A */
    public final long m964A() throws C0354e0 {
        int i11 = this.f1646f;
        if (this.f1644d - i11 < 8) {
            throw C0354e0.m922e();
        }
        this.f1646f = i11 + 8;
        byte[] bArr = this.f1643c;
        return ((((long) bArr[i11 + 1]) & 255) << 8) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48) | ((((long) bArr[i11 + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: B */
    public final int m965B() {
        int i11;
        int i12 = this.f1646f;
        int i13 = this.f1644d;
        if (i13 != i12) {
            int i14 = i12 + 1;
            byte[] bArr = this.f1643c;
            byte b9 = bArr[i12];
            if (b9 >= 0) {
                this.f1646f = i14;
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
                this.f1646f = i15;
                return i11;
            }
        }
        return (int) m967D();
    }

    /* JADX INFO: renamed from: C */
    public final long m966C() {
        long j11;
        long j12;
        long j13;
        long j14;
        int i11 = this.f1646f;
        int i12 = this.f1644d;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f1643c;
            byte b9 = bArr[i11];
            if (b9 >= 0) {
                this.f1646f = i13;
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
                this.f1646f = i14;
                return j11;
            }
        }
        return m967D();
    }

    /* JADX INFO: renamed from: D */
    public final long m967D() throws C0354e0 {
        long j11 = 0;
        for (int i11 = 0; i11 < 64; i11 += 7) {
            int i12 = this.f1646f;
            if (i12 == this.f1644d) {
                throw C0354e0.m922e();
            }
            this.f1646f = i12 + 1;
            byte b9 = this.f1643c[i12];
            j11 |= ((long) (b9 & 127)) << i11;
            if ((b9 & 128) == 0) {
                return j11;
            }
        }
        throw C0354e0.m920c();
    }

    /* JADX INFO: renamed from: E */
    public final void m968E() {
        int i11 = this.f1644d + this.f1645e;
        this.f1644d = i11;
        int i12 = i11 - this.f1647g;
        int i13 = this.f1649i;
        if (i12 <= i13) {
            this.f1645e = 0;
            return;
        }
        int i14 = i12 - i13;
        this.f1645e = i14;
        this.f1644d = i11 - i14;
    }

    /* JADX INFO: renamed from: F */
    public final void m969F(int i11) throws C0354e0 {
        if (i11 >= 0) {
            int i12 = this.f1644d;
            int i13 = this.f1646f;
            if (i11 <= i12 - i13) {
                this.f1646f = i13 + i11;
                return;
            }
        }
        if (i11 >= 0) {
            throw C0354e0.m922e();
        }
        throw C0354e0.m921d();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: a */
    public final void mo970a(int i11) throws C0354e0 {
        if (this.f1648h != i11) {
            throw new C0354e0("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: b */
    public final int mo971b() {
        return this.f1646f - this.f1647g;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: c */
    public final boolean mo972c() {
        return this.f1646f == this.f1644d;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: d */
    public final void mo973d(int i11) {
        this.f1649i = i11;
        m968E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: e */
    public final int mo974e(int i11) throws C0354e0 {
        if (i11 < 0) {
            throw C0354e0.m921d();
        }
        int iMo971b = mo971b() + i11;
        if (iMo971b < 0) {
            throw new C0354e0("Failed to parse the message.");
        }
        int i12 = this.f1649i;
        if (iMo971b > i12) {
            throw C0354e0.m922e();
        }
        this.f1649i = iMo971b;
        m968E();
        return i12;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: f */
    public final boolean mo975f() {
        return m966C() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: g */
    public final C0356f mo976g() throws C0354e0 {
        byte[] bArrCopyOfRange;
        int iM965B = m965B();
        byte[] bArr = this.f1643c;
        if (iM965B > 0) {
            int i11 = this.f1644d;
            int i12 = this.f1646f;
            if (iM965B <= i11 - i12) {
                C0356f c0356fM954h = C0356f.m954h(i12, iM965B, bArr);
                this.f1646f += iM965B;
                return c0356fM954h;
            }
        }
        if (iM965B == 0) {
            return C0356f.f1633c;
        }
        if (iM965B > 0) {
            int i13 = this.f1644d;
            int i14 = this.f1646f;
            if (iM965B <= i13 - i14) {
                int i15 = iM965B + i14;
                this.f1646f = i15;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i14, i15);
            } else {
                if (iM965B <= 0) {
                    throw C0354e0.m922e();
                }
                if (iM965B == 0) {
                    throw C0354e0.m921d();
                }
                bArrCopyOfRange = AbstractC0348c0.f1621b;
            }
        } else {
            if (iM965B <= 0) {
                throw C0354e0.m922e();
            }
            if (iM965B == 0) {
                throw C0354e0.m921d();
            }
            bArrCopyOfRange = AbstractC0348c0.f1621b;
        }
        C0356f c0356f = C0356f.f1633c;
        return new C0356f(bArrCopyOfRange);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: h */
    public final double mo977h() {
        return Double.longBitsToDouble(m964A());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: i */
    public final int mo978i() {
        return m965B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: j */
    public final int mo979j() {
        return m994z();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: k */
    public final long mo980k() {
        return m964A();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: l */
    public final float mo981l() {
        return Float.intBitsToFloat(m994z());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: m */
    public final int mo982m() {
        return m965B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: n */
    public final long mo983n() {
        return m966C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: o */
    public final int mo984o() {
        return m994z();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: p */
    public final long mo985p() {
        return m964A();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: q */
    public final int mo986q() {
        int iM965B = m965B();
        return (-(iM965B & 1)) ^ (iM965B >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: r */
    public final long mo987r() {
        long jM966C = m966C();
        return (-(jM966C & 1)) ^ (jM966C >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: s */
    public final String mo988s() throws C0354e0 {
        int iM965B = m965B();
        if (iM965B > 0) {
            int i11 = this.f1644d;
            int i12 = this.f1646f;
            if (iM965B <= i11 - i12) {
                String str = new String(this.f1643c, i12, iM965B, AbstractC0348c0.f1620a);
                this.f1646f += iM965B;
                return str;
            }
        }
        if (iM965B == 0) {
            return "";
        }
        if (iM965B < 0) {
            throw C0354e0.m921d();
        }
        throw C0354e0.m922e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: t */
    public final String mo989t() throws C0354e0 {
        int iM965B = m965B();
        if (iM965B > 0) {
            int i11 = this.f1644d;
            int i12 = this.f1646f;
            if (iM965B <= i11 - i12) {
                String strM1187a = AbstractC0400t1.f1743a.m1187a(i12, iM965B, this.f1643c);
                this.f1646f += iM965B;
                return strM1187a;
            }
        }
        if (iM965B == 0) {
            return "";
        }
        if (iM965B <= 0) {
            throw C0354e0.m921d();
        }
        throw C0354e0.m922e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: u */
    public final int mo990u() throws C0354e0 {
        if (mo972c()) {
            this.f1648h = 0;
            return 0;
        }
        int iM965B = m965B();
        this.f1648h = iM965B;
        if ((iM965B >>> 3) != 0) {
            return iM965B;
        }
        throw new C0354e0("Protocol message contained an invalid tag (zero).");
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: v */
    public final int mo991v() {
        return m965B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: w */
    public final long mo992w() {
        return m966C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0365i
    /* JADX INFO: renamed from: x */
    public final boolean mo993x(int i11) throws C0354e0 {
        int i12 = i11 & 7;
        int i13 = 0;
        if (i12 != 0) {
            if (i12 == 1) {
                m969F(8);
                return true;
            }
            if (i12 == 2) {
                m969F(m965B());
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
            m969F(4);
            return true;
        }
        int i14 = this.f1644d - this.f1646f;
        byte[] bArr = this.f1643c;
        if (i14 >= 10) {
            while (i13 < 10) {
                int i15 = this.f1646f;
                this.f1646f = i15 + 1;
                if (bArr[i15] < 0) {
                    i13++;
                }
            }
            throw C0354e0.m920c();
        }
        while (i13 < 10) {
            int i16 = this.f1646f;
            if (i16 == this.f1644d) {
                throw C0354e0.m922e();
            }
            this.f1646f = i16 + 1;
            if (bArr[i16] < 0) {
                i13++;
            }
        }
        throw C0354e0.m920c();
        return true;
    }

    /* JADX INFO: renamed from: z */
    public final int m994z() throws C0354e0 {
        int i11 = this.f1646f;
        if (this.f1644d - i11 < 4) {
            throw C0354e0.m922e();
        }
        this.f1646f = i11 + 4;
        byte[] bArr = this.f1643c;
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }
}
