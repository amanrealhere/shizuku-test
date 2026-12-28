package c10;

import h00.InterfaceC5238g;

/* JADX INFO: renamed from: c10.h1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1353h1 implements InterfaceC5238g {

    /* JADX INFO: renamed from: a */
    public final byte[] f5529a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC5238g f5530b;

    public C1353h1(InterfaceC5238g interfaceC5238g, byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        this.f5529a = bArr2;
        this.f5530b = interfaceC5238g;
        System.arraycopy(bArr, 0, bArr2, 0, length);
    }
}
