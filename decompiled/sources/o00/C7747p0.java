package o00;

import b50.AbstractC1064d;

/* JADX INFO: renamed from: o00.p0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7747p0 extends C7725e0 {
    @Override // o00.C7725e0, h00.InterfaceC5253n0
    /* JADX INFO: renamed from: b */
    public final String mo12720b() {
        return "XSalsa20";
    }

    @Override // o00.C7725e0
    /* JADX INFO: renamed from: f */
    public final int mo16305f() {
        return 24;
    }

    @Override // o00.C7725e0
    /* JADX INFO: renamed from: j */
    public final void mo16307j(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            throw new IllegalArgumentException("XSalsa20 doesn't support re-init with null key");
        }
        if (bArr.length != 32) {
            throw new IllegalArgumentException("XSalsa20 requires a 256 bit key");
        }
        super.mo16307j(bArr, bArr2);
        int[] iArr = this.f32289b;
        AbstractC1064d.m2623K(bArr2, 8, iArr, 8, 2);
        int[] iArr2 = new int[iArr.length];
        C7725e0.m16302i(20, iArr, iArr2);
        iArr[1] = iArr2[0] - iArr[0];
        iArr[2] = iArr2[5] - iArr[5];
        iArr[3] = iArr2[10] - iArr[10];
        iArr[4] = iArr2[15] - iArr[15];
        iArr[11] = iArr2[6] - iArr[6];
        iArr[12] = iArr2[7] - iArr[7];
        iArr[13] = iArr2[8] - iArr[8];
        iArr[14] = iArr2[9] - iArr[9];
        AbstractC1064d.m2623K(bArr2, 16, iArr, 6, 2);
    }
}
