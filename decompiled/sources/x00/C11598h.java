package x00;

import h00.InterfaceC5227a0;
import h00.InterfaceC5238g;
import o00.C7749q0;
import o00.C7753s0;
import o00.C7755t0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: x00.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C11598h implements InterfaceC5227a0 {

    /* JADX INFO: renamed from: a */
    public final C7755t0 f44908a;

    /* JADX INFO: renamed from: b */
    public final int f44909b;

    /* JADX INFO: renamed from: c */
    public final int[] f44910c;

    /* JADX INFO: renamed from: d */
    public final int[] f44911d;

    /* JADX INFO: renamed from: e */
    public C7753s0 f44912e;

    /* JADX INFO: renamed from: f */
    public int f44913f;

    /* JADX INFO: renamed from: s */
    public int f44914s;

    public C11598h(int i11) {
        C7755t0 c7755t0 = new C7755t0(1);
        if (i11 == 32) {
            c7755t0.f32464Q = C7753s0.f32462Y;
        } else if (i11 == 64) {
            c7755t0.f32464Q = C7753s0.f32463Z;
        } else {
            if (i11 != 128) {
                throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Unsupported length: "));
            }
            c7755t0.f32464Q = C7753s0.f32460V1;
        }
        this.f44908a = c7755t0;
        this.f44909b = i11;
        int i12 = i11 / 32;
        this.f44910c = new int[i12];
        this.f44911d = new int[i12 + 1];
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: a */
    public final void mo307a(InterfaceC5238g interfaceC5238g) {
        C7755t0 c7755t0 = this.f44908a;
        c7755t0.mo12719a(true, interfaceC5238g);
        c7755t0.getClass();
        this.f44912e = new C7753s0(c7755t0);
        m20910f();
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: b */
    public final String mo308b() {
        return "Zuc256Mac-" + this.f44909b;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: c */
    public final int mo309c(int i11, byte[] bArr) {
        int i12 = (this.f44914s + 1) % 4;
        this.f44914s = i12;
        if (i12 == 0) {
            this.f44913f = (this.f44913f + 1) % this.f44911d.length;
        }
        m20911g(i12 * 8);
        int i13 = 0;
        while (true) {
            int[] iArr = this.f44910c;
            if (i13 >= iArr.length) {
                reset();
                return mo314k();
            }
            C7749q0.m16397m(iArr[i13], i13 * 4, bArr);
            i13++;
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: d */
    public final void mo310d(byte b9) {
        int i11 = (this.f44914s + 1) % 4;
        this.f44914s = i11;
        if (i11 == 0) {
            int i12 = this.f44913f;
            int iM16402o = this.f44908a.m16402o();
            int[] iArr = this.f44911d;
            iArr[i12] = iM16402o;
            this.f44913f = (this.f44913f + 1) % iArr.length;
        }
        int i13 = this.f44914s * 8;
        int i14 = 128;
        int i15 = 0;
        while (i14 > 0) {
            if ((b9 & i14) != 0) {
                m20911g(i13 + i15);
            }
            i14 >>= 1;
            i15++;
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: e */
    public final void mo311e(int i11, int i12, byte[] bArr) {
        for (int i13 = 0; i13 < i12; i13++) {
            mo310d(bArr[i11 + i13]);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m20910f() {
        C7755t0 c7755t0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int[] iArr = this.f44910c;
            int length = iArr.length;
            c7755t0 = this.f44908a;
            if (i12 >= length) {
                break;
            }
            iArr[i12] = c7755t0.m16402o();
            i12++;
        }
        while (true) {
            int[] iArr2 = this.f44911d;
            if (i11 >= iArr2.length - 1) {
                this.f44913f = iArr2.length - 1;
                this.f44914s = 3;
                return;
            } else {
                iArr2[i11] = c7755t0.m16402o();
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m20911g(int i11) {
        int i12 = 0;
        while (true) {
            int[] iArr = this.f44910c;
            if (i12 >= iArr.length) {
                return;
            }
            int i13 = iArr[i12];
            int i14 = this.f44913f + i12;
            int[] iArr2 = this.f44911d;
            int i15 = iArr2[i14 % iArr2.length];
            if (i11 != 0) {
                i15 = (i15 << i11) | (iArr2[(i14 + 1) % iArr2.length] >>> (32 - i11));
            }
            iArr[i12] = i13 ^ i15;
            i12++;
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: k */
    public final int mo314k() {
        return this.f44909b / 8;
    }

    @Override // h00.InterfaceC5227a0
    public final void reset() {
        C7753s0 c7753s0 = this.f44912e;
        if (c7753s0 != null) {
            this.f44908a.mo2666f(c7753s0);
        }
        m20910f();
    }
}
