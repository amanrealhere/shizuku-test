package x00;

import b50.AbstractC1064d;
import c10.C1388t0;
import h00.C5231c0;
import h00.C5258q;
import h00.InterfaceC5227a0;
import h00.InterfaceC5238g;
import l00.C6482e;

/* JADX INFO: renamed from: x00.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C11591a implements InterfaceC5227a0 {

    /* JADX INFO: renamed from: a */
    public final C6482e f44845a;

    /* JADX INFO: renamed from: b */
    public final int f44846b;

    /* JADX INFO: renamed from: c */
    public byte[] f44847c = null;

    /* JADX INFO: renamed from: d */
    public byte[] f44848d = null;

    /* JADX INFO: renamed from: e */
    public long f44849e;

    public C11591a(int i11) {
        this.f44845a = new C6482e(i11);
        this.f44846b = i11 / 8;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: a */
    public final void mo307a(InterfaceC5238g interfaceC5238g) {
        this.f44847c = null;
        reset();
        if (!(interfaceC5238g instanceof C1388t0)) {
            throw new IllegalArgumentException("Bad parameter passed");
        }
        byte[] bArr = ((C1388t0) interfaceC5238g).f5653a;
        this.f44848d = new byte[bArr.length];
        int length = bArr.length;
        C6482e c6482e = this.f44845a;
        int i11 = c6482e.f28375c;
        int i12 = (((length + i11) - 1) / i11) * i11;
        if (i12 - bArr.length < 13) {
            i12 += i11;
        }
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        bArr2[bArr.length] = -128;
        AbstractC1064d.m2618F(bArr.length * 8, i12 - 12, bArr2);
        this.f44847c = bArr2;
        int i13 = 0;
        while (true) {
            byte[] bArr3 = this.f44848d;
            if (i13 >= bArr3.length) {
                byte[] bArr4 = this.f44847c;
                c6482e.mo11227e(0, bArr4.length, bArr4);
                return;
            } else {
                bArr3[i13] = (byte) (~bArr[i13]);
                i13++;
            }
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: b */
    public final String mo308b() {
        return "DSTU7564Mac";
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: c */
    public final int mo309c(int i11, byte[] bArr) {
        if (this.f44847c == null) {
            throw new IllegalStateException("DSTU7564Mac not initialised");
        }
        if (bArr.length < this.f44846b) {
            throw new C5231c0("Output buffer too short");
        }
        C6482e c6482e = this.f44845a;
        int i12 = c6482e.f28375c;
        long j11 = this.f44849e;
        int i13 = i12 - ((int) (j11 % ((long) i12)));
        if (i13 < 13) {
            i13 += i12;
        }
        byte[] bArr2 = new byte[i13];
        bArr2[0] = -128;
        AbstractC1064d.m2631S(j11 * 8, i13 - 12, bArr2);
        c6482e.mo11227e(0, i13, bArr2);
        byte[] bArr3 = this.f44848d;
        c6482e.mo11227e(0, bArr3.length, bArr3);
        this.f44849e = 0L;
        int iMo11225c = c6482e.mo11225c(0, bArr);
        reset();
        return iMo11225c;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: d */
    public final void mo310d(byte b9) {
        this.f44845a.mo11226d(b9);
        this.f44849e++;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: e */
    public final void mo311e(int i11, int i12, byte[] bArr) {
        if (bArr.length - i11 < i12) {
            throw new C5258q("Input buffer too short");
        }
        if (this.f44847c == null) {
            throw new IllegalStateException("DSTU7564Mac not initialised");
        }
        this.f44845a.mo11227e(i11, i12, bArr);
        this.f44849e += (long) i12;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: k */
    public final int mo314k() {
        return this.f44846b;
    }

    @Override // h00.InterfaceC5227a0
    public final void reset() {
        this.f44849e = 0L;
        C6482e c6482e = this.f44845a;
        c6482e.reset();
        byte[] bArr = this.f44847c;
        if (bArr != null) {
            c6482e.mo11227e(0, bArr.length, bArr);
        }
    }
}
