package y00;

import b50.AbstractC1064d;
import c10.C1344e1;
import h00.AbstractC5251m0;
import h00.InterfaceC5238g;
import o00.C7748q;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: y00.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C12211j extends AbstractC5251m0 {

    /* JADX INFO: renamed from: H */
    public boolean f46246H;

    /* JADX INFO: renamed from: L */
    public boolean f46247L;

    /* JADX INFO: renamed from: M */
    public byte[] f46248M;

    /* JADX INFO: renamed from: Q */
    public final byte[] f46249Q;

    /* JADX INFO: renamed from: X */
    public int f46250X;

    /* JADX INFO: renamed from: b */
    public final int f46251b;

    /* JADX INFO: renamed from: c */
    public int f46252c;

    /* JADX INFO: renamed from: d */
    public final int f46253d;

    /* JADX INFO: renamed from: e */
    public byte[] f46254e;

    /* JADX INFO: renamed from: f */
    public byte[] f46255f;

    /* JADX INFO: renamed from: s */
    public final C7748q f46256s;

    public C12211j(C7748q c7748q, int i11) {
        super(c7748q);
        this.f46247L = false;
        if (i11 < 0 || i11 > 128) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(128, "Parameter bitBlockSize must be in range 0 < bitBlockSize <= "));
        }
        this.f46253d = 16;
        this.f46256s = c7748q;
        int i12 = i11 / 8;
        this.f46251b = i12;
        this.f46249Q = new byte[i12];
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        this.f46246H = z9;
        boolean z11 = interfaceC5238g instanceof C1344e1;
        C7748q c7748q = this.f46256s;
        int i11 = this.f46253d;
        if (z11) {
            C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
            byte[] bArr = c1344e1.f5515a;
            if (bArr.length < i11) {
                throw new IllegalArgumentException("Parameter m must blockSize <= m");
            }
            int length = bArr.length;
            this.f46252c = length;
            this.f46254e = new byte[length];
            this.f46255f = new byte[length];
            byte[] bArrM2647h = AbstractC1064d.m2647h(bArr);
            this.f46255f = bArrM2647h;
            System.arraycopy(bArrM2647h, 0, this.f46254e, 0, bArrM2647h.length);
            InterfaceC5238g interfaceC5238g2 = c1344e1.f5516b;
            if (interfaceC5238g2 != null) {
                c7748q.mo11668a(true, interfaceC5238g2);
            }
        } else {
            int i12 = i11 * 2;
            this.f46252c = i12;
            byte[] bArr2 = new byte[i12];
            this.f46254e = bArr2;
            byte[] bArr3 = new byte[i12];
            this.f46255f = bArr3;
            System.arraycopy(bArr3, 0, bArr2, 0, bArr3.length);
            if (interfaceC5238g != null) {
                c7748q.mo11668a(true, interfaceC5238g);
            }
        }
        this.f46247L = true;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        StringBuilder sb2 = new StringBuilder("GOST3412_2015/CFB");
        this.f46256s.getClass();
        sb2.append(this.f46253d * 8);
        return sb2.toString();
    }

    @Override // h00.AbstractC5251m0
    /* JADX INFO: renamed from: e */
    public final byte mo12718e(byte b9) {
        int i11 = this.f46250X;
        int i12 = this.f46251b;
        if (i11 == 0) {
            byte[] bArrM2658s = AbstractC1064d.m2658s(this.f46253d, this.f46254e);
            byte[] bArr = new byte[bArrM2658s.length];
            this.f46256s.mo11674q(bArrM2658s, bArr, 0, 0);
            this.f46248M = AbstractC1064d.m2658s(i12, bArr);
        }
        byte[] bArr2 = this.f46248M;
        int i13 = this.f46250X;
        byte b11 = (byte) (bArr2[i13] ^ b9);
        int i14 = i13 + 1;
        this.f46250X = i14;
        if (this.f46246H) {
            b9 = b11;
        }
        byte[] bArr3 = this.f46249Q;
        bArr3[i13] = b9;
        if (i14 == i12) {
            this.f46250X = 0;
            byte[] bArr4 = this.f46254e;
            int i15 = this.f46252c - i12;
            byte[] bArr5 = new byte[i15];
            System.arraycopy(bArr4, bArr4.length - i15, bArr5, 0, i15);
            System.arraycopy(bArr5, 0, this.f46254e, 0, i15);
            System.arraycopy(bArr3, 0, this.f46254e, i15, this.f46252c - i15);
        }
        return b11;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return this.f46251b;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        mo12717d(bArr, i11, this.f46251b, bArr2, i12);
        return this.f46251b;
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
        this.f46250X = 0;
        AbstractC1064d.m2646g(this.f46249Q);
        AbstractC1064d.m2646g(this.f46248M);
        if (this.f46247L) {
            byte[] bArr = this.f46255f;
            System.arraycopy(bArr, 0, this.f46254e, 0, bArr.length);
            this.f46256s.getClass();
        }
    }
}
