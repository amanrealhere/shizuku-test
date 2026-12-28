package k20;

import j20.AbstractC5996a0;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import j20.C6011n;
import j20.C6012o;
import l20.C6546a;
import l20.C6548c;
import m20.C7086a;
import m20.C7087a0;
import m20.C7089b0;
import m20.C7090c;
import m20.C7091c0;
import m20.C7092d;
import m20.C7093d0;
import m20.C7094e;
import m20.C7095e0;
import m20.C7096f;
import m20.C7097f0;
import m20.C7098g;
import m20.C7099g0;
import m20.C7100h;
import m20.C7101h0;
import m20.C7102i;
import m20.C7103i0;
import m20.C7104j;
import m20.C7105j0;
import m20.C7106k;
import m20.C7107k0;
import m20.C7108l;
import m20.C7109l0;
import m20.C7110m;
import m20.C7111m0;
import m20.C7112n;
import m20.C7113n0;
import m20.C7114o;
import m20.C7115o0;
import m20.C7116p;
import m20.C7117p0;
import m20.C7118q;
import m20.C7119q0;
import m20.C7120r;
import m20.C7121r0;
import m20.C7122s;
import m20.C7123s0;
import m20.C7124t;
import m20.C7125t0;
import m20.C7126u;
import m20.C7127u0;
import m20.C7128v;
import m20.C7129v0;
import m20.C7130w;
import m20.C7132x;
import m20.C7134y;
import m20.C7136z;

/* JADX INFO: renamed from: k20.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6313a extends AbstractC5996a0 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Object f27921H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ AbstractC6005h f27922L;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f27923f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f27924s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6313a(AbstractC6005h abstractC6005h, int i11, Object obj, int i12) {
        super(1);
        this.f27923f = i12;
        this.f27924s = i11;
        this.f27921H = obj;
        this.f27922L = abstractC6005h;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: m */
    public final int mo13737m() {
        switch (this.f27923f) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                break;
            case 18:
                break;
            case 19:
                break;
            case 20:
                break;
            case 21:
                break;
            case 22:
                break;
            case 23:
                break;
            case 24:
                break;
            case 25:
                break;
            case 26:
                break;
            case 27:
                break;
            case 28:
                break;
        }
        return this.f27924s;
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: u */
    public final AbstractC6013p mo13741u(int i11) {
        switch (this.f27923f) {
            case 0:
                int[] iArr = new int[8];
                int[] iArr2 = new int[8];
                int i12 = 0;
                for (int i13 = 0; i13 < this.f27924s; i13++) {
                    int i14 = ((i13 ^ i11) - 1) >> 31;
                    for (int i15 = 0; i15 < 8; i15++) {
                        int i16 = iArr[i15];
                        int[] iArr3 = (int[]) this.f27921H;
                        iArr[i15] = i16 ^ (iArr3[i12 + i15] & i14);
                        iArr2[i15] = iArr2[i15] ^ (iArr3[(i12 + 8) + i15] & i14);
                    }
                    i12 += 16;
                }
                return new C6012o((C6314b) this.f27922L, new C6316d(iArr), new C6316d(iArr2), C6314b.f27928m, 1);
            case 1:
                int[] iArr4 = new int[8];
                int[] iArr5 = new int[8];
                int i17 = 0;
                for (int i18 = 0; i18 < this.f27924s; i18++) {
                    int i19 = ((i18 ^ i11) - 1) >> 31;
                    for (int i21 = 0; i21 < 8; i21++) {
                        int i22 = iArr4[i21];
                        int[] iArr6 = (int[]) this.f27921H;
                        iArr4[i21] = i22 ^ (iArr6[i17 + i21] & i19);
                        iArr5[i21] = iArr5[i21] ^ (iArr6[(i17 + 8) + i21] & i19);
                    }
                    i17 += 16;
                }
                return new C6012o((C6546a) this.f27922L, new C6548c(iArr4), new C6548c(iArr5), C6546a.f28671k, 2);
            case 2:
                int[] iArr7 = new int[4];
                int[] iArr8 = new int[4];
                int i23 = 0;
                for (int i24 = 0; i24 < this.f27924s; i24++) {
                    int i25 = ((i24 ^ i11) - 1) >> 31;
                    for (int i26 = 0; i26 < 4; i26++) {
                        int i27 = iArr7[i26];
                        int[] iArr9 = (int[]) this.f27921H;
                        iArr7[i26] = i27 ^ (iArr9[i23 + i26] & i25);
                        iArr8[i26] = iArr8[i26] ^ (iArr9[(i23 + 4) + i26] & i25);
                    }
                    i23 += 8;
                }
                return (C6012o) ((C7086a) this.f27922L).mo13758e(new C7090c(iArr7), new C7090c(iArr8));
            case 3:
                int[] iArr10 = new int[5];
                int[] iArr11 = new int[5];
                int i28 = 0;
                for (int i29 = 0; i29 < this.f27924s; i29++) {
                    int i31 = ((i29 ^ i11) - 1) >> 31;
                    for (int i32 = 0; i32 < 5; i32++) {
                        int i33 = iArr10[i32];
                        int[] iArr12 = (int[]) this.f27921H;
                        iArr10[i32] = i33 ^ (iArr12[i28 + i32] & i31);
                        iArr11[i32] = iArr11[i32] ^ (iArr12[(i28 + 5) + i32] & i31);
                    }
                    i28 += 10;
                }
                return (C6012o) ((C7092d) this.f27922L).mo13758e(new C7100h(iArr10), new C7100h(iArr11));
            case 4:
                int[] iArr13 = new int[5];
                int[] iArr14 = new int[5];
                int i34 = 0;
                for (int i35 = 0; i35 < this.f27924s; i35++) {
                    int i36 = ((i35 ^ i11) - 1) >> 31;
                    for (int i37 = 0; i37 < 5; i37++) {
                        int i38 = iArr13[i37];
                        int[] iArr15 = (int[]) this.f27921H;
                        iArr13[i37] = i38 ^ (iArr15[i34 + i37] & i36);
                        iArr14[i37] = iArr14[i37] ^ (iArr15[(i34 + 5) + i37] & i36);
                    }
                    i34 += 10;
                }
                return (C6012o) ((C7094e) this.f27922L).mo13758e(new C7096f(iArr13), new C7096f(iArr14));
            case 5:
                int[] iArr16 = new int[5];
                int[] iArr17 = new int[5];
                int i39 = 0;
                for (int i41 = 0; i41 < this.f27924s; i41++) {
                    int i42 = ((i41 ^ i11) - 1) >> 31;
                    for (int i43 = 0; i43 < 5; i43++) {
                        int i44 = iArr16[i43];
                        int[] iArr18 = (int[]) this.f27921H;
                        iArr16[i43] = i44 ^ (iArr18[i39 + i43] & i42);
                        iArr17[i43] = iArr17[i43] ^ (iArr18[(i39 + 5) + i43] & i42);
                    }
                    i39 += 10;
                }
                return (C6012o) ((C7098g) this.f27922L).mo13758e(new C7100h(iArr16), new C7100h(iArr17));
            case 6:
                int[] iArr19 = new int[6];
                int[] iArr20 = new int[6];
                int i45 = 0;
                for (int i46 = 0; i46 < this.f27924s; i46++) {
                    int i47 = ((i46 ^ i11) - 1) >> 31;
                    for (int i48 = 0; i48 < 6; i48++) {
                        int i49 = iArr19[i48];
                        int[] iArr21 = (int[]) this.f27921H;
                        iArr19[i48] = i49 ^ (iArr21[i45 + i48] & i47);
                        iArr20[i48] = iArr20[i48] ^ (iArr21[(i45 + 6) + i48] & i47);
                    }
                    i45 += 12;
                }
                return (C6012o) ((C7102i) this.f27922L).mo13758e(new C7104j(iArr19), new C7104j(iArr20));
            case 7:
                int[] iArr22 = new int[6];
                int[] iArr23 = new int[6];
                int i51 = 0;
                for (int i52 = 0; i52 < this.f27924s; i52++) {
                    int i53 = ((i52 ^ i11) - 1) >> 31;
                    for (int i54 = 0; i54 < 6; i54++) {
                        int i55 = iArr22[i54];
                        int[] iArr24 = (int[]) this.f27921H;
                        iArr22[i54] = i55 ^ (iArr24[i51 + i54] & i53);
                        iArr23[i54] = iArr23[i54] ^ (iArr24[(i51 + 6) + i54] & i53);
                    }
                    i51 += 12;
                }
                return (C6012o) ((C7106k) this.f27922L).mo13758e(new C7108l(iArr22), new C7108l(iArr23));
            case 8:
                int[] iArr25 = new int[7];
                int[] iArr26 = new int[7];
                int i56 = 0;
                for (int i57 = 0; i57 < this.f27924s; i57++) {
                    int i58 = ((i57 ^ i11) - 1) >> 31;
                    for (int i59 = 0; i59 < 7; i59++) {
                        int i60 = iArr25[i59];
                        int[] iArr27 = (int[]) this.f27921H;
                        iArr25[i59] = i60 ^ (iArr27[i56 + i59] & i58);
                        iArr26[i59] = iArr26[i59] ^ (iArr27[(i56 + 7) + i59] & i58);
                    }
                    i56 += 14;
                }
                return (C6012o) ((C7110m) this.f27922L).mo13758e(new C7112n(iArr25), new C7112n(iArr26));
            case 9:
                int[] iArr28 = new int[7];
                int[] iArr29 = new int[7];
                int i61 = 0;
                for (int i62 = 0; i62 < this.f27924s; i62++) {
                    int i63 = ((i62 ^ i11) - 1) >> 31;
                    for (int i64 = 0; i64 < 7; i64++) {
                        int i65 = iArr28[i64];
                        int[] iArr30 = (int[]) this.f27921H;
                        iArr28[i64] = i65 ^ (iArr30[i61 + i64] & i63);
                        iArr29[i64] = iArr29[i64] ^ (iArr30[(i61 + 7) + i64] & i63);
                    }
                    i61 += 14;
                }
                return (C6012o) ((C7114o) this.f27922L).mo13758e(new C7116p(iArr28), new C7116p(iArr29));
            case 10:
                int[] iArr31 = new int[8];
                int[] iArr32 = new int[8];
                int i66 = 0;
                for (int i67 = 0; i67 < this.f27924s; i67++) {
                    int i68 = ((i67 ^ i11) - 1) >> 31;
                    for (int i69 = 0; i69 < 8; i69++) {
                        int i70 = iArr31[i69];
                        int[] iArr33 = (int[]) this.f27921H;
                        iArr31[i69] = i70 ^ (iArr33[i66 + i69] & i68);
                        iArr32[i69] = iArr32[i69] ^ (iArr33[(i66 + 8) + i69] & i68);
                    }
                    i66 += 16;
                }
                return (C6012o) ((C7118q) this.f27922L).mo13758e(new C7120r(iArr31), new C7120r(iArr32));
            case 11:
                int[] iArr34 = new int[8];
                int[] iArr35 = new int[8];
                int i71 = 0;
                for (int i72 = 0; i72 < this.f27924s; i72++) {
                    int i73 = ((i72 ^ i11) - 1) >> 31;
                    for (int i74 = 0; i74 < 8; i74++) {
                        int i75 = iArr34[i74];
                        int[] iArr36 = (int[]) this.f27921H;
                        iArr34[i74] = i75 ^ (iArr36[i71 + i74] & i73);
                        iArr35[i74] = iArr35[i74] ^ (iArr36[(i71 + 8) + i74] & i73);
                    }
                    i71 += 16;
                }
                return (C6012o) ((C7122s) this.f27922L).mo13758e(new C7124t(iArr34), new C7124t(iArr35));
            case 12:
                int[] iArr37 = new int[12];
                int[] iArr38 = new int[12];
                int i76 = 0;
                for (int i77 = 0; i77 < this.f27924s; i77++) {
                    int i78 = ((i77 ^ i11) - 1) >> 31;
                    for (int i79 = 0; i79 < 12; i79++) {
                        int i80 = iArr37[i79];
                        int[] iArr39 = (int[]) this.f27921H;
                        iArr37[i79] = i80 ^ (iArr39[i76 + i79] & i78);
                        iArr38[i79] = iArr38[i79] ^ (iArr39[(i76 + 12) + i79] & i78);
                    }
                    i76 += 24;
                }
                return (C6012o) ((C7126u) this.f27922L).mo13758e(new C7128v(iArr37), new C7128v(iArr38));
            case 13:
                int[] iArr40 = new int[17];
                int[] iArr41 = new int[17];
                int i81 = 0;
                for (int i82 = 0; i82 < this.f27924s; i82++) {
                    int i83 = ((i82 ^ i11) - 1) >> 31;
                    for (int i84 = 0; i84 < 17; i84++) {
                        int i85 = iArr40[i84];
                        int[] iArr42 = (int[]) this.f27921H;
                        iArr40[i84] = i85 ^ (iArr42[i81 + i84] & i83);
                        iArr41[i84] = iArr41[i84] ^ (iArr42[(i81 + 17) + i84] & i83);
                    }
                    i81 += 34;
                }
                return (C6012o) ((C7130w) this.f27922L).mo13758e(new C7132x(iArr40), new C7132x(iArr41));
            case 14:
                long[] jArr = new long[2];
                long[] jArr2 = new long[2];
                int i86 = 0;
                for (int i87 = 0; i87 < this.f27924s; i87++) {
                    long j11 = ((i87 ^ i11) - 1) >> 31;
                    for (int i88 = 0; i88 < 2; i88++) {
                        long j12 = jArr[i88];
                        long[] jArr3 = (long[]) this.f27921H;
                        jArr[i88] = j12 ^ (jArr3[i86 + i88] & j11);
                        jArr2[i88] = jArr2[i88] ^ (jArr3[(i86 + 2) + i88] & j11);
                    }
                    i86 += 4;
                }
                return new C6011n((C7136z) this.f27922L, new C7134y(jArr), new C7134y(jArr2), C7136z.f30391k, 1);
            case 15:
                long[] jArr4 = new long[2];
                long[] jArr5 = new long[2];
                int i89 = 0;
                for (int i90 = 0; i90 < this.f27924s; i90++) {
                    long j13 = ((i90 ^ i11) - 1) >> 31;
                    for (int i91 = 0; i91 < 2; i91++) {
                        long j14 = jArr4[i91];
                        long[] jArr6 = (long[]) this.f27921H;
                        jArr4[i91] = j14 ^ (jArr6[i89 + i91] & j13);
                        jArr5[i91] = jArr5[i91] ^ (jArr6[(i89 + 2) + i91] & j13);
                    }
                    i89 += 4;
                }
                return new C6011n((C7087a0) this.f27922L, new C7134y(jArr4), new C7134y(jArr5), C7087a0.f30256k, 2);
            case 16:
                long[] jArr7 = new long[3];
                long[] jArr8 = new long[3];
                int i92 = 0;
                for (int i93 = 0; i93 < this.f27924s; i93++) {
                    long j15 = ((i93 ^ i11) - 1) >> 31;
                    for (int i94 = 0; i94 < 3; i94++) {
                        long j16 = jArr7[i94];
                        long[] jArr9 = (long[]) this.f27921H;
                        jArr7[i94] = j16 ^ (jArr9[i92 + i94] & j15);
                        jArr8[i94] = jArr8[i94] ^ (jArr9[(i92 + 3) + i94] & j15);
                    }
                    i92 += 6;
                }
                return new C6011n((C7091c0) this.f27922L, new C7089b0(jArr7), new C7089b0(jArr8), C7091c0.f30295k, 3);
            case 17:
                long[] jArr10 = new long[3];
                long[] jArr11 = new long[3];
                int i95 = 0;
                for (int i96 = 0; i96 < this.f27924s; i96++) {
                    long j17 = ((i96 ^ i11) - 1) >> 31;
                    for (int i97 = 0; i97 < 3; i97++) {
                        long j18 = jArr10[i97];
                        long[] jArr12 = (long[]) this.f27921H;
                        jArr10[i97] = j18 ^ (jArr12[i95 + i97] & j17);
                        jArr11[i97] = jArr11[i97] ^ (jArr12[(i95 + 3) + i97] & j17);
                    }
                    i95 += 6;
                }
                return new C6011n((C7093d0) this.f27922L, new C7089b0(jArr10), new C7089b0(jArr11), C7093d0.f30300k, 4);
            case 18:
                long[] jArr13 = new long[3];
                long[] jArr14 = new long[3];
                int i98 = 0;
                for (int i99 = 0; i99 < this.f27924s; i99++) {
                    long j19 = ((i99 ^ i11) - 1) >> 31;
                    for (int i100 = 0; i100 < 3; i100++) {
                        long j21 = jArr13[i100];
                        long[] jArr15 = (long[]) this.f27921H;
                        jArr13[i100] = j21 ^ (jArr15[i98 + i100] & j19);
                        jArr14[i100] = jArr14[i100] ^ (jArr15[(i98 + 3) + i100] & j19);
                    }
                    i98 += 6;
                }
                return new C6011n((C7097f0) this.f27922L, new C7095e0(jArr13), new C7095e0(jArr14), C7097f0.f30308k, 5);
            case 19:
                long[] jArr16 = new long[3];
                long[] jArr17 = new long[3];
                int i101 = 0;
                for (int i102 = 0; i102 < this.f27924s; i102++) {
                    long j22 = ((i102 ^ i11) - 1) >> 31;
                    for (int i103 = 0; i103 < 3; i103++) {
                        long j23 = jArr16[i103];
                        long[] jArr18 = (long[]) this.f27921H;
                        jArr16[i103] = j23 ^ (jArr18[i101 + i103] & j22);
                        jArr17[i103] = jArr17[i103] ^ (jArr18[(i101 + 3) + i103] & j22);
                    }
                    i101 += 6;
                }
                return new C6011n((C7099g0) this.f27922L, new C7095e0(jArr16), new C7095e0(jArr17), C7099g0.f30313k, 6);
            case 20:
                long[] jArr19 = new long[3];
                long[] jArr20 = new long[3];
                int i104 = 0;
                for (int i105 = 0; i105 < this.f27924s; i105++) {
                    long j24 = ((i105 ^ i11) - 1) >> 31;
                    for (int i106 = 0; i106 < 3; i106++) {
                        long j25 = jArr19[i106];
                        long[] jArr21 = (long[]) this.f27921H;
                        jArr19[i106] = j25 ^ (jArr21[i104 + i106] & j24);
                        jArr20[i106] = jArr20[i106] ^ (jArr21[(i104 + 3) + i106] & j24);
                    }
                    i104 += 6;
                }
                return new C6011n((C7101h0) this.f27922L, new C7095e0(jArr19), new C7095e0(jArr20), C7101h0.f30317k, 7);
            case 21:
                long[] jArr22 = new long[4];
                long[] jArr23 = new long[4];
                int i107 = 0;
                for (int i108 = 0; i108 < this.f27924s; i108++) {
                    long j26 = ((i108 ^ i11) - 1) >> 31;
                    for (int i109 = 0; i109 < 4; i109++) {
                        long j27 = jArr22[i109];
                        long[] jArr24 = (long[]) this.f27921H;
                        jArr22[i109] = j27 ^ (jArr24[i107 + i109] & j26);
                        jArr23[i109] = jArr23[i109] ^ (jArr24[(i107 + 4) + i109] & j26);
                    }
                    i107 += 8;
                }
                return new C6011n((C7105j0) this.f27922L, new C7103i0(jArr22), new C7103i0(jArr23), C7105j0.f30325k, 8);
            case 22:
                long[] jArr25 = new long[4];
                long[] jArr26 = new long[4];
                int i110 = 0;
                for (int i111 = 0; i111 < this.f27924s; i111++) {
                    long j28 = ((i111 ^ i11) - 1) >> 31;
                    for (int i112 = 0; i112 < 4; i112++) {
                        long j29 = jArr25[i112];
                        long[] jArr27 = (long[]) this.f27921H;
                        jArr25[i112] = j29 ^ (jArr27[i110 + i112] & j28);
                        jArr26[i112] = jArr26[i112] ^ (jArr27[(i110 + 4) + i112] & j28);
                    }
                    i110 += 8;
                }
                return new C6011n((C7107k0) this.f27922L, new C7103i0(jArr25), new C7103i0(jArr26), C7107k0.f30330k, 9);
            case 23:
                long[] jArr28 = new long[4];
                long[] jArr29 = new long[4];
                int i113 = 0;
                for (int i114 = 0; i114 < this.f27924s; i114++) {
                    long j31 = ((i114 ^ i11) - 1) >> 31;
                    for (int i115 = 0; i115 < 4; i115++) {
                        long j32 = jArr28[i115];
                        long[] jArr30 = (long[]) this.f27921H;
                        jArr28[i115] = j32 ^ (jArr30[i113 + i115] & j31);
                        jArr29[i115] = jArr29[i115] ^ (jArr30[(i113 + 4) + i115] & j31);
                    }
                    i113 += 8;
                }
                return new C6011n((C7111m0) this.f27922L, new C7109l0(jArr28), new C7109l0(jArr29), C7111m0.f30338k, 10);
            case 24:
                long[] jArr31 = new long[4];
                long[] jArr32 = new long[4];
                int i116 = 0;
                for (int i117 = 0; i117 < this.f27924s; i117++) {
                    long j33 = ((i117 ^ i11) - 1) >> 31;
                    for (int i118 = 0; i118 < 4; i118++) {
                        long j34 = jArr31[i118];
                        long[] jArr33 = (long[]) this.f27921H;
                        jArr31[i118] = j34 ^ (jArr33[i116 + i118] & j33);
                        jArr32[i118] = jArr32[i118] ^ (jArr33[(i116 + 4) + i118] & j33);
                    }
                    i116 += 8;
                }
                return new C6011n((C7113n0) this.f27922L, new C7109l0(jArr31), new C7109l0(jArr32), C7113n0.f30343k, 11);
            case 25:
                long[] jArr34 = new long[4];
                long[] jArr35 = new long[4];
                int i119 = 0;
                for (int i120 = 0; i120 < this.f27924s; i120++) {
                    long j35 = ((i120 ^ i11) - 1) >> 31;
                    for (int i121 = 0; i121 < 4; i121++) {
                        long j36 = jArr34[i121];
                        long[] jArr36 = (long[]) this.f27921H;
                        jArr34[i121] = j36 ^ (jArr36[i119 + i121] & j35);
                        jArr35[i121] = jArr35[i121] ^ (jArr36[(i119 + 4) + i121] & j35);
                    }
                    i119 += 8;
                }
                return new C6011n((C7117p0) this.f27922L, new C7115o0(jArr34), new C7115o0(jArr35), C7117p0.f30351k, 12);
            case 26:
                long[] jArr37 = new long[5];
                long[] jArr38 = new long[5];
                int i122 = 0;
                for (int i123 = 0; i123 < this.f27924s; i123++) {
                    long j37 = ((i123 ^ i11) - 1) >> 31;
                    for (int i124 = 0; i124 < 5; i124++) {
                        long j38 = jArr37[i124];
                        long[] jArr39 = (long[]) this.f27921H;
                        jArr37[i124] = j38 ^ (jArr39[i122 + i124] & j37);
                        jArr38[i124] = jArr38[i124] ^ (jArr39[(i122 + 5) + i124] & j37);
                    }
                    i122 += 10;
                }
                return new C6011n((C7121r0) this.f27922L, new C7119q0(jArr37), new C7119q0(jArr38), C7121r0.f30359k, 13);
            case 27:
                long[] jArr40 = new long[5];
                long[] jArr41 = new long[5];
                int i125 = 0;
                for (int i126 = 0; i126 < this.f27924s; i126++) {
                    long j39 = ((i126 ^ i11) - 1) >> 31;
                    for (int i127 = 0; i127 < 5; i127++) {
                        long j41 = jArr40[i127];
                        long[] jArr42 = (long[]) this.f27921H;
                        jArr40[i127] = j41 ^ (jArr42[i125 + i127] & j39);
                        jArr41[i127] = jArr41[i127] ^ (jArr42[(i125 + 5) + i127] & j39);
                    }
                    i125 += 10;
                }
                return new C6011n((C7123s0) this.f27922L, new C7119q0(jArr40), new C7119q0(jArr41), C7123s0.f30364k, 14);
            case 28:
                long[] jArr43 = new long[7];
                long[] jArr44 = new long[7];
                int i128 = 0;
                for (int i129 = 0; i129 < this.f27924s; i129++) {
                    long j42 = ((i129 ^ i11) - 1) >> 31;
                    for (int i130 = 0; i130 < 7; i130++) {
                        long j43 = jArr43[i130];
                        long[] jArr45 = (long[]) this.f27921H;
                        jArr43[i130] = j43 ^ (jArr45[i128 + i130] & j42);
                        jArr44[i130] = jArr44[i130] ^ (jArr45[(i128 + 7) + i130] & j42);
                    }
                    i128 += 14;
                }
                return new C6011n((C7127u0) this.f27922L, new C7125t0(jArr43), new C7125t0(jArr44), C7127u0.f30372k, 15);
            default:
                long[] jArr46 = new long[7];
                long[] jArr47 = new long[7];
                int i131 = 0;
                for (int i132 = 0; i132 < this.f27924s; i132++) {
                    long j44 = ((i132 ^ i11) - 1) >> 31;
                    for (int i133 = 0; i133 < 7; i133++) {
                        long j45 = jArr46[i133];
                        long[] jArr48 = (long[]) this.f27921H;
                        jArr46[i133] = j45 ^ (jArr48[i131 + i133] & j44);
                        jArr47[i133] = jArr47[i133] ^ (jArr48[(i131 + 7) + i133] & j44);
                    }
                    i131 += 14;
                }
                return new C6011n((C7129v0) this.f27922L, new C7125t0(jArr46), new C7125t0(jArr47), C7129v0.f30376k, 16);
        }
    }

    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: v */
    public final AbstractC6013p mo13742v(int i11) {
        switch (this.f27923f) {
            case 0:
                int[] iArr = new int[8];
                int[] iArr2 = new int[8];
                int i12 = i11 * 16;
                for (int i13 = 0; i13 < 8; i13++) {
                    int[] iArr3 = (int[]) this.f27921H;
                    iArr[i13] = iArr3[i12 + i13];
                    iArr2[i13] = iArr3[i12 + 8 + i13];
                }
                return new C6012o((C6314b) this.f27922L, new C6316d(iArr), new C6316d(iArr2), C6314b.f27928m, 1);
            case 1:
                int[] iArr4 = new int[8];
                int[] iArr5 = new int[8];
                int i14 = i11 * 16;
                for (int i15 = 0; i15 < 8; i15++) {
                    int[] iArr6 = (int[]) this.f27921H;
                    iArr4[i15] = iArr6[i14 + i15];
                    iArr5[i15] = iArr6[i14 + 8 + i15];
                }
                return new C6012o((C6546a) this.f27922L, new C6548c(iArr4), new C6548c(iArr5), C6546a.f28671k, 2);
            case 2:
                int[] iArr7 = new int[4];
                int[] iArr8 = new int[4];
                int i16 = i11 * 8;
                for (int i17 = 0; i17 < 4; i17++) {
                    int[] iArr9 = (int[]) this.f27921H;
                    iArr7[i17] = iArr9[i16 + i17];
                    iArr8[i17] = iArr9[i16 + 4 + i17];
                }
                return (C6012o) ((C7086a) this.f27922L).mo13758e(new C7090c(iArr7), new C7090c(iArr8));
            case 3:
                int[] iArr10 = new int[5];
                int[] iArr11 = new int[5];
                int i18 = i11 * 10;
                for (int i19 = 0; i19 < 5; i19++) {
                    int[] iArr12 = (int[]) this.f27921H;
                    iArr10[i19] = iArr12[i18 + i19];
                    iArr11[i19] = iArr12[i18 + 5 + i19];
                }
                return (C6012o) ((C7092d) this.f27922L).mo13758e(new C7100h(iArr10), new C7100h(iArr11));
            case 4:
                int[] iArr13 = new int[5];
                int[] iArr14 = new int[5];
                int i21 = i11 * 10;
                for (int i22 = 0; i22 < 5; i22++) {
                    int[] iArr15 = (int[]) this.f27921H;
                    iArr13[i22] = iArr15[i21 + i22];
                    iArr14[i22] = iArr15[i21 + 5 + i22];
                }
                return (C6012o) ((C7094e) this.f27922L).mo13758e(new C7096f(iArr13), new C7096f(iArr14));
            case 5:
                int[] iArr16 = new int[5];
                int[] iArr17 = new int[5];
                int i23 = i11 * 10;
                for (int i24 = 0; i24 < 5; i24++) {
                    int[] iArr18 = (int[]) this.f27921H;
                    iArr16[i24] = iArr18[i23 + i24];
                    iArr17[i24] = iArr18[i23 + 5 + i24];
                }
                return (C6012o) ((C7098g) this.f27922L).mo13758e(new C7100h(iArr16), new C7100h(iArr17));
            case 6:
                int[] iArr19 = new int[6];
                int[] iArr20 = new int[6];
                int i25 = i11 * 12;
                for (int i26 = 0; i26 < 6; i26++) {
                    int[] iArr21 = (int[]) this.f27921H;
                    iArr19[i26] = iArr21[i25 + i26];
                    iArr20[i26] = iArr21[i25 + 6 + i26];
                }
                return (C6012o) ((C7102i) this.f27922L).mo13758e(new C7104j(iArr19), new C7104j(iArr20));
            case 7:
                int[] iArr22 = new int[6];
                int[] iArr23 = new int[6];
                int i27 = i11 * 12;
                for (int i28 = 0; i28 < 6; i28++) {
                    int[] iArr24 = (int[]) this.f27921H;
                    iArr22[i28] = iArr24[i27 + i28];
                    iArr23[i28] = iArr24[i27 + 6 + i28];
                }
                return (C6012o) ((C7106k) this.f27922L).mo13758e(new C7108l(iArr22), new C7108l(iArr23));
            case 8:
                int[] iArr25 = new int[7];
                int[] iArr26 = new int[7];
                int i29 = 0;
                for (int i31 = 0; i31 < this.f27924s; i31++) {
                    int i32 = ((i31 ^ i11) - 1) >> 31;
                    for (int i33 = 0; i33 < 7; i33++) {
                        int i34 = iArr25[i33];
                        int[] iArr27 = (int[]) this.f27921H;
                        iArr25[i33] = i34 ^ (iArr27[i29 + i33] & i32);
                        iArr26[i33] = iArr26[i33] ^ (iArr27[(i29 + 7) + i33] & i32);
                    }
                    i29 += 14;
                }
                return (C6012o) ((C7110m) this.f27922L).mo13758e(new C7112n(iArr25), new C7112n(iArr26));
            case 9:
                int[] iArr28 = new int[7];
                int[] iArr29 = new int[7];
                int i35 = i11 * 14;
                for (int i36 = 0; i36 < 7; i36++) {
                    int[] iArr30 = (int[]) this.f27921H;
                    iArr28[i36] = iArr30[i35 + i36];
                    iArr29[i36] = iArr30[i35 + 7 + i36];
                }
                return (C6012o) ((C7114o) this.f27922L).mo13758e(new C7116p(iArr28), new C7116p(iArr29));
            case 10:
                int[] iArr31 = new int[8];
                int[] iArr32 = new int[8];
                int i37 = i11 * 16;
                for (int i38 = 0; i38 < 8; i38++) {
                    int[] iArr33 = (int[]) this.f27921H;
                    iArr31[i38] = iArr33[i37 + i38];
                    iArr32[i38] = iArr33[i37 + 8 + i38];
                }
                return (C6012o) ((C7118q) this.f27922L).mo13758e(new C7120r(iArr31), new C7120r(iArr32));
            case 11:
                int[] iArr34 = new int[8];
                int[] iArr35 = new int[8];
                int i39 = i11 * 16;
                for (int i41 = 0; i41 < 8; i41++) {
                    int[] iArr36 = (int[]) this.f27921H;
                    iArr34[i41] = iArr36[i39 + i41];
                    iArr35[i41] = iArr36[i39 + 8 + i41];
                }
                return (C6012o) ((C7122s) this.f27922L).mo13758e(new C7124t(iArr34), new C7124t(iArr35));
            case 12:
                int[] iArr37 = new int[12];
                int[] iArr38 = new int[12];
                int i42 = i11 * 24;
                for (int i43 = 0; i43 < 12; i43++) {
                    int[] iArr39 = (int[]) this.f27921H;
                    iArr37[i43] = iArr39[i42 + i43];
                    iArr38[i43] = iArr39[i42 + 12 + i43];
                }
                return (C6012o) ((C7126u) this.f27922L).mo13758e(new C7128v(iArr37), new C7128v(iArr38));
            case 13:
                int[] iArr40 = new int[17];
                int[] iArr41 = new int[17];
                int i44 = i11 * 34;
                for (int i45 = 0; i45 < 17; i45++) {
                    int i46 = iArr40[i45];
                    int[] iArr42 = (int[]) this.f27921H;
                    iArr40[i45] = i46 ^ iArr42[i44 + i45];
                    iArr41[i45] = iArr41[i45] ^ iArr42[(i44 + 17) + i45];
                }
                return (C6012o) ((C7130w) this.f27922L).mo13758e(new C7132x(iArr40), new C7132x(iArr41));
            case 14:
                long[] jArr = new long[2];
                long[] jArr2 = new long[2];
                int i47 = i11 * 4;
                for (int i48 = 0; i48 < 2; i48++) {
                    long[] jArr3 = (long[]) this.f27921H;
                    jArr[i48] = jArr3[i47 + i48];
                    jArr2[i48] = jArr3[i47 + 2 + i48];
                }
                return new C6011n((C7136z) this.f27922L, new C7134y(jArr), new C7134y(jArr2), C7136z.f30391k, 1);
            case 15:
                long[] jArr4 = new long[2];
                long[] jArr5 = new long[2];
                int i49 = i11 * 4;
                for (int i51 = 0; i51 < 2; i51++) {
                    long[] jArr6 = (long[]) this.f27921H;
                    jArr4[i51] = jArr6[i49 + i51];
                    jArr5[i51] = jArr6[i49 + 2 + i51];
                }
                return new C6011n((C7087a0) this.f27922L, new C7134y(jArr4), new C7134y(jArr5), C7087a0.f30256k, 2);
            case 16:
                long[] jArr7 = new long[3];
                long[] jArr8 = new long[3];
                int i52 = i11 * 6;
                for (int i53 = 0; i53 < 3; i53++) {
                    long[] jArr9 = (long[]) this.f27921H;
                    jArr7[i53] = jArr9[i52 + i53];
                    jArr8[i53] = jArr9[i52 + 3 + i53];
                }
                return new C6011n((C7091c0) this.f27922L, new C7089b0(jArr7), new C7089b0(jArr8), C7091c0.f30295k, 3);
            case 17:
                long[] jArr10 = new long[3];
                long[] jArr11 = new long[3];
                int i54 = i11 * 6;
                for (int i55 = 0; i55 < 3; i55++) {
                    long[] jArr12 = (long[]) this.f27921H;
                    jArr10[i55] = jArr12[i54 + i55];
                    jArr11[i55] = jArr12[i54 + 3 + i55];
                }
                return new C6011n((C7093d0) this.f27922L, new C7089b0(jArr10), new C7089b0(jArr11), C7093d0.f30300k, 4);
            case 18:
                long[] jArr13 = new long[3];
                long[] jArr14 = new long[3];
                int i56 = i11 * 6;
                for (int i57 = 0; i57 < 3; i57++) {
                    long[] jArr15 = (long[]) this.f27921H;
                    jArr13[i57] = jArr15[i56 + i57];
                    jArr14[i57] = jArr15[i56 + 3 + i57];
                }
                return new C6011n((C7097f0) this.f27922L, new C7095e0(jArr13), new C7095e0(jArr14), C7097f0.f30308k, 5);
            case 19:
                long[] jArr16 = new long[3];
                long[] jArr17 = new long[3];
                int i58 = i11 * 6;
                for (int i59 = 0; i59 < 3; i59++) {
                    long[] jArr18 = (long[]) this.f27921H;
                    jArr16[i59] = jArr18[i58 + i59];
                    jArr17[i59] = jArr18[i58 + 3 + i59];
                }
                return new C6011n((C7099g0) this.f27922L, new C7095e0(jArr16), new C7095e0(jArr17), C7099g0.f30313k, 6);
            case 20:
                long[] jArr19 = new long[3];
                long[] jArr20 = new long[3];
                int i60 = i11 * 6;
                for (int i61 = 0; i61 < 3; i61++) {
                    long[] jArr21 = (long[]) this.f27921H;
                    jArr19[i61] = jArr21[i60 + i61];
                    jArr20[i61] = jArr21[i60 + 3 + i61];
                }
                return new C6011n((C7101h0) this.f27922L, new C7095e0(jArr19), new C7095e0(jArr20), C7101h0.f30317k, 7);
            case 21:
                long[] jArr22 = new long[4];
                long[] jArr23 = new long[4];
                int i62 = i11 * 8;
                for (int i63 = 0; i63 < 4; i63++) {
                    long[] jArr24 = (long[]) this.f27921H;
                    jArr22[i63] = jArr24[i62 + i63];
                    jArr23[i63] = jArr24[i62 + 4 + i63];
                }
                return new C6011n((C7105j0) this.f27922L, new C7103i0(jArr22), new C7103i0(jArr23), C7105j0.f30325k, 8);
            case 22:
                long[] jArr25 = new long[4];
                long[] jArr26 = new long[4];
                int i64 = i11 * 8;
                for (int i65 = 0; i65 < 4; i65++) {
                    long j11 = jArr25[i65];
                    long[] jArr27 = (long[]) this.f27921H;
                    jArr25[i65] = j11 ^ jArr27[i64 + i65];
                    jArr26[i65] = jArr26[i65] ^ jArr27[(i64 + 4) + i65];
                }
                return new C6011n((C7107k0) this.f27922L, new C7103i0(jArr25), new C7103i0(jArr26), C7107k0.f30330k, 9);
            case 23:
                long[] jArr28 = new long[4];
                long[] jArr29 = new long[4];
                int i66 = i11 * 8;
                for (int i67 = 0; i67 < 4; i67++) {
                    long[] jArr30 = (long[]) this.f27921H;
                    jArr28[i67] = jArr30[i66 + i67];
                    jArr29[i67] = jArr30[i66 + 4 + i67];
                }
                return new C6011n((C7111m0) this.f27922L, new C7109l0(jArr28), new C7109l0(jArr29), C7111m0.f30338k, 10);
            case 24:
                long[] jArr31 = new long[4];
                long[] jArr32 = new long[4];
                int i68 = i11 * 8;
                for (int i69 = 0; i69 < 4; i69++) {
                    long[] jArr33 = (long[]) this.f27921H;
                    jArr31[i69] = jArr33[i68 + i69];
                    jArr32[i69] = jArr33[i68 + 4 + i69];
                }
                return new C6011n((C7113n0) this.f27922L, new C7109l0(jArr31), new C7109l0(jArr32), C7113n0.f30343k, 11);
            case 25:
                long[] jArr34 = new long[4];
                long[] jArr35 = new long[4];
                int i70 = i11 * 8;
                for (int i71 = 0; i71 < 4; i71++) {
                    long[] jArr36 = (long[]) this.f27921H;
                    jArr34[i71] = jArr36[i70 + i71];
                    jArr35[i71] = jArr36[i70 + 4 + i71];
                }
                return new C6011n((C7117p0) this.f27922L, new C7115o0(jArr34), new C7115o0(jArr35), C7117p0.f30351k, 12);
            case 26:
                long[] jArr37 = new long[5];
                long[] jArr38 = new long[5];
                int i72 = i11 * 10;
                for (int i73 = 0; i73 < 5; i73++) {
                    long[] jArr39 = (long[]) this.f27921H;
                    jArr37[i73] = jArr39[i72 + i73];
                    jArr38[i73] = jArr39[i72 + 5 + i73];
                }
                return new C6011n((C7121r0) this.f27922L, new C7119q0(jArr37), new C7119q0(jArr38), C7121r0.f30359k, 13);
            case 27:
                long[] jArr40 = new long[5];
                long[] jArr41 = new long[5];
                int i74 = i11 * 10;
                for (int i75 = 0; i75 < 5; i75++) {
                    long[] jArr42 = (long[]) this.f27921H;
                    jArr40[i75] = jArr42[i74 + i75];
                    jArr41[i75] = jArr42[i74 + 5 + i75];
                }
                return new C6011n((C7123s0) this.f27922L, new C7119q0(jArr40), new C7119q0(jArr41), C7123s0.f30364k, 14);
            case 28:
                long[] jArr43 = new long[7];
                long[] jArr44 = new long[7];
                int i76 = i11 * 14;
                for (int i77 = 0; i77 < 7; i77++) {
                    long[] jArr45 = (long[]) this.f27921H;
                    jArr43[i77] = jArr45[i76 + i77];
                    jArr44[i77] = jArr45[i76 + 7 + i77];
                }
                return new C6011n((C7127u0) this.f27922L, new C7125t0(jArr43), new C7125t0(jArr44), C7127u0.f30372k, 15);
            default:
                long[] jArr46 = new long[7];
                long[] jArr47 = new long[7];
                int i78 = i11 * 14;
                for (int i79 = 0; i79 < 7; i79++) {
                    long[] jArr48 = (long[]) this.f27921H;
                    jArr46[i79] = jArr48[i78 + i79];
                    jArr47[i79] = jArr48[i78 + 7 + i79];
                }
                return new C6011n((C7129v0) this.f27922L, new C7125t0(jArr46), new C7125t0(jArr47), C7129v0.f30376k, 16);
        }
    }
}
