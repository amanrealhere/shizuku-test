package c10;

import h00.InterfaceC5238g;

/* JADX INFO: renamed from: c10.e1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1344e1 implements InterfaceC5238g {

    /* JADX INFO: renamed from: a */
    public final byte[] f5515a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC5238g f5516b;

    public C1344e1(InterfaceC5238g interfaceC5238g, byte[] bArr) {
        this(interfaceC5238g, bArr, 0, bArr.length);
    }

    public C1344e1(InterfaceC5238g interfaceC5238g, byte[] bArr, int i11, int i12) {
        byte[] bArr2 = new byte[i12];
        this.f5515a = bArr2;
        this.f5516b = interfaceC5238g;
        System.arraycopy(bArr, i11, bArr2, 0, i12);
    }
}
