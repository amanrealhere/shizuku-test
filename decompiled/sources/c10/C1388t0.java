package c10;

import h00.InterfaceC5238g;

/* JADX INFO: renamed from: c10.t0 */
/* JADX INFO: loaded from: classes2.dex */
public class C1388t0 implements InterfaceC5238g {

    /* JADX INFO: renamed from: a */
    public final byte[] f5653a;

    public C1388t0(int i11, int i12, byte[] bArr) {
        byte[] bArr2 = new byte[i12];
        this.f5653a = bArr2;
        System.arraycopy(bArr, i11, bArr2, 0, i12);
    }

    public C1388t0(byte[] bArr) {
        this(0, bArr.length, bArr);
    }
}
