package o00;

import b50.AbstractC1064d;

/* JADX INFO: renamed from: o00.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7745o0 extends C7730h {
    @Override // o00.C7730h, o00.C7725e0, h00.InterfaceC5253n0
    /* JADX INFO: renamed from: b */
    public final String mo12720b() {
        return "XChaCha20";
    }

    @Override // o00.C7730h, o00.C7725e0
    /* JADX INFO: renamed from: f */
    public final int mo16305f() {
        return 24;
    }

    @Override // o00.C7730h, o00.C7725e0
    /* JADX INFO: renamed from: j */
    public final void mo16307j(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            throw new IllegalArgumentException("XChaCha20 doesn't support re-init with null key");
        }
        if (bArr.length != 32) {
            throw new IllegalArgumentException("XChaCha20 requires a 256 bit key");
        }
        int[] iArr = new int[16];
        C7725e0.m16301g(bArr.length, iArr);
        AbstractC1064d.m2623K(bArr, 0, iArr, 4, 8);
        AbstractC1064d.m2623K(bArr2, 0, iArr, 12, 4);
        int[] iArr2 = new int[16];
        C7732i.m16357k(iArr, iArr2);
        int[] iArr3 = this.f32289b;
        C7725e0.m16301g(32, iArr3);
        iArr3[4] = iArr2[0] - iArr[0];
        iArr3[5] = iArr2[1] - iArr[1];
        iArr3[6] = iArr2[2] - iArr[2];
        iArr3[7] = iArr2[3] - iArr[3];
        iArr3[8] = iArr2[12] - iArr[12];
        iArr3[9] = iArr2[13] - iArr[13];
        iArr3[10] = iArr2[14] - iArr[14];
        iArr3[11] = iArr2[15] - iArr[15];
        iArr3[13] = 0;
        AbstractC1064d.m2623K(bArr2, 16, iArr3, 14, 2);
    }
}
