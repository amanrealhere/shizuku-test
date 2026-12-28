package i10;

import b50.AbstractC1064d;
import l00.C6489h0;
import p124en.C4275b;
import tm.C9809a;

/* JADX INFO: renamed from: i10.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5602d extends AbstractC5603e {

    /* JADX INFO: renamed from: k */
    public final C6489h0 f25565k;

    public C5602d(int i11, int i12, int i13, int i14, int i15) {
        super(i11, i12, i13, i14, i15);
        this.f25565k = new C6489h0(256);
        new C6489h0(256);
    }

    @Override // i10.AbstractC5603e
    /* JADX INFO: renamed from: a */
    public final byte[] mo13111a(C9809a c9809a, byte[] bArr, byte[] bArr2) {
        int i11 = this.f25566a;
        byte[] bArr3 = new byte[i11];
        int length = bArr.length;
        C6489h0 c6489h0 = this.f25565k;
        c6489h0.m14448k(0, length, bArr);
        byte[] bArr4 = (byte[]) c9809a.f40245b;
        c6489h0.m14448k(0, bArr4.length, bArr4);
        c6489h0.m14448k(0, bArr2.length, bArr2);
        c6489h0.mo12729h(0, i11, bArr3);
        return bArr3;
    }

    @Override // i10.AbstractC5603e
    /* JADX INFO: renamed from: b */
    public final byte[] mo13112b(byte[] bArr, C9809a c9809a, byte[] bArr2, byte[] bArr3) {
        int i11 = this.f25566a;
        byte[] bArr4 = new byte[i11];
        int length = bArr.length;
        C6489h0 c6489h0 = this.f25565k;
        c6489h0.m14448k(0, length, bArr);
        byte[] bArr5 = (byte[]) c9809a.f40245b;
        c6489h0.m14448k(0, bArr5.length, bArr5);
        c6489h0.m14448k(0, bArr2.length, bArr2);
        c6489h0.m14448k(0, bArr3.length, bArr3);
        c6489h0.mo12729h(0, i11, bArr4);
        return bArr4;
    }

    @Override // i10.AbstractC5603e
    /* JADX INFO: renamed from: c */
    public final C4275b mo13113c(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        int i11 = ((this.f25572g * this.f25573h) + 7) / 8;
        int i12 = this.f25571f;
        int i13 = this.f25574i;
        int i14 = i13 / i12;
        int i15 = i13 - i14;
        int i16 = (i14 + 7) / 8;
        int i17 = (i15 + 7) / 8;
        int i18 = i11 + i16 + i17;
        byte[] bArr6 = new byte[i18];
        int length = bArr.length;
        C6489h0 c6489h0 = this.f25565k;
        c6489h0.m14448k(0, length, bArr);
        c6489h0.m14448k(0, bArr2.length, bArr2);
        c6489h0.m14448k(0, bArr3.length, bArr3);
        if (bArr4 != null) {
            c6489h0.m14448k(0, bArr4.length, bArr4);
        }
        c6489h0.m14448k(0, bArr5.length, bArr5);
        c6489h0.mo12729h(0, i18, bArr6);
        byte[] bArr7 = new byte[8];
        System.arraycopy(bArr6, i11, bArr7, 8 - i17, i17);
        long jM2644e = AbstractC1064d.m2644e(0, bArr7) & ((-1) >>> (64 - i15));
        byte[] bArr8 = new byte[4];
        System.arraycopy(bArr6, i17 + i11, bArr8, 4 - i16, i16);
        return new C4275b(jM2644e, AbstractC1064d.m2643d(0, bArr8) & ((-1) >>> (32 - i14)), AbstractC1064d.m2659t(0, i11, bArr6));
    }

    @Override // i10.AbstractC5603e
    /* JADX INFO: renamed from: d */
    public final byte[] mo13114d(C9809a c9809a, byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        C6489h0 c6489h0 = this.f25565k;
        c6489h0.m14448k(0, length, bArr);
        byte[] bArr3 = (byte[]) c9809a.f40245b;
        c6489h0.m14448k(0, bArr3.length, bArr3);
        c6489h0.m14448k(0, bArr2.length, bArr2);
        int i11 = this.f25566a;
        byte[] bArr4 = new byte[i11];
        c6489h0.mo12729h(0, i11, bArr4);
        return bArr4;
    }

    @Override // i10.AbstractC5603e
    /* JADX INFO: renamed from: e */
    public final byte[] mo13115e(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        int length = bArr.length;
        C6489h0 c6489h0 = this.f25565k;
        c6489h0.m14448k(0, length, bArr);
        c6489h0.m14448k(0, bArr2.length, bArr2);
        if (bArr3 != null) {
            c6489h0.m14448k(0, bArr3.length, bArr3);
        }
        c6489h0.m14448k(0, bArr4.length, bArr4);
        int i11 = this.f25566a;
        byte[] bArr5 = new byte[i11];
        c6489h0.mo12729h(0, i11, bArr5);
        return bArr5;
    }

    @Override // i10.AbstractC5603e
    /* JADX INFO: renamed from: f */
    public final byte[] mo13116f(C9809a c9809a, byte[] bArr, byte[] bArr2) {
        int i11 = this.f25566a;
        byte[] bArr3 = new byte[i11];
        int length = bArr.length;
        C6489h0 c6489h0 = this.f25565k;
        c6489h0.m14448k(0, length, bArr);
        byte[] bArr4 = (byte[]) c9809a.f40245b;
        c6489h0.m14448k(0, bArr4.length, bArr4);
        c6489h0.m14448k(0, bArr2.length, bArr2);
        c6489h0.mo12729h(0, i11, bArr3);
        return bArr3;
    }

    @Override // i10.AbstractC5603e
    /* JADX INFO: renamed from: g */
    public final void mo13117g(byte[] bArr) {
    }
}
