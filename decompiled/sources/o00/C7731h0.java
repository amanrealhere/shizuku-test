package o00;

import c10.C1388t0;
import com.samsung.android.sdk.cover.ScoverState;
import h00.AbstractC5254o;
import h00.C5231c0;
import h00.C5248l;
import h00.C5258q;
import h00.EnumC5244j;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: o00.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7731h0 implements InterfaceC5232d {

    /* JADX INFO: renamed from: f */
    public static final short[] f32323f = {163, 215, 9, 131, 248, 72, 246, 244, 179, 33, 21, 120, 153, 177, 175, 249, 231, 45, 77, 138, 206, 76, 202, 46, 82, 149, 217, 30, 78, 56, 68, 40, 10, 223, 2, 160, 23, 241, 96, 104, 18, 183, 122, 195, 233, 250, 61, 83, 150, 132, 107, 186, 242, 99, 154, 25, 124, 174, 229, 245, 247, 22, 106, 162, 57, 182, 123, 15, 193, 147, 129, 27, 238, 180, 26, 234, 208, 145, 47, 184, 85, 185, 218, 133, 63, 65, 191, 224, 90, 88, 128, 95, 102, 11, 216, 144, 53, 213, 192, 167, 51, 6, 101, 105, 69, 0, 148, 86, 109, 152, 155, 118, 151, 252, 178, 194, 176, 254, 219, 32, 225, 235, 214, 228, 221, 71, 74, 29, 66, 237, 158, 110, 73, 60, 205, 67, 39, 210, 7, 212, 222, 199, 103, 24, 137, 203, 48, 31, 141, 198, 143, 170, 200, 116, 220, 201, 93, 92, 49, 164, 112, 136, 97, 44, 159, 13, 43, 135, 80, 130, 84, 100, 38, 125, 3, 64, 52, 75, 28, 115, 209, 196, 253, 59, 204, 251, 127, 171, 230, 62, 91, 165, 173, 4, 35, 156, 20, 81, 34, 240, 41, 121, 113, 126, 255, 140, 14, 226, 12, 239, 188, 114, 117, 111, 55, 161, 236, 211, 142, 98, 139, 134, 16, 232, 8, 119, 17, 190, 146, 79, 36, 197, 50, 54, 157, 207, 243, 166, 187, 172, 94, 108, 169, 19, 87, 37, 181, 227, 189, 168, 58, 1, 5, 89, 42, 70};

    /* JADX INFO: renamed from: a */
    public int[] f32324a;

    /* JADX INFO: renamed from: b */
    public int[] f32325b;

    /* JADX INFO: renamed from: c */
    public int[] f32326c;

    /* JADX INFO: renamed from: d */
    public int[] f32327d;

    /* JADX INFO: renamed from: e */
    public boolean f32328e;

    public C7731h0() {
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        if (!(interfaceC5238g instanceof C1388t0)) {
            throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "invalid parameter passed to SKIPJACK init - "));
        }
        byte[] bArr = ((C1388t0) interfaceC5238g).f5653a;
        this.f32328e = z9;
        this.f32324a = new int[32];
        this.f32325b = new int[32];
        this.f32326c = new int[32];
        this.f32327d = new int[32];
        for (int i11 = 0; i11 < 32; i11++) {
            int i12 = i11 * 4;
            this.f32324a[i11] = bArr[i12 % 10] & 255;
            this.f32325b[i11] = bArr[(i12 + 1) % 10] & 255;
            this.f32326c[i11] = bArr[(i12 + 2) % 10] & 255;
            this.f32327d[i11] = bArr[(i12 + 3) % 10] & 255;
        }
        if (interfaceC5238g instanceof EnumC5244j) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        return "SKIPJACK";
    }

    /* JADX INFO: renamed from: c */
    public final int m16355c(int i11, int i12) {
        int i13 = (i12 >> 8) & ScoverState.TYPE_NFC_SMART_COVER;
        int i14 = i12 & ScoverState.TYPE_NFC_SMART_COVER;
        int i15 = this.f32324a[i11] ^ i14;
        short[] sArr = f32323f;
        int i16 = i13 ^ sArr[i15];
        int i17 = i14 ^ sArr[this.f32325b[i11] ^ i16];
        int i18 = i16 ^ sArr[this.f32326c[i11] ^ i17];
        return (i18 << 8) + (sArr[this.f32327d[i11] ^ i18] ^ i17);
    }

    /* JADX INFO: renamed from: d */
    public final int m16356d(int i11, int i12) {
        int i13 = i12 & ScoverState.TYPE_NFC_SMART_COVER;
        int i14 = (i12 >> 8) & ScoverState.TYPE_NFC_SMART_COVER;
        int i15 = this.f32327d[i11] ^ i14;
        short[] sArr = f32323f;
        int i16 = i13 ^ sArr[i15];
        int i17 = i14 ^ sArr[this.f32326c[i11] ^ i16];
        int i18 = i16 ^ sArr[this.f32325b[i11] ^ i17];
        return ((sArr[this.f32324a[i11] ^ i18] ^ i17) << 8) + i18;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return 8;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        if (this.f32325b == null) {
            throw new IllegalStateException("SKIPJACK engine not initialised");
        }
        if (i11 + 8 > bArr.length) {
            throw new C5258q("input buffer too short");
        }
        if (i12 + 8 > bArr2.length) {
            throw new C5231c0("output buffer too short");
        }
        if (this.f32328e) {
            int i13 = (bArr[i11] << 8) + (bArr[i11 + 1] & 255);
            int i14 = (bArr[i11 + 2] << 8) + (bArr[i11 + 3] & 255);
            int i15 = (bArr[i11 + 4] << 8) + (bArr[i11 + 5] & 255);
            int i16 = (bArr[i11 + 6] << 8) + (bArr[i11 + 7] & 255);
            int i17 = 0;
            for (int i18 = 0; i18 < 2; i18++) {
                int i19 = 0;
                while (i19 < 8) {
                    int iM16355c = m16355c(i17, i13);
                    i17++;
                    i19++;
                    int i21 = i14;
                    i14 = iM16355c;
                    i13 = (i16 ^ iM16355c) ^ i17;
                    i16 = i15;
                    i15 = i21;
                }
                int i22 = 0;
                while (i22 < 8) {
                    int i23 = i17 + 1;
                    int i24 = (i14 ^ i13) ^ i23;
                    int iM16355c2 = m16355c(i17, i13);
                    i22++;
                    i13 = i16;
                    i16 = i15;
                    i15 = i24;
                    i14 = iM16355c2;
                    i17 = i23;
                }
            }
            bArr2[i12] = (byte) (i13 >> 8);
            bArr2[i12 + 1] = (byte) i13;
            bArr2[i12 + 2] = (byte) (i14 >> 8);
            bArr2[i12 + 3] = (byte) i14;
            bArr2[i12 + 4] = (byte) (i15 >> 8);
            bArr2[i12 + 5] = (byte) i15;
            bArr2[i12 + 6] = (byte) (i16 >> 8);
            bArr2[i12 + 7] = (byte) i16;
        } else {
            int i25 = (bArr[i11] << 8) + (bArr[i11 + 1] & 255);
            int i26 = (bArr[i11 + 2] << 8) + (bArr[i11 + 3] & 255);
            int i27 = (bArr[i11 + 4] << 8) + (bArr[i11 + 5] & 255);
            int i28 = (bArr[i11 + 6] << 8) + (bArr[i11 + 7] & 255);
            int i29 = 31;
            for (int i31 = 0; i31 < 2; i31++) {
                int i32 = 0;
                while (i32 < 8) {
                    int iM16356d = m16356d(i29, i26);
                    int i33 = (i27 ^ iM16356d) ^ (i29 + 1);
                    i29--;
                    i32++;
                    int i34 = i28;
                    i28 = i25;
                    i25 = iM16356d;
                    i26 = i33;
                    i27 = i34;
                }
                int i35 = 0;
                while (i35 < 8) {
                    int i36 = (i25 ^ i26) ^ (i29 + 1);
                    int iM16356d2 = m16356d(i29, i26);
                    i29--;
                    i35++;
                    int i37 = i28;
                    i28 = i36;
                    i25 = iM16356d2;
                    i26 = i27;
                    i27 = i37;
                }
            }
            bArr2[i12] = (byte) (i25 >> 8);
            bArr2[i12 + 1] = (byte) i25;
            bArr2[i12 + 2] = (byte) (i26 >> 8);
            bArr2[i12 + 3] = (byte) i26;
            bArr2[i12 + 4] = (byte) (i27 >> 8);
            bArr2[i12 + 5] = (byte) i27;
            bArr2[i12 + 6] = (byte) (i28 >> 8);
            bArr2[i12 + 7] = (byte) i28;
        }
        return 8;
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
    }
}
