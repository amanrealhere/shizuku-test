package h10;

import b50.AbstractC1064d;
import c10.C1397w0;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import f30.C4561e;
import java.security.SecureRandom;
import l00.C6489h0;
import p004a3.C0076d;
import p115e8.C4206c;
import p115e8.C4208e;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: h10.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5272a {

    /* JADX INFO: renamed from: a */
    public final SecureRandom f24467a;

    /* JADX INFO: renamed from: b */
    public final C6489h0 f24468b = new C6489h0(256);

    /* JADX INFO: renamed from: c */
    public final int f24469c;

    /* JADX INFO: renamed from: d */
    public final int f24470d;

    /* JADX INFO: renamed from: e */
    public final int f24471e;

    /* JADX INFO: renamed from: f */
    public final int f24472f;

    /* JADX INFO: renamed from: g */
    public final int f24473g;

    /* JADX INFO: renamed from: h */
    public final int f24474h;

    /* JADX INFO: renamed from: i */
    public final int f24475i;

    /* JADX INFO: renamed from: j */
    public final int f24476j;

    /* JADX INFO: renamed from: k */
    public final int f24477k;

    /* JADX INFO: renamed from: l */
    public final int f24478l;

    /* JADX INFO: renamed from: m */
    public final int f24479m;

    /* JADX INFO: renamed from: n */
    public final int f24480n;

    /* JADX INFO: renamed from: o */
    public final int f24481o;

    /* JADX INFO: renamed from: p */
    public final int f24482p;

    /* JADX INFO: renamed from: q */
    public final int f24483q;

    /* JADX INFO: renamed from: r */
    public final C4561e f24484r;

    public C5272a(int i11, SecureRandom secureRandom) {
        if (i11 == 2) {
            this.f24472f = 4;
            this.f24473g = 4;
            this.f24474h = 2;
            this.f24475i = 39;
            this.f24476j = 78;
            this.f24477k = SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH;
            this.f24478l = 95232;
            this.f24479m = 80;
            this.f24469c = 576;
            this.f24470d = 192;
            this.f24471e = 96;
            this.f24480n = 32;
        } else if (i11 == 3) {
            this.f24472f = 6;
            this.f24473g = 5;
            this.f24474h = 4;
            this.f24475i = 49;
            this.f24476j = 196;
            this.f24477k = SpenSettingSelectionInfo.FIND_TYPE_PLOT;
            this.f24478l = 261888;
            this.f24479m = 55;
            this.f24469c = 640;
            this.f24470d = 128;
            this.f24471e = 128;
            this.f24480n = 48;
        } else {
            if (i11 != 5) {
                throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "The mode ", "is not supported by Crystals Dilithium!"));
            }
            this.f24472f = 8;
            this.f24473g = 7;
            this.f24474h = 2;
            this.f24475i = 60;
            this.f24476j = MOCRLang.KANNADA;
            this.f24477k = SpenSettingSelectionInfo.FIND_TYPE_PLOT;
            this.f24478l = 261888;
            this.f24479m = 75;
            this.f24469c = 640;
            this.f24470d = 128;
            this.f24471e = 96;
            this.f24480n = 64;
        }
        this.f24484r = new C4561e(1);
        this.f24467a = secureRandom;
        int i12 = this.f24479m;
        int i13 = this.f24472f;
        int i14 = i12 + i13;
        this.f24481o = (i13 * 320) + 32;
        this.f24482p = AbstractC10177l0.m19434B(this.f24473g, this.f24469c, this.f24480n, i14);
        int i15 = this.f24477k;
        if (i15 == 131072) {
            this.f24483q = 5;
        } else {
            if (i15 != 524288) {
                throw new RuntimeException("Wrong Dilithium Gamma1!");
            }
            this.f24483q = 5;
        }
    }

    /* JADX INFO: renamed from: d */
    public static C5272a m12745d(C1397w0 c1397w0, SecureRandom secureRandom) {
        return new C5272a(c1397w0.f5669a, secureRandom);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12746a(byte[] bArr, byte[] bArr2, int i11, C6489h0 c6489h0, byte[] bArr3, byte[] bArr4) {
        int i12;
        C0076d[] c0076dArr;
        if (i11 != this.f24482p) {
            return false;
        }
        int i13 = this.f24472f;
        C0076d[] c0076dArr2 = (C0076d[]) new C4206c(this, i13).f21320b;
        int i14 = this.f24473g;
        C4206c c4206c = new C4206c(this, i14);
        int i15 = 0;
        while (true) {
            int i16 = this.f24480n;
            int i17 = this.f24469c;
            if (i15 < i14) {
                C0076d c0076d = ((C0076d[]) c4206c.f21320b)[i15];
                int i18 = (i15 * i17) + i16;
                i15++;
                byte[] bArrM2659t = AbstractC1064d.m2659t(i18, (i17 * i15) + i16, bArr2);
                int[] iArr = (int[]) c0076d.f178b;
                int i19 = ((C5272a) c0076d.f179c).f24477k;
                if (i19 == 131072) {
                    int i21 = 0;
                    for (int i22 = 64; i21 < i22; i22 = 64) {
                        int i23 = i21 * 4;
                        int i24 = i21 * 9;
                        int i25 = (bArrM2659t[i24] & 255) | ((bArrM2659t[i24 + 1] & 255) << 8);
                        int i26 = bArrM2659t[i24 + 2] & 255;
                        iArr[i23] = (i25 | (i26 << 16)) & 262143;
                        int i27 = i23 + 1;
                        C0076d[] c0076dArr3 = c0076dArr2;
                        int i28 = ((bArrM2659t[i24 + 3] & 255) << 6) | (i26 >>> 2);
                        int i29 = bArrM2659t[i24 + 4] & 255;
                        iArr[i27] = (i28 | (i29 << 14)) & 262143;
                        int i31 = i23 + 2;
                        int i32 = ((bArrM2659t[i24 + 5] & 255) << 4) | (i29 >>> 4);
                        int i33 = bArrM2659t[i24 + 6] & 255;
                        iArr[i31] = (i32 | (i33 << 12)) & 262143;
                        int i34 = i23 + 3;
                        iArr[i34] = (((bArrM2659t[i24 + 7] & 255) << 2) | (i33 >>> 6) | ((bArrM2659t[i24 + 8] & 255) << 10)) & 262143;
                        iArr[i23] = i19 - iArr[i23];
                        iArr[i27] = i19 - iArr[i27];
                        iArr[i31] = i19 - iArr[i31];
                        iArr[i34] = i19 - iArr[i34];
                        i21++;
                        c0076dArr2 = c0076dArr3;
                    }
                    c0076dArr = c0076dArr2;
                } else {
                    c0076dArr = c0076dArr2;
                    if (i19 != 524288) {
                        throw new RuntimeException("Wrong Dilithium Gamma1!");
                    }
                    for (int i35 = 0; i35 < 128; i35++) {
                        int i36 = i35 * 2;
                        int i37 = i35 * 5;
                        int i38 = (bArrM2659t[i37] & 255) | ((bArrM2659t[i37 + 1] & 255) << 8);
                        int i39 = bArrM2659t[i37 + 2] & 255;
                        iArr[i36] = (i38 | (i39 << 16)) & 1048575;
                        int i41 = i36 + 1;
                        iArr[i41] = (((bArrM2659t[i37 + 3] & 255) << 4) | (i39 >>> 4) | ((bArrM2659t[i37 + 4] & 255) << 12)) & 1048575;
                        iArr[i36] = i19 - iArr[i36];
                        iArr[i41] = i19 - iArr[i41];
                    }
                }
                c0076dArr2 = c0076dArr;
            } else {
                C0076d[] c0076dArr4 = c0076dArr2;
                int i42 = (i14 * i17) + i16;
                int i43 = 0;
                int i44 = 0;
                while (true) {
                    int i45 = this.f24479m;
                    if (i43 < i13) {
                        int[] iArr2 = (int[]) c0076dArr4[i43].f178b;
                        for (int i46 = 0; i46 < 256; i46++) {
                            iArr2[i46] = 0;
                        }
                        int i47 = i42 + i45 + i43;
                        int i48 = bArr2[i47] & ScoverState.TYPE_NFC_SMART_COVER;
                        if (i48 < i44 || i48 > i45) {
                            return false;
                        }
                        int i49 = i44;
                        while (true) {
                            i12 = bArr2[i47];
                            if (i49 < (i12 & ScoverState.TYPE_NFC_SMART_COVER)) {
                                if (i49 > i44) {
                                    int i51 = i42 + i49;
                                    if ((bArr2[i51] & 255) <= (bArr2[i51 - 1] & 255)) {
                                        return false;
                                    }
                                }
                                iArr2[bArr2[i42 + i49] & 255] = 1;
                                i49++;
                            }
                        }
                        i43++;
                        i44 = i12;
                    } else {
                        while (i44 < i45) {
                            if ((bArr2[i42 + i44] & 255) != 0) {
                                return false;
                            }
                            i44++;
                        }
                        if (c4206c.m11604K(this.f24477k - this.f24476j)) {
                            return false;
                        }
                        C0076d c0076d2 = new C0076d(this);
                        C4208e c4208e = new C4208e(this);
                        C4206c c4206c2 = new C4206c(this, i13);
                        C0076d[] c0076dArr5 = (C0076d[]) c4206c2.f21320b;
                        C4206c c4206c3 = new C4206c(this, i13);
                        int i52 = 0;
                        while (i52 < i13) {
                            C0076d c0076d3 = c0076dArr5[i52];
                            int i53 = i52 * 320;
                            i52++;
                            int i54 = i13;
                            byte[] bArrM2659t2 = AbstractC1064d.m2659t(i53, i52 * 320, bArr4);
                            int[] iArr3 = (int[]) c0076d3.f178b;
                            for (int i55 = 0; i55 < 64; i55++) {
                                int i56 = i55 * 4;
                                int i57 = i55 * 5;
                                int i58 = bArrM2659t2[i57] & 255;
                                int i59 = bArrM2659t2[i57 + 1] & 255;
                                iArr3[i56] = (i58 | (i59 << 8)) & 1023;
                                int i60 = i56 + 1;
                                int i61 = i59 >> 2;
                                int i62 = bArrM2659t2[i57 + 2] & 255;
                                iArr3[i60] = (i61 | (i62 << 6)) & 1023;
                                int i63 = i56 + 2;
                                int i64 = i62 >> 4;
                                int i65 = bArrM2659t2[i57 + 3] & 255;
                                iArr3[i63] = (i64 | (i65 << 4)) & 1023;
                                iArr3[i56 + 3] = ((i65 >> 6) | ((bArrM2659t2[i57 + 4] & 255) << 2)) & 1023;
                            }
                            i13 = i54;
                        }
                        int i66 = i13;
                        c0076d2.m215i(i16, bArr2);
                        c4208e.m11661R(bArr3);
                        c4206c.m11617Y();
                        c4208e.m11665X(c4206c3, c4206c);
                        c0076d2.m198A();
                        for (C0076d c0076d4 : c0076dArr5) {
                            int[] iArr4 = (int[]) c0076d4.f178b;
                            for (int i67 = 0; i67 < 256; i67++) {
                                iArr4[i67] = iArr4[i67] << 13;
                            }
                        }
                        c4206c2.m11617Y();
                        c4206c2.m11616X(c0076d2, c4206c2);
                        c4206c3.m11621b0(c4206c2);
                        c4206c3.m11619a0();
                        c4206c3.m11611S();
                        c4206c3.m11606M();
                        int i68 = 0;
                        while (true) {
                            C0076d[] c0076dArr6 = (C0076d[]) c4206c3.f21320b;
                            if (i68 >= c0076dArr6.length) {
                                c4206c3.m11613U(this, bArr, 64);
                                c6489h0.m14448k(0, (this.f24470d * i66) + 64, bArr);
                                c6489h0.mo12729h(0, i16, bArr);
                                return AbstractC1064d.m2656q(bArr2, i16, 0, bArr, 0);
                            }
                            C0076d c0076d5 = c0076dArr6[i68];
                            C0076d c0076d6 = c0076dArr4[i68];
                            int[] iArr5 = (int[]) c0076d5.f178b;
                            int[] iArr6 = (int[]) c0076d6.f178b;
                            int i69 = ((C5272a) c0076d5.f179c).f24478l;
                            for (int i70 = 0; i70 < 256; i70++) {
                                int i71 = iArr5[i70];
                                int i72 = iArr6[i70];
                                long jM12750a = AbstractC5273b.m12750a(i71, i69);
                                int i73 = (int) (jM12750a >> 32);
                                int i74 = (int) jM12750a;
                                if (i72 != 0) {
                                    if (i69 == 261888) {
                                        i74 = (i73 > 0 ? i74 + 1 : i74 - 1) & 15;
                                    } else {
                                        if (i69 != 95232) {
                                            throw new RuntimeException("Wrong Gamma2!");
                                        }
                                        i74 = i73 > 0 ? i74 == 43 ? 0 : i74 + 1 : i74 == 0 ? 43 : i74 - 1;
                                    }
                                }
                                iArr5[i70] = i74;
                            }
                            i68++;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final byte[][] m12747b(byte[] bArr) {
        byte[] bArr2 = new byte[128];
        byte[] bArr3 = new byte[64];
        byte[] bArr4 = new byte[32];
        byte[] bArr5 = new byte[64];
        byte[] bArr6 = new byte[32];
        C4208e c4208e = new C4208e(this);
        int i11 = this.f24473g;
        C4206c c4206c = new C4206c(this, i11);
        int i12 = this.f24472f;
        C4206c c4206c2 = new C4206c(this, i12);
        C4206c c4206c3 = new C4206c(this, i12);
        C4206c c4206c4 = new C4206c(this, i12);
        C6489h0 c6489h0 = this.f24468b;
        int i13 = 0;
        c6489h0.m14448k(0, 32, bArr);
        c6489h0.mo11226d((byte) i12);
        c6489h0.mo11226d((byte) i11);
        c6489h0.mo12729h(0, 128, bArr2);
        System.arraycopy(bArr2, 0, bArr4, 0, 32);
        System.arraycopy(bArr2, 32, bArr5, 0, 64);
        System.arraycopy(bArr2, 96, bArr6, 0, 32);
        c4208e.m11661R(bArr4);
        c4206c.m11623c0(bArr5, (short) 0);
        c4206c2.m11623c0(bArr5, (short) i11);
        C4206c c4206c5 = new C4206c(this, i11);
        c4206c.m11607N(c4206c5);
        c4206c5.m11617Y();
        c4208e.m11665X(c4206c3, c4206c5);
        c4206c3.m11619a0();
        c4206c3.m11611S();
        c4206c3.m11599E(c4206c2);
        c4206c3.m11606M();
        c4206c3.m11618Z(c4206c4);
        byte[] bArrM12752c = AbstractC5273b.m12752c(c4206c3, this);
        c6489h0.m14448k(0, 32, bArr4);
        c6489h0.m14448k(0, bArrM12752c.length, bArrM12752c);
        c6489h0.mo12729h(0, 64, bArr3);
        char c11 = 6;
        byte[][] bArr7 = new byte[6][];
        bArr7[0] = bArr4;
        char c12 = 1;
        bArr7[1] = bArr6;
        char c13 = 2;
        bArr7[2] = bArr3;
        int i14 = this.f24471e;
        char c14 = 3;
        bArr7[3] = new byte[i11 * i14];
        int i15 = 0;
        while (i15 < i11) {
            ((C0076d[]) c4206c.f21320b)[i15].m230y(i15 * i14, bArr7[3]);
            i15++;
            i13 = i13;
        }
        int i16 = i13;
        char c15 = 4;
        bArr7[4] = new byte[i12 * i14];
        for (int i17 = i16; i17 < i12; i17++) {
            ((C0076d[]) c4206c2.f21320b)[i17].m230y(i17 * i14, bArr7[4]);
        }
        char c16 = 5;
        bArr7[5] = new byte[i12 * 416];
        int i18 = i16;
        while (i18 < i12) {
            C0076d c0076d = ((C0076d[]) c4206c4.f21320b)[i18];
            byte[] bArr8 = bArr7[c16];
            int i19 = i18 * 416;
            int[] iArr = (int[]) c0076d.f178b;
            int i21 = i16;
            while (i21 < 32) {
                int i22 = i21 * 8;
                char c17 = c16;
                char c18 = c11;
                char c19 = c15;
                char c21 = c12;
                char c22 = c13;
                char c23 = c14;
                int i23 = i18;
                int[] iArr2 = {4096 - iArr[i22], 4096 - iArr[i22 + 1], 4096 - iArr[i22 + 2], 4096 - iArr[i22 + 3], 4096 - iArr[i22 + 4], 4096 - iArr[i22 + 5], 4096 - iArr[i22 + 6], 4096 - iArr[i22 + 7]};
                int i24 = (i21 * 13) + i19;
                int i25 = iArr2[i16];
                bArr8[i24] = (byte) i25;
                int i26 = i24 + 1;
                byte b9 = (byte) (i25 >> 8);
                bArr8[i26] = b9;
                int i27 = iArr2[c21];
                bArr8[i26] = (byte) (b9 | ((byte) (i27 << 5)));
                bArr8[i24 + 2] = (byte) (i27 >> 3);
                int i28 = i24 + 3;
                byte b11 = (byte) (i27 >> 11);
                bArr8[i28] = b11;
                int i29 = iArr2[c22];
                bArr8[i28] = (byte) (b11 | ((byte) (i29 << 2)));
                int i31 = i24 + 4;
                byte b12 = (byte) (i29 >> 6);
                bArr8[i31] = b12;
                int i32 = iArr2[c23];
                bArr8[i31] = (byte) (b12 | ((byte) (i32 << 7)));
                bArr8[i24 + 5] = (byte) (i32 >> 1);
                int i33 = i24 + 6;
                byte b13 = (byte) (i32 >> 9);
                bArr8[i33] = b13;
                int i34 = iArr2[c19];
                bArr8[i33] = (byte) (b13 | ((byte) (i34 << 4)));
                bArr8[i24 + 7] = (byte) (i34 >> 4);
                int i35 = i24 + 8;
                byte b14 = (byte) (i34 >> 12);
                bArr8[i35] = b14;
                int i36 = iArr2[c17];
                bArr8[i35] = (byte) (b14 | ((byte) (i36 << 1)));
                int i37 = i24 + 9;
                byte b15 = (byte) (i36 >> 7);
                bArr8[i37] = b15;
                int i38 = iArr2[c18];
                bArr8[i37] = (byte) (b15 | ((byte) (i38 << 6)));
                bArr8[i24 + 10] = (byte) (i38 >> 2);
                int i39 = i24 + 11;
                byte b16 = (byte) (i38 >> 10);
                bArr8[i39] = b16;
                int i41 = iArr2[7];
                bArr8[i39] = (byte) (b16 | ((byte) (i41 << 3)));
                bArr8[i24 + 12] = (byte) (i41 >> 5);
                i21++;
                c16 = c17;
                c11 = c18;
                c15 = c19;
                c12 = c21;
                c13 = c22;
                c14 = c23;
                i18 = i23;
            }
            i18++;
        }
        return new byte[][]{bArr7[i16], bArr7[c12], bArr7[c13], bArr7[c14], bArr7[c15], bArr7[c16], bArrM12752c, bArr};
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m12748c(byte[] bArr, C6489h0 c6489h0, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7) {
        short s5;
        C4206c c4206c;
        C4206c c4206c2;
        C0076d[] c0076dArr;
        int i11;
        byte[] bArr8 = new byte[this.f24482p];
        byte[] bArr9 = new byte[64];
        int i12 = this.f24473g;
        C4206c c4206c3 = new C4206c(this, i12);
        C4206c c4206c4 = new C4206c(this, i12);
        C4206c c4206c5 = new C4206c(this, i12);
        int i13 = this.f24472f;
        C4206c c4206c6 = new C4206c(this, i13);
        C4206c c4206c7 = new C4206c(this, i13);
        C4206c c4206c8 = new C4206c(this, i13);
        C0076d[] c0076dArr2 = (C0076d[]) c4206c8.f21320b;
        C4206c c4206c9 = new C4206c(this, i13);
        C0076d[] c0076dArr3 = (C0076d[]) c4206c9.f21320b;
        C4206c c4206c10 = new C4206c(this, i13);
        C0076d[] c0076dArr4 = (C0076d[]) c4206c10.f21320b;
        C0076d c0076d = new C0076d(this);
        C4208e c4208e = new C4208e(this);
        C0076d[] c0076dArr5 = c0076dArr4;
        C4206c c4206c11 = c4206c9;
        C4206c c4206c12 = c4206c10;
        C0076d c0076d2 = c0076d;
        AbstractC5273b.m12753d(c4206c6, c4206c3, c4206c7, bArr4, bArr5, bArr6, this);
        byte[] bArrM2658s = AbstractC1064d.m2658s(128, bArr3);
        int i14 = 0;
        C4206c c4206c13 = c4206c6;
        System.arraycopy(bArr7, 0, bArrM2658s, 32, 32);
        System.arraycopy(bArr, 0, bArrM2658s, 64, 64);
        c6489h0.m14448k(0, 128, bArrM2658s);
        c6489h0.mo12729h(0, 64, bArr9);
        c4208e.m11661R(bArr2);
        c4206c3.m11617Y();
        c4206c7.m11617Y();
        c4206c13.m11617Y();
        int i15 = 0;
        short s6 = 0;
        while (i15 < 1000) {
            int i16 = i15 + 1;
            short s11 = (short) (s6 + 1);
            int i17 = i14;
            while (true) {
                C0076d[] c0076dArr6 = (C0076d[]) c4206c4.f21320b;
                short s12 = s6;
                s5 = s11;
                if (i14 < c0076dArr6.length) {
                    C0076d c0076d3 = c0076dArr6[i14];
                    short length = (short) ((c0076dArr6.length * s12) + i14);
                    C5272a c5272a = (C5272a) c0076d3.f179c;
                    int i18 = i14;
                    int i19 = c5272a.f24483q;
                    C4206c c4206c14 = c4206c7;
                    C4561e c4561e = (C4561e) c0076d3.f180d;
                    c4561e.getClass();
                    C6489h0 c6489h1 = c4561e.f22456b;
                    C4206c c4206c15 = c4206c3;
                    byte[] bArr10 = new byte[i19 * 136];
                    c6489h1.reset();
                    byte b9 = (byte) length;
                    byte b11 = (byte) (length >> 8);
                    int i21 = 2;
                    byte[] bArr11 = new byte[2];
                    bArr11[i17] = b9;
                    bArr11[1] = b11;
                    int i22 = i17;
                    c6489h1.m14448k(i22, 64, bArr9);
                    c6489h1.m14448k(i22, 2, bArr11);
                    c6489h1.mo14405r(i22, i19 * 136, bArr10);
                    int[] iArr = (int[]) c0076d3.f178b;
                    int i23 = c5272a.f24477k;
                    if (i23 == 131072) {
                        int i24 = 0;
                        for (int i25 = 64; i24 < i25; i25 = 64) {
                            int i26 = i24 * 4;
                            int i27 = i24 * 9;
                            int i28 = (bArr10[i27] & 255) | ((bArr10[i27 + 1] & 255) << 8);
                            int i29 = bArr10[i27 + 2] & 255;
                            iArr[i26] = (i28 | (i29 << 16)) & 262143;
                            int i31 = i26 + 1;
                            int i32 = i21;
                            int i33 = ((bArr10[i27 + 3] & 255) << 6) | (i29 >> i21);
                            int i34 = bArr10[i27 + 4] & 255;
                            iArr[i31] = (i33 | (i34 << 14)) & 262143;
                            int i35 = i26 + 2;
                            int i36 = ((bArr10[i27 + 5] & 255) << 4) | (i34 >> 4);
                            int i37 = bArr10[i27 + 6] & 255;
                            iArr[i35] = (i36 | (i37 << 12)) & 262143;
                            int i38 = i26 + 3;
                            iArr[i38] = (((bArr10[i27 + 7] & 255) << 2) | (i37 >> 6) | ((bArr10[i27 + 8] & 255) << 10)) & 262143;
                            iArr[i26] = i23 - iArr[i26];
                            iArr[i31] = i23 - iArr[i31];
                            iArr[i35] = i23 - iArr[i35];
                            iArr[i38] = i23 - iArr[i38];
                            i24++;
                            i21 = i32;
                        }
                    } else {
                        if (i23 != 524288) {
                            throw new RuntimeException("Wrong Dilithiumn Gamma1!");
                        }
                        for (int i39 = 0; i39 < 128; i39++) {
                            int i41 = i39 * 2;
                            int i42 = i39 * 5;
                            int i43 = (bArr10[i42] & 255) | ((bArr10[i42 + 1] & 255) << 8);
                            int i44 = bArr10[i42 + 2] & 255;
                            iArr[i41] = (i43 | (i44 << 16)) & 1048575;
                            int i45 = i41 + 1;
                            iArr[i45] = (((bArr10[i42 + 4] & 255) << 12) | (i44 >> 4) | ((bArr10[i42 + 3] & 255) << 4)) & 1048575;
                            iArr[i41] = i23 - iArr[i41];
                            iArr[i45] = i23 - iArr[i45];
                        }
                    }
                    i14 = i18 + 1;
                    s6 = s12;
                    s11 = s5;
                    c4206c7 = c4206c14;
                    c4206c3 = c4206c15;
                    i17 = 0;
                }
            }
            C4206c c4206c16 = c4206c3;
            C4206c c4206c17 = c4206c7;
            c4206c4.m11607N(c4206c5);
            c4206c5.m11617Y();
            c4208e.m11665X(c4206c8, c4206c5);
            c4206c8.m11619a0();
            c4206c8.m11611S();
            c4206c8.m11606M();
            int i46 = 0;
            while (true) {
                if (i46 >= c0076dArr2.length) {
                    break;
                }
                C0076d c0076d4 = c0076dArr2[i46];
                C0076d c0076d5 = c0076dArr3[i46];
                int[] iArr2 = (int[]) c0076d4.f178b;
                int[] iArr3 = (int[]) c0076d5.f178b;
                int i47 = ((C5272a) c0076d4.f179c).f24478l;
                int i48 = 0;
                for (int i49 = 256; i48 < i49; i49 = 256) {
                    long jM12750a = AbstractC5273b.m12750a(iArr2[i48], i47);
                    int[] iArr4 = iArr3;
                    iArr4[i48] = (int) (jM12750a >> 32);
                    iArr2[i48] = (int) jM12750a;
                    i48++;
                    iArr3 = iArr4;
                }
                i46++;
            }
            c4206c8.m11613U(this, bArr8, 0);
            c6489h0.m14448k(0, 64, bArr);
            c6489h0.m14448k(0, this.f24470d * i13, bArr8);
            int i51 = this.f24480n;
            c6489h0.mo12729h(0, i51, bArr8);
            C0076d c0076d6 = c0076d2;
            c0076d6.m215i(i51, bArr8);
            c0076d6.m198A();
            c4206c5.m11616X(c0076d6, c4206c16);
            c4206c5.m11611S();
            c4206c5.m11599E(c4206c4);
            c4206c5.m11619a0();
            int i52 = this.f24477k;
            int i53 = this.f24476j;
            if (c4206c5.m11604K(i52 - i53)) {
                c4206c2 = c4206c16;
                c4206c = c4206c12;
            } else {
                c4206c = c4206c12;
                c4206c.m11616X(c0076d6, c4206c17);
                c4206c.m11611S();
                int i54 = i51;
                C4206c c4206c18 = c4206c11;
                c4206c18.m11621b0(c4206c);
                c4206c18.m11619a0();
                c4206c2 = c4206c16;
                int i55 = this.f24478l;
                if (c4206c18.m11604K(i55 - i53)) {
                    c4206c11 = c4206c18;
                    c4206c17 = c4206c17;
                } else {
                    C4206c c4206c19 = c4206c13;
                    c4206c.m11616X(c0076d6, c4206c19);
                    c4206c.m11611S();
                    c4206c.m11619a0();
                    if (c4206c.m11604K(i55)) {
                        c4206c11 = c4206c18;
                        c4206c17 = c4206c17;
                        c4206c13 = c4206c19;
                    } else {
                        c4206c18.m11599E(c4206c);
                        c4206c18.m11606M();
                        c4206c11 = c4206c18;
                        c4206c17 = c4206c17;
                        int i56 = 0;
                        int i57 = 0;
                        while (true) {
                            c0076dArr = c0076dArr5;
                            if (i57 >= c0076dArr.length) {
                                break;
                            }
                            C0076d c0076d7 = c0076dArr[i57];
                            c0076dArr5 = c0076dArr;
                            C0076d c0076d8 = c0076dArr3[i57];
                            int i58 = i57;
                            C0076d c0076d9 = c0076dArr2[i58];
                            C4206c c4206c20 = c4206c19;
                            int[] iArr5 = (int[]) c0076d7.f178b;
                            int[] iArr6 = (int[]) c0076d8.f178b;
                            int[] iArr7 = (int[]) c0076d9.f178b;
                            int i59 = 0;
                            int i60 = 0;
                            while (i59 < 256) {
                                int i61 = iArr6[i59];
                                int i62 = iArr7[i59];
                                int i63 = i59;
                                int i64 = ((C5272a) c0076d7.f179c).f24478l;
                                int i65 = (i61 <= i64 || i61 > (i11 = 8380417 - i64) || (i61 == i11 && i62 == 0)) ? 0 : 1;
                                iArr5[i63] = i65;
                                i60 += i65;
                                i59 = i63 + 1;
                            }
                            i56 += i60;
                            i57 = i58 + 1;
                            c4206c19 = c4206c20;
                        }
                        c0076dArr5 = c0076dArr;
                        c4206c13 = c4206c19;
                        int i66 = this.f24479m;
                        if (i56 <= i66) {
                            for (int i67 = 0; i67 < i12; i67++) {
                                C0076d c0076d10 = ((C0076d[]) c4206c5.f21320b)[i67];
                                int[] iArr8 = (int[]) c0076d10.f178b;
                                int i68 = ((C5272a) c0076d10.f179c).f24477k;
                                if (i68 == 131072) {
                                    for (int i69 = 0; i69 < 64; i69++) {
                                        int i70 = i69 * 4;
                                        int i71 = i68 - iArr8[i70];
                                        int i72 = i68 - iArr8[i70 + 1];
                                        int i73 = i68 - iArr8[i70 + 2];
                                        int i74 = i68 - iArr8[i70 + 3];
                                        int i75 = (i69 * 9) + i54;
                                        bArr8[i75] = (byte) i71;
                                        bArr8[i75 + 1] = (byte) (i71 >> 8);
                                        bArr8[i75 + 2] = (byte) (((byte) (i71 >> 16)) | (i72 << 2));
                                        bArr8[i75 + 3] = (byte) (i72 >> 6);
                                        bArr8[i75 + 4] = (byte) (((byte) (i72 >> 14)) | (i73 << 4));
                                        bArr8[i75 + 5] = (byte) (i73 >> 4);
                                        bArr8[i75 + 6] = (byte) (((byte) (i73 >> 12)) | (i74 << 6));
                                        bArr8[i75 + 7] = (byte) (i74 >> 2);
                                        bArr8[i75 + 8] = (byte) (i74 >> 10);
                                    }
                                } else {
                                    if (i68 != 524288) {
                                        throw new RuntimeException("Wrong Dilithium Gamma1!");
                                    }
                                    for (int i76 = 0; i76 < 128; i76++) {
                                        int i77 = i76 * 2;
                                        int i78 = i68 - iArr8[i77];
                                        int i79 = i68 - iArr8[i77 + 1];
                                        int i80 = (i76 * 5) + i54;
                                        bArr8[i80] = (byte) i78;
                                        bArr8[i80 + 1] = (byte) (i78 >> 8);
                                        bArr8[i80 + 2] = (byte) (((byte) (i78 >> 16)) | (i79 << 4));
                                        bArr8[i80 + 3] = (byte) (i79 >> 4);
                                        bArr8[i80 + 4] = (byte) (i79 >> 12);
                                    }
                                }
                                i54 += this.f24469c;
                            }
                            for (int i81 = 0; i81 < i66 + i13; i81++) {
                                bArr8[i54 + i81] = 0;
                            }
                            int i82 = 0;
                            for (int i83 = 0; i83 < i13; i83++) {
                                int[] iArr9 = (int[]) c0076dArr5[i83].f178b;
                                for (int i84 = 0; i84 < 256; i84++) {
                                    if (iArr9[i84] != 0) {
                                        bArr8[i54 + i82] = (byte) i84;
                                        i82++;
                                    }
                                }
                                bArr8[i54 + i66 + i83] = (byte) i82;
                            }
                            return bArr8;
                        }
                    }
                }
            }
            i15 = i16;
            c0076d2 = c0076d6;
            s6 = s5;
            c4206c7 = c4206c17;
            c4206c3 = c4206c2;
            c4206c12 = c4206c;
            i14 = 0;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m12749e(byte[] bArr, int i11, C6489h0 c6489h0, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[Math.max((this.f24472f * this.f24470d) + 64, this.f24480n)];
        c6489h0.mo11225c(0, bArr4);
        return m12746a(bArr4, bArr, i11, c6489h0, bArr2, bArr3);
    }
}
