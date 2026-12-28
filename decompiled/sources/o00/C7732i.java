package o00;

import b50.AbstractC1064d;

/* JADX INFO: renamed from: o00.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C7732i extends C7725e0 {
    /* JADX INFO: renamed from: k */
    public static void m16357k(int[] iArr, int[] iArr2) {
        int i11 = 16;
        if (iArr.length != 16) {
            throw new IllegalArgumentException();
        }
        if (iArr2.length != 16) {
            throw new IllegalArgumentException();
        }
        int i12 = iArr[0];
        int i13 = iArr[1];
        int i14 = iArr[2];
        char c11 = 3;
        int i15 = iArr[3];
        char c12 = 4;
        int iRotateLeft = iArr[4];
        char c13 = 5;
        int iRotateLeft2 = iArr[5];
        char c14 = 6;
        int iRotateLeft3 = iArr[6];
        int i16 = 7;
        int iRotateLeft4 = iArr[7];
        int i17 = 8;
        int i18 = iArr[8];
        int i19 = iArr[9];
        int i21 = iArr[10];
        int i22 = iArr[11];
        int iRotateLeft5 = iArr[12];
        int iRotateLeft6 = iArr[13];
        int iRotateLeft7 = iArr[14];
        int iRotateLeft8 = iArr[15];
        int i23 = 20;
        while (i23 > 0) {
            int i24 = i12 + iRotateLeft;
            char c15 = c11;
            int iRotateLeft9 = Integer.rotateLeft(iRotateLeft5 ^ i24, i11);
            int i25 = i18 + iRotateLeft9;
            int iRotateLeft10 = Integer.rotateLeft(iRotateLeft ^ i25, 12);
            int i26 = i24 + iRotateLeft10;
            int iRotateLeft11 = Integer.rotateLeft(iRotateLeft9 ^ i26, i17);
            int i27 = i25 + iRotateLeft11;
            int iRotateLeft12 = Integer.rotateLeft(iRotateLeft10 ^ i27, i16);
            int i28 = i13 + iRotateLeft2;
            char c16 = c12;
            int iRotateLeft13 = Integer.rotateLeft(iRotateLeft6 ^ i28, i11);
            int i29 = i19 + iRotateLeft13;
            int iRotateLeft14 = Integer.rotateLeft(iRotateLeft2 ^ i29, 12);
            int i31 = i28 + iRotateLeft14;
            int iRotateLeft15 = Integer.rotateLeft(iRotateLeft13 ^ i31, i17);
            int i32 = i29 + iRotateLeft15;
            int iRotateLeft16 = Integer.rotateLeft(iRotateLeft14 ^ i32, i16);
            int i33 = i14 + iRotateLeft3;
            char c17 = c13;
            int iRotateLeft17 = Integer.rotateLeft(iRotateLeft7 ^ i33, i11);
            int i34 = i21 + iRotateLeft17;
            char c18 = c14;
            int iRotateLeft18 = Integer.rotateLeft(iRotateLeft3 ^ i34, 12);
            int i35 = i33 + iRotateLeft18;
            int iRotateLeft19 = Integer.rotateLeft(iRotateLeft17 ^ i35, i17);
            int i36 = i34 + iRotateLeft19;
            int iRotateLeft20 = Integer.rotateLeft(iRotateLeft18 ^ i36, i16);
            int i37 = i15 + iRotateLeft4;
            int iRotateLeft21 = Integer.rotateLeft(iRotateLeft8 ^ i37, i11);
            int i38 = i22 + iRotateLeft21;
            int iRotateLeft22 = Integer.rotateLeft(iRotateLeft4 ^ i38, 12);
            int i39 = i37 + iRotateLeft22;
            int iRotateLeft23 = Integer.rotateLeft(iRotateLeft21 ^ i39, i17);
            int i41 = i38 + iRotateLeft23;
            int iRotateLeft24 = Integer.rotateLeft(iRotateLeft22 ^ i41, 7);
            int i42 = i26 + iRotateLeft16;
            int iRotateLeft25 = Integer.rotateLeft(iRotateLeft23 ^ i42, 16);
            int i43 = i36 + iRotateLeft25;
            int iRotateLeft26 = Integer.rotateLeft(iRotateLeft16 ^ i43, 12);
            i12 = i42 + iRotateLeft26;
            iRotateLeft8 = Integer.rotateLeft(iRotateLeft25 ^ i12, 8);
            i21 = i43 + iRotateLeft8;
            iRotateLeft2 = Integer.rotateLeft(iRotateLeft26 ^ i21, 7);
            int i44 = i31 + iRotateLeft20;
            int iRotateLeft27 = Integer.rotateLeft(iRotateLeft11 ^ i44, 16);
            int i45 = i41 + iRotateLeft27;
            int iRotateLeft28 = Integer.rotateLeft(iRotateLeft20 ^ i45, 12);
            i13 = i44 + iRotateLeft28;
            iRotateLeft5 = Integer.rotateLeft(iRotateLeft27 ^ i13, 8);
            i22 = i45 + iRotateLeft5;
            iRotateLeft3 = Integer.rotateLeft(iRotateLeft28 ^ i22, 7);
            int i46 = i35 + iRotateLeft24;
            int iRotateLeft29 = Integer.rotateLeft(iRotateLeft15 ^ i46, 16);
            int i47 = i27 + iRotateLeft29;
            int iRotateLeft30 = Integer.rotateLeft(iRotateLeft24 ^ i47, 12);
            i14 = i46 + iRotateLeft30;
            iRotateLeft6 = Integer.rotateLeft(iRotateLeft29 ^ i14, 8);
            i18 = i47 + iRotateLeft6;
            iRotateLeft4 = Integer.rotateLeft(iRotateLeft30 ^ i18, 7);
            int i48 = i39 + iRotateLeft12;
            int iRotateLeft31 = Integer.rotateLeft(iRotateLeft19 ^ i48, 16);
            int i49 = i32 + iRotateLeft31;
            int iRotateLeft32 = Integer.rotateLeft(iRotateLeft12 ^ i49, 12);
            i15 = i48 + iRotateLeft32;
            iRotateLeft7 = Integer.rotateLeft(iRotateLeft31 ^ i15, 8);
            i19 = i49 + iRotateLeft7;
            iRotateLeft = Integer.rotateLeft(iRotateLeft32 ^ i19, 7);
            i23 -= 2;
            i11 = 16;
            c11 = c15;
            c12 = c16;
            c13 = c17;
            c14 = c18;
            i16 = 7;
            i17 = 8;
        }
        char c19 = c11;
        char c21 = c12;
        char c22 = c13;
        char c23 = c14;
        iArr2[0] = i12 + iArr[0];
        iArr2[1] = i13 + iArr[1];
        iArr2[2] = i14 + iArr[2];
        iArr2[c19] = i15 + iArr[c19];
        iArr2[c21] = iRotateLeft + iArr[c21];
        iArr2[c22] = iRotateLeft2 + iArr[c22];
        iArr2[c23] = iRotateLeft3 + iArr[c23];
        iArr2[7] = iRotateLeft4 + iArr[7];
        iArr2[8] = i18 + iArr[8];
        iArr2[9] = i19 + iArr[9];
        iArr2[10] = i21 + iArr[10];
        iArr2[11] = i22 + iArr[11];
        iArr2[12] = iRotateLeft5 + iArr[12];
        iArr2[13] = iRotateLeft6 + iArr[13];
        iArr2[14] = iRotateLeft7 + iArr[14];
        iArr2[15] = iRotateLeft8 + iArr[15];
    }

    @Override // o00.C7725e0, h00.InterfaceC5253n0
    /* JADX INFO: renamed from: b */
    public final String mo12720b() {
        return "ChaCha20";
    }

    @Override // o00.C7725e0
    /* JADX INFO: renamed from: c */
    public final void mo16303c() {
        int[] iArr = this.f32289b;
        int i11 = iArr[12] + 1;
        iArr[12] = i11;
        if (i11 == 0) {
            iArr[13] = iArr[13] + 1;
        }
    }

    @Override // o00.C7725e0
    /* JADX INFO: renamed from: e */
    public final void mo16304e(byte[] bArr) {
        int[] iArr = this.f32289b;
        int[] iArr2 = this.f32290c;
        m16357k(iArr, iArr2);
        AbstractC1064d.m2619G(0, bArr, iArr2);
    }

    @Override // o00.C7725e0
    /* JADX INFO: renamed from: h */
    public final void mo16306h() {
        int[] iArr = this.f32289b;
        iArr[13] = 0;
        iArr[12] = 0;
    }

    @Override // o00.C7725e0
    /* JADX INFO: renamed from: j */
    public final void mo16307j(byte[] bArr, byte[] bArr2) {
        int[] iArr = this.f32289b;
        if (bArr != null) {
            if (bArr.length != 16 && bArr.length != 32) {
                throw new IllegalArgumentException("ChaCha20 requires 128 bit or 256 bit key");
            }
            C7725e0.m16301g(bArr.length, iArr);
            AbstractC1064d.m2623K(bArr, 0, iArr, 4, 4);
            AbstractC1064d.m2623K(bArr, bArr.length - 16, iArr, 8, 4);
        }
        AbstractC1064d.m2623K(bArr2, 0, iArr, 14, 2);
    }
}
