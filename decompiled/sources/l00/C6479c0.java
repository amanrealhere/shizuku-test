package l00;

import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import com.samsung.android.security.keystore.AttestationUtils;
import h00.AbstractC5254o;
import h00.EnumC5244j;
import h00.InterfaceC5247k0;

/* JADX INFO: renamed from: l00.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6479c0 extends AbstractC6492j implements InterfaceC5247k0 {

    /* JADX INFO: renamed from: V1 */
    public static final int[] f28343V1 = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};

    /* JADX INFO: renamed from: H */
    public int f28344H;

    /* JADX INFO: renamed from: L */
    public int f28345L;

    /* JADX INFO: renamed from: M */
    public int f28346M;

    /* JADX INFO: renamed from: Q */
    public int f28347Q;

    /* JADX INFO: renamed from: X */
    public int f28348X;

    /* JADX INFO: renamed from: Y */
    public final int[] f28349Y;

    /* JADX INFO: renamed from: Z */
    public int f28350Z;

    /* JADX INFO: renamed from: e */
    public int f28351e;

    /* JADX INFO: renamed from: f */
    public int f28352f;

    /* JADX INFO: renamed from: s */
    public int f28353s;

    public C6479c0() {
        this(EnumC5244j.ANY);
    }

    /* JADX INFO: renamed from: n */
    public static int m14400n(int i11, int i12, int i13) {
        return ((~i11) & i13) ^ (i12 & i11);
    }

    /* JADX INFO: renamed from: o */
    public static int m14401o(int i11, int i12, int i13) {
        return ((i11 ^ i12) & i13) | (i11 & i12);
    }

    /* JADX INFO: renamed from: p */
    public static int m14402p(int i11) {
        return ((i11 << 10) | (i11 >>> 22)) ^ (((i11 >>> 2) | (i11 << 30)) ^ ((i11 >>> 13) | (i11 << 19)));
    }

    /* JADX INFO: renamed from: q */
    public static int m14403q(int i11) {
        return ((i11 << 7) | (i11 >>> 25)) ^ (((i11 >>> 6) | (i11 << 26)) ^ ((i11 >>> 11) | (i11 << 21)));
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return AttestationUtils.PUBKEY_DIGEST_ALGORITHM;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        m14428j();
        AbstractC1064d.m2615C(this.f28351e, i11, bArr);
        AbstractC1064d.m2615C(this.f28352f, i11 + 4, bArr);
        AbstractC1064d.m2615C(this.f28353s, i11 + 8, bArr);
        AbstractC1064d.m2615C(this.f28344H, i11 + 12, bArr);
        AbstractC1064d.m2615C(this.f28345L, i11 + 16, bArr);
        AbstractC1064d.m2615C(this.f28346M, i11 + 20, bArr);
        AbstractC1064d.m2615C(this.f28347Q, i11 + 24, bArr);
        AbstractC1064d.m2615C(this.f28348X, i11 + 28, bArr);
        reset();
        return 32;
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6479c0(this);
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        m14404r((C6479c0) interfaceC1065e);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return 32;
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: k */
    public final void mo14389k() {
        int[] iArr;
        int i11 = 16;
        while (true) {
            iArr = this.f28349Y;
            if (i11 > 63) {
                break;
            }
            int i12 = iArr[i11 - 2];
            int i13 = ((i12 >>> 10) ^ (((i12 >>> 17) | (i12 << 15)) ^ ((i12 >>> 19) | (i12 << 13)))) + iArr[i11 - 7];
            int i14 = iArr[i11 - 15];
            iArr[i11] = i13 + ((i14 >>> 3) ^ (((i14 >>> 7) | (i14 << 25)) ^ ((i14 >>> 18) | (i14 << 14)))) + iArr[i11 - 16];
            i11++;
        }
        int iM14401o = this.f28351e;
        int iM14401o2 = this.f28352f;
        int iM14401o3 = this.f28353s;
        int iM14401o4 = this.f28344H;
        int i15 = this.f28345L;
        int i16 = this.f28346M;
        int i17 = this.f28347Q;
        int i18 = this.f28348X;
        int i19 = 0;
        for (int i21 = 0; i21 < 8; i21++) {
            int iM14400n = m14400n(i15, i16, i17) + m14403q(i15);
            int[] iArr2 = f28343V1;
            int i22 = iM14400n + iArr2[i19] + iArr[i19] + i18;
            int i23 = iM14401o4 + i22;
            int iM14401o5 = m14401o(iM14401o, iM14401o2, iM14401o3) + m14402p(iM14401o) + i22;
            int i24 = i19 + 1;
            int iM14400n2 = m14400n(i23, i15, i16) + m14403q(i23) + iArr2[i24] + iArr[i24] + i17;
            int i25 = iM14401o3 + iM14400n2;
            int iM14401o6 = m14401o(iM14401o5, iM14401o, iM14401o2) + m14402p(iM14401o5) + iM14400n2;
            int i26 = i19 + 2;
            int iM14400n3 = m14400n(i25, i23, i15) + m14403q(i25) + iArr2[i26] + iArr[i26] + i16;
            int i27 = iM14401o2 + iM14400n3;
            int iM14401o7 = m14401o(iM14401o6, iM14401o5, iM14401o) + m14402p(iM14401o6) + iM14400n3;
            int i28 = i19 + 3;
            int iM14400n4 = m14400n(i27, i25, i23) + m14403q(i27) + iArr2[i28] + iArr[i28] + i15;
            int i29 = iM14401o + iM14400n4;
            int iM14401o8 = m14401o(iM14401o7, iM14401o6, iM14401o5) + m14402p(iM14401o7) + iM14400n4;
            int i31 = i19 + 4;
            int iM14400n5 = m14400n(i29, i27, i25) + m14403q(i29) + iArr2[i31] + iArr[i31] + i23;
            i18 = iM14401o5 + iM14400n5;
            iM14401o4 = m14401o(iM14401o8, iM14401o7, iM14401o6) + m14402p(iM14401o8) + iM14400n5;
            int i32 = i19 + 5;
            int iM14400n6 = m14400n(i18, i29, i27) + m14403q(i18) + iArr2[i32] + iArr[i32] + i25;
            i17 = iM14401o6 + iM14400n6;
            iM14401o3 = m14401o(iM14401o4, iM14401o8, iM14401o7) + m14402p(iM14401o4) + iM14400n6;
            int i33 = i19 + 6;
            int iM14400n7 = m14400n(i17, i18, i29) + m14403q(i17) + iArr2[i33] + iArr[i33] + i27;
            i16 = iM14401o7 + iM14400n7;
            iM14401o2 = m14401o(iM14401o3, iM14401o4, iM14401o8) + m14402p(iM14401o3) + iM14400n7;
            int i34 = i19 + 7;
            int iM14400n8 = m14400n(i16, i17, i18) + m14403q(i16) + iArr2[i34] + iArr[i34] + i29;
            i15 = iM14401o8 + iM14400n8;
            iM14401o = m14401o(iM14401o2, iM14401o3, iM14401o4) + m14402p(iM14401o2) + iM14400n8;
            i19 += 8;
        }
        this.f28351e += iM14401o;
        this.f28352f += iM14401o2;
        this.f28353s += iM14401o3;
        this.f28344H += iM14401o4;
        this.f28345L += i15;
        this.f28346M += i16;
        this.f28347Q += i17;
        this.f28348X += i18;
        this.f28350Z = 0;
        for (int i35 = 0; i35 < 16; i35++) {
            iArr[i35] = 0;
        }
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: l */
    public final void mo14390l(long j11) {
        if (this.f28350Z > 14) {
            mo14389k();
        }
        int[] iArr = this.f28349Y;
        iArr[14] = (int) (j11 >>> 32);
        iArr[15] = (int) j11;
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: m */
    public final void mo14391m(int i11, byte[] bArr) {
        this.f28349Y[this.f28350Z] = AbstractC1064d.m2643d(i11, bArr);
        int i12 = this.f28350Z + 1;
        this.f28350Z = i12;
        if (i12 == 16) {
            mo14389k();
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m14404r(C6479c0 c6479c0) {
        m14427a(c6479c0);
        this.f28351e = c6479c0.f28351e;
        this.f28352f = c6479c0.f28352f;
        this.f28353s = c6479c0.f28353s;
        this.f28344H = c6479c0.f28344H;
        this.f28345L = c6479c0.f28345L;
        this.f28346M = c6479c0.f28346M;
        this.f28347Q = c6479c0.f28347Q;
        this.f28348X = c6479c0.f28348X;
        int[] iArr = c6479c0.f28349Y;
        System.arraycopy(iArr, 0, this.f28349Y, 0, iArr.length);
        this.f28350Z = c6479c0.f28350Z;
    }

    @Override // l00.AbstractC6492j, h00.InterfaceC5263v
    public final void reset() {
        super.reset();
        this.f28351e = 1779033703;
        this.f28352f = -1150833019;
        this.f28353s = 1013904242;
        this.f28344H = -1521486534;
        this.f28345L = 1359893119;
        this.f28346M = -1694144372;
        this.f28347Q = 528734635;
        this.f28348X = 1541459225;
        this.f28350Z = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f28349Y;
            if (i11 == iArr.length) {
                return;
            }
            iArr[i11] = 0;
            i11++;
        }
    }

    public C6479c0(EnumC5244j enumC5244j) {
        super(enumC5244j);
        this.f28349Y = new int[64];
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        reset();
    }

    public C6479c0(C6479c0 c6479c0) {
        super(c6479c0);
        this.f28349Y = new int[64];
        m14404r(c6479c0);
    }
}
