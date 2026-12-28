package o00;

import c10.C1344e1;
import c10.C1388t0;
import com.samsung.android.lvmmanager.utils.LvmCommonValues;
import com.samsung.android.motionphoto.utils.p066ex.Constants;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import h00.AbstractC5254o;
import h00.C5231c0;
import h00.C5248l;
import h00.C5258q;
import h00.EnumC5244j;
import h00.InterfaceC5238g;
import h00.InterfaceC5253n0;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: o00.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C7750r implements InterfaceC5253n0 {

    /* JADX INFO: renamed from: H */
    public int f32445H;

    /* JADX INFO: renamed from: L */
    public boolean f32446L;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32447a;

    /* JADX INFO: renamed from: b */
    public byte[] f32448b;

    /* JADX INFO: renamed from: c */
    public byte[] f32449c;

    /* JADX INFO: renamed from: d */
    public byte[] f32450d;

    /* JADX INFO: renamed from: e */
    public int[] f32451e;

    /* JADX INFO: renamed from: f */
    public int[] f32452f;

    /* JADX INFO: renamed from: s */
    public int f32453s;

    /* JADX INFO: renamed from: c */
    public static int m16404c(int i11, int i12) {
        return (i11 - i12) & 511;
    }

    /* JADX INFO: renamed from: m */
    public static int m16405m(int i11, int i12) {
        return (i11 << (-i12)) | (i11 >>> i12);
    }

    /* JADX INFO: renamed from: n */
    public static int m16406n(int i11, int i12) {
        return (i11 << (-i12)) | (i11 >>> i12);
    }

    /* JADX INFO: renamed from: o */
    public static void m16407o(int i11, int[] iArr) {
        iArr[0] = iArr[1];
        iArr[1] = iArr[2];
        iArr[2] = iArr[3];
        iArr[3] = i11;
    }

    /* JADX INFO: renamed from: p */
    public static void m16408p(int i11, int[] iArr) {
        iArr[0] = iArr[1];
        iArr[1] = iArr[2];
        iArr[2] = iArr[3];
        iArr[3] = iArr[4];
        iArr[4] = i11;
    }

    @Override // h00.InterfaceC5253n0
    /* JADX INFO: renamed from: a */
    public final void mo12719a(boolean z9, InterfaceC5238g interfaceC5238g) {
        InterfaceC5238g interfaceC5238g2;
        switch (this.f32447a) {
            case 0:
                if (!(interfaceC5238g instanceof C1344e1)) {
                    throw new IllegalArgumentException("Grain-128 Init parameters must include an IV");
                }
                C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
                byte[] bArr = c1344e1.f5515a;
                if (bArr == null || bArr.length != 12) {
                    throw new IllegalArgumentException("Grain-128 requires exactly 12 bytes of IV");
                }
                InterfaceC5238g interfaceC5238g3 = c1344e1.f5516b;
                if (!(interfaceC5238g3 instanceof C1388t0)) {
                    throw new IllegalArgumentException("Grain-128 init parameters must include a key");
                }
                byte[] bArr2 = ((C1388t0) interfaceC5238g3).f5653a;
                if (bArr2.length != 16) {
                    throw new IllegalArgumentException("Grain-128 key must be 128 bits long");
                }
                if (interfaceC5238g instanceof EnumC5244j) {
                    throw new IllegalArgumentException("params should not be CryptoServicePurpose");
                }
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                byte[] bArr3 = new byte[bArr2.length];
                this.f32449c = bArr3;
                this.f32448b = new byte[bArr2.length];
                this.f32451e = new int[4];
                this.f32452f = new int[4];
                this.f32450d = new byte[4];
                System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
                System.arraycopy(bArr2, 0, this.f32448b, 0, bArr2.length);
                reset();
                return;
            case 1:
                if (!(interfaceC5238g instanceof C1344e1)) {
                    throw new IllegalArgumentException("Grain v1 init parameters must include an IV");
                }
                C1344e1 c1344e2 = (C1344e1) interfaceC5238g;
                byte[] bArr4 = c1344e2.f5515a;
                if (bArr4 == null || bArr4.length != 8) {
                    throw new IllegalArgumentException("Grain v1 requires exactly 8 bytes of IV");
                }
                InterfaceC5238g interfaceC5238g4 = c1344e2.f5516b;
                if (!(interfaceC5238g4 instanceof C1388t0)) {
                    throw new IllegalArgumentException("Grain v1 init parameters must include a key");
                }
                byte[] bArr5 = ((C1388t0) interfaceC5238g4).f5653a;
                if (bArr5.length != 10) {
                    throw new IllegalArgumentException("Grain v1 key must be 80 bits long");
                }
                byte[] bArr6 = new byte[bArr5.length];
                this.f32449c = bArr6;
                this.f32448b = new byte[bArr5.length];
                this.f32451e = new int[5];
                this.f32452f = new int[5];
                this.f32450d = new byte[2];
                System.arraycopy(bArr4, 0, bArr6, 0, bArr4.length);
                System.arraycopy(bArr5, 0, this.f32448b, 0, bArr5.length);
                if (interfaceC5238g instanceof EnumC5244j) {
                    throw new IllegalArgumentException("params should not be CryptoServicePurpose");
                }
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                reset();
                return;
            case 2:
                if (!(interfaceC5238g instanceof C1344e1)) {
                    throw new IllegalArgumentException("no IV passed");
                }
                C1344e1 c1344e3 = (C1344e1) interfaceC5238g;
                this.f32449c = c1344e3.f5515a;
                InterfaceC5238g interfaceC5238g5 = c1344e3.f5516b;
                if (!(interfaceC5238g5 instanceof C1388t0)) {
                    throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "Invalid parameter passed to HC128 init - "));
                }
                this.f32448b = ((C1388t0) interfaceC5238g5).f5653a;
                m16415k();
                if (interfaceC5238g instanceof EnumC5244j) {
                    throw new IllegalArgumentException("params should not be CryptoServicePurpose");
                }
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                this.f32446L = true;
                return;
            default:
                if (interfaceC5238g instanceof C1344e1) {
                    C1344e1 c1344e4 = (C1344e1) interfaceC5238g;
                    this.f32449c = c1344e4.f5515a;
                    interfaceC5238g2 = c1344e4.f5516b;
                } else {
                    this.f32449c = new byte[0];
                    interfaceC5238g2 = interfaceC5238g;
                }
                if (!(interfaceC5238g2 instanceof C1388t0)) {
                    throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "Invalid parameter passed to HC256 init - "));
                }
                this.f32448b = ((C1388t0) interfaceC5238g2).f5653a;
                m16416l();
                int length = this.f32448b.length;
                if (interfaceC5238g instanceof EnumC5244j) {
                    throw new IllegalArgumentException("params should not be CryptoServicePurpose");
                }
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                this.f32446L = true;
                return;
        }
    }

    @Override // h00.InterfaceC5253n0
    /* JADX INFO: renamed from: b */
    public final String mo12720b() {
        switch (this.f32447a) {
            case 0:
                return "Grain-128";
            case 1:
                return "Grain v1";
            case 2:
                return "HC-128";
            default:
                return "HC-256";
        }
    }

    @Override // h00.InterfaceC5253n0
    /* JADX INFO: renamed from: d */
    public final int mo12717d(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        switch (this.f32447a) {
            case 0:
                if (!this.f32446L) {
                    throw new IllegalStateException("Grain-128 not initialised");
                }
                if (i11 + i12 > bArr.length) {
                    throw new C5258q("input buffer too short");
                }
                if (i13 + i12 > bArr2.length) {
                    throw new C5231c0("output buffer too short");
                }
                for (int i14 = 0; i14 < i12; i14++) {
                    int i15 = i13 + i14;
                    byte b9 = bArr[i11 + i14];
                    if (this.f32445H > 3) {
                        int iM16409e = m16409e();
                        this.f32453s = iM16409e;
                        byte[] bArr3 = this.f32450d;
                        bArr3[0] = (byte) iM16409e;
                        bArr3[1] = (byte) (iM16409e >> 8);
                        bArr3[2] = (byte) (iM16409e >> 16);
                        bArr3[3] = (byte) (iM16409e >> 24);
                        int[] iArr = this.f32452f;
                        m16407o(m16413i() ^ this.f32451e[0], iArr);
                        this.f32452f = iArr;
                        int[] iArr2 = this.f32451e;
                        m16407o(m16411g(), iArr2);
                        this.f32451e = iArr2;
                        this.f32445H = 0;
                    }
                    byte[] bArr4 = this.f32450d;
                    int i16 = this.f32445H;
                    this.f32445H = i16 + 1;
                    bArr2[i15] = (byte) (b9 ^ bArr4[i16]);
                }
                return i12;
            case 1:
                if (!this.f32446L) {
                    throw new IllegalStateException("Grain v1 not initialised");
                }
                if (i11 + i12 > bArr.length) {
                    throw new C5258q("input buffer too short");
                }
                if (i13 + i12 > bArr2.length) {
                    throw new C5231c0("output buffer too short");
                }
                for (int i17 = 0; i17 < i12; i17++) {
                    int i18 = i13 + i17;
                    byte b11 = bArr[i11 + i17];
                    if (this.f32445H > 1) {
                        int iM16410f = m16410f();
                        this.f32453s = iM16410f;
                        byte[] bArr5 = this.f32450d;
                        bArr5[0] = (byte) iM16410f;
                        bArr5[1] = (byte) (iM16410f >> 8);
                        int[] iArr3 = this.f32452f;
                        m16408p(m16414j() ^ this.f32451e[0], iArr3);
                        this.f32452f = iArr3;
                        int[] iArr4 = this.f32451e;
                        m16408p(m16412h(), iArr4);
                        this.f32451e = iArr4;
                        this.f32445H = 0;
                    }
                    byte[] bArr6 = this.f32450d;
                    int i19 = this.f32445H;
                    this.f32445H = i19 + 1;
                    bArr2[i18] = (byte) (b11 ^ bArr6[i19]);
                }
                return i12;
            case 2:
                if (!this.f32446L) {
                    throw new IllegalStateException("HC-128 not initialised");
                }
                if (i11 + i12 > bArr.length) {
                    throw new C5258q("input buffer too short");
                }
                if (i13 + i12 > bArr2.length) {
                    throw new C5231c0("output buffer too short");
                }
                for (int i21 = 0; i21 < i12; i21++) {
                    int i22 = i13 + i21;
                    byte b12 = bArr[i11 + i21];
                    byte[] bArr7 = this.f32450d;
                    if (this.f32445H == 0) {
                        int iM16417q = m16417q();
                        bArr7[0] = (byte) (iM16417q & ScoverState.TYPE_NFC_SMART_COVER);
                        bArr7[1] = (byte) ((iM16417q >> 8) & ScoverState.TYPE_NFC_SMART_COVER);
                        bArr7[2] = (byte) ((iM16417q >> 16) & ScoverState.TYPE_NFC_SMART_COVER);
                        bArr7[3] = (byte) ((iM16417q >> 24) & ScoverState.TYPE_NFC_SMART_COVER);
                    }
                    int i23 = this.f32445H;
                    byte b13 = bArr7[i23];
                    this.f32445H = (i23 + 1) & 3;
                    bArr2[i22] = (byte) (b12 ^ b13);
                }
                return i12;
            default:
                if (!this.f32446L) {
                    throw new IllegalStateException("HC-256 not initialised");
                }
                if (i11 + i12 > bArr.length) {
                    throw new C5258q("input buffer too short");
                }
                if (i13 + i12 > bArr2.length) {
                    throw new C5231c0("output buffer too short");
                }
                for (int i24 = 0; i24 < i12; i24++) {
                    int i25 = i13 + i24;
                    byte b14 = bArr[i11 + i24];
                    byte[] bArr8 = this.f32450d;
                    if (this.f32445H == 0) {
                        int iM16418r = m16418r();
                        bArr8[0] = (byte) (iM16418r & ScoverState.TYPE_NFC_SMART_COVER);
                        bArr8[1] = (byte) ((iM16418r >> 8) & ScoverState.TYPE_NFC_SMART_COVER);
                        bArr8[2] = (byte) ((iM16418r >> 16) & ScoverState.TYPE_NFC_SMART_COVER);
                        bArr8[3] = (byte) ((iM16418r >> 24) & ScoverState.TYPE_NFC_SMART_COVER);
                    }
                    int i26 = this.f32445H;
                    byte b15 = bArr8[i26];
                    this.f32445H = (i26 + 1) & 3;
                    bArr2[i25] = (byte) (b14 ^ b15);
                }
                return i12;
        }
    }

    /* JADX INFO: renamed from: e */
    public int m16409e() {
        int[] iArr = this.f32452f;
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = (i11 >>> 2) | (i12 << 30);
        int i14 = (i11 >>> 12) | (i12 << 20);
        int i15 = (i11 >>> 15) | (i12 << 17);
        int i16 = iArr[2];
        int i17 = (i12 >>> 4) | (i16 << 28);
        int i18 = (i12 >>> 13) | (i16 << 19);
        int i19 = iArr[3];
        int i21 = (i16 >>> 9) | (i19 << 23);
        int i22 = (i16 >>> 25) | (i19 << 7);
        int i23 = (i19 << 1) | (i16 >>> 31);
        int[] iArr2 = this.f32451e;
        int i24 = iArr2[0];
        int i25 = iArr2[1];
        int i26 = (i24 >>> 8) | (i25 << 24);
        int i27 = (i24 >>> 13) | (i25 << 19);
        int i28 = (i24 >>> 20) | (i25 << 12);
        int i29 = iArr2[2];
        int i31 = iArr2[3];
        int i32 = i28 & i27;
        return (((((((((((i29 >>> 30) | (i31 << 2)) & (i23 & i14)) ^ (((i32 ^ (i14 & i26)) ^ (i23 & ((i25 >>> 10) | (i29 << 22)))) ^ (((i25 >>> 28) | (i29 << 4)) & ((i29 >>> 15) | (i31 << 17))))) ^ ((i29 >>> 29) | (i31 << 3))) ^ i13) ^ i15) ^ i17) ^ i18) ^ i16) ^ i21) ^ i22;
    }

    /* JADX INFO: renamed from: f */
    public int m16410f() {
        int[] iArr = this.f32452f;
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = (i11 >>> 1) | (i12 << 15);
        int i14 = (i11 >>> 2) | (i12 << 14);
        int i15 = (i11 >>> 4) | (i12 << 12);
        int i16 = (i11 >>> 10) | (i12 << 6);
        int i17 = iArr[2];
        int i18 = (i12 >>> 15) | (i17 << 1);
        int i19 = iArr[3];
        int i21 = (i17 >>> 11) | (i19 << 5);
        int i22 = iArr[4];
        int i23 = (i19 >>> 8) | (i22 << 8);
        int i24 = (i22 << 1) | (i19 >>> 15);
        int[] iArr2 = this.f32451e;
        int i25 = iArr2[0] >>> 3;
        int i26 = iArr2[1];
        int i27 = i25 | (i26 << 13);
        int i28 = iArr2[2];
        int i29 = (i26 >>> 9) | (i28 << 7);
        int i31 = (iArr2[3] << 2) | (i28 >>> 14);
        int i32 = iArr2[4];
        int i33 = i31 & i32;
        int i34 = ((((i29 ^ i24) ^ (i27 & i32)) ^ i33) ^ (i32 & i24)) ^ ((i27 & i29) & i31);
        int i35 = i27 & i31;
        return ((((((((((((i32 & i35) ^ i34) ^ (i35 & i24)) ^ ((i29 & i31) & i24)) ^ (i24 & i33)) ^ i13) ^ i14) ^ i15) ^ i16) ^ i18) ^ i21) ^ i23) & 65535;
    }

    /* JADX INFO: renamed from: g */
    public int m16411g() {
        int[] iArr = this.f32451e;
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = (i11 >>> 7) | (i12 << 25);
        int i14 = iArr[2];
        int i15 = iArr[3];
        int i16 = (i14 >>> 6) | (i15 << 26);
        return i15 ^ ((((i11 ^ i13) ^ ((i12 >>> 6) | (i14 << 26))) ^ i16) ^ ((i14 >>> 17) | (i15 << 15)));
    }

    /* JADX INFO: renamed from: h */
    public int m16412h() {
        int[] iArr = this.f32451e;
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = (i11 >>> 13) | (i12 << 3);
        int i14 = iArr[2];
        int i15 = (i12 >>> 7) | (i14 << 9);
        int i16 = iArr[3];
        int i17 = (i14 >>> 6) | (i16 << 10);
        int i18 = iArr[4];
        int i19 = (i16 >>> 3) | (i18 << 13);
        return (((i18 << 2) | (i16 >>> 14)) ^ ((((i11 ^ i13) ^ i15) ^ i17) ^ i19)) & 65535;
    }

    /* JADX INFO: renamed from: i */
    public int m16413i() {
        int[] iArr = this.f32452f;
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = (i11 >>> 3) | (i12 << 29);
        int i14 = (i11 >>> 11) | (i12 << 21);
        int i15 = (i11 >>> 13) | (i12 << 19);
        int i16 = (i11 >>> 17) | (i12 << 15);
        int i17 = (i11 >>> 18) | (i12 << 14);
        int i18 = (i11 >>> 26) | (i12 << 6);
        int i19 = (i11 >>> 27) | (i12 << 5);
        int i21 = iArr[2];
        int i22 = (i12 >>> 8) | (i21 << 24);
        int i23 = (i12 >>> 16) | (i21 << 16);
        int i24 = (i12 >>> 24) | (i21 << 8);
        int i25 = (i12 >>> 27) | (i21 << 5);
        int i26 = (i12 >>> 29) | (i21 << 3);
        int i27 = iArr[3];
        return (((((((i27 ^ (((i11 ^ i18) ^ i24) ^ ((i21 >>> 27) | (i27 << 5)))) ^ (i13 & ((i21 >>> 3) | (i27 << 29)))) ^ (i14 & i15)) ^ (i16 & i17)) ^ (i19 & i25)) ^ (i22 & i23)) ^ (i26 & ((i21 >>> 1) | (i27 << 31)))) ^ (((i21 >>> 4) | (i27 << 28)) & ((i21 >>> 20) | (i27 << 12)));
    }

    /* JADX INFO: renamed from: j */
    public int m16414j() {
        int[] iArr = this.f32452f;
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = (i11 >>> 9) | (i12 << 7);
        int i14 = (i11 >>> 14) | (i12 << 2);
        int i15 = (i11 >>> 15) | (i12 << 1);
        int i16 = iArr[2];
        int i17 = (i12 >>> 5) | (i16 << 11);
        int i18 = (i12 >>> 12) | (i16 << 4);
        int i19 = iArr[3];
        int i21 = (i16 >>> 1) | (i19 << 15);
        int i22 = (i16 >>> 5) | (i19 << 11);
        int i23 = (i16 >>> 13) | (i19 << 3);
        int i24 = iArr[4];
        int i25 = (i19 >>> 4) | (i24 << 12);
        int i26 = (i19 >>> 12) | (i24 << 4);
        int i27 = (i19 >>> 14) | (i24 << 2);
        int i28 = (i24 << 1) | (i19 >>> 15);
        int i29 = i28 & i26;
        int i31 = (((i11 ^ (((((((((i27 ^ i26) ^ i25) ^ i23) ^ i22) ^ i21) ^ i18) ^ i17) ^ i14) ^ i13)) ^ i29) ^ (i22 & i21)) ^ (i15 & i13);
        int i32 = i26 & i25;
        int i33 = i21 & i18 & i17;
        return (((((((((i28 & i23) & i18) & i13) ^ ((i31 ^ (i32 & i23)) ^ i33)) ^ ((i32 & i22) & i21)) ^ ((i29 & i17) & i15)) ^ (((i29 & i25) & i23) & i22)) ^ ((i33 & i15) & i13)) ^ (((((i25 & i23) & i22) & i21) & i18) & i17)) & 65535;
    }

    /* JADX INFO: renamed from: k */
    public void m16415k() {
        int[] iArr = this.f32452f;
        int[] iArr2 = this.f32451e;
        if (this.f32448b.length != 16) {
            throw new IllegalArgumentException("The key must be 128 bits long");
        }
        if (this.f32449c.length != 16) {
            throw new IllegalArgumentException("The IV must be 128 bits long");
        }
        this.f32445H = 0;
        this.f32453s = 0;
        int[] iArr3 = new int[Constants.XMP_RESERVED_SIZE];
        for (int i11 = 0; i11 < 16; i11++) {
            int i12 = i11 >> 2;
            iArr3[i12] = ((this.f32448b[i11] & 255) << ((i11 & 3) * 8)) | iArr3[i12];
        }
        System.arraycopy(iArr3, 0, iArr3, 4, 4);
        int i13 = 0;
        while (true) {
            byte[] bArr = this.f32449c;
            if (i13 >= bArr.length || i13 >= 16) {
                break;
            }
            int i14 = (i13 >> 2) + 8;
            iArr3[i14] = ((bArr[i13] & 255) << ((i13 & 3) * 8)) | iArr3[i14];
            i13++;
        }
        System.arraycopy(iArr3, 8, iArr3, 12, 4);
        for (int i15 = 16; i15 < 1280; i15++) {
            int i16 = iArr3[i15 - 2];
            int iM16405m = ((i16 >>> 10) ^ (m16405m(i16, 17) ^ m16405m(i16, 19))) + iArr3[i15 - 7];
            int i17 = iArr3[i15 - 15];
            iArr3[i15] = iM16405m + ((i17 >>> 3) ^ (m16405m(i17, 7) ^ m16405m(i17, 18))) + iArr3[i15 - 16] + i15;
        }
        System.arraycopy(iArr3, 256, iArr2, 0, 512);
        System.arraycopy(iArr3, 768, iArr, 0, 512);
        for (int i18 = 0; i18 < 512; i18++) {
            iArr2[i18] = m16417q();
        }
        for (int i19 = 0; i19 < 512; i19++) {
            iArr[i19] = m16417q();
        }
        this.f32453s = 0;
    }

    /* JADX INFO: renamed from: l */
    public void m16416l() {
        byte[] bArr = this.f32448b;
        if (bArr.length != 32 && bArr.length != 16) {
            throw new IllegalArgumentException("The key must be 128/256 bits long");
        }
        if (this.f32449c.length < 16) {
            throw new IllegalArgumentException("The IV must be at least 128 bits long");
        }
        if (bArr.length != 32) {
            byte[] bArr2 = new byte[32];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            byte[] bArr3 = this.f32448b;
            System.arraycopy(bArr3, 0, bArr2, 16, bArr3.length);
            this.f32448b = bArr2;
        }
        byte[] bArr4 = this.f32449c;
        if (bArr4.length < 32) {
            byte[] bArr5 = new byte[32];
            System.arraycopy(bArr4, 0, bArr5, 0, bArr4.length);
            byte[] bArr6 = this.f32449c;
            System.arraycopy(bArr6, 0, bArr5, bArr6.length, 32 - bArr6.length);
            this.f32449c = bArr5;
        }
        this.f32445H = 0;
        this.f32453s = 0;
        int[] iArr = new int[2560];
        for (int i11 = 0; i11 < 32; i11++) {
            int i12 = i11 >> 2;
            iArr[i12] = iArr[i12] | ((this.f32448b[i11] & 255) << ((i11 & 3) * 8));
        }
        for (int i13 = 0; i13 < 32; i13++) {
            int i14 = (i13 >> 2) + 8;
            iArr[i14] = iArr[i14] | ((this.f32449c[i13] & 255) << ((i13 & 3) * 8));
        }
        for (int i15 = 16; i15 < 2560; i15++) {
            int i16 = iArr[i15 - 2];
            int i17 = iArr[i15 - 15];
            iArr[i15] = ((i16 >>> 10) ^ (m16406n(i16, 17) ^ m16406n(i16, 19))) + iArr[i15 - 7] + ((i17 >>> 3) ^ (m16406n(i17, 7) ^ m16406n(i17, 18))) + iArr[i15 - 16] + i15;
        }
        System.arraycopy(iArr, 512, this.f32451e, 0, SpenSettingSelectionInfo.FIND_TYPE_FORMULA);
        System.arraycopy(iArr, LvmCommonValues.INPUT_MAJOR_LENGTH, this.f32452f, 0, SpenSettingSelectionInfo.FIND_TYPE_FORMULA);
        for (int i18 = 0; i18 < 4096; i18++) {
            m16418r();
        }
        this.f32453s = 0;
    }

    /* JADX INFO: renamed from: q */
    public int m16417q() {
        int i11;
        int i12;
        int[] iArr = this.f32452f;
        int[] iArr2 = this.f32451e;
        int i13 = this.f32453s;
        int i14 = i13 & 511;
        if (i13 < 512) {
            int i15 = iArr2[i14];
            int i16 = iArr2[m16404c(i14, 3)];
            int i17 = iArr2[m16404c(i14, 10)];
            iArr2[i14] = m16405m(i17, 8) + (m16405m(i16, 10) ^ m16405m(iArr2[m16404c(i14, 511)], 23)) + i15;
            int i18 = iArr2[m16404c(i14, 12)];
            i11 = iArr[i18 & ScoverState.TYPE_NFC_SMART_COVER] + iArr[((i18 >> 16) & ScoverState.TYPE_NFC_SMART_COVER) + 256];
            i12 = iArr2[i14];
        } else {
            int i19 = iArr[i14];
            int i21 = iArr[m16404c(i14, 3)];
            int i22 = iArr[m16404c(i14, 10)];
            int i23 = iArr[m16404c(i14, 511)];
            iArr[i14] = ((i22 >>> (-8)) | (i22 << 8)) + (((i21 >>> (-10)) | (i21 << 10)) ^ ((i23 >>> (-23)) | (i23 << 23))) + i19;
            int i24 = iArr[m16404c(i14, 12)];
            i11 = iArr2[i24 & ScoverState.TYPE_NFC_SMART_COVER] + iArr2[((i24 >> 16) & ScoverState.TYPE_NFC_SMART_COVER) + 256];
            i12 = iArr[i14];
        }
        int i25 = i12 ^ i11;
        this.f32453s = (this.f32453s + 1) & 1023;
        return i25;
    }

    /* JADX INFO: renamed from: r */
    public int m16418r() {
        int i11;
        int i12;
        int[] iArr = this.f32452f;
        int[] iArr2 = this.f32451e;
        int i13 = this.f32453s;
        int i14 = i13 & 1023;
        if (i13 < 1024) {
            int i15 = iArr2[(i14 - 3) & 1023];
            int i16 = iArr2[(i14 - 1023) & 1023];
            iArr2[i14] = iArr2[(i14 - 10) & 1023] + (m16406n(i16, 23) ^ m16406n(i15, 10)) + iArr[(i15 ^ i16) & 1023] + iArr2[i14];
            int i17 = iArr2[(i14 - 12) & 1023];
            i11 = iArr[i17 & ScoverState.TYPE_NFC_SMART_COVER] + iArr[((i17 >> 8) & ScoverState.TYPE_NFC_SMART_COVER) + 256] + iArr[((i17 >> 16) & ScoverState.TYPE_NFC_SMART_COVER) + 512] + iArr[((i17 >> 24) & ScoverState.TYPE_NFC_SMART_COVER) + 768];
            i12 = iArr2[i14];
        } else {
            int i18 = iArr[(i14 - 3) & 1023];
            int i19 = iArr[(i14 - 1023) & 1023];
            iArr[i14] = iArr[(i14 - 10) & 1023] + (m16406n(i19, 23) ^ m16406n(i18, 10)) + iArr2[(i18 ^ i19) & 1023] + iArr[i14];
            int i21 = iArr[(i14 - 12) & 1023];
            i11 = iArr2[i21 & ScoverState.TYPE_NFC_SMART_COVER] + iArr2[((i21 >> 8) & ScoverState.TYPE_NFC_SMART_COVER) + 256] + iArr2[((i21 >> 16) & ScoverState.TYPE_NFC_SMART_COVER) + 512] + iArr2[((i21 >> 24) & ScoverState.TYPE_NFC_SMART_COVER) + 768];
            i12 = iArr[i14];
        }
        int i22 = i12 ^ i11;
        this.f32453s = (this.f32453s + 1) & 2047;
        return i22;
    }

    @Override // h00.InterfaceC5253n0
    public final void reset() {
        switch (this.f32447a) {
            case 0:
                this.f32445H = 4;
                byte[] bArr = this.f32448b;
                byte[] bArr2 = this.f32449c;
                bArr2[12] = -1;
                bArr2[13] = -1;
                bArr2[14] = -1;
                bArr2[15] = -1;
                this.f32448b = bArr;
                this.f32449c = bArr2;
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    int[] iArr = this.f32452f;
                    if (i11 >= iArr.length) {
                        for (int i13 = 0; i13 < 8; i13++) {
                            this.f32453s = m16409e();
                            int[] iArr2 = this.f32452f;
                            m16407o((m16413i() ^ this.f32451e[0]) ^ this.f32453s, iArr2);
                            this.f32452f = iArr2;
                            int[] iArr3 = this.f32451e;
                            m16407o(m16411g() ^ this.f32453s, iArr3);
                            this.f32451e = iArr3;
                        }
                        this.f32446L = true;
                    } else {
                        byte[] bArr3 = this.f32448b;
                        int i14 = i12 + 3;
                        int i15 = i12 + 2;
                        int i16 = i12 + 1;
                        iArr[i11] = (bArr3[i12] & 255) | (bArr3[i14] << 24) | ((bArr3[i15] << 16) & 16711680) | ((bArr3[i16] << 8) & 65280);
                        int[] iArr4 = this.f32451e;
                        byte[] bArr4 = this.f32449c;
                        iArr4[i11] = (bArr4[i12] & 255) | ((bArr4[i16] << 8) & 65280) | (bArr4[i14] << 24) | ((bArr4[i15] << 16) & 16711680);
                        i12 += 4;
                        i11++;
                    }
                    break;
                }
                break;
            case 1:
                this.f32445H = 2;
                byte[] bArr5 = this.f32448b;
                byte[] bArr6 = this.f32449c;
                bArr6[8] = -1;
                bArr6[9] = -1;
                this.f32448b = bArr5;
                this.f32449c = bArr6;
                int i17 = 0;
                int i18 = 0;
                while (true) {
                    int[] iArr5 = this.f32452f;
                    if (i17 >= iArr5.length) {
                        for (int i19 = 0; i19 < 10; i19++) {
                            this.f32453s = m16410f();
                            int[] iArr6 = this.f32452f;
                            m16408p((m16414j() ^ this.f32451e[0]) ^ this.f32453s, iArr6);
                            this.f32452f = iArr6;
                            int[] iArr7 = this.f32451e;
                            m16408p(m16412h() ^ this.f32453s, iArr7);
                            this.f32451e = iArr7;
                        }
                        this.f32446L = true;
                    } else {
                        byte[] bArr7 = this.f32448b;
                        int i21 = i18 + 1;
                        iArr5[i17] = ((bArr7[i18] & 255) | (bArr7[i21] << 8)) & 65535;
                        int[] iArr8 = this.f32451e;
                        byte[] bArr8 = this.f32449c;
                        iArr8[i17] = ((bArr8[i18] & 255) | (bArr8[i21] << 8)) & 65535;
                        i18 += 2;
                        i17++;
                    }
                    break;
                }
                break;
            case 2:
                m16415k();
                break;
            default:
                m16416l();
                break;
        }
    }
}
