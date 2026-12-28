package y00;

import h00.C5231c0;
import h00.C5258q;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;

/* JADX INFO: renamed from: y00.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C12223v implements InterfaceC5232d {

    /* JADX INFO: renamed from: a */
    public byte[] f46387a;

    /* JADX INFO: renamed from: b */
    public byte[] f46388b;

    /* JADX INFO: renamed from: c */
    public byte[] f46389c;

    /* JADX INFO: renamed from: d */
    public InterfaceC5232d f46390d;

    /* JADX INFO: renamed from: e */
    public int f46391e;

    /* JADX INFO: renamed from: f */
    public int f46392f;

    /* JADX INFO: renamed from: s */
    public boolean f46393s;

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        this.f46393s = z9;
        reset();
        this.f46390d.mo11668a(true, interfaceC5238g);
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        return this.f46390d.mo11669b() + "/OpenPGPCFB";
    }

    /* JADX INFO: renamed from: c */
    public final byte m21785c(byte b9, int i11) {
        return (byte) (this.f46389c[i11] ^ b9);
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return this.f46390d.mo11673p();
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        int i13 = this.f46392f;
        byte[] bArr3 = this.f46388b;
        InterfaceC5232d interfaceC5232d = this.f46390d;
        byte[] bArr4 = this.f46389c;
        int i14 = 0;
        int i15 = 2;
        if (this.f46393s) {
            if (i11 + i13 > bArr.length) {
                throw new C5258q("input buffer too short");
            }
            if (i12 + i13 > bArr2.length) {
                throw new C5231c0("output buffer too short");
            }
            int i16 = this.f46391e;
            if (i16 > i13) {
                int i17 = i13 - 2;
                byte bM21785c = m21785c(bArr[i11], i17);
                bArr2[i12] = bM21785c;
                bArr3[i17] = bM21785c;
                int i18 = i13 - 1;
                byte bM21785c2 = m21785c(bArr[i11 + 1], i18);
                bArr2[i12 + 1] = bM21785c2;
                bArr3[i18] = bM21785c2;
                interfaceC5232d.mo11674q(bArr3, bArr4, 0, 0);
                while (i15 < i13) {
                    int i19 = i15 - 2;
                    byte bM21785c3 = m21785c(bArr[i11 + i15], i19);
                    bArr2[i12 + i15] = bM21785c3;
                    bArr3[i19] = bM21785c3;
                    i15++;
                }
            } else {
                if (i16 == 0) {
                    interfaceC5232d.mo11674q(bArr3, bArr4, 0, 0);
                    while (i14 < i13) {
                        byte bM21785c4 = m21785c(bArr[i11 + i14], i14);
                        bArr2[i12 + i14] = bM21785c4;
                        bArr3[i14] = bM21785c4;
                        i14++;
                    }
                    this.f46391e += i13;
                    return i13;
                }
                if (i16 == i13) {
                    interfaceC5232d.mo11674q(bArr3, bArr4, 0, 0);
                    bArr2[i12] = m21785c(bArr[i11], 0);
                    bArr2[i12 + 1] = m21785c(bArr[i11 + 1], 1);
                    int i21 = i13 - 2;
                    System.arraycopy(bArr3, 2, bArr3, 0, i21);
                    System.arraycopy(bArr2, i12, bArr3, i21, 2);
                    interfaceC5232d.mo11674q(bArr3, bArr4, 0, 0);
                    while (i15 < i13) {
                        int i22 = i15 - 2;
                        byte bM21785c5 = m21785c(bArr[i11 + i15], i22);
                        bArr2[i12 + i15] = bM21785c5;
                        bArr3[i22] = bM21785c5;
                        i15++;
                    }
                    this.f46391e += i13;
                }
            }
            return i13;
        }
        if (i11 + i13 > bArr.length) {
            throw new C5258q("input buffer too short");
        }
        if (i12 + i13 > bArr2.length) {
            throw new C5231c0("output buffer too short");
        }
        int i23 = this.f46391e;
        if (i23 > i13) {
            byte b9 = bArr[i11];
            int i24 = i13 - 2;
            bArr3[i24] = b9;
            bArr2[i12] = m21785c(b9, i24);
            byte b11 = bArr[i11 + 1];
            int i25 = i13 - 1;
            bArr3[i25] = b11;
            bArr2[i12 + 1] = m21785c(b11, i25);
            interfaceC5232d.mo11674q(bArr3, bArr4, 0, 0);
            while (i15 < i13) {
                byte b12 = bArr[i11 + i15];
                int i26 = i15 - 2;
                bArr3[i26] = b12;
                bArr2[i12 + i15] = m21785c(b12, i26);
                i15++;
            }
        } else {
            if (i23 == 0) {
                interfaceC5232d.mo11674q(bArr3, bArr4, 0, 0);
                while (i14 < i13) {
                    int i27 = i11 + i14;
                    bArr3[i14] = bArr[i27];
                    bArr2[i12 + i14] = m21785c(bArr[i27], i14);
                    i14++;
                }
                this.f46391e += i13;
                return i13;
            }
            if (i23 == i13) {
                interfaceC5232d.mo11674q(bArr3, bArr4, 0, 0);
                byte b13 = bArr[i11];
                byte b14 = bArr[i11 + 1];
                bArr2[i12] = m21785c(b13, 0);
                bArr2[i12 + 1] = m21785c(b14, 1);
                int i28 = i13 - 2;
                System.arraycopy(bArr3, 2, bArr3, 0, i28);
                bArr3[i28] = b13;
                bArr3[i13 - 1] = b14;
                interfaceC5232d.mo11674q(bArr3, bArr4, 0, 0);
                while (i15 < i13) {
                    byte b15 = bArr[i11 + i15];
                    int i29 = i15 - 2;
                    bArr3[i29] = b15;
                    bArr2[i12 + i15] = m21785c(b15, i29);
                    i15++;
                }
                this.f46391e += i13;
            }
        }
        return i13;
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
        this.f46391e = 0;
        byte[] bArr = this.f46387a;
        byte[] bArr2 = this.f46388b;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.f46390d.reset();
    }
}
