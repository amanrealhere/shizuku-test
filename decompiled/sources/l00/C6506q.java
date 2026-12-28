package l00;

import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import h00.AbstractC5254o;
import h00.EnumC5244j;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: l00.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C6506q extends AbstractC6492j {

    /* JADX INFO: renamed from: H */
    public int f28522H;

    /* JADX INFO: renamed from: L */
    public final int[] f28523L;

    /* JADX INFO: renamed from: M */
    public int f28524M;

    /* JADX INFO: renamed from: e */
    public int f28525e;

    /* JADX INFO: renamed from: f */
    public int f28526f;

    /* JADX INFO: renamed from: s */
    public int f28527s;

    public C6506q() {
        super(EnumC5244j.ANY);
        this.f28523L = new int[16];
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        reset();
    }

    /* JADX INFO: renamed from: n */
    public static int m14468n(int i11, int i12, int i13) {
        return ((~i11) & i13) | (i12 & i11);
    }

    /* JADX INFO: renamed from: o */
    public static int m14469o(int i11, int i12, int i13) {
        return (i11 & (i12 | i13)) | (i12 & i13);
    }

    /* JADX INFO: renamed from: q */
    public static int m14470q(int i11, int i12) {
        return (i11 >>> (32 - i12)) | (i11 << i12);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "MD4";
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        m14428j();
        AbstractC1064d.m2618F(this.f28525e, i11, bArr);
        AbstractC1064d.m2618F(this.f28526f, i11 + 4, bArr);
        AbstractC1064d.m2618F(this.f28527s, i11 + 8, bArr);
        AbstractC1064d.m2618F(this.f28522H, i11 + 12, bArr);
        reset();
        return 16;
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6506q(this);
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        m14471p((C6506q) interfaceC1065e);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return 16;
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: k */
    public final void mo14389k() {
        int i11 = this.f28525e;
        int i12 = this.f28526f;
        int i13 = this.f28527s;
        int i14 = this.f28522H;
        int iM14468n = m14468n(i12, i13, i14) + i11;
        int[] iArr = this.f28523L;
        int iM14470q = m14470q(iM14468n + iArr[0], 3);
        int iM14470q2 = m14470q(m14468n(iM14470q, i12, i13) + i14 + iArr[1], 7);
        int iM14470q3 = m14470q(m14468n(iM14470q2, iM14470q, i12) + i13 + iArr[2], 11);
        int iM14470q4 = m14470q(m14468n(iM14470q3, iM14470q2, iM14470q) + i12 + iArr[3], 19);
        int iM14470q5 = m14470q(m14468n(iM14470q4, iM14470q3, iM14470q2) + iM14470q + iArr[4], 3);
        int iM14470q6 = m14470q(m14468n(iM14470q5, iM14470q4, iM14470q3) + iM14470q2 + iArr[5], 7);
        int iM14470q7 = m14470q(m14468n(iM14470q6, iM14470q5, iM14470q4) + iM14470q3 + iArr[6], 11);
        int iM14470q8 = m14470q(m14468n(iM14470q7, iM14470q6, iM14470q5) + iM14470q4 + iArr[7], 19);
        int iM14470q9 = m14470q(m14468n(iM14470q8, iM14470q7, iM14470q6) + iM14470q5 + iArr[8], 3);
        int iM14470q10 = m14470q(m14468n(iM14470q9, iM14470q8, iM14470q7) + iM14470q6 + iArr[9], 7);
        int iM14470q11 = m14470q(m14468n(iM14470q10, iM14470q9, iM14470q8) + iM14470q7 + iArr[10], 11);
        int iM14470q12 = m14470q(m14468n(iM14470q11, iM14470q10, iM14470q9) + iM14470q8 + iArr[11], 19);
        int iM14470q13 = m14470q(m14468n(iM14470q12, iM14470q11, iM14470q10) + iM14470q9 + iArr[12], 3);
        int iM14470q14 = m14470q(m14468n(iM14470q13, iM14470q12, iM14470q11) + iM14470q10 + iArr[13], 7);
        int iM14470q15 = m14470q(m14468n(iM14470q14, iM14470q13, iM14470q12) + iM14470q11 + iArr[14], 11);
        int iM14470q16 = m14470q(m14468n(iM14470q15, iM14470q14, iM14470q13) + iM14470q12 + iArr[15], 19);
        int iM14157a = AbstractC6317a.m14157a(m14469o(iM14470q16, iM14470q15, iM14470q14) + iM14470q13, iArr[0], 1518500249, 3);
        int iM14157a2 = AbstractC6317a.m14157a(m14469o(iM14157a, iM14470q16, iM14470q15) + iM14470q14, iArr[4], 1518500249, 5);
        int iM14157a3 = AbstractC6317a.m14157a(m14469o(iM14157a2, iM14157a, iM14470q16) + iM14470q15, iArr[8], 1518500249, 9);
        int iM14157a4 = AbstractC6317a.m14157a(m14469o(iM14157a3, iM14157a2, iM14157a) + iM14470q16, iArr[12], 1518500249, 13);
        int iM14157a5 = AbstractC6317a.m14157a(m14469o(iM14157a4, iM14157a3, iM14157a2) + iM14157a, iArr[1], 1518500249, 3);
        int iM14157a6 = AbstractC6317a.m14157a(m14469o(iM14157a5, iM14157a4, iM14157a3) + iM14157a2, iArr[5], 1518500249, 5);
        int iM14157a7 = AbstractC6317a.m14157a(m14469o(iM14157a6, iM14157a5, iM14157a4) + iM14157a3, iArr[9], 1518500249, 9);
        int iM14157a8 = AbstractC6317a.m14157a(m14469o(iM14157a7, iM14157a6, iM14157a5) + iM14157a4, iArr[13], 1518500249, 13);
        int iM14157a9 = AbstractC6317a.m14157a(m14469o(iM14157a8, iM14157a7, iM14157a6) + iM14157a5, iArr[2], 1518500249, 3);
        int iM14157a10 = AbstractC6317a.m14157a(m14469o(iM14157a9, iM14157a8, iM14157a7) + iM14157a6, iArr[6], 1518500249, 5);
        int iM14157a11 = AbstractC6317a.m14157a(m14469o(iM14157a10, iM14157a9, iM14157a8) + iM14157a7, iArr[10], 1518500249, 9);
        int iM14157a12 = AbstractC6317a.m14157a(m14469o(iM14157a11, iM14157a10, iM14157a9) + iM14157a8, iArr[14], 1518500249, 13);
        int iM14157a13 = AbstractC6317a.m14157a(m14469o(iM14157a12, iM14157a11, iM14157a10) + iM14157a9, iArr[3], 1518500249, 3);
        int iM14157a14 = AbstractC6317a.m14157a(m14469o(iM14157a13, iM14157a12, iM14157a11) + iM14157a10, iArr[7], 1518500249, 5);
        int iM14157a15 = AbstractC6317a.m14157a(m14469o(iM14157a14, iM14157a13, iM14157a12) + iM14157a11, iArr[11], 1518500249, 9);
        int iM14157a16 = AbstractC6317a.m14157a(m14469o(iM14157a15, iM14157a14, iM14157a13) + iM14157a12, iArr[15], 1518500249, 13);
        int iM14157a17 = AbstractC6317a.m14157a(iM14157a13 + ((iM14157a16 ^ iM14157a15) ^ iM14157a14), iArr[0], 1859775393, 3);
        int iM14157a18 = AbstractC6317a.m14157a(iM14157a14 + ((iM14157a17 ^ iM14157a16) ^ iM14157a15), iArr[8], 1859775393, 9);
        int iM14157a19 = AbstractC6317a.m14157a(iM14157a15 + ((iM14157a18 ^ iM14157a17) ^ iM14157a16), iArr[4], 1859775393, 11);
        int iM14157a20 = AbstractC6317a.m14157a(iM14157a16 + ((iM14157a19 ^ iM14157a18) ^ iM14157a17), iArr[12], 1859775393, 15);
        int iM14157a21 = AbstractC6317a.m14157a(iM14157a17 + ((iM14157a20 ^ iM14157a19) ^ iM14157a18), iArr[2], 1859775393, 3);
        int iM14157a22 = AbstractC6317a.m14157a(iM14157a18 + ((iM14157a21 ^ iM14157a20) ^ iM14157a19), iArr[10], 1859775393, 9);
        int iM14157a23 = AbstractC6317a.m14157a(iM14157a19 + ((iM14157a22 ^ iM14157a21) ^ iM14157a20), iArr[6], 1859775393, 11);
        int iM14157a24 = AbstractC6317a.m14157a(iM14157a20 + ((iM14157a23 ^ iM14157a22) ^ iM14157a21), iArr[14], 1859775393, 15);
        int iM14157a25 = AbstractC6317a.m14157a(iM14157a21 + ((iM14157a24 ^ iM14157a23) ^ iM14157a22), iArr[1], 1859775393, 3);
        int iM14157a26 = AbstractC6317a.m14157a(iM14157a22 + ((iM14157a25 ^ iM14157a24) ^ iM14157a23), iArr[9], 1859775393, 9);
        int iM14157a27 = AbstractC6317a.m14157a(iM14157a23 + ((iM14157a26 ^ iM14157a25) ^ iM14157a24), iArr[5], 1859775393, 11);
        int iM14157a28 = AbstractC6317a.m14157a(iM14157a24 + ((iM14157a27 ^ iM14157a26) ^ iM14157a25), iArr[13], 1859775393, 15);
        int iM14157a29 = AbstractC6317a.m14157a(iM14157a25 + ((iM14157a28 ^ iM14157a27) ^ iM14157a26), iArr[3], 1859775393, 3);
        int iM14157a30 = AbstractC6317a.m14157a(iM14157a26 + ((iM14157a29 ^ iM14157a28) ^ iM14157a27), iArr[11], 1859775393, 9);
        int iM14157a31 = AbstractC6317a.m14157a(iM14157a27 + ((iM14157a30 ^ iM14157a29) ^ iM14157a28), iArr[7], 1859775393, 11);
        int iM14157a32 = AbstractC6317a.m14157a(iM14157a28 + ((iM14157a31 ^ iM14157a30) ^ iM14157a29), iArr[15], 1859775393, 15);
        this.f28525e += iM14157a29;
        this.f28526f += iM14157a32;
        this.f28527s += iM14157a31;
        this.f28522H += iM14157a30;
        this.f28524M = 0;
        for (int i15 = 0; i15 != iArr.length; i15++) {
            iArr[i15] = 0;
        }
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: l */
    public final void mo14390l(long j11) {
        if (this.f28524M > 14) {
            mo14389k();
        }
        int[] iArr = this.f28523L;
        iArr[14] = (int) j11;
        iArr[15] = (int) (j11 >>> 32);
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: m */
    public final void mo14391m(int i11, byte[] bArr) {
        int i12 = this.f28524M;
        this.f28524M = i12 + 1;
        this.f28523L[i12] = AbstractC1064d.m2621I(i11, bArr);
        if (this.f28524M == 16) {
            mo14389k();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m14471p(C6506q c6506q) {
        m14427a(c6506q);
        this.f28525e = c6506q.f28525e;
        this.f28526f = c6506q.f28526f;
        this.f28527s = c6506q.f28527s;
        this.f28522H = c6506q.f28522H;
        int[] iArr = c6506q.f28523L;
        System.arraycopy(iArr, 0, this.f28523L, 0, iArr.length);
        this.f28524M = c6506q.f28524M;
    }

    @Override // l00.AbstractC6492j, h00.InterfaceC5263v
    public final void reset() {
        super.reset();
        this.f28525e = 1732584193;
        this.f28526f = -271733879;
        this.f28527s = -1732584194;
        this.f28522H = 271733878;
        this.f28524M = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f28523L;
            if (i11 == iArr.length) {
                return;
            }
            iArr[i11] = 0;
            i11++;
        }
    }

    public C6506q(C6506q c6506q) {
        super(c6506q.f28429a);
        this.f28523L = new int[16];
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        m14471p(c6506q);
    }
}
