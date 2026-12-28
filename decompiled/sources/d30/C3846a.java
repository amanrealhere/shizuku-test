package d30;

import h00.InterfaceC5247k0;
import h00.InterfaceC5263v;

/* JADX INFO: renamed from: d30.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3846a implements InterfaceC5263v {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5247k0 f20375a;

    /* JADX INFO: renamed from: b */
    public final int f20376b;

    public C3846a(InterfaceC5247k0 interfaceC5247k0, int i11) {
        this.f20375a = interfaceC5247k0;
        this.f20376b = i11;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return this.f20375a.mo11224b() + "/" + (this.f20376b * 8);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        InterfaceC5247k0 interfaceC5247k0 = this.f20375a;
        byte[] bArr2 = new byte[interfaceC5247k0.mo11228i()];
        interfaceC5247k0.mo11225c(0, bArr2);
        int i12 = this.f20376b;
        System.arraycopy(bArr2, 0, bArr, i11, i12);
        return i12;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: d */
    public final void mo11226d(byte b9) {
        this.f20375a.mo11226d(b9);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: e */
    public final void mo11227e(int i11, int i12, byte[] bArr) {
        this.f20375a.mo11227e(i11, i12, bArr);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return this.f20376b;
    }

    @Override // h00.InterfaceC5263v
    public final void reset() {
        this.f20375a.reset();
    }
}
