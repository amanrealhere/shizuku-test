package com.sec.spac.shaded.google.protobuf;

import com.google.protobuf.EnumC1814f0;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C3462j extends AbstractC3474m {

    /* JADX INFO: renamed from: f */
    public final byte[] f19217f;

    /* JADX INFO: renamed from: g */
    public final int f19218g;

    /* JADX INFO: renamed from: h */
    public int f19219h;

    /* JADX INFO: renamed from: i */
    public int f19220i;

    /* JADX INFO: renamed from: j */
    public final int f19221j;

    /* JADX INFO: renamed from: k */
    public int f19222k;

    /* JADX INFO: renamed from: l */
    public int f19223l = EnumC1814f0.EDITION_MAX_VALUE;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f19224m;

    public C3462j(byte[] bArr, int i11, int i12, boolean z9, int i13) {
        this.f19224m = i13;
        this.f19217f = bArr;
        int i14 = i12 + i11;
        this.f19218g = i14;
        this.f19219h = i14;
        this.f19220i = i11;
        this.f19221j = i11;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: A */
    public final boolean mo10589A(int i11) throws C3499s0 {
        int i12 = i11 & 7;
        int i13 = 0;
        if (i12 != 0) {
            if (i12 == 1) {
                m10599L(8);
                return true;
            }
            if (i12 == 2) {
                m10599L(m10593F());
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
            m10599L(4);
            return true;
        }
        int i14 = this.f19219h - this.f19220i;
        byte[] bArr = this.f19217f;
        if (i14 >= 10) {
            while (i13 < 10) {
                int i15 = this.f19220i;
                this.f19220i = i15 + 1;
                if (bArr[i15] < 0) {
                    i13++;
                }
            }
            throw C3499s0.m10734d();
        }
        while (i13 < 10) {
            int i16 = this.f19220i;
            if (i16 == this.f19219h) {
                throw C3499s0.m10737g();
            }
            this.f19220i = i16 + 1;
            if (bArr[i16] < 0) {
                i13++;
            }
        }
        throw C3499s0.m10734d();
        return true;
    }

    /* JADX INFO: renamed from: C */
    public final int m10590C() throws C3499s0 {
        int i11 = this.f19220i;
        if (this.f19219h - i11 < 4) {
            throw C3499s0.m10737g();
        }
        this.f19220i = i11 + 4;
        byte[] bArr = this.f19217f;
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: D */
    public final long m10591D() throws C3499s0 {
        int i11 = this.f19220i;
        if (this.f19219h - i11 < 8) {
            throw C3499s0.m10737g();
        }
        this.f19220i = i11 + 8;
        byte[] bArr = this.f19217f;
        return ((((long) bArr[i11 + 1]) & 255) << 8) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48) | ((((long) bArr[i11 + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: E */
    public final int m10592E() {
        switch (this.f19224m) {
            case 0:
                return m10594G();
            case 1:
                return m10596I();
            default:
                return m10596I();
        }
    }

    /* JADX INFO: renamed from: F */
    public final int m10593F() {
        switch (this.f19224m) {
            case 0:
                return m10594G();
            case 1:
                return m10594G();
            default:
                return m10596I();
        }
    }

    /* JADX INFO: renamed from: G */
    public final int m10594G() throws C3499s0 {
        try {
            int iM10595H = m10595H();
            if (this.f19220i <= this.f19219h) {
                return iM10595H;
            }
            throw C3499s0.m10737g();
        } catch (C3499s0 e2) {
            if (this.f19220i > this.f19219h) {
                throw C3499s0.m10737g();
            }
            throw e2;
        } catch (IndexOutOfBoundsException unused) {
            throw C3499s0.m10737g();
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0069 A[PHI: r3
      0x0069: PHI (r3v6 int) = (r3v5 int), (r3v10 int), (r3v12 int) binds: [B:16:0x0041, B:20:0x004d, B:24:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: H */
    public final int m10595H() throws C3499s0 {
        int i11 = this.f19220i;
        int i12 = i11 + 1;
        byte[] bArr = this.f19217f;
        int i13 = bArr[i11];
        if (i13 < 0) {
            int i14 = i11 + 2;
            int i15 = (bArr[i12] << 7) ^ i13;
            if (i15 < 0) {
                i13 = (i15 == true ? 1 : 0) ^ (-128);
            } else {
                int i16 = i11 + 3;
                int i17 = (i15 == true ? 1 : 0) ^ (bArr[i14] << 14);
                if (i17 >= 0) {
                    int i18 = i17 ^ 16256;
                    i12 = i16;
                    i13 = i18;
                } else {
                    i14 = i11 + 4;
                    int i19 = i17 ^ (bArr[i16] << 21);
                    if (i19 < 0) {
                        i13 = i19 ^ (-2080896);
                    } else {
                        int i21 = i11 + 5;
                        int i22 = bArr[i14];
                        int i23 = (i19 ^ (i22 << 28)) ^ 266354560;
                        if (i22 < 0) {
                            i14 = i11 + 6;
                            if (bArr[i21] < 0) {
                                i21 = i11 + 7;
                                if (bArr[i14] < 0) {
                                    i14 = i11 + 8;
                                    if (bArr[i21] < 0) {
                                        i21 = i11 + 9;
                                        if (bArr[i14] < 0) {
                                            int i24 = i11 + 10;
                                            if (bArr[i21] < 0) {
                                                throw C3499s0.m10734d();
                                            }
                                            i13 = i23;
                                            i12 = i24;
                                        } else {
                                            int i25 = i21;
                                            i13 = i23;
                                            i12 = i25;
                                        }
                                    }
                                } else {
                                    int i26 = i21;
                                    i13 = i23;
                                    i12 = i26;
                                }
                            }
                            i13 = i23;
                        } else {
                            int i27 = i21;
                            i13 = i23;
                            i12 = i27;
                        }
                    }
                }
            }
            i12 = i14;
        }
        this.f19220i = i12;
        return i13;
    }

    /* JADX INFO: renamed from: I */
    public final int m10596I() {
        int i11;
        int i12 = this.f19220i;
        int i13 = this.f19219h;
        if (i13 != i12) {
            int i14 = i12 + 1;
            byte[] bArr = this.f19217f;
            byte b9 = bArr[i12];
            if (b9 >= 0) {
                this.f19220i = i14;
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
                this.f19220i = i15;
                return i11;
            }
        }
        return (int) m10598K();
    }

    /* JADX INFO: renamed from: J */
    public final long m10597J() {
        long j11;
        long j12;
        long j13;
        long j14;
        int i11 = this.f19220i;
        int i12 = this.f19219h;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f19217f;
            byte b9 = bArr[i11];
            if (b9 >= 0) {
                this.f19220i = i13;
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
                this.f19220i = i14;
                return j11;
            }
        }
        return m10598K();
    }

    /* JADX INFO: renamed from: K */
    public final long m10598K() throws C3499s0 {
        long j11 = 0;
        for (int i11 = 0; i11 < 64; i11 += 7) {
            int i12 = this.f19220i;
            if (i12 == this.f19219h) {
                throw C3499s0.m10737g();
            }
            this.f19220i = i12 + 1;
            byte b9 = this.f19217f[i12];
            j11 |= ((long) (b9 & 127)) << i11;
            if ((b9 & 128) == 0) {
                return j11;
            }
        }
        throw C3499s0.m10734d();
    }

    /* JADX INFO: renamed from: L */
    public final void m10599L(int i11) throws C3499s0 {
        if (i11 >= 0) {
            int i12 = this.f19219h;
            int i13 = this.f19220i;
            if (i11 <= i12 - i13) {
                this.f19220i = i13 + i11;
                return;
            }
        }
        if (i11 >= 0) {
            throw C3499s0.m10737g();
        }
        throw C3499s0.m10735e();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: a */
    public final void mo10600a(int i11) throws C3499s0 {
        if (this.f19222k != i11) {
            throw new C3499s0("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: d */
    public final int mo10601d() {
        return this.f19220i - this.f19221j;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: e */
    public final boolean mo10602e() {
        return this.f19220i == this.f19219h;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: g */
    public final void mo10603g(int i11) {
        this.f19223l = i11;
        int i12 = this.f19218g;
        if (i11 <= i12) {
            this.f19219h = i11;
        } else {
            this.f19219h = i12;
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: h */
    public final int mo10604h(int i11) throws C3499s0 {
        if (i11 < 0) {
            throw C3499s0.m10735e();
        }
        int i12 = this.f19220i;
        int i13 = i12 + i11;
        if (i13 < 0) {
            int i14 = i12 - this.f19221j;
            i13 = EnumC1814f0.EDITION_MAX_VALUE;
            if (i11 > EnumC1814f0.EDITION_MAX_VALUE - i14) {
                throw new C3499s0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            }
        }
        int i15 = this.f19223l;
        if (i13 > i15) {
            throw C3499s0.m10737g();
        }
        this.f19223l = i13;
        int i16 = this.f19218g;
        if (i13 <= i16) {
            this.f19219h = i13;
            return i15;
        }
        this.f19219h = i16;
        return i15;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: i */
    public final boolean mo10605i() {
        return m10597J() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: j */
    public final C3454h mo10606j() throws C3499s0 {
        byte[] bArrCopyOfRange;
        int iM10593F = m10593F();
        byte[] bArr = this.f19217f;
        if (iM10593F > 0) {
            int i11 = this.f19219h;
            int i12 = this.f19220i;
            if (iM10593F <= i11 - i12) {
                C3454h c3454hM10583j = AbstractC3458i.m10583j(i12, iM10593F, bArr);
                this.f19220i += iM10593F;
                return c3454hM10583j;
            }
        }
        if (iM10593F == 0) {
            return AbstractC3458i.f19210b;
        }
        if (iM10593F > 0) {
            int i13 = this.f19219h;
            int i14 = this.f19220i;
            if (iM10593F <= i13 - i14) {
                int i15 = iM10593F + i14;
                this.f19220i = i15;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i14, i15);
            } else {
                if (iM10593F <= 0) {
                    throw C3499s0.m10737g();
                }
                if (iM10593F == 0) {
                    throw C3499s0.m10735e();
                }
                bArrCopyOfRange = AbstractC3487p0.f19263a;
            }
        } else {
            if (iM10593F <= 0) {
                throw C3499s0.m10737g();
            }
            if (iM10593F == 0) {
                throw C3499s0.m10735e();
            }
            bArrCopyOfRange = AbstractC3487p0.f19263a;
        }
        C3454h c3454h = AbstractC3458i.f19210b;
        return bArrCopyOfRange.length == 0 ? AbstractC3458i.f19210b : new C3454h(bArrCopyOfRange);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: k */
    public final double mo10607k() {
        return Double.longBitsToDouble(m10591D());
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: l */
    public final int mo10608l() {
        return m10592E();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: m */
    public final int mo10609m() {
        return m10590C();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: n */
    public final long mo10610n() {
        return m10591D();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: o */
    public final float mo10611o() {
        return Float.intBitsToFloat(m10590C());
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: p */
    public final int mo10612p() {
        return m10592E();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: q */
    public final long mo10613q() {
        return m10597J();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: r */
    public final int mo10614r() {
        return m10590C();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: s */
    public final long mo10615s() {
        return m10591D();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: t */
    public final int mo10616t() {
        return AbstractC3474m.m10640b(m10593F());
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: u */
    public final long mo10617u() {
        return AbstractC3474m.m10641c(m10597J());
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: v */
    public final String mo10618v() throws C3499s0 {
        int iM10593F = m10593F();
        if (iM10593F > 0) {
            int i11 = this.f19219h;
            int i12 = this.f19220i;
            if (iM10593F <= i11 - i12) {
                String str = new String(this.f19217f, i12, iM10593F, StandardCharsets.UTF_8);
                this.f19220i += iM10593F;
                return str;
            }
        }
        if (iM10593F == 0) {
            return "";
        }
        if (iM10593F < 0) {
            throw C3499s0.m10735e();
        }
        throw C3499s0.m10737g();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: w */
    public final String mo10619w() throws C3499s0 {
        int iM10593F = m10593F();
        String strM10564g = "";
        if (iM10593F > 0) {
            int i11 = this.f19219h;
            int i12 = this.f19220i;
            if (iM10593F <= i11 - i12) {
                if (iM10593F == 0) {
                    C3453g2 c3453g2 = AbstractC3465j2.f19225a;
                } else {
                    strM10564g = AbstractC3465j2.f19225a.m10564g(i12, iM10593F, this.f19217f);
                }
                this.f19220i += iM10593F;
                return strM10564g;
            }
        }
        if (iM10593F == 0) {
            return "";
        }
        if (iM10593F <= 0) {
            throw C3499s0.m10735e();
        }
        throw C3499s0.m10737g();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: x */
    public final int mo10620x() throws C3499s0 {
        if (mo10602e()) {
            this.f19222k = 0;
            return 0;
        }
        int iM10593F = m10593F();
        this.f19222k = iM10593F;
        if ((iM10593F >>> 3) != 0) {
            return iM10593F;
        }
        throw C3499s0.m10731a();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: y */
    public final int mo10621y() {
        return m10593F();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3474m
    /* JADX INFO: renamed from: z */
    public final long mo10622z() {
        return m10597J();
    }
}
