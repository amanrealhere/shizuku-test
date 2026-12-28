package y00;

import b50.AbstractC1064d;
import c10.C1344e1;
import h00.AbstractC5251m0;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import o00.C7748q;

/* JADX INFO: renamed from: y00.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C12212k extends AbstractC5251m0 {

    /* JADX INFO: renamed from: H */
    public C7748q f46257H;

    /* JADX INFO: renamed from: L */
    public int f46258L;

    /* JADX INFO: renamed from: M */
    public boolean f46259M;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f46260b = 1;

    /* JADX INFO: renamed from: c */
    public int f46261c;

    /* JADX INFO: renamed from: d */
    public int f46262d;

    /* JADX INFO: renamed from: e */
    public byte[] f46263e;

    /* JADX INFO: renamed from: f */
    public byte[] f46264f;

    /* JADX INFO: renamed from: s */
    public byte[] f46265s;

    public /* synthetic */ C12212k(InterfaceC5232d interfaceC5232d) {
        super(interfaceC5232d);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004c A[PHI: r8
      0x004c: PHI (r8v2 h00.g) = (r8v0 h00.g), (r8v4 h00.g) binds: [B:14:0x004a, B:9:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        switch (this.f46260b) {
            case 0:
                int i11 = this.f46261c;
                C7748q c7748q = this.f46257H;
                int i12 = this.f46262d;
                if (interfaceC5238g instanceof C1344e1) {
                    C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
                    this.f46264f = new byte[i12 / 2];
                    this.f46263e = new byte[i12];
                    this.f46265s = new byte[i11];
                    byte[] bArrM2647h = AbstractC1064d.m2647h(c1344e1.f5515a);
                    this.f46264f = bArrM2647h;
                    if (bArrM2647h.length != i12 / 2) {
                        throw new IllegalArgumentException("Parameter IV length must be == blockSize/2");
                    }
                    System.arraycopy(bArrM2647h, 0, this.f46263e, 0, bArrM2647h.length);
                    for (int length = this.f46264f.length; length < i12; length++) {
                        this.f46263e[length] = 0;
                    }
                    InterfaceC5238g interfaceC5238g2 = c1344e1.f5516b;
                    if (interfaceC5238g2 != null) {
                        c7748q.mo11668a(true, interfaceC5238g2);
                    }
                } else {
                    this.f46264f = new byte[i12 / 2];
                    this.f46263e = new byte[i12];
                    this.f46265s = new byte[i11];
                    if (interfaceC5238g != null) {
                        c7748q.mo11668a(true, interfaceC5238g);
                    }
                }
                this.f46259M = true;
                return;
            default:
                C7748q c7748q2 = this.f46257H;
                int i13 = this.f46262d;
                if (interfaceC5238g instanceof C1344e1) {
                    C1344e1 c1344e2 = (C1344e1) interfaceC5238g;
                    byte[] bArr = c1344e2.f5515a;
                    if (bArr.length < i13) {
                        throw new IllegalArgumentException("Parameter m must blockSize <= m");
                    }
                    int length2 = bArr.length;
                    this.f46261c = length2;
                    this.f46263e = new byte[length2];
                    this.f46264f = new byte[length2];
                    byte[] bArrM2647h2 = AbstractC1064d.m2647h(bArr);
                    this.f46264f = bArrM2647h2;
                    System.arraycopy(bArrM2647h2, 0, this.f46263e, 0, bArrM2647h2.length);
                    interfaceC5238g = c1344e2.f5516b;
                    if (interfaceC5238g != null) {
                        c7748q2.mo11668a(true, interfaceC5238g);
                    }
                } else {
                    int i14 = i13 * 2;
                    this.f46261c = i14;
                    byte[] bArr2 = new byte[i14];
                    this.f46263e = bArr2;
                    byte[] bArr3 = new byte[i14];
                    this.f46264f = bArr3;
                    System.arraycopy(bArr3, 0, bArr2, 0, bArr3.length);
                    if (interfaceC5238g != null) {
                        c7748q2.mo11668a(true, interfaceC5238g);
                    }
                }
                this.f46259M = true;
                return;
        }
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        switch (this.f46260b) {
            case 0:
                this.f46257H.getClass();
                return "GOST3412_2015/GCTR";
            default:
                this.f46257H.getClass();
                return "GOST3412_2015/OFB";
        }
    }

    @Override // h00.AbstractC5251m0
    /* JADX INFO: renamed from: e */
    public final byte mo12718e(byte b9) {
        switch (this.f46260b) {
            case 0:
                int i11 = this.f46261c;
                if (this.f46258L == 0) {
                    byte[] bArr = this.f46263e;
                    byte[] bArr2 = new byte[bArr.length];
                    this.f46257H.mo11674q(bArr, bArr2, 0, 0);
                    this.f46265s = AbstractC1064d.m2658s(i11, bArr2);
                }
                byte[] bArr3 = this.f46265s;
                int i12 = this.f46258L;
                byte b11 = (byte) (b9 ^ bArr3[i12]);
                int i13 = i12 + 1;
                this.f46258L = i13;
                if (i13 == i11) {
                    this.f46258L = 0;
                    int length = this.f46263e.length - 1;
                    do {
                        byte[] bArr4 = this.f46263e;
                        byte b12 = (byte) (bArr4[length] + 1);
                        bArr4[length] = b12;
                        if (b12 == 0) {
                            length--;
                        }
                    } while (length != this.f46264f.length - 1);
                    throw new IllegalStateException("attempt to process too many blocks");
                }
                return b11;
            default:
                int i14 = this.f46262d;
                byte[] bArr5 = this.f46265s;
                if (this.f46258L == 0) {
                    this.f46257H.mo11674q(AbstractC1064d.m2658s(i14, this.f46263e), bArr5, 0, 0);
                }
                int i15 = this.f46258L;
                byte b13 = (byte) (b9 ^ bArr5[i15]);
                int i16 = i15 + 1;
                this.f46258L = i16;
                if (i16 == i14) {
                    this.f46258L = 0;
                    byte[] bArr6 = this.f46263e;
                    int i17 = this.f46261c - i14;
                    byte[] bArr7 = new byte[i17];
                    System.arraycopy(bArr6, bArr6.length - i17, bArr7, 0, i17);
                    System.arraycopy(bArr7, 0, this.f46263e, 0, i17);
                    System.arraycopy(bArr5, 0, this.f46263e, i17, this.f46261c - i17);
                }
                return b13;
        }
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        switch (this.f46260b) {
            case 0:
                return this.f46261c;
            default:
                return this.f46262d;
        }
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        switch (this.f46260b) {
            case 0:
                mo12717d(bArr, i11, this.f46261c, bArr2, i12);
                return this.f46261c;
            default:
                mo12717d(bArr, i11, this.f46262d, bArr2, i12);
                return this.f46262d;
        }
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
        switch (this.f46260b) {
            case 0:
                if (this.f46259M) {
                    byte[] bArr = this.f46264f;
                    System.arraycopy(bArr, 0, this.f46263e, 0, bArr.length);
                    for (int length = this.f46264f.length; length < this.f46262d; length++) {
                        this.f46263e[length] = 0;
                    }
                    this.f46258L = 0;
                    this.f46257H.getClass();
                }
                break;
            default:
                if (this.f46259M) {
                    byte[] bArr2 = this.f46264f;
                    System.arraycopy(bArr2, 0, this.f46263e, 0, bArr2.length);
                    AbstractC1064d.m2646g(this.f46265s);
                    this.f46258L = 0;
                    this.f46257H.getClass();
                }
                break;
        }
    }

    public C12212k(C7748q c7748q) {
        super(c7748q);
        this.f46258L = 0;
        this.f46257H = c7748q;
        this.f46262d = 16;
        this.f46261c = 16;
        this.f46263e = new byte[16];
    }
}
