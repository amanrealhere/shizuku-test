package o00;

import b50.AbstractC1064d;
import c10.C1388t0;
import h00.AbstractC5254o;
import h00.C5231c0;
import h00.C5248l;
import h00.C5258q;
import h00.EnumC5244j;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import p081d2.AbstractC3726b;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: o00.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7737k0 implements InterfaceC5232d {

    /* JADX INFO: renamed from: H */
    public static final int[] f32349H;

    /* JADX INFO: renamed from: L */
    public static final int[] f32350L;

    /* JADX INFO: renamed from: M */
    public static final int[] f32351M;

    /* JADX INFO: renamed from: Q */
    public static final int[] f32352Q;

    /* JADX INFO: renamed from: a */
    public final int f32353a;

    /* JADX INFO: renamed from: b */
    public final int f32354b;

    /* JADX INFO: renamed from: c */
    public final long[] f32355c;

    /* JADX INFO: renamed from: d */
    public final long[] f32356d;

    /* JADX INFO: renamed from: e */
    public final long[] f32357e;

    /* JADX INFO: renamed from: f */
    public final AbstractC3726b f32358f;

    /* JADX INFO: renamed from: s */
    public boolean f32359s;

    static {
        int[] iArr = new int[80];
        f32349H = iArr;
        f32350L = new int[iArr.length];
        f32351M = new int[iArr.length];
        f32352Q = new int[iArr.length];
        int i11 = 0;
        while (true) {
            int[] iArr2 = f32349H;
            if (i11 >= iArr2.length) {
                return;
            }
            f32350L[i11] = i11 % 17;
            iArr2[i11] = i11 % 9;
            f32351M[i11] = i11 % 5;
            f32352Q[i11] = i11 % 3;
            i11++;
        }
    }

    public C7737k0(int i11) {
        C7735j0 c7735j0;
        long[] jArr = new long[5];
        this.f32356d = jArr;
        int i12 = i11 / 8;
        this.f32353a = i12;
        int i13 = i12 / 8;
        this.f32354b = i13;
        this.f32355c = new long[i13];
        long[] jArr2 = new long[(i13 * 2) + 1];
        this.f32357e = jArr2;
        if (i11 == 256) {
            c7735j0 = new C7735j0(1, jArr2, jArr);
        } else if (i11 == 512) {
            c7735j0 = new C7735j0(2, jArr2, jArr);
        } else {
            if (i11 != 1024) {
                throw new IllegalArgumentException("Invalid blocksize - Threefish is defined with block size of 256, 512, or 1024 bits");
            }
            c7735j0 = new C7735j0(0, jArr2, jArr);
        }
        this.f32358f = c7735j0;
    }

    /* JADX INFO: renamed from: e */
    public static long m16362e(int i11, long j11, long j12) {
        return ((j11 >>> (-i11)) | (j11 << i11)) ^ j12;
    }

    /* JADX INFO: renamed from: f */
    public static long m16363f(int i11, long j11, long j12) {
        long j13 = j11 ^ j12;
        return (j13 << (-i11)) | (j13 >>> i11);
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        long[] jArr;
        if (!(interfaceC5238g instanceof C1388t0)) {
            throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "Invalid parameter passed to Threefish init - "));
        }
        byte[] bArr = ((C1388t0) interfaceC5238g).f5653a;
        if (bArr != null) {
            int length = bArr.length;
            int i11 = this.f32353a;
            if (length != i11) {
                throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Threefish key must be same size as block (", " bytes)"));
            }
            jArr = new long[this.f32354b];
            AbstractC1064d.m2626N(0, bArr, jArr);
        } else {
            jArr = null;
        }
        m16364c(z9, jArr, null);
        mo11669b();
        if (interfaceC5238g instanceof EnumC5244j) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        return "Threefish-" + (this.f32353a * 8);
    }

    /* JADX INFO: renamed from: c */
    public final void m16364c(boolean z9, long[] jArr, long[] jArr2) {
        long[] jArr3;
        this.f32359s = z9;
        if (jArr != null) {
            int length = jArr.length;
            int i11 = this.f32354b;
            if (length != i11) {
                throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Threefish key must be same size as block (", " words)"));
            }
            long j11 = 2004413935125273122L;
            int i12 = 0;
            while (true) {
                jArr3 = this.f32357e;
                if (i12 >= i11) {
                    break;
                }
                long j12 = jArr[i12];
                jArr3[i12] = j12;
                j11 ^= j12;
                i12++;
            }
            jArr3[i11] = j11;
            System.arraycopy(jArr3, 0, jArr3, i11 + 1, i11);
        }
        if (jArr2 != null) {
            if (jArr2.length != 2) {
                throw new IllegalArgumentException("Tweak must be 2 words.");
            }
            long j13 = jArr2[0];
            long[] jArr4 = this.f32356d;
            jArr4[0] = j13;
            long j14 = jArr2[1];
            jArr4[1] = j14;
            jArr4[2] = j13 ^ j14;
            jArr4[3] = j13;
            jArr4[4] = j14;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m16365d(long[] jArr, long[] jArr2) {
        long[] jArr3 = this.f32357e;
        int i11 = this.f32354b;
        if (jArr3[i11] == 0) {
            throw new IllegalStateException("Threefish engine not initialised");
        }
        if (jArr.length != i11) {
            throw new C5258q("Input buffer too short");
        }
        if (jArr2.length != i11) {
            throw new C5231c0("Output buffer too short");
        }
        boolean z9 = this.f32359s;
        AbstractC3726b abstractC3726b = this.f32358f;
        if (z9) {
            abstractC3726b.mo11018i(jArr, jArr2);
        } else {
            abstractC3726b.mo11017h(jArr, jArr2);
        }
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return this.f32353a;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        int i13 = this.f32353a;
        if (i11 + i13 > bArr.length) {
            throw new C5258q("Input buffer too short");
        }
        if (i12 + i13 > bArr2.length) {
            throw new C5231c0("Output buffer too short");
        }
        long[] jArr = this.f32355c;
        AbstractC1064d.m2626N(i11, bArr, jArr);
        m16365d(jArr, jArr);
        AbstractC1064d.m2630R(i12, bArr2, jArr);
        return i13;
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
    }
}
