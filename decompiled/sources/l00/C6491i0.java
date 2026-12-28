package l00;

import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import h00.AbstractC5254o;
import h00.EnumC5244j;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: l00.i0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6491i0 extends AbstractC6492j {

    /* JADX INFO: renamed from: L */
    public static final int[] f28424L = new int[64];

    /* JADX INFO: renamed from: H */
    public final int[] f28425H;

    /* JADX INFO: renamed from: e */
    public final int[] f28426e;

    /* JADX INFO: renamed from: f */
    public final int[] f28427f;

    /* JADX INFO: renamed from: s */
    public int f28428s;

    static {
        int i11;
        int i12 = 0;
        while (true) {
            if (i12 >= 16) {
                break;
            }
            f28424L[i12] = (2043430169 >>> (32 - i12)) | (2043430169 << i12);
            i12++;
        }
        for (i11 = 16; i11 < 64; i11++) {
            int i13 = i11 % 32;
            f28424L[i11] = (2055708042 >>> (32 - i13)) | (2055708042 << i13);
        }
    }

    public C6491i0() {
        this(EnumC5244j.ANY);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "SM3";
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        m14428j();
        int i12 = 0;
        while (true) {
            int[] iArr = this.f28426e;
            if (i12 >= iArr.length) {
                reset();
                return 32;
            }
            AbstractC1064d.m2615C(iArr[i12], i11, bArr);
            i11 += 4;
            i12++;
        }
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6491i0(this);
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        C6491i0 c6491i0 = (C6491i0) interfaceC1065e;
        m14427a(c6491i0);
        int[] iArr = c6491i0.f28426e;
        int[] iArr2 = this.f28426e;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
        int[] iArr3 = c6491i0.f28427f;
        int[] iArr4 = this.f28427f;
        System.arraycopy(iArr3, 0, iArr4, 0, iArr4.length);
        this.f28428s = c6491i0.f28428s;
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
        int i11;
        int[] iArr2;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            iArr = this.f28425H;
            i11 = 16;
            if (i13 >= 16) {
                break;
            }
            iArr[i13] = this.f28427f[i13];
            i13++;
        }
        for (int i14 = 16; i14 < 68; i14++) {
            int i15 = iArr[i14 - 3];
            int i16 = iArr[i14 - 13];
            int i17 = ((i15 >>> 17) | (i15 << 15)) ^ (iArr[i14 - 16] ^ iArr[i14 - 9]);
            iArr[i14] = (((i17 ^ ((i17 << 15) | (i17 >>> 17))) ^ ((i17 << 23) | (i17 >>> 9))) ^ ((i16 >>> 25) | (i16 << 7))) ^ iArr[i14 - 6];
        }
        int[] iArr3 = this.f28426e;
        int i18 = iArr3[0];
        int i19 = iArr3[1];
        int i21 = iArr3[2];
        char c11 = 3;
        int i22 = iArr3[3];
        char c12 = 4;
        int i23 = iArr3[4];
        char c13 = 5;
        int i24 = iArr3[5];
        int i25 = iArr3[6];
        int i26 = iArr3[7];
        int i27 = 0;
        while (true) {
            iArr2 = f28424L;
            if (i27 >= i11) {
                break;
            }
            int i28 = (i18 << 12) | (i18 >>> 20);
            int i29 = i28 + i23 + iArr2[i27];
            int i31 = (i29 << 7) | (i29 >>> 25);
            char c14 = c11;
            int i32 = i31 ^ i28;
            char c15 = c12;
            int i33 = iArr[i27];
            int i34 = i12;
            int iM19460z = AbstractC10177l0.m19460z((i18 ^ i19) ^ i21, i22, i32, i33 ^ iArr[i27 + 4]);
            int iM19460z2 = AbstractC10177l0.m19460z((i23 ^ i24) ^ i25, i26, i31, i33);
            int i35 = (i19 << 9) | (i19 >>> 23);
            int i36 = (i24 << 19) | (i24 >>> 13);
            int i37 = (iM19460z2 ^ ((iM19460z2 << 9) | (iM19460z2 >>> 23))) ^ ((iM19460z2 << 17) | (iM19460z2 >>> 15));
            i27++;
            i22 = i21;
            i24 = i23;
            c12 = c15;
            c11 = c14;
            c13 = c13;
            i23 = i37;
            i21 = i35;
            i26 = i25;
            i11 = 16;
            i25 = i36;
            i19 = i18;
            i18 = iM19460z;
            i12 = i34;
        }
        int i38 = i12;
        char c16 = c11;
        char c17 = c12;
        char c18 = c13;
        int i39 = 16;
        while (i39 < 64) {
            int i41 = (i18 << 12) | (i18 >>> 20);
            int i42 = i41 + i23 + iArr2[i39];
            int i43 = (i42 >>> 25) | (i42 << 7);
            int i44 = iArr[i39];
            int iM19460z3 = AbstractC10177l0.m19460z(((i19 | i21) & i18) | (i19 & i21), i22, i41 ^ i43, iArr[i39 + 4] ^ i44);
            int iM19460z4 = AbstractC10177l0.m19460z((i23 & i24) | ((~i23) & i25), i26, i43, i44);
            int i45 = (i24 << 19) | (i24 >>> 13);
            int i46 = (iM19460z4 ^ ((iM19460z4 << 9) | (iM19460z4 >>> 23))) ^ ((iM19460z4 << 17) | (iM19460z4 >>> 15));
            i39++;
            i22 = i21;
            i24 = i23;
            i23 = i46;
            i21 = (i19 >>> 23) | (i19 << 9);
            i26 = i25;
            i19 = i18;
            i25 = i45;
            i18 = iM19460z3;
        }
        iArr3[i38] = iArr3[i38] ^ i18;
        iArr3[1] = iArr3[1] ^ i19;
        iArr3[2] = iArr3[2] ^ i21;
        iArr3[c16] = iArr3[c16] ^ i22;
        iArr3[c17] = iArr3[c17] ^ i23;
        iArr3[c18] = iArr3[c18] ^ i24;
        iArr3[6] = iArr3[6] ^ i25;
        iArr3[7] = iArr3[7] ^ i26;
        this.f28428s = i38;
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: l */
    public final void mo14390l(long j11) {
        int i11 = this.f28428s;
        int[] iArr = this.f28427f;
        if (i11 > 14) {
            iArr[i11] = 0;
            this.f28428s = i11 + 1;
            mo14389k();
        }
        while (true) {
            int i12 = this.f28428s;
            if (i12 >= 14) {
                int i13 = i12 + 1;
                this.f28428s = i13;
                iArr[i12] = (int) (j11 >>> 32);
                this.f28428s = i12 + 2;
                iArr[i13] = (int) j11;
                return;
            }
            iArr[i12] = 0;
            this.f28428s = i12 + 1;
        }
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: m */
    public final void mo14391m(int i11, byte[] bArr) {
        int i12 = this.f28428s;
        this.f28428s = i12 + 1;
        this.f28427f[i12] = AbstractC1064d.m2643d(i11, bArr);
        if (this.f28428s >= 16) {
            mo14389k();
        }
    }

    @Override // l00.AbstractC6492j, h00.InterfaceC5263v
    public final void reset() {
        super.reset();
        int[] iArr = this.f28426e;
        iArr[0] = 1937774191;
        iArr[1] = 1226093241;
        iArr[2] = 388252375;
        iArr[3] = -628488704;
        iArr[4] = -1452330820;
        iArr[5] = 372324522;
        iArr[6] = -477237683;
        iArr[7] = -1325724082;
        this.f28428s = 0;
    }

    public C6491i0(EnumC5244j enumC5244j) {
        super(enumC5244j);
        this.f28426e = new int[8];
        this.f28427f = new int[16];
        this.f28425H = new int[68];
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        reset();
    }

    public C6491i0(C6491i0 c6491i0) {
        super(c6491i0);
        int[] iArr = new int[8];
        this.f28426e = iArr;
        int[] iArr2 = new int[16];
        this.f28427f = iArr2;
        this.f28425H = new int[68];
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        System.arraycopy(c6491i0.f28426e, 0, iArr, 0, iArr.length);
        System.arraycopy(c6491i0.f28427f, 0, iArr2, 0, iArr2.length);
        this.f28428s = c6491i0.f28428s;
    }
}
