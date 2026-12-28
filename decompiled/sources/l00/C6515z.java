package l00;

import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import h00.AbstractC5254o;
import h00.EnumC5244j;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: l00.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C6515z extends AbstractC6492j {

    /* JADX INFO: renamed from: H */
    public int f28583H;

    /* JADX INFO: renamed from: L */
    public int f28584L;

    /* JADX INFO: renamed from: M */
    public final int[] f28585M;

    /* JADX INFO: renamed from: Q */
    public int f28586Q;

    /* JADX INFO: renamed from: e */
    public int f28587e;

    /* JADX INFO: renamed from: f */
    public int f28588f;

    /* JADX INFO: renamed from: s */
    public int f28589s;

    public C6515z() {
        this(EnumC5244j.ANY);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "SHA-1";
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        m14428j();
        AbstractC1064d.m2615C(this.f28587e, i11, bArr);
        AbstractC1064d.m2615C(this.f28588f, i11 + 4, bArr);
        AbstractC1064d.m2615C(this.f28589s, i11 + 8, bArr);
        AbstractC1064d.m2615C(this.f28583H, i11 + 12, bArr);
        AbstractC1064d.m2615C(this.f28584L, i11 + 16, bArr);
        reset();
        return 20;
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6515z(this);
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        C6515z c6515z = (C6515z) interfaceC1065e;
        m14427a(c6515z);
        m14512n(c6515z);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return 20;
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: k */
    public final void mo14389k() {
        int[] iArr;
        int i11 = 16;
        while (true) {
            iArr = this.f28585M;
            if (i11 >= 80) {
                break;
            }
            int i12 = ((iArr[i11 - 3] ^ iArr[i11 - 8]) ^ iArr[i11 - 14]) ^ iArr[i11 - 16];
            iArr[i11] = (i12 >>> 31) | (i12 << 1);
            i11++;
        }
        int iM19460z = this.f28587e;
        int iM19460z2 = this.f28588f;
        int i13 = this.f28589s;
        int i14 = this.f28583H;
        int i15 = this.f28584L;
        int i16 = 0;
        for (int i17 = 0; i17 < 4; i17++) {
            int iM19460z3 = AbstractC10177l0.m19460z(((iM19460z2 & i13) | ((~iM19460z2) & i14)) + ((iM19460z << 5) | (iM19460z >>> 27)), iArr[i16], 1518500249, i15);
            int i18 = (iM19460z2 >>> 2) | (iM19460z2 << 30);
            int iM19460z4 = AbstractC10177l0.m19460z(((iM19460z & i18) | ((~iM19460z) & i13)) + ((iM19460z3 << 5) | (iM19460z3 >>> 27)), iArr[i16 + 1], 1518500249, i14);
            int i19 = (iM19460z >>> 2) | (iM19460z << 30);
            int iM19460z5 = AbstractC10177l0.m19460z(((iM19460z3 & i19) | ((~iM19460z3) & i18)) + ((iM19460z4 << 5) | (iM19460z4 >>> 27)), iArr[i16 + 2], 1518500249, i13);
            i15 = (iM19460z3 >>> 2) | (iM19460z3 << 30);
            int i21 = i16 + 4;
            iM19460z2 = AbstractC10177l0.m19460z(((iM19460z4 & i15) | ((~iM19460z4) & i19)) + ((iM19460z5 << 5) | (iM19460z5 >>> 27)), iArr[i16 + 3], 1518500249, i18);
            i14 = (iM19460z4 >>> 2) | (iM19460z4 << 30);
            i16 += 5;
            iM19460z = AbstractC10177l0.m19460z(((iM19460z5 & i14) | ((~iM19460z5) & i15)) + ((iM19460z2 << 5) | (iM19460z2 >>> 27)), iArr[i21], 1518500249, i19);
            i13 = (iM19460z5 >>> 2) | (iM19460z5 << 30);
        }
        for (int i22 = 0; i22 < 4; i22++) {
            int iM19460z6 = AbstractC10177l0.m19460z(((iM19460z << 5) | (iM19460z >>> 27)) + ((iM19460z2 ^ i13) ^ i14), iArr[i16], 1859775393, i15);
            int i23 = (iM19460z2 >>> 2) | (iM19460z2 << 30);
            int iM19460z7 = AbstractC10177l0.m19460z(((iM19460z6 << 5) | (iM19460z6 >>> 27)) + ((iM19460z ^ i23) ^ i13), iArr[i16 + 1], 1859775393, i14);
            int i24 = (iM19460z >>> 2) | (iM19460z << 30);
            int iM19460z8 = AbstractC10177l0.m19460z(((iM19460z7 << 5) | (iM19460z7 >>> 27)) + ((iM19460z6 ^ i24) ^ i23), iArr[i16 + 2], 1859775393, i13);
            i15 = (iM19460z6 >>> 2) | (iM19460z6 << 30);
            int i25 = i16 + 4;
            iM19460z2 = AbstractC10177l0.m19460z(((iM19460z8 << 5) | (iM19460z8 >>> 27)) + ((iM19460z7 ^ i15) ^ i24), iArr[i16 + 3], 1859775393, i23);
            i14 = (iM19460z7 >>> 2) | (iM19460z7 << 30);
            i16 += 5;
            iM19460z = AbstractC10177l0.m19460z(((iM19460z2 << 5) | (iM19460z2 >>> 27)) + ((iM19460z8 ^ i14) ^ i15), iArr[i25], 1859775393, i24);
            i13 = (iM19460z8 >>> 2) | (iM19460z8 << 30);
        }
        for (int i26 = 0; i26 < 4; i26++) {
            int iM19460z9 = AbstractC10177l0.m19460z((((i13 | i14) & iM19460z2) | (i13 & i14)) + ((iM19460z << 5) | (iM19460z >>> 27)), iArr[i16], -1894007588, i15);
            int i27 = (iM19460z2 >>> 2) | (iM19460z2 << 30);
            int iM19460z10 = AbstractC10177l0.m19460z((((i27 | i13) & iM19460z) | (i27 & i13)) + ((iM19460z9 << 5) | (iM19460z9 >>> 27)), iArr[i16 + 1], -1894007588, i14);
            int i28 = (iM19460z >>> 2) | (iM19460z << 30);
            int iM19460z11 = AbstractC10177l0.m19460z((((i28 | i27) & iM19460z9) | (i28 & i27)) + ((iM19460z10 << 5) | (iM19460z10 >>> 27)), iArr[i16 + 2], -1894007588, i13);
            i15 = (iM19460z9 >>> 2) | (iM19460z9 << 30);
            int i29 = i16 + 4;
            iM19460z2 = AbstractC10177l0.m19460z((((i15 | i28) & iM19460z10) | (i15 & i28)) + ((iM19460z11 << 5) | (iM19460z11 >>> 27)), iArr[i16 + 3], -1894007588, i27);
            i14 = (iM19460z10 >>> 2) | (iM19460z10 << 30);
            i16 += 5;
            iM19460z = AbstractC10177l0.m19460z((((i14 | i15) & iM19460z11) | (i14 & i15)) + ((iM19460z2 << 5) | (iM19460z2 >>> 27)), iArr[i29], -1894007588, i28);
            i13 = (iM19460z11 >>> 2) | (iM19460z11 << 30);
        }
        for (int i31 = 0; i31 <= 3; i31++) {
            int iM19460z12 = AbstractC10177l0.m19460z(((iM19460z << 5) | (iM19460z >>> 27)) + ((iM19460z2 ^ i13) ^ i14), iArr[i16], -899497514, i15);
            int i32 = (iM19460z2 >>> 2) | (iM19460z2 << 30);
            int iM19460z13 = AbstractC10177l0.m19460z(((iM19460z12 << 5) | (iM19460z12 >>> 27)) + ((iM19460z ^ i32) ^ i13), iArr[i16 + 1], -899497514, i14);
            int i33 = (iM19460z >>> 2) | (iM19460z << 30);
            int iM19460z14 = AbstractC10177l0.m19460z(((iM19460z13 << 5) | (iM19460z13 >>> 27)) + ((iM19460z12 ^ i33) ^ i32), iArr[i16 + 2], -899497514, i13);
            i15 = (iM19460z12 >>> 2) | (iM19460z12 << 30);
            int i34 = i16 + 4;
            iM19460z2 = AbstractC10177l0.m19460z(((iM19460z14 << 5) | (iM19460z14 >>> 27)) + ((iM19460z13 ^ i15) ^ i33), iArr[i16 + 3], -899497514, i32);
            i14 = (iM19460z13 >>> 2) | (iM19460z13 << 30);
            i16 += 5;
            iM19460z = AbstractC10177l0.m19460z(((iM19460z2 << 5) | (iM19460z2 >>> 27)) + ((iM19460z14 ^ i14) ^ i15), iArr[i34], -899497514, i33);
            i13 = (iM19460z14 >>> 2) | (iM19460z14 << 30);
        }
        this.f28587e += iM19460z;
        this.f28588f += iM19460z2;
        this.f28589s += i13;
        this.f28583H += i14;
        this.f28584L += i15;
        this.f28586Q = 0;
        for (int i35 = 0; i35 < 16; i35++) {
            iArr[i35] = 0;
        }
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: l */
    public final void mo14390l(long j11) {
        if (this.f28586Q > 14) {
            mo14389k();
        }
        int[] iArr = this.f28585M;
        iArr[14] = (int) (j11 >>> 32);
        iArr[15] = (int) j11;
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: m */
    public final void mo14391m(int i11, byte[] bArr) {
        this.f28585M[this.f28586Q] = AbstractC1064d.m2643d(i11, bArr);
        int i12 = this.f28586Q + 1;
        this.f28586Q = i12;
        if (i12 == 16) {
            mo14389k();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m14512n(C6515z c6515z) {
        this.f28587e = c6515z.f28587e;
        this.f28588f = c6515z.f28588f;
        this.f28589s = c6515z.f28589s;
        this.f28583H = c6515z.f28583H;
        this.f28584L = c6515z.f28584L;
        int[] iArr = c6515z.f28585M;
        System.arraycopy(iArr, 0, this.f28585M, 0, iArr.length);
        this.f28586Q = c6515z.f28586Q;
    }

    @Override // l00.AbstractC6492j, h00.InterfaceC5263v
    public final void reset() {
        super.reset();
        this.f28587e = 1732584193;
        this.f28588f = -271733879;
        this.f28589s = -1732584194;
        this.f28583H = 271733878;
        this.f28584L = -1009589776;
        this.f28586Q = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f28585M;
            if (i11 == iArr.length) {
                return;
            }
            iArr[i11] = 0;
            i11++;
        }
    }

    public C6515z(EnumC5244j enumC5244j) {
        super(enumC5244j);
        this.f28585M = new int[80];
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        reset();
    }

    public C6515z(C6515z c6515z) {
        super(c6515z);
        this.f28585M = new int[80];
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        m14512n(c6515z);
    }
}
