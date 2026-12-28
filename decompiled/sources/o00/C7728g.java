package o00;

/* JADX INFO: renamed from: o00.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C7728g extends C7726f {

    /* JADX INFO: renamed from: l2 */
    public final int[] f32315l2;

    /* JADX INFO: renamed from: m2 */
    public final int[] f32316m2;

    /* JADX INFO: renamed from: n2 */
    public final int[] f32317n2;

    /* JADX INFO: renamed from: o2 */
    public final int[] f32318o2;

    /* JADX INFO: renamed from: p2 */
    public final int[] f32319p2;

    public C7728g() {
        super(0);
        this.f32315l2 = new int[48];
        this.f32316m2 = new int[48];
        this.f32317n2 = new int[192];
        this.f32318o2 = new int[192];
        this.f32319p2 = new int[8];
    }

    @Override // o00.C7726f, h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        return "CAST6";
    }

    @Override // o00.C7726f
    /* JADX INFO: renamed from: o */
    public final int mo16325o(byte[] bArr, byte[] bArr2, int i11, int i12) {
        int i13;
        int[] iArr;
        int[] iArr2;
        int iM16310e = C7726f.m16310e(i11, bArr);
        int iM16310e2 = C7726f.m16310e(i11 + 4, bArr);
        int iM16310e3 = C7726f.m16310e(i11 + 8, bArr);
        int iM16310e4 = C7726f.m16310e(i11 + 12, bArr);
        int i14 = 0;
        while (true) {
            iArr = this.f32315l2;
            iArr2 = this.f32316m2;
            if (i14 >= 6) {
                break;
            }
            int i15 = (11 - i14) * 4;
            iM16310e3 ^= C7726f.m16311f(iM16310e4, iArr2[i15], iArr[i15]);
            int i16 = i15 + 1;
            iM16310e2 ^= C7726f.m16312g(iM16310e3, iArr2[i16], iArr[i16]);
            int i17 = i15 + 2;
            iM16310e ^= C7726f.m16313h(iM16310e2, iArr2[i17], iArr[i17]);
            int i18 = i15 + 3;
            iM16310e4 ^= C7726f.m16311f(iM16310e, iArr2[i18], iArr[i18]);
            i14++;
        }
        for (i13 = 6; i13 < 12; i13++) {
            int i19 = (11 - i13) * 4;
            int i21 = i19 + 3;
            iM16310e4 ^= C7726f.m16311f(iM16310e, iArr2[i21], iArr[i21]);
            int i22 = i19 + 2;
            iM16310e ^= C7726f.m16313h(iM16310e2, iArr2[i22], iArr[i22]);
            int i23 = i19 + 1;
            iM16310e2 ^= C7726f.m16312g(iM16310e3, iArr2[i23], iArr[i23]);
            iM16310e3 ^= C7726f.m16311f(iM16310e4, iArr2[i19], iArr[i19]);
        }
        int[] iArr3 = {iM16310e, iM16310e2, iM16310e3, iM16310e4};
        C7726f.m16308c(iArr3[0], i12, bArr2);
        C7726f.m16308c(iArr3[1], i12 + 4, bArr2);
        C7726f.m16308c(iArr3[2], i12 + 8, bArr2);
        C7726f.m16308c(iArr3[3], i12 + 12, bArr2);
        return 16;
    }

    @Override // o00.C7726f, h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return 16;
    }

    @Override // o00.C7726f
    /* JADX INFO: renamed from: r */
    public final int mo16326r(byte[] bArr, byte[] bArr2, int i11, int i12) {
        int i13;
        int[] iArr;
        int[] iArr2;
        int iM16310e = C7726f.m16310e(i11, bArr);
        int iM16310e2 = C7726f.m16310e(i11 + 4, bArr);
        int iM16310e3 = C7726f.m16310e(i11 + 8, bArr);
        int iM16310e4 = C7726f.m16310e(i11 + 12, bArr);
        int i14 = 0;
        while (true) {
            iArr = this.f32315l2;
            iArr2 = this.f32316m2;
            if (i14 >= 6) {
                break;
            }
            int i15 = i14 * 4;
            iM16310e3 ^= C7726f.m16311f(iM16310e4, iArr2[i15], iArr[i15]);
            int i16 = i15 + 1;
            iM16310e2 ^= C7726f.m16312g(iM16310e3, iArr2[i16], iArr[i16]);
            int i17 = i15 + 2;
            iM16310e ^= C7726f.m16313h(iM16310e2, iArr2[i17], iArr[i17]);
            int i18 = i15 + 3;
            iM16310e4 ^= C7726f.m16311f(iM16310e, iArr2[i18], iArr[i18]);
            i14++;
        }
        for (i13 = 6; i13 < 12; i13++) {
            int i19 = i13 * 4;
            int i21 = i19 + 3;
            iM16310e4 ^= C7726f.m16311f(iM16310e, iArr2[i21], iArr[i21]);
            int i22 = i19 + 2;
            iM16310e ^= C7726f.m16313h(iM16310e2, iArr2[i22], iArr[i22]);
            int i23 = i19 + 1;
            iM16310e2 ^= C7726f.m16312g(iM16310e3, iArr2[i23], iArr[i23]);
            iM16310e3 ^= C7726f.m16311f(iM16310e4, iArr2[i19], iArr[i19]);
        }
        int[] iArr3 = {iM16310e, iM16310e2, iM16310e3, iM16310e4};
        C7726f.m16308c(iArr3[0], i12, bArr2);
        C7726f.m16308c(iArr3[1], i12 + 4, bArr2);
        C7726f.m16308c(iArr3[2], i12 + 8, bArr2);
        C7726f.m16308c(iArr3[3], i12 + 12, bArr2);
        return 16;
    }

    @Override // o00.C7726f, h00.InterfaceC5232d
    public final void reset() {
    }

    @Override // o00.C7726f
    /* JADX INFO: renamed from: x */
    public final void mo16327x(byte[] bArr) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int i11 = 1518500249;
        int i12 = 19;
        char c11 = 0;
        int i13 = 0;
        while (true) {
            iArr = this.f32317n2;
            iArr2 = this.f32318o2;
            if (i13 >= 24) {
                break;
            }
            for (int i14 = 0; i14 < 8; i14++) {
                int i15 = (i13 * 8) + i14;
                iArr2[i15] = i11;
                i11 += 1859775393;
                iArr[i15] = i12;
                i12 = (i12 + 17) & 31;
            }
            i13++;
        }
        byte[] bArr2 = new byte[64];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        int i16 = 0;
        while (true) {
            iArr3 = this.f32319p2;
            if (i16 >= 8) {
                break;
            }
            iArr3[i16] = C7726f.m16310e(i16 * 4, bArr2);
            i16++;
        }
        int i17 = 0;
        while (i17 < 12) {
            int i18 = i17 * 16;
            int iM16311f = iArr3[6] ^ C7726f.m16311f(iArr3[7], iArr2[i18], iArr[i18]);
            iArr3[6] = iM16311f;
            int i19 = i18 + 1;
            int iM16312g = C7726f.m16312g(iM16311f, iArr2[i19], iArr[i19]) ^ iArr3[5];
            iArr3[5] = iM16312g;
            int i21 = i18 + 2;
            char c12 = c11;
            int iM16313h = C7726f.m16313h(iM16312g, iArr2[i21], iArr[i21]) ^ iArr3[4];
            iArr3[4] = iM16313h;
            int i22 = i18 + 3;
            int iM16311f2 = C7726f.m16311f(iM16313h, iArr2[i22], iArr[i22]) ^ iArr3[3];
            iArr3[3] = iM16311f2;
            int i23 = i18 + 4;
            int iM16312g2 = C7726f.m16312g(iM16311f2, iArr2[i23], iArr[i23]) ^ iArr3[2];
            iArr3[2] = iM16312g2;
            int i24 = i18 + 5;
            int iM16313h2 = C7726f.m16313h(iM16312g2, iArr2[i24], iArr[i24]) ^ iArr3[1];
            iArr3[1] = iM16313h2;
            int i25 = i18 + 6;
            int iM16311f3 = C7726f.m16311f(iM16313h2, iArr2[i25], iArr[i25]) ^ iArr3[c12];
            iArr3[c12] = iM16311f3;
            int i26 = i18 + 7;
            int iM16312g3 = C7726f.m16312g(iM16311f3, iArr2[i26], iArr[i26]) ^ iArr3[7];
            iArr3[7] = iM16312g3;
            int i27 = ((i17 * 2) + 1) * 8;
            int iM16311f4 = C7726f.m16311f(iM16312g3, iArr2[i27], iArr[i27]) ^ iArr3[6];
            iArr3[6] = iM16311f4;
            int i28 = i27 + 1;
            int iM16312g4 = C7726f.m16312g(iM16311f4, iArr2[i28], iArr[i28]) ^ iArr3[5];
            iArr3[5] = iM16312g4;
            int i29 = i27 + 2;
            int iM16313h3 = C7726f.m16313h(iM16312g4, iArr2[i29], iArr[i29]) ^ iArr3[4];
            iArr3[4] = iM16313h3;
            int i31 = i27 + 3;
            int iM16311f5 = C7726f.m16311f(iM16313h3, iArr2[i31], iArr[i31]) ^ iArr3[3];
            iArr3[3] = iM16311f5;
            int i32 = i27 + 4;
            int iM16312g5 = C7726f.m16312g(iM16311f5, iArr2[i32], iArr[i32]) ^ iArr3[2];
            iArr3[2] = iM16312g5;
            int i33 = i27 + 5;
            int iM16313h4 = C7726f.m16313h(iM16312g5, iArr2[i33], iArr[i33]) ^ iArr3[1];
            iArr3[1] = iM16313h4;
            int i34 = i27 + 6;
            int iM16311f6 = C7726f.m16311f(iM16313h4, iArr2[i34], iArr[i34]) ^ iArr3[c12];
            iArr3[c12] = iM16311f6;
            int i35 = i27 + 7;
            iArr3[7] = C7726f.m16312g(iM16311f6, iArr2[i35], iArr[i35]) ^ iArr3[7];
            int i36 = i17 * 4;
            int i37 = iArr3[c12] & 31;
            int[] iArr4 = this.f32315l2;
            iArr4[i36] = i37;
            int i38 = i36 + 1;
            iArr4[i38] = iArr3[2] & 31;
            int i39 = i36 + 2;
            iArr4[i39] = iArr3[4] & 31;
            int i41 = i36 + 3;
            iArr4[i41] = iArr3[6] & 31;
            int i42 = iArr3[7];
            int[] iArr5 = this.f32316m2;
            iArr5[i36] = i42;
            iArr5[i38] = iArr3[5];
            iArr5[i39] = iArr3[3];
            iArr5[i41] = iArr3[1];
            i17++;
            c11 = c12;
        }
    }
}
