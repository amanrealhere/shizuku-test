package x00;

import c10.C1344e1;
import c10.C1388t0;
import com.samsung.android.sdk.cover.ScoverState;
import h00.C5258q;
import h00.InterfaceC5227a0;
import h00.InterfaceC5238g;

/* JADX INFO: renamed from: x00.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C11597g implements InterfaceC5227a0 {

    /* JADX INFO: renamed from: H */
    public byte f44897H;

    /* JADX INFO: renamed from: L */
    public byte f44898L;

    /* JADX INFO: renamed from: M */
    public byte f44899M;

    /* JADX INFO: renamed from: Q */
    public byte f44900Q;

    /* JADX INFO: renamed from: a */
    public byte f44901a;

    /* JADX INFO: renamed from: b */
    public byte f44902b;

    /* JADX INFO: renamed from: c */
    public byte[] f44903c;

    /* JADX INFO: renamed from: d */
    public byte f44904d;

    /* JADX INFO: renamed from: e */
    public byte[] f44905e;

    /* JADX INFO: renamed from: f */
    public byte[] f44906f;

    /* JADX INFO: renamed from: s */
    public byte[] f44907s;

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: a */
    public final void mo307a(InterfaceC5238g interfaceC5238g) {
        if (!(interfaceC5238g instanceof C1344e1)) {
            throw new IllegalArgumentException("VMPC-MAC Init parameters must include an IV");
        }
        C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
        InterfaceC5238g interfaceC5238g2 = c1344e1.f5516b;
        C1388t0 c1388t0 = (C1388t0) interfaceC5238g2;
        if (!(interfaceC5238g2 instanceof C1388t0)) {
            throw new IllegalArgumentException("VMPC-MAC Init parameters must include a key");
        }
        byte[] bArr = c1344e1.f5515a;
        this.f44906f = bArr;
        if (bArr == null || bArr.length < 1 || bArr.length > 768) {
            throw new IllegalArgumentException("VMPC-MAC requires 1 to 768 bytes of IV");
        }
        this.f44907s = c1388t0.f5653a;
        reset();
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: b */
    public final String mo308b() {
        return "VMPC-MAC";
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: c */
    public final int mo309c(int i11, byte[] bArr) {
        for (int i12 = 1; i12 < 25; i12++) {
            byte[] bArr2 = this.f44903c;
            byte b9 = this.f44904d;
            byte b11 = this.f44902b;
            int i13 = b11 & 255;
            byte b12 = bArr2[(b9 + bArr2[i13]) & ScoverState.TYPE_NFC_SMART_COVER];
            this.f44904d = b12;
            byte b13 = this.f44900Q;
            byte b14 = this.f44899M;
            byte b15 = bArr2[(b13 + b14 + i12) & ScoverState.TYPE_NFC_SMART_COVER];
            this.f44900Q = b15;
            byte b16 = this.f44898L;
            byte b17 = bArr2[(b14 + b16 + i12) & ScoverState.TYPE_NFC_SMART_COVER];
            this.f44899M = b17;
            byte b18 = this.f44897H;
            byte b19 = bArr2[(b16 + b18 + i12) & ScoverState.TYPE_NFC_SMART_COVER];
            this.f44898L = b19;
            byte b20 = bArr2[(b18 + b12 + i12) & ScoverState.TYPE_NFC_SMART_COVER];
            this.f44897H = b20;
            byte[] bArr3 = this.f44905e;
            byte b21 = this.f44901a;
            int i14 = b21 & 31;
            bArr3[i14] = (byte) (b20 ^ bArr3[i14]);
            int i15 = (b21 + 1) & 31;
            bArr3[i15] = (byte) (b19 ^ bArr3[i15]);
            int i16 = (b21 + 2) & 31;
            bArr3[i16] = (byte) (b17 ^ bArr3[i16]);
            int i17 = (b21 + 3) & 31;
            bArr3[i17] = (byte) (b15 ^ bArr3[i17]);
            this.f44901a = (byte) ((b21 + 4) & 31);
            byte b22 = bArr2[i13];
            int i18 = b12 & 255;
            bArr2[i13] = bArr2[i18];
            bArr2[i18] = b22;
            this.f44902b = (byte) ((b11 + 1) & ScoverState.TYPE_NFC_SMART_COVER);
        }
        for (int i19 = 0; i19 < 768; i19++) {
            byte[] bArr4 = this.f44903c;
            byte b23 = this.f44904d;
            int i21 = i19 & ScoverState.TYPE_NFC_SMART_COVER;
            byte b24 = bArr4[i21];
            byte b25 = bArr4[(b23 + b24 + this.f44905e[i19 & 31]) & ScoverState.TYPE_NFC_SMART_COVER];
            this.f44904d = b25;
            int i22 = b25 & 255;
            bArr4[i21] = bArr4[i22];
            bArr4[i22] = b24;
        }
        byte[] bArr5 = new byte[20];
        for (int i23 = 0; i23 < 20; i23++) {
            byte[] bArr6 = this.f44903c;
            byte b26 = this.f44904d;
            int i24 = i23 & ScoverState.TYPE_NFC_SMART_COVER;
            byte b27 = bArr6[(b26 + bArr6[i24]) & ScoverState.TYPE_NFC_SMART_COVER];
            this.f44904d = b27;
            int i25 = b27 & 255;
            bArr5[i23] = bArr6[(bArr6[bArr6[i25] & 255] + 1) & ScoverState.TYPE_NFC_SMART_COVER];
            byte b28 = bArr6[i24];
            bArr6[i24] = bArr6[i25];
            bArr6[i25] = b28;
        }
        System.arraycopy(bArr5, 0, bArr, 0, 20);
        reset();
        return 20;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: d */
    public final void mo310d(byte b9) {
        byte[] bArr = this.f44903c;
        byte b11 = this.f44904d;
        byte b12 = this.f44902b;
        byte b13 = bArr[(b11 + bArr[b12 & 255]) & ScoverState.TYPE_NFC_SMART_COVER];
        this.f44904d = b13;
        byte b14 = (byte) (b9 ^ bArr[(bArr[bArr[b13 & 255] & 255] + 1) & ScoverState.TYPE_NFC_SMART_COVER]);
        byte b15 = this.f44900Q;
        byte b16 = this.f44899M;
        byte b17 = bArr[(b15 + b16) & ScoverState.TYPE_NFC_SMART_COVER];
        this.f44900Q = b17;
        byte b18 = this.f44898L;
        byte b19 = bArr[(b16 + b18) & ScoverState.TYPE_NFC_SMART_COVER];
        this.f44899M = b19;
        byte b20 = this.f44897H;
        byte b21 = bArr[(b18 + b20) & ScoverState.TYPE_NFC_SMART_COVER];
        this.f44898L = b21;
        byte b22 = bArr[(b20 + b13 + b14) & ScoverState.TYPE_NFC_SMART_COVER];
        this.f44897H = b22;
        byte[] bArr2 = this.f44905e;
        byte b23 = this.f44901a;
        bArr2[b23 & 31] = (byte) (b22 ^ bArr2[b23 & 31]);
        bArr2[(b23 + 1) & 31] = (byte) (b21 ^ bArr2[(b23 + 1) & 31]);
        bArr2[(b23 + 2) & 31] = (byte) (b19 ^ bArr2[(b23 + 2) & 31]);
        bArr2[(b23 + 3) & 31] = (byte) (b17 ^ bArr2[(b23 + 3) & 31]);
        this.f44901a = (byte) ((b23 + 4) & 31);
        byte b24 = bArr[b12 & 255];
        bArr[b12 & 255] = bArr[b13 & 255];
        bArr[b13 & 255] = b24;
        this.f44902b = (byte) ((b12 + 1) & ScoverState.TYPE_NFC_SMART_COVER);
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: e */
    public final void mo311e(int i11, int i12, byte[] bArr) {
        if (i11 + i12 > bArr.length) {
            throw new C5258q("input buffer too short");
        }
        for (int i13 = 0; i13 < i12; i13++) {
            mo310d(bArr[i11 + i13]);
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: k */
    public final int mo314k() {
        return 20;
    }

    @Override // h00.InterfaceC5227a0
    public final void reset() {
        byte[] bArr = this.f44907s;
        byte[] bArr2 = this.f44906f;
        this.f44904d = (byte) 0;
        this.f44903c = new byte[256];
        for (int i11 = 0; i11 < 256; i11++) {
            this.f44903c[i11] = (byte) i11;
        }
        for (int i12 = 0; i12 < 768; i12++) {
            byte[] bArr3 = this.f44903c;
            byte b9 = this.f44904d;
            int i13 = i12 & ScoverState.TYPE_NFC_SMART_COVER;
            byte b11 = bArr3[i13];
            byte b12 = bArr3[(b9 + b11 + bArr[i12 % bArr.length]) & ScoverState.TYPE_NFC_SMART_COVER];
            this.f44904d = b12;
            int i14 = b12 & 255;
            bArr3[i13] = bArr3[i14];
            bArr3[i14] = b11;
        }
        for (int i15 = 0; i15 < 768; i15++) {
            byte[] bArr4 = this.f44903c;
            byte b13 = this.f44904d;
            int i16 = i15 & ScoverState.TYPE_NFC_SMART_COVER;
            byte b14 = bArr4[i16];
            byte b15 = bArr4[(b13 + b14 + bArr2[i15 % bArr2.length]) & ScoverState.TYPE_NFC_SMART_COVER];
            this.f44904d = b15;
            int i17 = b15 & 255;
            bArr4[i16] = bArr4[i17];
            bArr4[i17] = b14;
        }
        this.f44902b = (byte) 0;
        this.f44900Q = (byte) 0;
        this.f44899M = (byte) 0;
        this.f44898L = (byte) 0;
        this.f44897H = (byte) 0;
        this.f44901a = (byte) 0;
        this.f44905e = new byte[32];
        for (int i18 = 0; i18 < 32; i18++) {
            this.f44905e[i18] = 0;
        }
    }
}
