package x00;

import b50.AbstractC1064d;

/* JADX INFO: renamed from: x00.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C11595e extends C11596f {
    @Override // x00.C11596f, h00.InterfaceC5227a0
    /* JADX INFO: renamed from: b */
    public final String mo308b() {
        return "SipHash128-" + this.f44890a + "-" + this.f44891b;
    }

    @Override // x00.C11596f, h00.InterfaceC5227a0
    /* JADX INFO: renamed from: c */
    public final int mo309c(int i11, byte[] bArr) {
        long j11 = this.f44887L;
        int i12 = this.f44888M;
        this.f44887L = ((j11 >>> ((7 - i12) << 3)) >>> 8) | ((((long) ((this.f44889Q << 3) + i12)) & 255) << 56);
        m20909h();
        this.f44896s ^= 238;
        int i13 = this.f44891b;
        m20908f(i13);
        long j12 = this.f44894e;
        long j13 = this.f44895f;
        long j14 = ((j12 ^ j13) ^ this.f44896s) ^ this.f44886H;
        this.f44895f = j13 ^ 221;
        m20908f(i13);
        long j15 = ((this.f44894e ^ this.f44895f) ^ this.f44896s) ^ this.f44886H;
        reset();
        AbstractC1064d.m2631S(j14, 0, bArr);
        AbstractC1064d.m2631S(j15, 8, bArr);
        return 16;
    }

    @Override // x00.C11596f
    /* JADX INFO: renamed from: g */
    public final long mo20906g() {
        throw new UnsupportedOperationException("doFinal() is not supported");
    }

    @Override // x00.C11596f, h00.InterfaceC5227a0
    /* JADX INFO: renamed from: k */
    public final int mo314k() {
        return 16;
    }

    @Override // x00.C11596f, h00.InterfaceC5227a0
    public final void reset() {
        super.reset();
        this.f44895f ^= 238;
    }
}
