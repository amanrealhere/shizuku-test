package l00;

import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import h00.AbstractC5254o;
import h00.EnumC5244j;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: l00.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C6507r extends AbstractC6492j {

    /* JADX INFO: renamed from: H */
    public int f28528H;

    /* JADX INFO: renamed from: L */
    public final int[] f28529L;

    /* JADX INFO: renamed from: M */
    public int f28530M;

    /* JADX INFO: renamed from: e */
    public int f28531e;

    /* JADX INFO: renamed from: f */
    public int f28532f;

    /* JADX INFO: renamed from: s */
    public int f28533s;

    public C6507r() {
        super(EnumC5244j.ANY);
        this.f28529L = new int[16];
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        reset();
    }

    /* JADX INFO: renamed from: n */
    public static int m14472n(int i11, int i12, int i13) {
        return ((~i11) & i13) | (i12 & i11);
    }

    /* JADX INFO: renamed from: o */
    public static int m14473o(int i11, int i12, int i13) {
        return (i11 & i13) | (i12 & (~i13));
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "MD5";
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        m14428j();
        AbstractC1064d.m2618F(this.f28531e, i11, bArr);
        AbstractC1064d.m2618F(this.f28532f, i11 + 4, bArr);
        AbstractC1064d.m2618F(this.f28533s, i11 + 8, bArr);
        AbstractC1064d.m2618F(this.f28528H, i11 + 12, bArr);
        reset();
        return 16;
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6507r(this);
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        m14474p((C6507r) interfaceC1065e);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return 16;
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: k */
    public final void mo14389k() {
        int i11 = this.f28531e;
        int i12 = this.f28532f;
        int i13 = this.f28533s;
        int i14 = this.f28528H;
        int iM14472n = m14472n(i12, i13, i14) + i11;
        int[] iArr = this.f28529L;
        int iM14158b = AbstractC6317a.m14158b(iM14472n, iArr[0], -680876936, 7, i12);
        int iM14158b2 = AbstractC6317a.m14158b(m14472n(iM14158b, i12, i13) + i14, iArr[1], -389564586, 12, iM14158b);
        int iM14158b3 = AbstractC6317a.m14158b(m14472n(iM14158b2, iM14158b, i12) + i13, iArr[2], 606105819, 17, iM14158b2);
        int iM14158b4 = AbstractC6317a.m14158b(m14472n(iM14158b3, iM14158b2, iM14158b) + i12, iArr[3], -1044525330, 22, iM14158b3);
        int iM14158b5 = AbstractC6317a.m14158b(m14472n(iM14158b4, iM14158b3, iM14158b2) + iM14158b, iArr[4], -176418897, 7, iM14158b4);
        int iM14158b6 = AbstractC6317a.m14158b(m14472n(iM14158b5, iM14158b4, iM14158b3) + iM14158b2, iArr[5], 1200080426, 12, iM14158b5);
        int iM14158b7 = AbstractC6317a.m14158b(m14472n(iM14158b6, iM14158b5, iM14158b4) + iM14158b3, iArr[6], -1473231341, 17, iM14158b6);
        int iM14158b8 = AbstractC6317a.m14158b(m14472n(iM14158b7, iM14158b6, iM14158b5) + iM14158b4, iArr[7], -45705983, 22, iM14158b7);
        int iM14158b9 = AbstractC6317a.m14158b(m14472n(iM14158b8, iM14158b7, iM14158b6) + iM14158b5, iArr[8], 1770035416, 7, iM14158b8);
        int iM14158b10 = AbstractC6317a.m14158b(m14472n(iM14158b9, iM14158b8, iM14158b7) + iM14158b6, iArr[9], -1958414417, 12, iM14158b9);
        int iM14158b11 = AbstractC6317a.m14158b(m14472n(iM14158b10, iM14158b9, iM14158b8) + iM14158b7, iArr[10], -42063, 17, iM14158b10);
        int iM14158b12 = AbstractC6317a.m14158b(m14472n(iM14158b11, iM14158b10, iM14158b9) + iM14158b8, iArr[11], -1990404162, 22, iM14158b11);
        int iM14158b13 = AbstractC6317a.m14158b(m14472n(iM14158b12, iM14158b11, iM14158b10) + iM14158b9, iArr[12], 1804603682, 7, iM14158b12);
        int iM14158b14 = AbstractC6317a.m14158b(m14472n(iM14158b13, iM14158b12, iM14158b11) + iM14158b10, iArr[13], -40341101, 12, iM14158b13);
        int iM14158b15 = AbstractC6317a.m14158b(m14472n(iM14158b14, iM14158b13, iM14158b12) + iM14158b11, iArr[14], -1502002290, 17, iM14158b14);
        int iM14158b16 = AbstractC6317a.m14158b(m14472n(iM14158b15, iM14158b14, iM14158b13) + iM14158b12, iArr[15], 1236535329, 22, iM14158b15);
        int iM14158b17 = AbstractC6317a.m14158b(m14473o(iM14158b16, iM14158b15, iM14158b14) + iM14158b13, iArr[1], -165796510, 5, iM14158b16);
        int iM14158b18 = AbstractC6317a.m14158b(m14473o(iM14158b17, iM14158b16, iM14158b15) + iM14158b14, iArr[6], -1069501632, 9, iM14158b17);
        int iM14158b19 = AbstractC6317a.m14158b(m14473o(iM14158b18, iM14158b17, iM14158b16) + iM14158b15, iArr[11], 643717713, 14, iM14158b18);
        int iM14158b20 = AbstractC6317a.m14158b(m14473o(iM14158b19, iM14158b18, iM14158b17) + iM14158b16, iArr[0], -373897302, 20, iM14158b19);
        int iM14158b21 = AbstractC6317a.m14158b(m14473o(iM14158b20, iM14158b19, iM14158b18) + iM14158b17, iArr[5], -701558691, 5, iM14158b20);
        int iM14158b22 = AbstractC6317a.m14158b(m14473o(iM14158b21, iM14158b20, iM14158b19) + iM14158b18, iArr[10], 38016083, 9, iM14158b21);
        int iM14158b23 = AbstractC6317a.m14158b(m14473o(iM14158b22, iM14158b21, iM14158b20) + iM14158b19, iArr[15], -660478335, 14, iM14158b22);
        int iM14158b24 = AbstractC6317a.m14158b(m14473o(iM14158b23, iM14158b22, iM14158b21) + iM14158b20, iArr[4], -405537848, 20, iM14158b23);
        int iM14158b25 = AbstractC6317a.m14158b(m14473o(iM14158b24, iM14158b23, iM14158b22) + iM14158b21, iArr[9], 568446438, 5, iM14158b24);
        int iM14158b26 = AbstractC6317a.m14158b(m14473o(iM14158b25, iM14158b24, iM14158b23) + iM14158b22, iArr[14], -1019803690, 9, iM14158b25);
        int iM14158b27 = AbstractC6317a.m14158b(m14473o(iM14158b26, iM14158b25, iM14158b24) + iM14158b23, iArr[3], -187363961, 14, iM14158b26);
        int iM14158b28 = AbstractC6317a.m14158b(m14473o(iM14158b27, iM14158b26, iM14158b25) + iM14158b24, iArr[8], 1163531501, 20, iM14158b27);
        int iM14158b29 = AbstractC6317a.m14158b(m14473o(iM14158b28, iM14158b27, iM14158b26) + iM14158b25, iArr[13], -1444681467, 5, iM14158b28);
        int iM14158b30 = AbstractC6317a.m14158b(m14473o(iM14158b29, iM14158b28, iM14158b27) + iM14158b26, iArr[2], -51403784, 9, iM14158b29);
        int iM14158b31 = AbstractC6317a.m14158b(m14473o(iM14158b30, iM14158b29, iM14158b28) + iM14158b27, iArr[7], 1735328473, 14, iM14158b30);
        int iM14158b32 = AbstractC6317a.m14158b(m14473o(iM14158b31, iM14158b30, iM14158b29) + iM14158b28, iArr[12], -1926607734, 20, iM14158b31);
        int iM14158b33 = AbstractC6317a.m14158b(iM14158b29 + ((iM14158b32 ^ iM14158b31) ^ iM14158b30), iArr[5], -378558, 4, iM14158b32);
        int iM14158b34 = AbstractC6317a.m14158b(iM14158b30 + ((iM14158b33 ^ iM14158b32) ^ iM14158b31), iArr[8], -2022574463, 11, iM14158b33);
        int iM14158b35 = AbstractC6317a.m14158b(iM14158b31 + ((iM14158b34 ^ iM14158b33) ^ iM14158b32), iArr[11], 1839030562, 16, iM14158b34);
        int iM14158b36 = AbstractC6317a.m14158b(iM14158b32 + ((iM14158b35 ^ iM14158b34) ^ iM14158b33), iArr[14], -35309556, 23, iM14158b35);
        int iM14158b37 = AbstractC6317a.m14158b(iM14158b33 + ((iM14158b36 ^ iM14158b35) ^ iM14158b34), iArr[1], -1530992060, 4, iM14158b36);
        int iM14158b38 = AbstractC6317a.m14158b(iM14158b34 + ((iM14158b37 ^ iM14158b36) ^ iM14158b35), iArr[4], 1272893353, 11, iM14158b37);
        int iM14158b39 = AbstractC6317a.m14158b(iM14158b35 + ((iM14158b38 ^ iM14158b37) ^ iM14158b36), iArr[7], -155497632, 16, iM14158b38);
        int iM14158b40 = AbstractC6317a.m14158b(iM14158b36 + ((iM14158b39 ^ iM14158b38) ^ iM14158b37), iArr[10], -1094730640, 23, iM14158b39);
        int iM14158b41 = AbstractC6317a.m14158b(iM14158b37 + ((iM14158b40 ^ iM14158b39) ^ iM14158b38), iArr[13], 681279174, 4, iM14158b40);
        int iM14158b42 = AbstractC6317a.m14158b(iM14158b38 + ((iM14158b41 ^ iM14158b40) ^ iM14158b39), iArr[0], -358537222, 11, iM14158b41);
        int iM14158b43 = AbstractC6317a.m14158b(iM14158b39 + ((iM14158b42 ^ iM14158b41) ^ iM14158b40), iArr[3], -722521979, 16, iM14158b42);
        int iM14158b44 = AbstractC6317a.m14158b(iM14158b40 + ((iM14158b43 ^ iM14158b42) ^ iM14158b41), iArr[6], 76029189, 23, iM14158b43);
        int iM14158b45 = AbstractC6317a.m14158b(iM14158b41 + ((iM14158b44 ^ iM14158b43) ^ iM14158b42), iArr[9], -640364487, 4, iM14158b44);
        int iM14158b46 = AbstractC6317a.m14158b(iM14158b42 + ((iM14158b45 ^ iM14158b44) ^ iM14158b43), iArr[12], -421815835, 11, iM14158b45);
        int iM14158b47 = AbstractC6317a.m14158b(iM14158b43 + ((iM14158b46 ^ iM14158b45) ^ iM14158b44), iArr[15], 530742520, 16, iM14158b46);
        int iM14158b48 = AbstractC6317a.m14158b(iM14158b44 + ((iM14158b47 ^ iM14158b46) ^ iM14158b45), iArr[2], -995338651, 23, iM14158b47);
        int iM14158b49 = AbstractC6317a.m14158b(iM14158b45 + (((~iM14158b46) | iM14158b48) ^ iM14158b47), iArr[0], -198630844, 6, iM14158b48);
        int iM14158b50 = AbstractC6317a.m14158b(iM14158b46 + (((~iM14158b47) | iM14158b49) ^ iM14158b48), iArr[7], 1126891415, 10, iM14158b49);
        int iM14158b51 = AbstractC6317a.m14158b(iM14158b47 + (((~iM14158b48) | iM14158b50) ^ iM14158b49), iArr[14], -1416354905, 15, iM14158b50);
        int iM14158b52 = AbstractC6317a.m14158b(iM14158b48 + (((~iM14158b49) | iM14158b51) ^ iM14158b50), iArr[5], -57434055, 21, iM14158b51);
        int iM14158b53 = AbstractC6317a.m14158b(iM14158b49 + (((~iM14158b50) | iM14158b52) ^ iM14158b51), iArr[12], 1700485571, 6, iM14158b52);
        int iM14158b54 = AbstractC6317a.m14158b(iM14158b50 + (((~iM14158b51) | iM14158b53) ^ iM14158b52), iArr[3], -1894986606, 10, iM14158b53);
        int iM14158b55 = AbstractC6317a.m14158b(iM14158b51 + (((~iM14158b52) | iM14158b54) ^ iM14158b53), iArr[10], -1051523, 15, iM14158b54);
        int iM14158b56 = AbstractC6317a.m14158b(iM14158b52 + (((~iM14158b53) | iM14158b55) ^ iM14158b54), iArr[1], -2054922799, 21, iM14158b55);
        int iM14158b57 = AbstractC6317a.m14158b(iM14158b53 + (((~iM14158b54) | iM14158b56) ^ iM14158b55), iArr[8], 1873313359, 6, iM14158b56);
        int iM14158b58 = AbstractC6317a.m14158b(iM14158b54 + (((~iM14158b55) | iM14158b57) ^ iM14158b56), iArr[15], -30611744, 10, iM14158b57);
        int iM14158b59 = AbstractC6317a.m14158b(iM14158b55 + (((~iM14158b56) | iM14158b58) ^ iM14158b57), iArr[6], -1560198380, 15, iM14158b58);
        int iM14158b60 = AbstractC6317a.m14158b(iM14158b56 + (((~iM14158b57) | iM14158b59) ^ iM14158b58), iArr[13], 1309151649, 21, iM14158b59);
        int iM14158b61 = AbstractC6317a.m14158b(iM14158b57 + (((~iM14158b58) | iM14158b60) ^ iM14158b59), iArr[4], -145523070, 6, iM14158b60);
        int iM14158b62 = AbstractC6317a.m14158b(iM14158b58 + (((~iM14158b59) | iM14158b61) ^ iM14158b60), iArr[11], -1120210379, 10, iM14158b61);
        int iM14158b63 = AbstractC6317a.m14158b(iM14158b59 + (((~iM14158b60) | iM14158b62) ^ iM14158b61), iArr[2], 718787259, 15, iM14158b62);
        int iM14158b64 = AbstractC6317a.m14158b(iM14158b60 + (((~iM14158b61) | iM14158b63) ^ iM14158b62), iArr[9], -343485551, 21, iM14158b63);
        this.f28531e += iM14158b61;
        this.f28532f += iM14158b64;
        this.f28533s += iM14158b63;
        this.f28528H += iM14158b62;
        this.f28530M = 0;
        for (int i15 = 0; i15 != iArr.length; i15++) {
            iArr[i15] = 0;
        }
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: l */
    public final void mo14390l(long j11) {
        if (this.f28530M > 14) {
            mo14389k();
        }
        int[] iArr = this.f28529L;
        iArr[14] = (int) j11;
        iArr[15] = (int) (j11 >>> 32);
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: m */
    public final void mo14391m(int i11, byte[] bArr) {
        int i12 = this.f28530M;
        this.f28530M = i12 + 1;
        this.f28529L[i12] = AbstractC1064d.m2621I(i11, bArr);
        if (this.f28530M == 16) {
            mo14389k();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m14474p(C6507r c6507r) {
        m14427a(c6507r);
        this.f28531e = c6507r.f28531e;
        this.f28532f = c6507r.f28532f;
        this.f28533s = c6507r.f28533s;
        this.f28528H = c6507r.f28528H;
        int[] iArr = c6507r.f28529L;
        System.arraycopy(iArr, 0, this.f28529L, 0, iArr.length);
        this.f28530M = c6507r.f28530M;
    }

    @Override // l00.AbstractC6492j, h00.InterfaceC5263v
    public final void reset() {
        super.reset();
        this.f28531e = 1732584193;
        this.f28532f = -271733879;
        this.f28533s = -1732584194;
        this.f28528H = 271733878;
        this.f28530M = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f28529L;
            if (i11 == iArr.length) {
                return;
            }
            iArr[i11] = 0;
            i11++;
        }
    }

    public C6507r(C6507r c6507r) {
        super(c6507r);
        this.f28529L = new int[16];
        m14474p(c6507r);
    }
}
