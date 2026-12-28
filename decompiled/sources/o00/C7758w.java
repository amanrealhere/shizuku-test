package o00;

import c10.C1388t0;
import com.samsung.android.sdk.cover.ScoverState;
import h00.AbstractC5254o;
import h00.C5231c0;
import h00.C5248l;
import h00.C5258q;
import h00.EnumC5244j;
import h00.InterfaceC5238g;
import h00.InterfaceC5253n0;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: o00.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C7758w implements InterfaceC5253n0 {

    /* JADX INFO: renamed from: a */
    public byte[] f32489a = null;

    /* JADX INFO: renamed from: b */
    public int f32490b = 0;

    /* JADX INFO: renamed from: c */
    public int f32491c = 0;

    /* JADX INFO: renamed from: d */
    public byte[] f32492d = null;

    public C7758w() {
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // h00.InterfaceC5253n0
    /* JADX INFO: renamed from: a */
    public final void mo12719a(boolean z9, InterfaceC5238g interfaceC5238g) {
        if (!(interfaceC5238g instanceof C1388t0)) {
            throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "invalid parameter passed to RC4 init - "));
        }
        byte[] bArr = ((C1388t0) interfaceC5238g).f5653a;
        this.f32492d = bArr;
        m16441c(bArr);
        if (interfaceC5238g instanceof EnumC5244j) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // h00.InterfaceC5253n0
    /* JADX INFO: renamed from: b */
    public final String mo12720b() {
        return "RC4";
    }

    /* JADX INFO: renamed from: c */
    public final void m16441c(byte[] bArr) {
        this.f32492d = bArr;
        this.f32490b = 0;
        this.f32491c = 0;
        if (this.f32489a == null) {
            this.f32489a = new byte[256];
        }
        for (int i11 = 0; i11 < 256; i11++) {
            this.f32489a[i11] = (byte) i11;
        }
        int length = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < 256; i13++) {
            int i14 = bArr[length] & 255;
            byte[] bArr2 = this.f32489a;
            byte b9 = bArr2[i13];
            i12 = (i14 + b9 + i12) & ScoverState.TYPE_NFC_SMART_COVER;
            bArr2[i13] = bArr2[i12];
            bArr2[i12] = b9;
            length = (length + 1) % bArr.length;
        }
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
            int i15 = (this.f32490b + 1) & ScoverState.TYPE_NFC_SMART_COVER;
            this.f32490b = i15;
            byte[] bArr3 = this.f32489a;
            byte b9 = bArr3[i15];
            int i16 = (this.f32491c + b9) & ScoverState.TYPE_NFC_SMART_COVER;
            this.f32491c = i16;
            bArr3[i15] = bArr3[i16];
            bArr3[i16] = b9;
            bArr2[i14 + i13] = (byte) (bArr3[(bArr3[i15] + b9) & ScoverState.TYPE_NFC_SMART_COVER] ^ bArr[i14 + i11]);
        }
        return i12;
    }

    @Override // h00.InterfaceC5253n0
    public final void reset() {
        m16441c(this.f32492d);
    }
}
