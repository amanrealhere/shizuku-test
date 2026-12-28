package y00;

import b50.AbstractC1064d;
import c10.C1330a;
import c10.C1344e1;
import c10.C1388t0;
import h00.C5231c0;
import h00.C5258q;
import h00.C5265x;
import h00.InterfaceC5238g;
import java.util.Arrays;
import o00.C7730h;
import q00.AbstractC8471a;
import x00.C11594d;

/* JADX INFO: renamed from: y00.g */
/* JADX INFO: loaded from: classes2.dex */
public class C12208g implements InterfaceC12203b {

    /* JADX INFO: renamed from: m */
    public static final byte[] f46212m = new byte[15];

    /* JADX INFO: renamed from: a */
    public final C7730h f46213a;

    /* JADX INFO: renamed from: b */
    public final C11594d f46214b;

    /* JADX INFO: renamed from: c */
    public final int f46215c;

    /* JADX INFO: renamed from: e */
    public final byte[] f46217e;

    /* JADX INFO: renamed from: h */
    public byte[] f46220h;

    /* JADX INFO: renamed from: i */
    public long f46221i;

    /* JADX INFO: renamed from: j */
    public long f46222j;

    /* JADX INFO: renamed from: l */
    public int f46224l;

    /* JADX INFO: renamed from: d */
    public final byte[] f46216d = new byte[32];

    /* JADX INFO: renamed from: f */
    public final byte[] f46218f = new byte[80];

    /* JADX INFO: renamed from: g */
    public final byte[] f46219g = new byte[16];

    /* JADX INFO: renamed from: k */
    public int f46223k = 0;

    public C12208g(C11594d c11594d, C7730h c7730h, int i11) {
        this.f46213a = c7730h;
        this.f46214b = c11594d;
        this.f46215c = i11;
        this.f46217e = new byte[i11];
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: a */
    public final void mo21736a(boolean z9, InterfaceC5238g interfaceC5238g) {
        C1344e1 c1344e1;
        C1388t0 c1388t0;
        byte[] bArrM2647h;
        C1388t0 c1388t1;
        if (interfaceC5238g instanceof C1330a) {
            C1330a c1330a = (C1330a) interfaceC5238g;
            int i11 = c1330a.f5467d;
            if (128 != i11) {
                throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Invalid value for MAC size: "));
            }
            c1388t1 = c1330a.f5466c;
            bArrM2647h = AbstractC1064d.m2647h(c1330a.f5465b);
            c1344e1 = new C1344e1(c1388t1, bArrM2647h);
            this.f46220h = AbstractC1064d.m2647h(c1330a.f5464a);
        } else {
            if (!(interfaceC5238g instanceof C1344e1)) {
                throw new IllegalArgumentException("invalid parameters passed to ".concat(mo21737b()));
            }
            c1344e1 = (C1344e1) interfaceC5238g;
            InterfaceC5238g interfaceC5238g2 = c1344e1.f5516b;
            if (interfaceC5238g2 == null) {
                c1388t0 = null;
            } else {
                if (!(interfaceC5238g2 instanceof C1388t0)) {
                    throw new IllegalArgumentException("invalid parameters passed to ".concat(mo21737b()));
                }
                c1388t0 = (C1388t0) interfaceC5238g2;
            }
            bArrM2647h = c1344e1.f5515a;
            this.f46220h = null;
            c1388t1 = c1388t0;
        }
        if (c1388t1 == null) {
            if (this.f46223k == 0) {
                throw new IllegalArgumentException("Key must be specified in initial init");
            }
        } else if (32 != c1388t1.f5653a.length) {
            throw new IllegalArgumentException("Key must be 256 bits");
        }
        int i12 = this.f46215c;
        if (bArrM2647h == null || i12 != bArrM2647h.length) {
            throw new IllegalArgumentException("Nonce must be " + (i12 * 8) + " bits");
        }
        int i13 = this.f46223k;
        byte[] bArr = this.f46216d;
        byte[] bArr2 = this.f46217e;
        if (i13 != 0 && z9 && Arrays.equals(bArr2, bArrM2647h) && (c1388t1 == null || Arrays.equals(bArr, c1388t1.f5653a))) {
            throw new IllegalArgumentException("cannot reuse nonce for " + mo21737b() + " encryption");
        }
        if (c1388t1 != null) {
            byte[] bArr3 = c1388t1.f5653a;
            if (bArr3.length != 32) {
                throw new IllegalArgumentException("len");
            }
            System.arraycopy(bArr3, 0, bArr, 0, 32);
        }
        System.arraycopy(bArrM2647h, 0, bArr2, 0, i12);
        this.f46213a.mo12719a(true, c1344e1);
        this.f46223k = z9 ? 1 : 5;
        m21749m(true, false);
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: b */
    public String mo21737b() {
        return "ChaCha20Poly1305";
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: c */
    public final int mo21738c(int i11, byte[] bArr) throws C5265x {
        int i12;
        int i13;
        if (i11 < 0) {
            throw new IllegalArgumentException("'outOff' cannot be negative");
        }
        m21746j();
        byte[] bArr2 = this.f46219g;
        AbstractC1064d.m2646g(bArr2);
        int i14 = this.f46223k;
        C11594d c11594d = this.f46214b;
        if (i14 == 3) {
            int i15 = this.f46224l;
            int i16 = i15 + 16;
            if (i11 > bArr.length - i16) {
                throw new C5231c0("Output buffer too short");
            }
            if (i15 > 0) {
                m21748l(this.f46218f, 0, i15, bArr, i11);
                c11594d.mo311e(i11, this.f46224l, bArr);
            }
            m21747k(4);
            System.arraycopy(bArr2, 0, bArr, this.f46224l + i11, 16);
            i12 = i16;
        } else {
            if (i14 != 7) {
                throw new IllegalStateException();
            }
            int i17 = this.f46224l;
            if (i17 < 16) {
                throw new C5265x("data too short");
            }
            int i18 = i17 - 16;
            if (i11 > bArr.length - i18) {
                throw new C5231c0("Output buffer too short");
            }
            byte[] bArr3 = this.f46218f;
            if (i18 > 0) {
                c11594d.mo311e(0, i18, bArr3);
                i13 = i18;
                m21748l(this.f46218f, 0, i13, bArr, i11);
            } else {
                i13 = i18;
            }
            m21747k(8);
            if (!AbstractC1064d.m2656q(bArr2, 16, 0, bArr3, i13)) {
                throw new C5265x("mac check in " + mo21737b() + " failed");
            }
            i12 = i13;
        }
        m21749m(false, true);
        return i12;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: d */
    public final int mo21739d(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        int i14;
        byte[] bArr3;
        int i15;
        int i16;
        byte[] bArr4 = bArr;
        int i17 = i12;
        byte[] bArr5 = bArr2;
        if (bArr4 == null) {
            throw new NullPointerException("'in' cannot be null");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("'inOff' cannot be negative");
        }
        if (i17 < 0) {
            throw new IllegalArgumentException("'len' cannot be negative");
        }
        if (i11 > bArr4.length - i17) {
            throw new C5258q("Input buffer too short");
        }
        if (i13 < 0) {
            throw new IllegalArgumentException("'outOff' cannot be negative");
        }
        if (bArr4 == bArr5 && AbstractC1064d.m2633U(i11, i17, i13, mo21740f(i17))) {
            bArr4 = new byte[i17];
            System.arraycopy(bArr5, i11, bArr4, 0, i17);
            i14 = 0;
        } else {
            i14 = i11;
        }
        byte[] bArr6 = bArr4;
        m21746j();
        int i18 = this.f46223k;
        C11594d c11594d = this.f46214b;
        byte[] bArr7 = this.f46218f;
        if (i18 != 3) {
            if (i18 != 7) {
                throw new IllegalStateException();
            }
            int i19 = 0;
            int i21 = 0;
            while (i19 < i17) {
                int i22 = this.f46224l;
                bArr7[i22] = bArr6[i14 + i19];
                int i23 = i22 + 1;
                this.f46224l = i23;
                if (i23 == bArr7.length) {
                    c11594d.mo311e(0, 64, bArr7);
                    m21748l(this.f46218f, 0, 64, bArr5, i13 + i21);
                    System.arraycopy(bArr7, 64, bArr7, 0, 16);
                    this.f46224l = 16;
                    i21 += 64;
                }
                i19++;
                bArr5 = bArr2;
            }
            return i21;
        }
        if (this.f46224l == 0) {
            bArr3 = bArr2;
            i15 = i14;
            i16 = 0;
            break;
        }
        while (true) {
            if (i17 <= 0) {
                bArr3 = bArr2;
                i15 = i14;
                i16 = 0;
                break;
            }
            i17--;
            int i24 = this.f46224l;
            int i25 = i14 + 1;
            bArr7[i24] = bArr6[i14];
            int i26 = i24 + 1;
            this.f46224l = i26;
            if (i26 == 64) {
                bArr3 = bArr2;
                m21748l(bArr7, 0, 64, bArr3, i13);
                c11594d.mo311e(i13, 64, bArr3);
                this.f46224l = 0;
                i16 = 64;
                i15 = i25;
                break;
            }
            i14 = i25;
        }
        while (i17 >= 64) {
            int i27 = i13 + i16;
            m21748l(bArr6, i15, 64, bArr3, i27);
            c11594d.mo311e(i27, 64, bArr3);
            i15 += 64;
            i17 -= 64;
            i16 += 64;
        }
        if (i17 > 0) {
            System.arraycopy(bArr6, i15, bArr7, 0, i17);
            this.f46224l = i17;
        }
        return i16;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: f */
    public final int mo21740f(int i11) {
        int iMax = Math.max(0, i11) + this.f46224l;
        int i12 = this.f46223k;
        if (i12 != 1 && i12 != 2 && i12 != 3) {
            if (i12 != 5 && i12 != 6 && i12 != 7) {
                throw new IllegalStateException();
            }
            iMax = Math.max(0, iMax - 16);
        }
        return iMax - (iMax % 64);
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: g */
    public final int mo21741g(int i11) {
        int iMax = Math.max(0, i11) + this.f46224l;
        int i12 = this.f46223k;
        if (i12 == 1 || i12 == 2 || i12 == 3) {
            return iMax + 16;
        }
        if (i12 == 5 || i12 == 6 || i12 == 7) {
            return Math.max(0, iMax - 16);
        }
        throw new IllegalStateException();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002c A[PHI: r2
      0x002c: PHI (r2v1 int) = (r2v0 int), (r2v3 int) binds: [B:8:0x000e, B:13:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: h */
    public final void mo21742h(int i11, int i12, byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'in' cannot be null");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("'inOff' cannot be negative");
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("'len' cannot be negative");
        }
        if (i11 > bArr.length - i12) {
            throw new C5258q("Input buffer too short");
        }
        int i13 = this.f46223k;
        int i14 = 2;
        if (i13 == 1) {
            this.f46223k = i14;
        } else if (i13 != 2) {
            if (i13 == 4) {
                throw new IllegalStateException(mo21737b().concat(" cannot be reused for encryption"));
            }
            i14 = 6;
            if (i13 == 5) {
                this.f46223k = i14;
            } else if (i13 != 6) {
                throw new IllegalStateException(mo21737b().concat(" needs to be initialized"));
            }
        }
        if (i12 > 0) {
            long j11 = this.f46221i;
            long j12 = i12;
            if (Long.compareUnsigned(j11, (-1) - j12) > 0) {
                throw new IllegalStateException("Limit exceeded");
            }
            this.f46221i = j11 + j12;
            this.f46214b.mo311e(i11, i12, bArr);
        }
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: i */
    public final byte[] mo21743i() {
        return AbstractC1064d.m2647h(this.f46219g);
    }

    /* JADX INFO: renamed from: j */
    public final void m21746j() {
        int i11;
        int i12 = this.f46223k;
        byte[] bArr = f46212m;
        C11594d c11594d = this.f46214b;
        switch (i12) {
            case 1:
            case 2:
                int i13 = ((int) this.f46221i) & 15;
                if (i13 != 0) {
                    c11594d.mo311e(0, 16 - i13, bArr);
                }
                i11 = 3;
                break;
            case 3:
            case 7:
                return;
            case 4:
                throw new IllegalStateException(mo21737b().concat(" cannot be reused for encryption"));
            case 5:
            case 6:
                int i14 = ((int) this.f46221i) & 15;
                if (i14 != 0) {
                    c11594d.mo311e(0, 16 - i14, bArr);
                }
                i11 = 7;
                break;
            default:
                throw new IllegalStateException(mo21737b().concat(" needs to be initialized"));
        }
        this.f46223k = i11;
    }

    /* JADX INFO: renamed from: k */
    public final void m21747k(int i11) {
        int i12 = ((int) this.f46222j) & 15;
        C11594d c11594d = this.f46214b;
        if (i12 != 0) {
            c11594d.mo311e(0, 16 - i12, f46212m);
        }
        byte[] bArr = new byte[16];
        AbstractC1064d.m2631S(this.f46221i, 0, bArr);
        AbstractC1064d.m2631S(this.f46222j, 8, bArr);
        c11594d.mo311e(0, 16, bArr);
        c11594d.mo309c(0, this.f46219g);
        this.f46223k = i11;
    }

    /* JADX INFO: renamed from: l */
    public final void m21748l(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        if (i13 > bArr2.length - i12) {
            throw new C5231c0("Output buffer too short");
        }
        this.f46213a.mo12717d(bArr, i11, i12, bArr2, i13);
        long j11 = this.f46222j;
        long j12 = i12;
        if (Long.compareUnsigned(j11, 274877906880L - j12) > 0) {
            throw new IllegalStateException("Limit exceeded");
        }
        this.f46222j = j11 + j12;
    }

    /* JADX INFO: renamed from: m */
    public final void m21749m(boolean z9, boolean z11) {
        AbstractC1064d.m2646g(this.f46218f);
        if (z9) {
            AbstractC1064d.m2646g(this.f46219g);
        }
        this.f46221i = 0L;
        this.f46222j = 0L;
        this.f46224l = 0;
        switch (this.f46223k) {
            case 1:
            case 5:
                break;
            case 2:
            case 3:
            case 4:
                this.f46223k = 4;
                return;
            case 6:
            case 7:
            case 8:
                this.f46223k = 5;
                break;
            default:
                throw new IllegalStateException(mo21737b().concat(" needs to be initialized"));
        }
        C7730h c7730h = this.f46213a;
        if (z11) {
            c7730h.reset();
        }
        byte[] bArr = new byte[64];
        try {
            c7730h.mo12717d(bArr, 0, 64, bArr, 0);
            this.f46214b.mo307a(new C1388t0(0, 32, bArr));
            Arrays.fill(bArr, (byte) 0);
            byte[] bArr2 = this.f46220h;
            if (bArr2 != null) {
                mo21742h(0, bArr2.length, bArr2);
            }
        } catch (Throwable th2) {
            Arrays.fill(bArr, (byte) 0);
            throw th2;
        }
    }
}
