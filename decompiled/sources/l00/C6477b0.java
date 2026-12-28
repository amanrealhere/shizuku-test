package l00;

import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import h00.AbstractC5254o;
import h00.EnumC5244j;

/* JADX INFO: renamed from: l00.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6477b0 extends AbstractC6492j {

    /* JADX INFO: renamed from: V1 */
    public static final int[] f28314V1 = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};

    /* JADX INFO: renamed from: H */
    public int f28315H;

    /* JADX INFO: renamed from: L */
    public int f28316L;

    /* JADX INFO: renamed from: M */
    public int f28317M;

    /* JADX INFO: renamed from: Q */
    public int f28318Q;

    /* JADX INFO: renamed from: X */
    public int f28319X;

    /* JADX INFO: renamed from: Y */
    public final int[] f28320Y;

    /* JADX INFO: renamed from: Z */
    public int f28321Z;

    /* JADX INFO: renamed from: e */
    public int f28322e;

    /* JADX INFO: renamed from: f */
    public int f28323f;

    /* JADX INFO: renamed from: s */
    public int f28324s;

    public C6477b0() {
        this(EnumC5244j.ANY);
    }

    /* JADX INFO: renamed from: n */
    public static int m14385n(int i11, int i12, int i13) {
        return ((~i11) & i13) ^ (i12 & i11);
    }

    /* JADX INFO: renamed from: o */
    public static int m14386o(int i11, int i12, int i13) {
        return ((i11 & i13) ^ (i11 & i12)) ^ (i12 & i13);
    }

    /* JADX INFO: renamed from: p */
    public static int m14387p(int i11) {
        return ((i11 << 10) | (i11 >>> 22)) ^ (((i11 >>> 2) | (i11 << 30)) ^ ((i11 >>> 13) | (i11 << 19)));
    }

    /* JADX INFO: renamed from: q */
    public static int m14388q(int i11) {
        return ((i11 << 7) | (i11 >>> 25)) ^ (((i11 >>> 6) | (i11 << 26)) ^ ((i11 >>> 11) | (i11 << 21)));
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "SHA-224";
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        m14428j();
        AbstractC1064d.m2615C(this.f28322e, i11, bArr);
        AbstractC1064d.m2615C(this.f28323f, i11 + 4, bArr);
        AbstractC1064d.m2615C(this.f28324s, i11 + 8, bArr);
        AbstractC1064d.m2615C(this.f28315H, i11 + 12, bArr);
        AbstractC1064d.m2615C(this.f28316L, i11 + 16, bArr);
        AbstractC1064d.m2615C(this.f28317M, i11 + 20, bArr);
        AbstractC1064d.m2615C(this.f28318Q, i11 + 24, bArr);
        reset();
        return 28;
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6477b0(this);
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        m14392r((C6477b0) interfaceC1065e);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return 28;
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: k */
    public final void mo14389k() {
        int[] iArr;
        int i11 = 16;
        while (true) {
            iArr = this.f28320Y;
            if (i11 > 63) {
                break;
            }
            int i12 = iArr[i11 - 2];
            int i13 = ((i12 >>> 10) ^ (((i12 >>> 17) | (i12 << 15)) ^ ((i12 >>> 19) | (i12 << 13)))) + iArr[i11 - 7];
            int i14 = iArr[i11 - 15];
            iArr[i11] = i13 + ((i14 >>> 3) ^ (((i14 >>> 7) | (i14 << 25)) ^ ((i14 >>> 18) | (i14 << 14)))) + iArr[i11 - 16];
            i11++;
        }
        int iM14386o = this.f28322e;
        int iM14386o2 = this.f28323f;
        int iM14386o3 = this.f28324s;
        int iM14386o4 = this.f28315H;
        int i15 = this.f28316L;
        int i16 = this.f28317M;
        int i17 = this.f28318Q;
        int i18 = this.f28319X;
        int i19 = 0;
        for (int i21 = 0; i21 < 8; i21++) {
            int iM14385n = m14385n(i15, i16, i17) + m14388q(i15);
            int[] iArr2 = f28314V1;
            int i22 = iM14385n + iArr2[i19] + iArr[i19] + i18;
            int i23 = iM14386o4 + i22;
            int iM14386o5 = m14386o(iM14386o, iM14386o2, iM14386o3) + m14387p(iM14386o) + i22;
            int i24 = i19 + 1;
            int iM14385n2 = m14385n(i23, i15, i16) + m14388q(i23) + iArr2[i24] + iArr[i24] + i17;
            int i25 = iM14386o3 + iM14385n2;
            int iM14386o6 = m14386o(iM14386o5, iM14386o, iM14386o2) + m14387p(iM14386o5) + iM14385n2;
            int i26 = i19 + 2;
            int iM14385n3 = m14385n(i25, i23, i15) + m14388q(i25) + iArr2[i26] + iArr[i26] + i16;
            int i27 = iM14386o2 + iM14385n3;
            int iM14386o7 = m14386o(iM14386o6, iM14386o5, iM14386o) + m14387p(iM14386o6) + iM14385n3;
            int i28 = i19 + 3;
            int iM14385n4 = m14385n(i27, i25, i23) + m14388q(i27) + iArr2[i28] + iArr[i28] + i15;
            int i29 = iM14386o + iM14385n4;
            int iM14386o8 = m14386o(iM14386o7, iM14386o6, iM14386o5) + m14387p(iM14386o7) + iM14385n4;
            int i31 = i19 + 4;
            int iM14385n5 = m14385n(i29, i27, i25) + m14388q(i29) + iArr2[i31] + iArr[i31] + i23;
            i18 = iM14386o5 + iM14385n5;
            iM14386o4 = m14386o(iM14386o8, iM14386o7, iM14386o6) + m14387p(iM14386o8) + iM14385n5;
            int i32 = i19 + 5;
            int iM14385n6 = m14385n(i18, i29, i27) + m14388q(i18) + iArr2[i32] + iArr[i32] + i25;
            i17 = iM14386o6 + iM14385n6;
            iM14386o3 = m14386o(iM14386o4, iM14386o8, iM14386o7) + m14387p(iM14386o4) + iM14385n6;
            int i33 = i19 + 6;
            int iM14385n7 = m14385n(i17, i18, i29) + m14388q(i17) + iArr2[i33] + iArr[i33] + i27;
            i16 = iM14386o7 + iM14385n7;
            iM14386o2 = m14386o(iM14386o3, iM14386o4, iM14386o8) + m14387p(iM14386o3) + iM14385n7;
            int i34 = i19 + 7;
            int iM14385n8 = m14385n(i16, i17, i18) + m14388q(i16) + iArr2[i34] + iArr[i34] + i29;
            i15 = iM14386o8 + iM14385n8;
            iM14386o = m14386o(iM14386o2, iM14386o3, iM14386o4) + m14387p(iM14386o2) + iM14385n8;
            i19 += 8;
        }
        this.f28322e += iM14386o;
        this.f28323f += iM14386o2;
        this.f28324s += iM14386o3;
        this.f28315H += iM14386o4;
        this.f28316L += i15;
        this.f28317M += i16;
        this.f28318Q += i17;
        this.f28319X += i18;
        this.f28321Z = 0;
        for (int i35 = 0; i35 < 16; i35++) {
            iArr[i35] = 0;
        }
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: l */
    public final void mo14390l(long j11) {
        if (this.f28321Z > 14) {
            mo14389k();
        }
        int[] iArr = this.f28320Y;
        iArr[14] = (int) (j11 >>> 32);
        iArr[15] = (int) j11;
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: m */
    public final void mo14391m(int i11, byte[] bArr) {
        this.f28320Y[this.f28321Z] = AbstractC1064d.m2643d(i11, bArr);
        int i12 = this.f28321Z + 1;
        this.f28321Z = i12;
        if (i12 == 16) {
            mo14389k();
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m14392r(C6477b0 c6477b0) {
        m14427a(c6477b0);
        this.f28322e = c6477b0.f28322e;
        this.f28323f = c6477b0.f28323f;
        this.f28324s = c6477b0.f28324s;
        this.f28315H = c6477b0.f28315H;
        this.f28316L = c6477b0.f28316L;
        this.f28317M = c6477b0.f28317M;
        this.f28318Q = c6477b0.f28318Q;
        this.f28319X = c6477b0.f28319X;
        int[] iArr = c6477b0.f28320Y;
        System.arraycopy(iArr, 0, this.f28320Y, 0, iArr.length);
        this.f28321Z = c6477b0.f28321Z;
    }

    @Override // l00.AbstractC6492j, h00.InterfaceC5263v
    public final void reset() {
        super.reset();
        this.f28322e = -1056596264;
        this.f28323f = 914150663;
        this.f28324s = 812702999;
        this.f28315H = -150054599;
        this.f28316L = -4191439;
        this.f28317M = 1750603025;
        this.f28318Q = 1694076839;
        this.f28319X = -1090891868;
        this.f28321Z = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f28320Y;
            if (i11 == iArr.length) {
                return;
            }
            iArr[i11] = 0;
            i11++;
        }
    }

    public C6477b0(EnumC5244j enumC5244j) {
        super(enumC5244j);
        this.f28320Y = new int[64];
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        reset();
    }

    public C6477b0(C6477b0 c6477b0) {
        super(c6477b0);
        this.f28320Y = new int[64];
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        m14392r(c6477b0);
    }
}
