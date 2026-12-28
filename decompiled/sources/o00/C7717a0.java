package o00;

import c10.C1388t0;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import h00.AbstractC5254o;
import h00.C5231c0;
import h00.C5248l;
import h00.C5258q;
import h00.EnumC5244j;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.lang.reflect.Array;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: o00.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7717a0 implements InterfaceC5232d {

    /* JADX INFO: renamed from: H */
    public long f32237H;

    /* JADX INFO: renamed from: L */
    public long f32238L;

    /* JADX INFO: renamed from: M */
    public boolean f32239M;

    /* JADX INFO: renamed from: Q */
    public byte[] f32240Q;

    /* JADX INFO: renamed from: X */
    public byte[] f32241X;

    /* JADX INFO: renamed from: a */
    public int f32242a;

    /* JADX INFO: renamed from: b */
    public long f32243b;

    /* JADX INFO: renamed from: c */
    public int f32244c;

    /* JADX INFO: renamed from: d */
    public int f32245d;

    /* JADX INFO: renamed from: e */
    public long[][] f32246e;

    /* JADX INFO: renamed from: f */
    public long f32247f;

    /* JADX INFO: renamed from: s */
    public long f32248s;

    /* JADX INFO: renamed from: Y */
    public static final byte[] f32231Y = {0, 0, 25, 1, 50, 2, 26, -58, 75, -57, 27, 104, 51, -18, -33, 3, 100, 4, -32, 14, 52, -115, -127, -17, 76, 113, 8, -56, -8, 105, 28, -63, 125, -62, 29, -75, -7, -71, 39, 106, 77, -28, -90, 114, -102, -55, 9, 120, 101, 47, -118, 5, 33, 15, -31, 36, 18, -16, -126, 69, 53, -109, -38, -114, -106, -113, -37, -67, 54, -48, -50, -108, 19, 92, -46, -15, 64, 70, -125, 56, 102, -35, -3, 48, -65, 6, -117, 98, -77, 37, -30, -104, 34, -120, -111, 16, 126, 110, 72, -61, -93, -74, 30, 66, 58, 107, 40, 84, -6, -123, 61, -70, 43, 121, 10, 21, -101, -97, 94, -54, 78, -44, -84, -27, -13, 115, -89, 87, -81, 88, -88, 80, -12, -22, -42, 116, 79, -82, -23, -43, -25, -26, -83, -24, 44, -41, 117, 122, -21, 22, 11, -11, 89, -53, 95, -80, -100, -87, 81, -96, 127, 12, -10, 111, 23, -60, 73, -20, -40, 67, 31, 45, -92, 118, 123, -73, -52, -69, 62, 90, -5, 96, -79, -122, 59, 82, -95, 108, -86, 85, 41, -99, -105, -78, -121, -112, 97, -66, -36, -4, -68, -107, -49, -51, 55, 63, 91, -47, 83, 57, -124, 60, 65, -94, 109, 71, 20, 42, -98, 93, 86, -14, -45, -85, 68, 17, -110, -39, 35, 32, 46, -119, -76, 124, -72, 38, 119, -103, -29, -91, 103, 74, -19, -34, -59, 49, -2, 24, 13, 99, -116, -128, -64, -9, 112, 7};

    /* JADX INFO: renamed from: Z */
    public static final byte[] f32232Z = {0, 3, 5, 15, 17, 51, 85, -1, 26, 46, 114, -106, -95, -8, 19, 53, 95, -31, 56, 72, -40, 115, -107, -92, -9, 2, 6, 10, 30, 34, 102, -86, -27, 52, 92, -28, 55, 89, -21, 38, 106, -66, -39, 112, -112, -85, -26, 49, 83, -11, 4, 12, 20, 60, 68, -52, 79, -47, 104, -72, -45, 110, -78, -51, 76, -44, 103, -87, -32, 59, 77, -41, 98, -90, -15, 8, 24, 40, 120, -120, -125, -98, -71, -48, 107, -67, -36, 127, -127, -104, -77, -50, 73, -37, 118, -102, -75, -60, 87, -7, 16, 48, 80, -16, 11, 29, 39, 105, -69, -42, 97, -93, -2, 25, 43, 125, -121, -110, -83, -20, 47, 113, -109, -82, -23, 32, 96, -96, -5, 22, 58, 78, -46, 109, -73, -62, 93, -25, 50, 86, -6, 21, 63, 65, -61, 94, -30, 61, 71, -55, 64, -64, 91, -19, 44, 116, -100, -65, -38, 117, -97, -70, -43, 100, -84, -17, 42, 126, -126, -99, -68, -33, 122, -114, -119, -128, -101, -74, -63, 88, -24, 35, 101, -81, -22, 37, 111, -79, -56, 67, -59, 84, -4, 31, 33, 99, -91, -12, 7, 9, 27, 45, 119, -103, -80, -53, 70, -54, 69, -49, 74, -34, 121, -117, -122, -111, -88, -29, 62, 66, -58, 81, -13, 14, 18, 54, 90, -18, 41, 123, -115, -116, -113, -118, -123, -108, -89, -14, 13, 23, 57, 75, -35, 124, -124, -105, -94, -3, 28, 36, 108, -76, -57, 82, -10, 1, 3, 5, 15, 17, 51, 85, -1, 26, 46, 114, -106, -95, -8, 19, 53, 95, -31, 56, 72, -40, 115, -107, -92, -9, 2, 6, 10, 30, 34, 102, -86, -27, 52, 92, -28, 55, 89, -21, 38, 106, -66, -39, 112, -112, -85, -26, 49, 83, -11, 4, 12, 20, 60, 68, -52, 79, -47, 104, -72, -45, 110, -78, -51, 76, -44, 103, -87, -32, 59, 77, -41, 98, -90, -15, 8, 24, 40, 120, -120, -125, -98, -71, -48, 107, -67, -36, 127, -127, -104, -77, -50, 73, -37, 118, -102, -75, -60, 87, -7, 16, 48, 80, -16, 11, 29, 39, 105, -69, -42, 97, -93, -2, 25, 43, 125, -121, -110, -83, -20, 47, 113, -109, -82, -23, 32, 96, -96, -5, 22, 58, 78, -46, 109, -73, -62, 93, -25, 50, 86, -6, 21, 63, 65, -61, 94, -30, 61, 71, -55, 64, -64, 91, -19, 44, 116, -100, -65, -38, 117, -97, -70, -43, 100, -84, -17, 42, 126, -126, -99, -68, -33, 122, -114, -119, -128, -101, -74, -63, 88, -24, 35, 101, -81, -22, 37, 111, -79, -56, 67, -59, 84, -4, 31, 33, 99, -91, -12, 7, 9, 27, 45, 119, -103, -80, -53, 70, -54, 69, -49, 74, -34, 121, -117, -122, -111, -88, -29, 62, 66, -58, 81, -13, 14, 18, 54, 90, -18, 41, 123, -115, -116, -113, -118, -123, -108, -89, -14, 13, 23, 57, 75, -35, 124, -124, -105, -94, -3, 28, 36, 108, -76, -57, 82, -10, 1};

    /* JADX INFO: renamed from: V1 */
    public static final byte[] f32230V1 = {99, 124, 119, 123, -14, 107, 111, -59, 48, 1, 103, 43, -2, -41, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, -94, -81, -100, -92, 114, -64, -73, -3, -109, 38, 54, 63, -9, -52, 52, -91, -27, -15, 113, -40, 49, 21, 4, -57, 35, -61, 24, -106, 5, -102, 7, 18, -128, -30, -21, 39, -78, 117, 9, -125, 44, 26, 27, 110, 90, -96, 82, 59, -42, -77, 41, -29, 47, -124, 83, -47, 0, -19, 32, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, 127, 80, 60, -97, -88, 81, -93, 64, -113, -110, -99, 56, -11, -68, -74, -38, 33, 16, -1, -13, -46, -51, 12, 19, -20, 95, -105, 68, 23, -60, -89, 126, 61, 100, 93, 25, 115, 96, -127, 79, -36, 34, 42, -112, -120, 70, -18, -72, 20, -34, 94, 11, -37, -32, 50, 58, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, 37, 46, 28, -90, -76, -58, -24, -35, 116, 31, 75, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, 14, 97, 53, 87, -71, -122, -63, 29, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, 30, -121, -23, -50, 85, 40, -33, -116, -95, -119, 13, -65, -26, 66, 104, 65, -103, 45, 15, -80, 84, -69, 22};

    /* JADX INFO: renamed from: h2 */
    public static final byte[] f32233h2 = {82, 9, 106, -43, 48, 54, -91, 56, -65, 64, -93, -98, -127, -13, -41, -5, 124, -29, 57, -126, -101, 47, -1, -121, 52, -114, 67, 68, -60, -34, -23, -53, 84, 123, -108, 50, -90, -62, 35, 61, -18, 76, -107, 11, 66, -6, -61, 78, 8, 46, -95, 102, 40, -39, 36, -78, 118, 91, -94, 73, 109, -117, -47, 37, 114, -8, -10, 100, -122, 104, -104, 22, -44, -92, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, 21, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, -68, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, -48, 44, 30, -113, -54, 63, 15, 2, -63, -81, -67, 3, 1, 19, -118, 107, 58, -111, 17, 65, 79, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, 115, -106, -84, 116, 34, -25, -83, 53, -123, -30, -7, 55, -24, 28, 117, -33, 110, 71, -15, 26, 113, 29, 41, -59, -119, 111, -73, 98, 14, -86, 24, -66, 27, -4, 86, 62, 75, -58, -46, 121, 32, -102, -37, -64, -2, 120, -51, 90, -12, 31, -35, -88, 51, -120, 7, -57, 49, -79, 18, 16, 89, 39, -128, -20, 95, 96, 81, 127, -87, 25, -75, 74, 13, 45, -27, 122, -97, -109, -55, -100, -17, -96, -32, 59, 77, -82, 42, -11, -80, -56, -21, -69, 60, -125, 83, -103, 97, 23, 43, 4, 126, -70, 119, -42, 38, -31, 105, 20, 99, 85, 33, 12, 125};

    /* JADX INFO: renamed from: i2 */
    public static final int[] f32234i2 = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC, 216, 171, 77, 154, 47, 94, 188, 99, 198, 151, 53, 106, 212, 179, 125, LlmServiceConst.Error.Code.DEVICE_EXCEED_RATE_LIMIT, 239, 197, 145};

    /* JADX INFO: renamed from: j2 */
    public static final byte[][] f32235j2 = {new byte[]{0, 8, 16, 24}, new byte[]{0, 8, 16, 24}, new byte[]{0, 8, 16, 24}, new byte[]{0, 8, 16, 32}, new byte[]{0, 8, 24, 32}};

    /* JADX INFO: renamed from: k2 */
    public static final byte[][] f32236k2 = {new byte[]{0, 24, 16, 8}, new byte[]{0, 32, 24, 16}, new byte[]{0, 40, 32, 24}, new byte[]{0, 48, 40, 24}, new byte[]{0, 56, 40, 32}};

    /* JADX INFO: renamed from: g */
    public static byte m16263g(int i11) {
        if (i11 == 0) {
            return (byte) 0;
        }
        return f32232Z[(f32231Y[i11] & 255) + 25];
    }

    /* JADX INFO: renamed from: h */
    public static byte m16264h(int i11) {
        if (i11 == 0) {
            return (byte) 0;
        }
        return f32232Z[(f32231Y[i11] & 255) + 1];
    }

    /* JADX INFO: renamed from: i */
    public static byte m16265i(int i11) {
        if (i11 < 0) {
            return (byte) 0;
        }
        return f32232Z[i11 + 199];
    }

    /* JADX INFO: renamed from: j */
    public static byte m16266j(int i11) {
        if (i11 < 0) {
            return (byte) 0;
        }
        return f32232Z[i11 + Configuration.ScreenAiEngineConfiguration.FORCEAFTERONEUI95_FIELD_NUMBER];
    }

    /* JADX INFO: renamed from: k */
    public static byte m16267k(int i11) {
        if (i11 < 0) {
            return (byte) 0;
        }
        return f32232Z[i11 + 238];
    }

    /* JADX INFO: renamed from: l */
    public static byte m16268l(int i11) {
        if (i11 < 0) {
            return (byte) 0;
        }
        return f32232Z[i11 + 223];
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        byte[] bArr;
        if (!(interfaceC5238g instanceof C1388t0)) {
            throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "invalid parameter passed to Rijndael init - "));
        }
        byte[] bArr2 = ((C1388t0) interfaceC5238g).f5653a;
        int i11 = this.f32242a;
        int i12 = 8;
        int length = bArr2.length * 8;
        int i13 = 1;
        int i14 = 0;
        int i15 = 4;
        byte[][] bArr3 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 4, 64);
        long[][] jArr = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 15, 4);
        if (length == 128) {
            i12 = 4;
        } else if (length == 160) {
            i12 = 5;
        } else if (length == 192) {
            i12 = 6;
        } else if (length == 224) {
            i12 = 7;
        } else if (length != 256) {
            throw new IllegalArgumentException("Key length not 128/160/192/224/256 bits.");
        }
        this.f32244c = length >= this.f32245d ? i12 + 6 : (i11 / 8) + 6;
        int i16 = 0;
        int i17 = 0;
        while (i16 < bArr2.length) {
            bArr3[i16 % 4][i16 / 4] = bArr2[i17];
            i16++;
            i17++;
        }
        int i18 = 0;
        int i19 = 0;
        while (i18 < i12) {
            int i21 = i11 / 8;
            if (i19 >= (this.f32244c + i13) * i21) {
                break;
            }
            int i22 = 0;
            while (i22 < 4) {
                long[] jArr2 = jArr[i19 / i21];
                jArr2[i22] = jArr2[i22] | (((long) (bArr3[i22][i18] & 255)) << ((i19 * 8) % i11));
                i22++;
                i13 = i13;
            }
            i18++;
            i19++;
        }
        int i23 = i13;
        int i24 = 0;
        while (true) {
            int i25 = i11 / 8;
            if (i19 >= (this.f32244c + 1) * i25) {
                break;
            }
            int i26 = i14;
            while (true) {
                bArr = f32230V1;
                if (i26 >= i15) {
                    break;
                }
                byte[] bArr4 = bArr3[i26];
                i26++;
                bArr4[i14] = (byte) (bArr[bArr3[i26 % 4][i12 - 1] & 255] ^ bArr4[i14]);
            }
            byte[] bArr5 = bArr3[i14];
            int i27 = i24 + 1;
            bArr5[i14] = (byte) (f32234i2[i24] ^ bArr5[i14]);
            int i28 = i23;
            if (i12 <= 6) {
                while (i28 < i12) {
                    for (int i29 = i14; i29 < i15; i29++) {
                        byte[] bArr6 = bArr3[i29];
                        bArr6[i28] = (byte) (bArr6[i28] ^ bArr6[i28 - 1]);
                    }
                    i28++;
                }
            } else {
                while (i28 < i15) {
                    for (int i31 = i14; i31 < i15; i31++) {
                        byte[] bArr7 = bArr3[i31];
                        bArr7[i28] = (byte) (bArr7[i28] ^ bArr7[i28 - 1]);
                    }
                    i28++;
                }
                for (int i32 = i14; i32 < i15; i32++) {
                    byte[] bArr8 = bArr3[i32];
                    bArr8[i15] = (byte) (bArr8[i15] ^ bArr[bArr8[3] & 255]);
                }
                for (int i33 = 5; i33 < i12; i33++) {
                    for (int i34 = i14; i34 < i15; i34++) {
                        byte[] bArr9 = bArr3[i34];
                        bArr9[i33] = (byte) (bArr9[i33] ^ bArr9[i33 - 1]);
                    }
                }
            }
            int i35 = i14;
            while (i35 < i12 && i19 < (this.f32244c + 1) * i25) {
                int i36 = i14;
                while (i36 < i15) {
                    long[] jArr3 = jArr[i19 / i25];
                    jArr3[i36] = (((long) (bArr3[i36][i35] & 255)) << ((i19 * 8) % i11)) | jArr3[i36];
                    i36++;
                    i15 = 4;
                }
                i35++;
                i19++;
                i14 = 0;
                i15 = 4;
            }
            i24 = i27;
            i14 = 0;
            i15 = 4;
        }
        this.f32246e = jArr;
        this.f32239M = z9;
        if (interfaceC5238g instanceof EnumC5244j) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        return "Rijndael";
    }

    /* JADX INFO: renamed from: c */
    public final void m16269c(long[] jArr) {
        this.f32247f ^= jArr[0];
        this.f32248s ^= jArr[1];
        this.f32237H ^= jArr[2];
        this.f32238L ^= jArr[3];
    }

    /* JADX INFO: renamed from: d */
    public final void m16270d(byte[] bArr) {
        long j11 = this.f32248s;
        byte b9 = bArr[1];
        int i11 = this.f32242a;
        long j12 = (j11 << (i11 - b9)) | (j11 >>> b9);
        long j13 = this.f32243b;
        this.f32248s = j12 & j13;
        long j14 = this.f32237H;
        byte b11 = bArr[2];
        this.f32237H = ((j14 << (i11 - b11)) | (j14 >>> b11)) & j13;
        long j15 = this.f32238L;
        byte b12 = bArr[3];
        this.f32238L = ((j15 << (i11 - b12)) | (j15 >>> b12)) & j13;
    }

    /* JADX INFO: renamed from: e */
    public final void m16271e(byte[] bArr) {
        this.f32247f = m16272f(this.f32247f, bArr);
        this.f32248s = m16272f(this.f32248s, bArr);
        this.f32237H = m16272f(this.f32237H, bArr);
        this.f32238L = m16272f(this.f32238L, bArr);
    }

    /* JADX INFO: renamed from: f */
    public final long m16272f(long j11, byte[] bArr) {
        long j12 = 0;
        for (int i11 = 0; i11 < this.f32242a; i11 += 8) {
            j12 |= ((long) (bArr[(int) ((j11 >> i11) & 255)] & 255)) << i11;
        }
        return j12;
    }

    /* JADX INFO: renamed from: m */
    public final void m16273m(int i11, byte[] bArr) {
        for (int i12 = 0; i12 != this.f32242a; i12 += 8) {
            bArr[i11] = (byte) (this.f32247f >> i12);
            bArr[i11 + 1] = (byte) (this.f32248s >> i12);
            int i13 = i11 + 3;
            bArr[i11 + 2] = (byte) (this.f32237H >> i12);
            i11 += 4;
            bArr[i13] = (byte) (this.f32238L >> i12);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m16274n(int i11, byte[] bArr) {
        this.f32247f = bArr[i11] & 255;
        this.f32248s = bArr[i11 + 1] & 255;
        int i12 = i11 + 3;
        this.f32237H = bArr[i11 + 2] & 255;
        int i13 = i11 + 4;
        this.f32238L = bArr[i12] & 255;
        for (int i14 = 8; i14 != this.f32242a; i14 += 8) {
            this.f32247f |= ((long) (bArr[i13] & 255)) << i14;
            this.f32248s |= ((long) (bArr[i13 + 1] & 255)) << i14;
            int i15 = i13 + 3;
            this.f32237H |= ((long) (bArr[i13 + 2] & 255)) << i14;
            i13 += 4;
            this.f32238L |= ((long) (bArr[i15] & 255)) << i14;
        }
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return this.f32242a / 2;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        int i13;
        byte[] bArr3;
        int i14;
        byte[] bArr4 = bArr2;
        int i15 = i12;
        int i16 = this.f32242a;
        if (this.f32246e == null) {
            throw new IllegalStateException("Rijndael engine not initialised");
        }
        int i17 = i16 / 2;
        if (i17 + i11 > bArr.length) {
            throw new C5258q("input buffer too short");
        }
        if (i17 + i15 > bArr4.length) {
            throw new C5231c0("output buffer too short");
        }
        int i18 = 1;
        int i19 = 0;
        if (this.f32239M) {
            m16274n(i11, bArr);
            long[][] jArr = this.f32246e;
            byte[] bArr5 = this.f32240Q;
            m16269c(jArr[0]);
            while (true) {
                int i21 = this.f32244c;
                bArr3 = f32230V1;
                if (i18 >= i21) {
                    break;
                }
                m16271e(bArr3);
                m16270d(bArr5);
                int i22 = i19;
                long jM16263g = 0;
                long jM16263g2 = 0;
                long jM16263g3 = 0;
                long jM16263g4 = 0;
                while (true) {
                    i14 = i17;
                    if (i22 < i16) {
                        int i23 = i22;
                        int i24 = (int) ((this.f32247f >> i23) & 255);
                        int i25 = (int) ((this.f32248s >> i23) & 255);
                        int i26 = (int) ((this.f32237H >> i23) & 255);
                        int i27 = (int) ((this.f32238L >> i23) & 255);
                        jM16263g4 |= ((long) ((((m16263g(i24) ^ m16264h(i25)) ^ i26) ^ i27) & ScoverState.TYPE_NFC_SMART_COVER)) << i23;
                        jM16263g |= ((long) ((((m16263g(i25) ^ m16264h(i26)) ^ i27) ^ i24) & ScoverState.TYPE_NFC_SMART_COVER)) << i23;
                        jM16263g2 |= ((long) ((((m16263g(i26) ^ m16264h(i27)) ^ i24) ^ i25) & ScoverState.TYPE_NFC_SMART_COVER)) << i23;
                        jM16263g3 |= ((long) ((((m16263g(i27) ^ m16264h(i24)) ^ i25) ^ i26) & ScoverState.TYPE_NFC_SMART_COVER)) << i23;
                        i22 = i23 + 8;
                        i17 = i14;
                    }
                }
                this.f32247f = jM16263g4;
                this.f32248s = jM16263g;
                this.f32237H = jM16263g2;
                this.f32238L = jM16263g3;
                m16269c(jArr[i18]);
                i18++;
                i17 = i14;
                i19 = i22;
            }
            i13 = i17;
            m16271e(bArr3);
            m16270d(bArr5);
            m16269c(jArr[this.f32244c]);
        } else {
            i13 = i17;
            m16274n(i11, bArr);
            long[][] jArr2 = this.f32246e;
            m16269c(jArr2[this.f32244c]);
            byte[] bArr6 = f32233h2;
            m16271e(bArr6);
            byte[] bArr7 = this.f32241X;
            m16270d(bArr7);
            int i28 = this.f32244c - 1;
            while (i28 > 0) {
                m16269c(jArr2[i28]);
                long[][] jArr3 = jArr2;
                int i29 = 0;
                long jM16268l = 0;
                long jM16268l2 = 0;
                long jM16268l3 = 0;
                long jM16268l4 = 0;
                while (i29 < i16) {
                    int i31 = i28;
                    int i32 = i29;
                    int i33 = (int) ((this.f32247f >> i32) & 255);
                    int i34 = i16;
                    int i35 = (int) ((this.f32248s >> i32) & 255);
                    byte[] bArr8 = bArr7;
                    int i36 = (int) ((this.f32237H >> i32) & 255);
                    long j11 = jM16268l;
                    int i37 = (int) ((this.f32238L >> i32) & 255);
                    int i38 = -1;
                    byte[] bArr9 = f32231Y;
                    int i39 = i33 != 0 ? bArr9[i33 & ScoverState.TYPE_NFC_SMART_COVER] & 255 : -1;
                    int i41 = i35 != 0 ? bArr9[i35 & ScoverState.TYPE_NFC_SMART_COVER] & 255 : -1;
                    int i42 = i36 != 0 ? bArr9[i36 & ScoverState.TYPE_NFC_SMART_COVER] & 255 : -1;
                    if (i37 != 0) {
                        i38 = bArr9[i37 & ScoverState.TYPE_NFC_SMART_COVER] & 255;
                    }
                    int i43 = i38;
                    jM16268l2 |= ((long) ((((m16268l(i39) ^ m16266j(i41)) ^ m16267k(i42)) ^ m16265i(i38)) & ScoverState.TYPE_NFC_SMART_COVER)) << i32;
                    jM16268l3 |= ((long) ((((m16268l(i41) ^ m16266j(i42)) ^ m16267k(i43)) ^ m16265i(i39)) & ScoverState.TYPE_NFC_SMART_COVER)) << i32;
                    jM16268l4 |= ((long) ((((m16268l(i42) ^ m16266j(i43)) ^ m16267k(i39)) ^ m16265i(i41)) & ScoverState.TYPE_NFC_SMART_COVER)) << i32;
                    jM16268l = j11 | (((long) ((((m16268l(i43) ^ m16266j(i39)) ^ m16267k(i41)) ^ m16265i(i42)) & ScoverState.TYPE_NFC_SMART_COVER)) << i32);
                    i28 = i31;
                    i16 = i34;
                    bArr7 = bArr8;
                    i29 = i32 + 8;
                }
                byte[] bArr10 = bArr7;
                this.f32247f = jM16268l2;
                this.f32248s = jM16268l3;
                this.f32237H = jM16268l4;
                this.f32238L = jM16268l;
                m16271e(bArr6);
                m16270d(bArr10);
                i28--;
                bArr7 = bArr10;
                jArr2 = jArr3;
            }
            m16269c(jArr2[0]);
            bArr4 = bArr2;
            i15 = i12;
        }
        m16273m(i15, bArr4);
        return i13;
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
    }
}
