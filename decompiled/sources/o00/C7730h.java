package o00;

import b50.AbstractC1064d;

/* JADX INFO: renamed from: o00.h */
/* JADX INFO: loaded from: classes2.dex */
public class C7730h extends C7725e0 {
    @Override // o00.C7725e0, h00.InterfaceC5253n0
    /* JADX INFO: renamed from: b */
    public String mo12720b() {
        return "ChaCha7539";
    }

    @Override // o00.C7725e0
    /* JADX INFO: renamed from: c */
    public final void mo16303c() {
        int[] iArr = this.f32289b;
        int i11 = iArr[12] + 1;
        iArr[12] = i11;
        if (i11 == 0) {
            throw new IllegalStateException("attempt to increase counter past 2^32.");
        }
    }

    @Override // o00.C7725e0
    /* JADX INFO: renamed from: e */
    public final void mo16304e(byte[] bArr) {
        int[] iArr = this.f32289b;
        int[] iArr2 = this.f32290c;
        C7732i.m16357k(iArr, iArr2);
        AbstractC1064d.m2619G(0, bArr, iArr2);
    }

    @Override // o00.C7725e0
    /* JADX INFO: renamed from: f */
    public int mo16305f() {
        return 12;
    }

    @Override // o00.C7725e0
    /* JADX INFO: renamed from: h */
    public final void mo16306h() {
        this.f32289b[12] = 0;
    }

    @Override // o00.C7725e0
    /* JADX INFO: renamed from: j */
    public void mo16307j(byte[] bArr, byte[] bArr2) {
        int[] iArr = this.f32289b;
        if (bArr != null) {
            if (bArr.length != 32) {
                throw new IllegalArgumentException(mo12720b().concat(" requires 256 bit key"));
            }
            C7725e0.m16301g(bArr.length, iArr);
            AbstractC1064d.m2623K(bArr, 0, iArr, 4, 8);
        }
        AbstractC1064d.m2623K(bArr2, 0, iArr, 13, 3);
    }
}
