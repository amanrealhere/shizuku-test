package y00;

import b50.AbstractC1064d;
import c10.C1344e1;
import h00.AbstractC5251m0;
import h00.C5231c0;
import h00.C5258q;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.util.Arrays;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: y00.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C12222u extends AbstractC5251m0 {

    /* JADX INFO: renamed from: H */
    public int f46380H;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f46381b = 1;

    /* JADX INFO: renamed from: c */
    public final InterfaceC5232d f46382c;

    /* JADX INFO: renamed from: d */
    public int f46383d;

    /* JADX INFO: renamed from: e */
    public byte[] f46384e;

    /* JADX INFO: renamed from: f */
    public final byte[] f46385f;

    /* JADX INFO: renamed from: s */
    public final byte[] f46386s;

    public C12222u(InterfaceC5232d interfaceC5232d) {
        super(interfaceC5232d);
        this.f46382c = interfaceC5232d;
        int iMo11673p = interfaceC5232d.mo11673p();
        this.f46383d = iMo11673p;
        this.f46384e = new byte[iMo11673p];
        this.f46385f = new byte[iMo11673p];
        this.f46386s = new byte[iMo11673p];
        this.f46380H = 0;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        switch (this.f46381b) {
            case 0:
                byte[] bArr = this.f46384e;
                boolean z11 = interfaceC5238g instanceof C1344e1;
                InterfaceC5232d interfaceC5232d = this.f46382c;
                if (!z11) {
                    reset();
                    if (interfaceC5238g != null) {
                        interfaceC5232d.mo11668a(true, interfaceC5238g);
                        return;
                    }
                    return;
                }
                C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
                byte[] bArr2 = c1344e1.f5515a;
                if (bArr2.length < bArr.length) {
                    System.arraycopy(bArr2, 0, bArr, bArr.length - bArr2.length, bArr2.length);
                    for (int i11 = 0; i11 < bArr.length - bArr2.length; i11++) {
                        bArr[i11] = 0;
                    }
                } else {
                    System.arraycopy(bArr2, 0, bArr, 0, bArr.length);
                }
                reset();
                InterfaceC5238g interfaceC5238g2 = c1344e1.f5516b;
                if (interfaceC5238g2 != null) {
                    interfaceC5232d.mo11668a(true, interfaceC5238g2);
                    return;
                }
                return;
            default:
                int i12 = this.f46383d;
                if (!(interfaceC5238g instanceof C1344e1)) {
                    throw new IllegalArgumentException("CTR/SIC mode requires ParametersWithIV");
                }
                C1344e1 c1344e2 = (C1344e1) interfaceC5238g;
                byte[] bArrM2647h = AbstractC1064d.m2647h(c1344e2.f5515a);
                this.f46384e = bArrM2647h;
                if (i12 < bArrM2647h.length) {
                    throw new IllegalArgumentException(AbstractC8471a.m17546g(i12, "CTR/SIC mode requires IV no greater than: ", " bytes."));
                }
                int i13 = 8 > i12 / 2 ? i12 / 2 : 8;
                if (i12 - bArrM2647h.length > i13) {
                    throw new IllegalArgumentException("CTR/SIC mode requires IV of at least: " + (i12 - i13) + " bytes.");
                }
                InterfaceC5238g interfaceC5238g3 = c1344e2.f5516b;
                if (interfaceC5238g3 != null) {
                    this.f46382c.mo11668a(true, interfaceC5238g3);
                }
                reset();
                return;
        }
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        switch (this.f46381b) {
            case 0:
                return this.f46382c.mo11669b() + "/OFB" + (this.f46380H * 8);
            default:
                return this.f46382c.mo11669b() + "/SIC";
        }
    }

    @Override // h00.AbstractC5251m0, h00.InterfaceC5253n0
    /* JADX INFO: renamed from: d */
    public int mo12717d(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        byte b9;
        switch (this.f46381b) {
            case 1:
                if (i11 + i12 > bArr.length) {
                    throw new C5258q("input buffer too small");
                }
                if (i13 + i12 > bArr2.length) {
                    throw new C5231c0("output buffer too short");
                }
                for (int i14 = 0; i14 < i12; i14++) {
                    int i15 = this.f46380H;
                    byte[] bArr3 = this.f46385f;
                    byte[] bArr4 = this.f46386s;
                    if (i15 == 0) {
                        m21783f();
                        this.f46382c.mo11674q(bArr3, bArr4, 0, 0);
                        byte b11 = bArr[i11 + i14];
                        int i16 = this.f46380H;
                        this.f46380H = i16 + 1;
                        b9 = (byte) (b11 ^ bArr4[i16]);
                    } else {
                        byte b12 = bArr[i11 + i14];
                        int i17 = i15 + 1;
                        this.f46380H = i17;
                        b9 = (byte) (bArr4[i15] ^ b12);
                        if (i17 == bArr3.length) {
                            this.f46380H = 0;
                            m21784g();
                        }
                    }
                    bArr2[i13 + i14] = b9;
                }
                return i12;
            default:
                super.mo12717d(bArr, i11, i12, bArr2, i13);
                return i12;
        }
    }

    @Override // h00.AbstractC5251m0
    /* JADX INFO: renamed from: e */
    public final byte mo12718e(byte b9) {
        switch (this.f46381b) {
            case 0:
                int i11 = this.f46380H;
                int i12 = this.f46383d;
                byte[] bArr = this.f46386s;
                byte[] bArr2 = this.f46385f;
                if (i12 == 0) {
                    this.f46382c.mo11674q(bArr2, bArr, 0, 0);
                }
                int i13 = this.f46383d;
                int i14 = i13 + 1;
                this.f46383d = i14;
                byte b11 = (byte) (b9 ^ bArr[i13]);
                if (i14 == i11) {
                    this.f46383d = 0;
                    System.arraycopy(bArr2, i11, bArr2, 0, bArr2.length - i11);
                    System.arraycopy(bArr, 0, bArr2, bArr2.length - i11, i11);
                }
                return b11;
            default:
                int i15 = this.f46380H;
                byte[] bArr3 = this.f46385f;
                byte[] bArr4 = this.f46386s;
                if (i15 == 0) {
                    m21783f();
                    this.f46382c.mo11674q(bArr3, bArr4, 0, 0);
                    int i16 = this.f46380H;
                    this.f46380H = i16 + 1;
                    return (byte) (bArr4[i16] ^ b9);
                }
                int i17 = i15 + 1;
                this.f46380H = i17;
                byte b12 = (byte) (b9 ^ bArr4[i15]);
                if (i17 == bArr3.length) {
                    this.f46380H = 0;
                    m21784g();
                }
                return b12;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m21783f() {
        byte[] bArr = this.f46384e;
        if (bArr.length < this.f46383d) {
            if (this.f46385f[bArr.length - 1] != bArr[bArr.length - 1]) {
                throw new IllegalStateException("Counter in CTR/SIC mode out of range.");
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m21784g() {
        byte b9;
        byte[] bArr = this.f46385f;
        int length = bArr.length;
        do {
            length--;
            if (length < 0) {
                return;
            }
            b9 = (byte) (bArr[length] + 1);
            bArr[length] = b9;
        } while (b9 == 0);
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        switch (this.f46381b) {
            case 0:
                return this.f46380H;
            default:
                return this.f46382c.mo11673p();
        }
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        switch (this.f46381b) {
            case 0:
                mo12717d(bArr, i11, this.f46380H, bArr2, i12);
                return this.f46380H;
            default:
                int i13 = this.f46383d;
                if (this.f46380H != 0) {
                    mo12717d(bArr, i11, this.f46383d, bArr2, i12);
                } else {
                    if (i11 + i13 > bArr.length) {
                        throw new C5258q("input buffer too small");
                    }
                    if (i12 + i13 > bArr2.length) {
                        throw new C5231c0("output buffer too short");
                    }
                    InterfaceC5232d interfaceC5232d = this.f46382c;
                    byte[] bArr3 = this.f46385f;
                    byte[] bArr4 = this.f46386s;
                    interfaceC5232d.mo11674q(bArr3, bArr4, 0, 0);
                    for (int i14 = 0; i14 < i13; i14++) {
                        bArr2[i12 + i14] = (byte) (bArr[i11 + i14] ^ bArr4[i14]);
                    }
                    m21784g();
                }
                return i13;
        }
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
        switch (this.f46381b) {
            case 0:
                byte[] bArr = this.f46384e;
                System.arraycopy(bArr, 0, this.f46385f, 0, bArr.length);
                this.f46383d = 0;
                this.f46382c.reset();
                break;
            default:
                byte[] bArr2 = this.f46385f;
                Arrays.fill(bArr2, (byte) 0);
                byte[] bArr3 = this.f46384e;
                System.arraycopy(bArr3, 0, bArr2, 0, bArr3.length);
                this.f46382c.reset();
                this.f46380H = 0;
                break;
        }
    }

    public C12222u(InterfaceC5232d interfaceC5232d, int i11) {
        super(interfaceC5232d);
        if (i11 > interfaceC5232d.mo11673p() * 8 || i11 < 8 || i11 % 8 != 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "0FB", " not supported"));
        }
        this.f46382c = interfaceC5232d;
        this.f46380H = i11 / 8;
        this.f46384e = new byte[interfaceC5232d.mo11673p()];
        this.f46385f = new byte[interfaceC5232d.mo11673p()];
        this.f46386s = new byte[interfaceC5232d.mo11673p()];
    }
}
