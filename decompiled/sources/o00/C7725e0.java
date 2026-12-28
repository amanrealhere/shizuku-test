package o00;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.C1344e1;
import c10.C1388t0;
import h00.AbstractC5254o;
import h00.C5229b0;
import h00.C5231c0;
import h00.C5248l;
import h00.C5258q;
import h00.EnumC5244j;
import h00.InterfaceC5238g;
import h00.InterfaceC5253n0;

/* JADX INFO: renamed from: o00.e0 */
/* JADX INFO: loaded from: classes2.dex */
public class C7725e0 implements InterfaceC5253n0 {

    /* JADX INFO: renamed from: L */
    public static final int[] f32286L;

    /* JADX INFO: renamed from: H */
    public int f32287H;

    /* JADX INFO: renamed from: a */
    public int f32288a = 0;

    /* JADX INFO: renamed from: b */
    public final int[] f32289b = new int[16];

    /* JADX INFO: renamed from: c */
    public final int[] f32290c = new int[16];

    /* JADX INFO: renamed from: d */
    public final byte[] f32291d = new byte[64];

    /* JADX INFO: renamed from: e */
    public boolean f32292e = false;

    /* JADX INFO: renamed from: f */
    public int f32293f;

    /* JADX INFO: renamed from: s */
    public int f32294s;

    static {
        int[] iArr = new int[8];
        AbstractC1064d.m2622J(0, AbstractC1071k.m2676d("expand 16-byte kexpand 32-byte k"), iArr);
        f32286L = iArr;
        AbstractC1071k.m2676d("expand 32-byte k");
        AbstractC1071k.m2676d("expand 16-byte k");
    }

    /* JADX INFO: renamed from: g */
    public static void m16301g(int i11, int[] iArr) {
        int i12 = (i11 - 16) / 4;
        int[] iArr2 = f32286L;
        iArr[0] = iArr2[i12];
        iArr[1] = iArr2[i12 + 1];
        iArr[2] = iArr2[i12 + 2];
        iArr[3] = iArr2[i12 + 3];
    }

    /* JADX INFO: renamed from: i */
    public static void m16302i(int i11, int[] iArr, int[] iArr2) {
        if (iArr.length != 16) {
            throw new IllegalArgumentException();
        }
        if (iArr2.length != 16) {
            throw new IllegalArgumentException();
        }
        if (i11 % 2 != 0) {
            throw new IllegalArgumentException("Number of rounds must be even");
        }
        int i12 = iArr[0];
        int i13 = iArr[1];
        int i14 = iArr[2];
        char c11 = 3;
        int i15 = iArr[3];
        char c12 = 4;
        int i16 = iArr[4];
        char c13 = 5;
        int i17 = iArr[5];
        char c14 = 6;
        int i18 = iArr[6];
        int i19 = 7;
        int i21 = iArr[7];
        int i22 = iArr[8];
        int i23 = 9;
        int i24 = iArr[9];
        int i25 = iArr[10];
        int i26 = iArr[11];
        int i27 = iArr[12];
        int i28 = 13;
        int i29 = iArr[13];
        int i31 = iArr[14];
        int iRotateLeft = iArr[15];
        int iRotateLeft2 = i31;
        int iRotateLeft3 = i29;
        int iRotateLeft4 = i27;
        int iRotateLeft5 = i26;
        int iRotateLeft6 = i25;
        int i32 = i24;
        int i33 = i22;
        int i34 = i21;
        int i35 = i18;
        int iRotateLeft7 = i17;
        int i36 = i16;
        int i37 = i15;
        int i38 = i14;
        int i39 = i13;
        int iRotateLeft8 = i12;
        int i41 = i11;
        while (i41 > 0) {
            char c15 = c11;
            int iRotateLeft9 = Integer.rotateLeft(iRotateLeft8 + iRotateLeft4, i19) ^ i36;
            int iRotateLeft10 = i33 ^ Integer.rotateLeft(iRotateLeft9 + iRotateLeft8, i23);
            char c16 = c12;
            int iRotateLeft11 = iRotateLeft4 ^ Integer.rotateLeft(iRotateLeft10 + iRotateLeft9, i28);
            char c17 = c13;
            char c18 = c14;
            int iRotateLeft12 = iRotateLeft8 ^ Integer.rotateLeft(iRotateLeft11 + iRotateLeft10, 18);
            int iRotateLeft13 = i32 ^ Integer.rotateLeft(iRotateLeft7 + i39, i19);
            int iRotateLeft14 = iRotateLeft3 ^ Integer.rotateLeft(iRotateLeft13 + iRotateLeft7, i23);
            int iRotateLeft15 = Integer.rotateLeft(iRotateLeft14 + iRotateLeft13, i28) ^ i39;
            int iRotateLeft16 = Integer.rotateLeft(iRotateLeft15 + iRotateLeft14, 18) ^ iRotateLeft7;
            int iRotateLeft17 = iRotateLeft2 ^ Integer.rotateLeft(iRotateLeft6 + i35, 7);
            int iRotateLeft18 = i38 ^ Integer.rotateLeft(iRotateLeft17 + iRotateLeft6, 9);
            int iRotateLeft19 = i35 ^ Integer.rotateLeft(iRotateLeft18 + iRotateLeft17, 13);
            int iRotateLeft20 = iRotateLeft6 ^ Integer.rotateLeft(iRotateLeft19 + iRotateLeft18, 18);
            int iRotateLeft21 = i37 ^ Integer.rotateLeft(iRotateLeft + iRotateLeft5, 7);
            int iRotateLeft22 = i34 ^ Integer.rotateLeft(iRotateLeft21 + iRotateLeft, 9);
            int iRotateLeft23 = iRotateLeft5 ^ Integer.rotateLeft(iRotateLeft22 + iRotateLeft21, 13);
            int iRotateLeft24 = iRotateLeft ^ Integer.rotateLeft(iRotateLeft23 + iRotateLeft22, 18);
            int iRotateLeft25 = iRotateLeft15 ^ Integer.rotateLeft(iRotateLeft12 + iRotateLeft21, 7);
            int iRotateLeft26 = Integer.rotateLeft(iRotateLeft25 + iRotateLeft12, 9) ^ iRotateLeft18;
            int iRotateLeft27 = iRotateLeft21 ^ Integer.rotateLeft(iRotateLeft26 + iRotateLeft25, 13);
            iRotateLeft8 = iRotateLeft12 ^ Integer.rotateLeft(iRotateLeft27 + iRotateLeft26, 18);
            int iRotateLeft28 = Integer.rotateLeft(iRotateLeft16 + iRotateLeft9, 7) ^ iRotateLeft19;
            int iRotateLeft29 = Integer.rotateLeft(iRotateLeft28 + iRotateLeft16, 9) ^ iRotateLeft22;
            int iRotateLeft30 = iRotateLeft9 ^ Integer.rotateLeft(iRotateLeft29 + iRotateLeft28, 13);
            iRotateLeft7 = iRotateLeft16 ^ Integer.rotateLeft(iRotateLeft30 + iRotateLeft29, 18);
            iRotateLeft5 = iRotateLeft23 ^ Integer.rotateLeft(iRotateLeft20 + iRotateLeft13, 7);
            int iRotateLeft31 = Integer.rotateLeft(iRotateLeft5 + iRotateLeft20, 9) ^ iRotateLeft10;
            int iRotateLeft32 = Integer.rotateLeft(iRotateLeft31 + iRotateLeft5, 13) ^ iRotateLeft13;
            iRotateLeft6 = iRotateLeft20 ^ Integer.rotateLeft(iRotateLeft32 + iRotateLeft31, 18);
            iRotateLeft4 = iRotateLeft11 ^ Integer.rotateLeft(iRotateLeft24 + iRotateLeft17, 7);
            iRotateLeft3 = iRotateLeft14 ^ Integer.rotateLeft(iRotateLeft4 + iRotateLeft24, 9);
            iRotateLeft2 = iRotateLeft17 ^ Integer.rotateLeft(iRotateLeft3 + iRotateLeft4, 13);
            iRotateLeft = iRotateLeft24 ^ Integer.rotateLeft(iRotateLeft2 + iRotateLeft3, 18);
            i41 -= 2;
            i33 = iRotateLeft31;
            i39 = iRotateLeft25;
            i35 = iRotateLeft28;
            i36 = iRotateLeft30;
            i34 = iRotateLeft29;
            i32 = iRotateLeft32;
            c11 = c15;
            c12 = c16;
            c13 = c17;
            c14 = c18;
            i19 = 7;
            i38 = iRotateLeft26;
            i37 = iRotateLeft27;
            i23 = 9;
            i28 = 13;
        }
        char c19 = c11;
        char c21 = c12;
        char c22 = c13;
        char c23 = c14;
        iArr2[0] = iRotateLeft8 + iArr[0];
        iArr2[1] = i39 + iArr[1];
        iArr2[2] = i38 + iArr[2];
        iArr2[c19] = i37 + iArr[c19];
        iArr2[c21] = i36 + iArr[c21];
        iArr2[c22] = iRotateLeft7 + iArr[c22];
        iArr2[c23] = i35 + iArr[c23];
        iArr2[7] = i34 + iArr[7];
        iArr2[8] = i33 + iArr[8];
        iArr2[9] = i32 + iArr[9];
        iArr2[10] = iRotateLeft6 + iArr[10];
        iArr2[11] = iRotateLeft5 + iArr[11];
        iArr2[12] = iRotateLeft4 + iArr[12];
        iArr2[13] = iRotateLeft3 + iArr[13];
        iArr2[14] = iRotateLeft2 + iArr[14];
        iArr2[15] = iRotateLeft + iArr[15];
    }

    @Override // h00.InterfaceC5253n0
    /* JADX INFO: renamed from: a */
    public final void mo12719a(boolean z9, InterfaceC5238g interfaceC5238g) {
        if (!(interfaceC5238g instanceof C1344e1)) {
            throw new IllegalArgumentException(mo12720b() + " Init parameters must include an IV");
        }
        C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
        byte[] bArr = c1344e1.f5515a;
        if (bArr == null || bArr.length != mo16305f()) {
            throw new IllegalArgumentException(mo12720b() + " requires exactly " + mo16305f() + " bytes of IV");
        }
        InterfaceC5238g interfaceC5238g2 = c1344e1.f5516b;
        if (interfaceC5238g2 == null) {
            if (!this.f32292e) {
                throw new IllegalStateException(mo12720b() + " KeyParameter can not be null for first initialisation");
            }
            mo16307j(null, bArr);
        } else {
            if (!(interfaceC5238g2 instanceof C1388t0)) {
                throw new IllegalArgumentException(mo12720b() + " Init parameters must contain a KeyParameter (or null for re-init)");
            }
            byte[] bArr2 = ((C1388t0) interfaceC5238g2).f5653a;
            mo16307j(bArr2, bArr);
            mo12720b();
            int length = bArr2.length;
            if (interfaceC5238g instanceof EnumC5244j) {
                throw new IllegalArgumentException("params should not be CryptoServicePurpose");
            }
            ((C5248l) AbstractC5254o.f24436e.get()).getClass();
        }
        reset();
        this.f32292e = true;
    }

    @Override // h00.InterfaceC5253n0
    /* JADX INFO: renamed from: b */
    public String mo12720b() {
        return "Salsa20";
    }

    /* JADX INFO: renamed from: c */
    public void mo16303c() {
        int[] iArr = this.f32289b;
        int i11 = iArr[8] + 1;
        iArr[8] = i11;
        if (i11 == 0) {
            iArr[9] = iArr[9] + 1;
        }
    }

    @Override // h00.InterfaceC5253n0
    /* JADX INFO: renamed from: d */
    public final int mo12717d(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        if (!this.f32292e) {
            throw new IllegalStateException(mo12720b() + " not initialised");
        }
        if (i11 + i12 > bArr.length) {
            throw new C5258q("input buffer too short");
        }
        if (i13 + i12 > bArr2.length) {
            throw new C5231c0("output buffer too short");
        }
        int i14 = this.f32293f + i12;
        this.f32293f = i14;
        if (i14 < i12 && i14 >= 0) {
            int i15 = this.f32294s + 1;
            this.f32294s = i15;
            if (i15 == 0) {
                int i16 = this.f32287H + 1;
                this.f32287H = i16;
                if ((i16 & 32) != 0) {
                    throw new C5229b0("2^70 byte limit per IV would be exceeded; Change IV");
                }
            }
        }
        for (int i17 = 0; i17 < i12; i17++) {
            int i18 = this.f32288a;
            byte[] bArr3 = this.f32291d;
            bArr2[i17 + i13] = (byte) (bArr3[i18] ^ bArr[i17 + i11]);
            int i19 = (i18 + 1) & 63;
            this.f32288a = i19;
            if (i19 == 0) {
                mo16303c();
                mo16304e(bArr3);
            }
        }
        return i12;
    }

    /* JADX INFO: renamed from: e */
    public void mo16304e(byte[] bArr) {
        int[] iArr = this.f32289b;
        int[] iArr2 = this.f32290c;
        m16302i(20, iArr, iArr2);
        AbstractC1064d.m2619G(0, bArr, iArr2);
    }

    /* JADX INFO: renamed from: f */
    public int mo16305f() {
        return 8;
    }

    /* JADX INFO: renamed from: h */
    public void mo16306h() {
        int[] iArr = this.f32289b;
        iArr[9] = 0;
        iArr[8] = 0;
    }

    /* JADX INFO: renamed from: j */
    public void mo16307j(byte[] bArr, byte[] bArr2) {
        int[] iArr = this.f32289b;
        if (bArr != null) {
            if (bArr.length != 16 && bArr.length != 32) {
                throw new IllegalArgumentException(mo12720b() + " requires 128 bit or 256 bit key");
            }
            int length = (bArr.length - 16) / 4;
            int[] iArr2 = f32286L;
            iArr[0] = iArr2[length];
            iArr[5] = iArr2[length + 1];
            iArr[10] = iArr2[length + 2];
            iArr[15] = iArr2[length + 3];
            AbstractC1064d.m2623K(bArr, 0, iArr, 1, 4);
            AbstractC1064d.m2623K(bArr, bArr.length - 16, iArr, 11, 4);
        }
        AbstractC1064d.m2623K(bArr2, 0, iArr, 6, 2);
    }

    @Override // h00.InterfaceC5253n0
    public final void reset() {
        this.f32288a = 0;
        this.f32293f = 0;
        this.f32294s = 0;
        this.f32287H = 0;
        mo16306h();
        mo16304e(this.f32291d);
    }
}
