package o00;

import com.samsung.android.sdk.cover.ScoverState;

/* JADX INFO: renamed from: o00.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7743n0 extends C7741m0 {
    @Override // o00.C7741m0, h00.InterfaceC5253n0
    /* JADX INFO: renamed from: b */
    public final String mo12720b() {
        return "VMPC-KSA3";
    }

    @Override // o00.C7741m0
    /* JADX INFO: renamed from: c */
    public final void mo16375c(byte[] bArr, byte[] bArr2) {
        this.f32390c = (byte) 0;
        this.f32389b = new byte[256];
        for (int i11 = 0; i11 < 256; i11++) {
            this.f32389b[i11] = (byte) i11;
        }
        for (int i12 = 0; i12 < 768; i12++) {
            byte[] bArr3 = this.f32389b;
            byte b9 = this.f32390c;
            int i13 = i12 & ScoverState.TYPE_NFC_SMART_COVER;
            byte b11 = bArr3[i13];
            byte b12 = bArr3[(b9 + b11 + bArr[i12 % bArr.length]) & ScoverState.TYPE_NFC_SMART_COVER];
            this.f32390c = b12;
            bArr3[i13] = bArr3[b12 & 255];
            bArr3[b12 & 255] = b11;
        }
        for (int i14 = 0; i14 < 768; i14++) {
            byte[] bArr4 = this.f32389b;
            byte b13 = this.f32390c;
            int i15 = i14 & ScoverState.TYPE_NFC_SMART_COVER;
            byte b14 = bArr4[i15];
            byte b15 = bArr4[(b13 + b14 + bArr2[i14 % bArr2.length]) & ScoverState.TYPE_NFC_SMART_COVER];
            this.f32390c = b15;
            bArr4[i15] = bArr4[b15 & 255];
            bArr4[b15 & 255] = b14;
        }
        for (int i16 = 0; i16 < 768; i16++) {
            byte[] bArr5 = this.f32389b;
            byte b16 = this.f32390c;
            int i17 = i16 & ScoverState.TYPE_NFC_SMART_COVER;
            byte b17 = bArr5[i17];
            byte b18 = bArr5[(b16 + b17 + bArr[i16 % bArr.length]) & ScoverState.TYPE_NFC_SMART_COVER];
            this.f32390c = b18;
            bArr5[i17] = bArr5[b18 & 255];
            bArr5[b18 & 255] = b17;
        }
        this.f32388a = (byte) 0;
    }
}
