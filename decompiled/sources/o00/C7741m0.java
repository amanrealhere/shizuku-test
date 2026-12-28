package o00;

import c10.C1344e1;
import c10.C1388t0;
import com.samsung.android.sdk.cover.ScoverState;
import h00.AbstractC5254o;
import h00.C5231c0;
import h00.C5248l;
import h00.C5258q;
import h00.EnumC5244j;
import h00.InterfaceC5238g;
import h00.InterfaceC5253n0;

/* JADX INFO: renamed from: o00.m0 */
/* JADX INFO: loaded from: classes2.dex */
public class C7741m0 implements InterfaceC5253n0 {

    /* JADX INFO: renamed from: a */
    public byte f32388a = 0;

    /* JADX INFO: renamed from: b */
    public byte[] f32389b = null;

    /* JADX INFO: renamed from: c */
    public byte f32390c = 0;

    /* JADX INFO: renamed from: d */
    public byte[] f32391d;

    /* JADX INFO: renamed from: e */
    public byte[] f32392e;

    @Override // h00.InterfaceC5253n0
    /* JADX INFO: renamed from: a */
    public final void mo12719a(boolean z9, InterfaceC5238g interfaceC5238g) {
        if (!(interfaceC5238g instanceof C1344e1)) {
            throw new IllegalArgumentException("VMPC init parameters must include an IV");
        }
        C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
        InterfaceC5238g interfaceC5238g2 = c1344e1.f5516b;
        if (!(interfaceC5238g2 instanceof C1388t0)) {
            throw new IllegalArgumentException("VMPC init parameters must include a key");
        }
        C1388t0 c1388t0 = (C1388t0) interfaceC5238g2;
        byte[] bArr = c1344e1.f5515a;
        this.f32391d = bArr;
        if (bArr == null || bArr.length < 1 || bArr.length > 768) {
            throw new IllegalArgumentException("VMPC requires 1 to 768 bytes of IV");
        }
        byte[] bArr2 = c1388t0.f5653a;
        this.f32392e = bArr2;
        mo16375c(bArr2, bArr);
        int length = this.f32392e.length;
        if (interfaceC5238g instanceof EnumC5244j) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // h00.InterfaceC5253n0
    /* JADX INFO: renamed from: b */
    public String mo12720b() {
        return "VMPC";
    }

    /* JADX INFO: renamed from: c */
    public void mo16375c(byte[] bArr, byte[] bArr2) {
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
        this.f32388a = (byte) 0;
    }

    @Override // h00.InterfaceC5253n0
    /* JADX INFO: renamed from: d */
    public final int mo12717d(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        if (i11 + i12 > bArr.length) {
            throw new C5258q("input buffer too short");
        }
        if (i13 + i12 > bArr2.length) {
            throw new C5231c0("output buffer too short");
        }
        for (int i14 = 0; i14 < i12; i14++) {
            byte[] bArr3 = this.f32389b;
            byte b9 = this.f32390c;
            byte b11 = this.f32388a;
            int i15 = b11 & 255;
            byte b12 = bArr3[i15];
            byte b13 = bArr3[(b9 + b12) & ScoverState.TYPE_NFC_SMART_COVER];
            this.f32390c = b13;
            int i16 = b13 & 255;
            byte b14 = bArr3[i16];
            byte b15 = bArr3[(bArr3[b14 & 255] + 1) & ScoverState.TYPE_NFC_SMART_COVER];
            bArr3[i15] = b14;
            bArr3[i16] = b12;
            this.f32388a = (byte) ((b11 + 1) & ScoverState.TYPE_NFC_SMART_COVER);
            bArr2[i14 + i13] = (byte) (bArr[i14 + i11] ^ b15);
        }
        return i12;
    }

    @Override // h00.InterfaceC5253n0
    public final void reset() {
        mo16375c(this.f32392e, this.f32391d);
    }
}
