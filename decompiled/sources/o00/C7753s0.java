package o00;

import b50.InterfaceC1065e;

/* JADX INFO: renamed from: o00.s0 */
/* JADX INFO: loaded from: classes2.dex */
public class C7753s0 extends C7749q0 {

    /* JADX INFO: renamed from: Q */
    public byte[] f32464Q;

    /* JADX INFO: renamed from: X */
    public static final byte[] f32461X = {34, 47, 36, 42, 109, 64, 64, 64, 64, 64, 64, 64, 64, 82, 16, 48};

    /* JADX INFO: renamed from: Y */
    public static final byte[] f32462Y = {34, 47, 37, 42, 109, 64, 64, 64, 64, 64, 64, 64, 64, 82, 16, 48};

    /* JADX INFO: renamed from: Z */
    public static final byte[] f32463Z = {35, 47, 36, 42, 109, 64, 64, 64, 64, 64, 64, 64, 64, 82, 16, 48};

    /* JADX INFO: renamed from: V1 */
    public static final byte[] f32460V1 = {35, 47, 37, 42, 109, 64, 64, 64, 64, 64, 64, 64, 64, 82, 16, 48};

    /* JADX INFO: renamed from: q */
    public static int m16421q(byte b9, byte b11, byte b12, byte b13) {
        return ((b9 & 255) << 23) | ((b11 & 255) << 16) | ((b12 & 255) << 8) | (b13 & 255);
    }

    @Override // o00.C7749q0, h00.InterfaceC5253n0
    /* JADX INFO: renamed from: b */
    public final String mo12720b() {
        return "Zuc-256";
    }

    @Override // o00.C7749q0, b50.InterfaceC1065e
    public InterfaceC1065e copy() {
        return new C7753s0(this);
    }

    @Override // o00.C7749q0, b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        super.mo2666f(interfaceC1065e);
        this.f32464Q = ((C7753s0) interfaceC1065e).f32464Q;
    }

    @Override // o00.C7749q0
    /* JADX INFO: renamed from: n */
    public final int mo16401n() {
        return 625;
    }

    @Override // o00.C7749q0
    /* JADX INFO: renamed from: p */
    public final void mo16403p(int[] iArr, byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length != 32) {
            throw new IllegalArgumentException("A key of 32 bytes is needed");
        }
        if (bArr2 == null || bArr2.length != 25) {
            throw new IllegalArgumentException("An IV of 25 bytes is needed");
        }
        iArr[0] = m16421q(bArr[0], this.f32464Q[0], bArr[21], bArr[16]);
        iArr[1] = m16421q(bArr[1], this.f32464Q[1], bArr[22], bArr[17]);
        iArr[2] = m16421q(bArr[2], this.f32464Q[2], bArr[23], bArr[18]);
        iArr[3] = m16421q(bArr[3], this.f32464Q[3], bArr[24], bArr[19]);
        iArr[4] = m16421q(bArr[4], this.f32464Q[4], bArr[25], bArr[20]);
        iArr[5] = m16421q(bArr2[0], (byte) (this.f32464Q[5] | (bArr2[17] & 63)), bArr[5], bArr[26]);
        iArr[6] = m16421q(bArr2[1], (byte) (this.f32464Q[6] | (bArr2[18] & 63)), bArr[6], bArr[27]);
        iArr[7] = m16421q(bArr2[10], (byte) (this.f32464Q[7] | (bArr2[19] & 63)), bArr[7], bArr2[2]);
        iArr[8] = m16421q(bArr[8], (byte) (this.f32464Q[8] | (bArr2[20] & 63)), bArr2[3], bArr2[11]);
        iArr[9] = m16421q(bArr[9], (byte) ((bArr2[21] & 63) | this.f32464Q[9]), bArr2[12], bArr2[4]);
        iArr[10] = m16421q(bArr2[5], (byte) (this.f32464Q[10] | (bArr2[22] & 63)), bArr[10], bArr[28]);
        iArr[11] = m16421q(bArr[11], (byte) (this.f32464Q[11] | (bArr2[23] & 63)), bArr2[6], bArr2[13]);
        iArr[12] = m16421q(bArr[12], (byte) (this.f32464Q[12] | (bArr2[24] & 63)), bArr2[7], bArr2[14]);
        iArr[13] = m16421q(bArr[13], this.f32464Q[13], bArr2[15], bArr2[8]);
        iArr[14] = m16421q(bArr[14], (byte) (this.f32464Q[14] | ((bArr[31] >>> 4) & 15)), bArr2[16], bArr2[9]);
        iArr[15] = m16421q(bArr[15], (byte) (this.f32464Q[15] | (bArr[31] & 15)), bArr[30], bArr[29]);
    }
}
