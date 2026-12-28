package o00;

import android.R;
import b50.AbstractC1064d;
import c10.C1388t0;
import com.arcsoft.libarccommon.parameters.ASVLOFFSCREEN;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import h00.AbstractC5254o;
import h00.C5231c0;
import h00.C5248l;
import h00.C5258q;
import h00.EnumC5244j;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: o00.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7739l0 implements InterfaceC5232d {

    /* JADX INFO: renamed from: M */
    public static final byte[][] f32374M = {new byte[]{-87, 103, -77, -24, 4, -3, -93, 118, -102, -110, -128, 120, -28, -35, -47, 56, 13, -58, 53, -104, 24, -9, -20, 108, 67, 117, 55, 38, -6, 19, -108, 72, -14, -48, -117, 48, -124, 84, -33, 35, 25, 91, 61, 89, -13, -82, -94, -126, 99, 1, -125, 46, -39, 81, -101, 124, -90, -21, -91, -66, 22, 12, -29, 97, -64, -116, 58, -11, 115, 44, 37, 11, -69, 78, -119, 107, 83, 106, -76, -15, -31, -26, -67, 69, -30, -12, -74, 102, -52, -107, 3, 86, -44, 28, 30, -41, -5, -61, -114, -75, -23, -49, -65, -70, -22, 119, 57, -81, 51, -55, 98, 113, -127, 121, 9, -83, 36, -51, -7, -40, -27, -59, -71, 77, 68, 8, -122, -25, -95, 29, -86, -19, 6, 112, -78, -46, 65, 123, -96, 17, 49, -62, 39, -112, 32, -10, 96, -1, -106, 92, -79, -85, -98, -100, 82, 27, 95, -109, 10, -17, -111, -123, 73, -18, 45, 79, -113, 59, 71, -121, 109, 70, -42, 62, 105, 100, 42, -50, -53, 47, -4, -105, 5, 122, -84, 127, -43, 26, 75, 14, -89, 90, 40, 20, 63, 41, -120, 60, 76, 2, -72, -38, -80, 23, 85, 31, -118, 125, 87, -57, -115, 116, -73, -60, -97, 114, 126, 21, 34, 18, 88, 7, -103, 52, 110, 80, -34, 104, 101, -68, -37, -8, -56, -88, 43, 64, -36, -2, 50, -92, -54, 16, 33, -16, -45, 93, 15, 0, 111, -99, 54, 66, 74, 94, -63, -32}, new byte[]{117, -13, -58, -12, -37, 123, -5, -56, 74, -45, -26, 107, 69, 125, -24, 75, -42, 50, -40, -3, 55, 113, -15, -31, 48, 15, -8, 27, -121, -6, 6, 63, 94, -70, -82, 91, -118, 0, -68, -99, 109, -63, -79, 14, -128, 93, -46, -43, -96, -124, 7, 20, -75, -112, 44, -93, -78, 115, 76, 84, -110, 116, 54, 81, 56, -80, -67, 90, -4, 96, 98, -106, 108, 66, -9, 16, 124, 40, 39, -116, 19, -107, -100, -57, 36, 70, 59, 112, -54, -29, -123, -53, 17, -48, -109, -72, -90, -125, 32, -1, -97, 119, -61, -52, 3, 111, 8, -65, 64, -25, 43, -30, 121, 12, -86, -126, 65, 58, -22, -71, -28, -102, -92, -105, 126, -38, 122, 23, 102, -108, -95, 29, 61, -16, -34, -77, 11, 114, -89, 28, -17, -47, 83, 62, -113, 51, 38, 95, -20, 118, 42, 73, -127, -120, -18, 33, -60, 26, -21, -39, -59, 57, -103, -51, -83, 49, -117, 1, 24, 35, -35, 31, 78, 45, -7, 72, 79, -14, 101, -114, 120, 92, 88, 25, -115, -27, -104, 87, 103, 127, 5, 100, -81, 99, -74, -2, -11, -73, 60, -91, -50, -23, 104, 68, -32, 77, 67, 105, 41, 46, -84, 21, 89, -88, 10, -98, 110, 71, -33, 52, 53, 106, -49, -36, 34, -55, -64, -101, -119, -44, -19, -85, 18, -94, 13, 82, -69, 2, 47, -87, -41, 97, 30, -76, 80, 4, -10, -62, 22, 37, -122, 86, 85, 9, -66, -111}};

    /* JADX INFO: renamed from: f */
    public int[] f32382f;

    /* JADX INFO: renamed from: s */
    public int[] f32383s;

    /* JADX INFO: renamed from: a */
    public boolean f32377a = false;

    /* JADX INFO: renamed from: b */
    public final int[] f32378b = new int[256];

    /* JADX INFO: renamed from: c */
    public final int[] f32379c = new int[256];

    /* JADX INFO: renamed from: d */
    public final int[] f32380d = new int[256];

    /* JADX INFO: renamed from: e */
    public final int[] f32381e = new int[256];

    /* JADX INFO: renamed from: H */
    public int f32375H = 0;

    /* JADX INFO: renamed from: L */
    public byte[] f32376L = null;

    public C7739l0() {
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
        for (int i11 = 0; i11 < 256; i11++) {
            byte[][] bArr = f32374M;
            byte b9 = bArr[0][i11];
            int i12 = b9 & 255;
            int iM16366f = (m16366f(i12) ^ i12) & ScoverState.TYPE_NFC_SMART_COVER;
            int i13 = 180;
            int iM16366f2 = (((((b9 & 1) != 0 ? 180 : 0) ^ (i12 >> 1)) ^ i12) ^ m16366f(i12)) & ScoverState.TYPE_NFC_SMART_COVER;
            int i14 = bArr[1][i11];
            int i15 = i14 & ScoverState.TYPE_NFC_SMART_COVER;
            int[] iArr = {i12, i15};
            int[] iArr2 = {iM16366f, (m16366f(i15) ^ i15) & ScoverState.TYPE_NFC_SMART_COVER};
            int i16 = i15 >> 1;
            if ((i14 & 1) == 0) {
                i13 = 0;
            }
            int[] iArr3 = {iM16366f2, (((i16 ^ i13) ^ i15) ^ m16366f(i15)) & ScoverState.TYPE_NFC_SMART_COVER};
            int[] iArr4 = this.f32378b;
            int i17 = iArr[1] | (iArr2[1] << 8);
            int i18 = iArr3[1];
            iArr4[i11] = i17 | (i18 << 16) | (i18 << 24);
            int[] iArr5 = this.f32379c;
            int i19 = iArr3[0];
            iArr5[i11] = i19 | (i19 << 8) | (iArr2[0] << 16) | (iArr[0] << 24);
            int[] iArr6 = this.f32380d;
            int i21 = iArr2[1];
            int i22 = iArr3[1];
            iArr6[i11] = i21 | (i22 << 8) | (iArr[1] << 16) | (i22 << 24);
            int[] iArr7 = this.f32381e;
            int i23 = iArr2[0];
            iArr7[i11] = (iArr3[0] << 16) | (iArr[0] << 8) | i23 | (i23 << 24);
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m16366f(int i11) {
        return ((i11 >> 2) ^ ((i11 & 2) != 0 ? 180 : 0)) ^ ((i11 & 1) != 0 ? 90 : 0);
    }

    /* JADX INFO: renamed from: g */
    public static int m16367g(int i11) {
        int i12 = i11 >>> 24;
        int i13 = i12 & ScoverState.TYPE_NFC_SMART_COVER;
        int i14 = ((i13 << 1) ^ ((i12 & 128) != 0 ? 333 : 0)) & ScoverState.TYPE_NFC_SMART_COVER;
        int i15 = ((i13 >>> 1) ^ ((i12 & 1) != 0 ? 166 : 0)) ^ i14;
        return ((((i11 << 8) ^ (i15 << 24)) ^ (i14 << 16)) ^ (i15 << 8)) ^ i13;
    }

    /* JADX INFO: renamed from: h */
    public static int m16368h(int i11) {
        return (i11 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER;
    }

    /* JADX INFO: renamed from: i */
    public static int m16369i(int i11) {
        return (i11 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER;
    }

    /* JADX INFO: renamed from: j */
    public static int m16370j(int i11) {
        return (i11 >>> 24) & ScoverState.TYPE_NFC_SMART_COVER;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        if (!(interfaceC5238g instanceof C1388t0)) {
            throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "invalid parameter passed to Twofish init - "));
        }
        this.f32377a = z9;
        byte[] bArr = ((C1388t0) interfaceC5238g).f5653a;
        this.f32376L = bArr;
        int length = bArr.length * 8;
        if (length != 128 && length != 192 && length != 256) {
            throw new IllegalArgumentException("Key length not 128/192/256 bits.");
        }
        if (interfaceC5238g instanceof EnumC5244j) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
        byte[] bArr2 = this.f32376L;
        this.f32375H = bArr2.length / 8;
        m16374k(bArr2);
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        return "Twofish";
    }

    /* JADX INFO: renamed from: c */
    public final int m16371c(int i11, int[] iArr) {
        int i12;
        int i13;
        int i14 = i11 & ScoverState.TYPE_NFC_SMART_COVER;
        int iM16368h = m16368h(i11);
        int iM16369i = m16369i(i11);
        int iM16370j = m16370j(i11);
        int i15 = iArr[0];
        int i16 = iArr[1];
        int i17 = iArr[2];
        int i18 = iArr[3];
        int i19 = this.f32375H & 3;
        int[] iArr2 = this.f32381e;
        int[] iArr3 = this.f32380d;
        int[] iArr4 = this.f32379c;
        int[] iArr5 = this.f32378b;
        byte[][] bArr = f32374M;
        if (i19 != 0) {
            if (i19 != 1) {
                if (i19 != 2) {
                    if (i19 != 3) {
                        return 0;
                    }
                }
                byte[] bArr2 = bArr[0];
                i13 = (iArr5[(bArr2[(bArr2[i14] & 255) ^ (i16 & ScoverState.TYPE_NFC_SMART_COVER)] & 255) ^ (i15 & ScoverState.TYPE_NFC_SMART_COVER)] ^ iArr4[(bArr2[(bArr[1][iM16368h] & 255) ^ m16368h(i16)] & 255) ^ m16368h(i15)]) ^ iArr3[(bArr[1][(bArr[0][iM16369i] & 255) ^ m16369i(i16)] & 255) ^ m16369i(i15)];
                byte[] bArr3 = bArr[1];
                i12 = iArr2[(bArr3[(bArr3[iM16370j] & 255) ^ m16370j(i16)] & 255) ^ m16370j(i15)];
            } else {
                byte[] bArr4 = bArr[0];
                i13 = (iArr5[(bArr4[i14] & 255) ^ (i15 & ScoverState.TYPE_NFC_SMART_COVER)] ^ iArr4[(bArr4[iM16368h] & 255) ^ m16368h(i15)]) ^ iArr3[(bArr[1][iM16369i] & 255) ^ m16369i(i15)];
                i12 = iArr2[(bArr[1][iM16370j] & 255) ^ m16370j(i15)];
            }
            return i13 ^ i12;
        }
        i14 = (bArr[1][i14] & 255) ^ (i18 & ScoverState.TYPE_NFC_SMART_COVER);
        iM16368h = (bArr[0][iM16368h] & 255) ^ m16368h(i18);
        iM16369i = (bArr[0][iM16369i] & 255) ^ m16369i(i18);
        iM16370j = (bArr[1][iM16370j] & 255) ^ m16370j(i18);
        byte[] bArr5 = bArr[1];
        i14 = (bArr5[i14] & 255) ^ (i17 & ScoverState.TYPE_NFC_SMART_COVER);
        iM16368h = (bArr5[iM16368h] & 255) ^ m16368h(i17);
        iM16369i = (bArr[0][iM16369i] & 255) ^ m16369i(i17);
        iM16370j = (bArr[0][iM16370j] & 255) ^ m16370j(i17);
        byte[] bArr6 = bArr[0];
        i13 = (iArr5[(bArr6[(bArr6[i14] & 255) ^ (i16 & ScoverState.TYPE_NFC_SMART_COVER)] & 255) ^ (i15 & ScoverState.TYPE_NFC_SMART_COVER)] ^ iArr4[(bArr6[(bArr[1][iM16368h] & 255) ^ m16368h(i16)] & 255) ^ m16368h(i15)]) ^ iArr3[(bArr[1][(bArr[0][iM16369i] & 255) ^ m16369i(i16)] & 255) ^ m16369i(i15)];
        byte[] bArr7 = bArr[1];
        i12 = iArr2[(bArr7[(bArr7[iM16370j] & 255) ^ m16370j(i16)] & 255) ^ m16370j(i15)];
        return i13 ^ i12;
    }

    /* JADX INFO: renamed from: d */
    public final int m16372d(int i11) {
        int[] iArr = this.f32383s;
        return iArr[(((i11 >>> 24) & ScoverState.TYPE_NFC_SMART_COVER) * 2) + ASVLOFFSCREEN.ASVL_PAF_RGB24_B8G8R8] ^ ((iArr[(i11 & ScoverState.TYPE_NFC_SMART_COVER) * 2] ^ iArr[(((i11 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER) * 2) + 1]) ^ iArr[(((i11 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER) * 2) + 512]);
    }

    /* JADX INFO: renamed from: e */
    public final int m16373e(int i11) {
        int[] iArr = this.f32383s;
        return iArr[(((i11 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER) * 2) + ASVLOFFSCREEN.ASVL_PAF_RGB24_B8G8R8] ^ ((iArr[((i11 >>> 24) & ScoverState.TYPE_NFC_SMART_COVER) * 2] ^ iArr[((i11 & ScoverState.TYPE_NFC_SMART_COVER) * 2) + 1]) ^ iArr[(((i11 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER) * 2) + 512]);
    }

    /* JADX INFO: renamed from: k */
    public final void m16374k(byte[] bArr) {
        int i11;
        int i12;
        int iM16368h;
        int iM16369i;
        int iM16370j;
        int iM16370j2;
        int iM16369i2;
        int iM16368h2;
        int i13;
        int[] iArr = new int[4];
        int[] iArr2 = new int[4];
        int[] iArr3 = new int[4];
        this.f32382f = new int[40];
        char c11 = 0;
        int i14 = 0;
        while (true) {
            i11 = 1;
            if (i14 >= this.f32375H) {
                break;
            }
            int i15 = i14 * 8;
            iArr[i14] = AbstractC1064d.m2621I(i15, bArr);
            int iM2621I = AbstractC1064d.m2621I(i15 + 4, bArr);
            iArr2[i14] = iM2621I;
            int i16 = (this.f32375H - 1) - i14;
            int i17 = iArr[i14];
            for (int i18 = 0; i18 < 4; i18++) {
                iM2621I = m16367g(iM2621I);
            }
            int iM16367g = iM2621I ^ i17;
            for (int i19 = 0; i19 < 4; i19++) {
                iM16367g = m16367g(iM16367g);
            }
            iArr3[i16] = iM16367g;
            i14++;
        }
        for (int i21 = 0; i21 < 20; i21++) {
            int i22 = 33686018 * i21;
            int iM16371c = m16371c(i22, iArr);
            int iRotateLeft = Integer.rotateLeft(m16371c(i22 + R.attr.cacheColorHint, iArr2), 8);
            int i23 = iM16371c + iRotateLeft;
            int[] iArr4 = this.f32382f;
            int i24 = i21 * 2;
            iArr4[i24] = i23;
            int i25 = i23 + iRotateLeft;
            iArr4[i24 + 1] = (i25 << 9) | (i25 >>> 23);
        }
        int i26 = iArr3[0];
        int i27 = iArr3[1];
        int i28 = 2;
        int i29 = iArr3[2];
        int i31 = 3;
        int i32 = iArr3[3];
        this.f32383s = new int[SpenSettingSelectionInfo.FIND_TYPE_FORMULA];
        int i33 = 0;
        while (i33 < 256) {
            int i34 = this.f32375H & i31;
            int[] iArr5 = this.f32381e;
            int[] iArr6 = this.f32380d;
            int[] iArr7 = this.f32379c;
            int[] iArr8 = this.f32378b;
            byte[][] bArr2 = f32374M;
            if (i34 != 0) {
                if (i34 != i11) {
                    if (i34 == i28) {
                        c11 = c11;
                        i13 = i33;
                        iM16368h2 = i13;
                        iM16369i2 = iM16368h2;
                        iM16370j2 = iM16369i2;
                    } else if (i34 == i31) {
                        c11 = c11;
                        i12 = i33;
                        iM16368h = i12;
                        iM16369i = iM16368h;
                        iM16370j = iM16369i;
                    }
                    int[] iArr9 = this.f32383s;
                    int i35 = i13;
                    int i36 = i33 * 2;
                    byte[] bArr3 = bArr2[c11];
                    i29 = i29;
                    int i37 = bArr3[(bArr3[i35] & 255) ^ (i27 & ScoverState.TYPE_NFC_SMART_COVER)] & 255;
                    i27 = i27;
                    iArr9[i36] = iArr8[(i26 & ScoverState.TYPE_NFC_SMART_COVER) ^ i37];
                    iArr9[i36 + 1] = iArr7[(bArr3[(bArr2[i11][iM16368h2] & 255) ^ m16368h(i27)] & 255) ^ m16368h(i26)];
                    this.f32383s[i36 + 512] = iArr6[(bArr2[i11][(bArr2[c11][iM16369i2] & 255) ^ m16369i(i27)] & 255) ^ m16369i(i26)];
                    int[] iArr10 = this.f32383s;
                    int i38 = i36 + ASVLOFFSCREEN.ASVL_PAF_RGB24_B8G8R8;
                    byte[] bArr4 = bArr2[i11];
                    iArr10[i38] = iArr5[(bArr4[(bArr4[iM16370j2] & 255) ^ m16370j(i27)] & 255) ^ m16370j(i26)];
                    i33++;
                    c11 = c11;
                    i27 = i27;
                    i11 = i11;
                    i29 = i29;
                    i28 = 2;
                    i31 = 3;
                } else {
                    int[] iArr11 = this.f32383s;
                    int i39 = i33 * 2;
                    int i41 = bArr2[c11][i33] & 255;
                    iArr11[i39] = iArr8[(i26 & ScoverState.TYPE_NFC_SMART_COVER) ^ i41];
                    iArr11[i39 + 1] = iArr7[i41 ^ m16368h(i26)];
                    this.f32383s[i39 + 512] = iArr6[(bArr2[i11][i33] & 255) ^ m16369i(i26)];
                    this.f32383s[i39 + ASVLOFFSCREEN.ASVL_PAF_RGB24_B8G8R8] = iArr5[(bArr2[i11][i33] & 255) ^ m16370j(i26)];
                }
                i11 = i11;
                i33++;
                c11 = c11;
                i27 = i27;
                i11 = i11;
                i29 = i29;
                i28 = 2;
                i31 = 3;
            } else {
                c11 = c11;
                i12 = (bArr2[i11][i33] & 255) ^ (i32 & ScoverState.TYPE_NFC_SMART_COVER);
                iM16368h = (bArr2[c11][i33] & 255) ^ m16368h(i32);
                iM16369i = (bArr2[c11][i33] & 255) ^ m16369i(i32);
                iM16370j = (bArr2[i11][i33] & 255) ^ m16370j(i32);
            }
            byte[] bArr5 = bArr2[i11];
            i13 = (bArr5[i12] & 255) ^ (i29 & ScoverState.TYPE_NFC_SMART_COVER);
            iM16368h2 = (bArr5[iM16368h] & 255) ^ m16368h(i29);
            iM16369i2 = (bArr2[c11][iM16369i] & 255) ^ m16369i(i29);
            iM16370j2 = (bArr2[c11][iM16370j] & 255) ^ m16370j(i29);
            int[] iArr12 = this.f32383s;
            int i310 = i13;
            int i311 = i33 * 2;
            byte[] bArr6 = bArr2[c11];
            i29 = i29;
            int i312 = bArr6[(bArr6[i310] & 255) ^ (i27 & ScoverState.TYPE_NFC_SMART_COVER)] & 255;
            i27 = i27;
            iArr12[i311] = iArr8[(i26 & ScoverState.TYPE_NFC_SMART_COVER) ^ i312];
            iArr12[i311 + 1] = iArr7[(bArr6[(bArr2[i11][iM16368h2] & 255) ^ m16368h(i27)] & 255) ^ m16368h(i26)];
            this.f32383s[i311 + 512] = iArr6[(bArr2[i11][(bArr2[c11][iM16369i2] & 255) ^ m16369i(i27)] & 255) ^ m16369i(i26)];
            int[] iArr13 = this.f32383s;
            int i313 = i311 + ASVLOFFSCREEN.ASVL_PAF_RGB24_B8G8R8;
            byte[] bArr7 = bArr2[i11];
            iArr13[i313] = iArr5[(bArr7[(bArr7[iM16370j2] & 255) ^ m16370j(i27)] & 255) ^ m16370j(i26)];
            i33++;
            c11 = c11;
            i27 = i27;
            i11 = i11;
            i29 = i29;
            i28 = 2;
            i31 = 3;
        }
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return 16;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        if (this.f32376L == null) {
            throw new IllegalStateException("Twofish not initialised");
        }
        if (i11 + 16 > bArr.length) {
            throw new C5258q("input buffer too short");
        }
        if (i12 + 16 > bArr2.length) {
            throw new C5231c0("output buffer too short");
        }
        char c11 = 3;
        int i13 = 2;
        int i14 = 0;
        if (this.f32377a) {
            int iM2621I = AbstractC1064d.m2621I(i11, bArr) ^ this.f32382f[0];
            int iM2621I2 = this.f32382f[1] ^ AbstractC1064d.m2621I(i11 + 4, bArr);
            int iM2621I3 = this.f32382f[2] ^ AbstractC1064d.m2621I(i11 + 8, bArr);
            int iM2621I4 = AbstractC1064d.m2621I(i11 + 12, bArr) ^ this.f32382f[3];
            int i15 = 8;
            while (i14 < 16) {
                int iM16372d = m16372d(iM2621I);
                int iM16373e = m16373e(iM2621I2);
                iM2621I3 = Integer.rotateRight(iM2621I3 ^ ((iM16372d + iM16373e) + this.f32382f[i15]), 1);
                iM2621I4 = Integer.rotateLeft(iM2621I4, 1) ^ (((iM16373e * i13) + iM16372d) + this.f32382f[i15 + 1]);
                int iM16372d2 = m16372d(iM2621I3);
                int iM16373e2 = m16373e(iM2621I4);
                int i16 = i15 + 3;
                iM2621I = Integer.rotateRight(iM2621I ^ ((iM16372d2 + iM16373e2) + this.f32382f[i15 + 2]), 1);
                i15 += 4;
                iM2621I2 = Integer.rotateLeft(iM2621I2, 1) ^ (((iM16373e2 * 2) + iM16372d2) + this.f32382f[i16]);
                i14 += 2;
                i13 = i13;
            }
            AbstractC1064d.m2618F(this.f32382f[4] ^ iM2621I3, i12, bArr2);
            AbstractC1064d.m2618F(iM2621I4 ^ this.f32382f[5], i12 + 4, bArr2);
            AbstractC1064d.m2618F(this.f32382f[6] ^ iM2621I, i12 + 8, bArr2);
            AbstractC1064d.m2618F(this.f32382f[7] ^ iM2621I2, i12 + 12, bArr2);
        } else {
            int iM2621I5 = AbstractC1064d.m2621I(i11, bArr) ^ this.f32382f[4];
            int iM2621I6 = AbstractC1064d.m2621I(i11 + 4, bArr) ^ this.f32382f[5];
            int iM2621I7 = AbstractC1064d.m2621I(i11 + 8, bArr) ^ this.f32382f[6];
            int iM2621I8 = AbstractC1064d.m2621I(i11 + 12, bArr) ^ this.f32382f[7];
            int i17 = 39;
            int i18 = 0;
            while (i18 < 16) {
                int iM16372d3 = m16372d(iM2621I5);
                int iM16373e3 = m16373e(iM2621I6);
                char c12 = c11;
                int i19 = iM2621I8 ^ (((iM16373e3 * 2) + iM16372d3) + this.f32382f[i17]);
                iM2621I7 = Integer.rotateLeft(iM2621I7, 1) ^ ((iM16372d3 + iM16373e3) + this.f32382f[i17 - 1]);
                iM2621I8 = Integer.rotateRight(i19, 1);
                int iM16372d4 = m16372d(iM2621I7);
                int iM16373e4 = m16373e(iM2621I8);
                int i21 = i17 - 3;
                int i22 = iM2621I6 ^ (((iM16373e4 * 2) + iM16372d4) + this.f32382f[i17 - 2]);
                i17 -= 4;
                iM2621I5 = Integer.rotateLeft(iM2621I5, 1) ^ ((iM16372d4 + iM16373e4) + this.f32382f[i21]);
                iM2621I6 = Integer.rotateRight(i22, 1);
                i18 += 2;
                c11 = c12;
                i14 = i14;
            }
            AbstractC1064d.m2618F(this.f32382f[i14] ^ iM2621I7, i12, bArr2);
            AbstractC1064d.m2618F(iM2621I8 ^ this.f32382f[1], i12 + 4, bArr2);
            AbstractC1064d.m2618F(this.f32382f[2] ^ iM2621I5, i12 + 8, bArr2);
            AbstractC1064d.m2618F(this.f32382f[c11] ^ iM2621I6, i12 + 12, bArr2);
        }
        return 16;
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
        byte[] bArr = this.f32376L;
        if (bArr != null) {
            m16374k(bArr);
        }
    }
}
