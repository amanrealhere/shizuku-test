package l00;

import b50.InterfaceC1065e;
import h00.EnumC5244j;
import h00.InterfaceC5264w;

/* JADX INFO: renamed from: l00.j */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6492j implements InterfaceC5264w, InterfaceC1065e {

    /* JADX INFO: renamed from: a */
    public final EnumC5244j f28429a;

    /* JADX INFO: renamed from: b */
    public final byte[] f28430b;

    /* JADX INFO: renamed from: c */
    public int f28431c;

    /* JADX INFO: renamed from: d */
    public long f28432d;

    public AbstractC6492j(EnumC5244j enumC5244j) {
        this.f28430b = new byte[4];
        this.f28429a = enumC5244j;
        this.f28431c = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m14427a(AbstractC6492j abstractC6492j) {
        byte[] bArr = abstractC6492j.f28430b;
        System.arraycopy(bArr, 0, this.f28430b, 0, bArr.length);
        this.f28431c = abstractC6492j.f28431c;
        this.f28432d = abstractC6492j.f28432d;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: d */
    public final void mo11226d(byte b9) {
        int i11 = this.f28431c;
        int i12 = i11 + 1;
        this.f28431c = i12;
        byte[] bArr = this.f28430b;
        bArr[i11] = b9;
        if (i12 == bArr.length) {
            mo14391m(0, bArr);
            this.f28431c = 0;
        }
        this.f28432d++;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: e */
    public final void mo11227e(int i11, int i12, byte[] bArr) {
        int i13 = 0;
        int iMax = Math.max(0, i12);
        int i14 = this.f28431c;
        byte[] bArr2 = this.f28430b;
        if (i14 != 0) {
            int i15 = 0;
            while (true) {
                if (i15 >= iMax) {
                    i13 = i15;
                    break;
                }
                int i16 = this.f28431c;
                int i17 = i16 + 1;
                this.f28431c = i17;
                int i18 = i15 + 1;
                bArr2[i16] = bArr[i15 + i11];
                if (i17 == 4) {
                    mo14391m(0, bArr2);
                    this.f28431c = 0;
                    i13 = i18;
                    break;
                }
                i15 = i18;
            }
        }
        int i19 = iMax - 3;
        while (i13 < i19) {
            mo14391m(i11 + i13, bArr);
            i13 += 4;
        }
        while (i13 < iMax) {
            int i21 = this.f28431c;
            this.f28431c = i21 + 1;
            bArr2[i21] = bArr[i13 + i11];
            i13++;
        }
        this.f28432d += (long) iMax;
    }

    @Override // h00.InterfaceC5264w
    /* JADX INFO: renamed from: g */
    public final int mo12732g() {
        return 64;
    }

    /* JADX INFO: renamed from: j */
    public final void m14428j() {
        long j11 = this.f28432d << 3;
        byte b9 = -128;
        while (true) {
            mo11226d(b9);
            if (this.f28431c == 0) {
                mo14390l(j11);
                mo14389k();
                return;
            }
            b9 = 0;
        }
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo14389k();

    /* JADX INFO: renamed from: l */
    public abstract void mo14390l(long j11);

    /* JADX INFO: renamed from: m */
    public abstract void mo14391m(int i11, byte[] bArr);

    @Override // h00.InterfaceC5263v
    public void reset() {
        this.f28432d = 0L;
        this.f28431c = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f28430b;
            if (i11 >= bArr.length) {
                return;
            }
            bArr[i11] = 0;
            i11++;
        }
    }

    public AbstractC6492j(AbstractC6492j abstractC6492j) {
        this.f28430b = new byte[4];
        this.f28429a = abstractC6492j.f28429a;
        m14427a(abstractC6492j);
    }
}
