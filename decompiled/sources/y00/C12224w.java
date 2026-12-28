package y00;

import c10.C1344e1;
import h00.C5231c0;
import h00.C5258q;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;

/* JADX INFO: renamed from: y00.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C12224w implements InterfaceC5232d {

    /* JADX INFO: renamed from: H */
    public boolean f46394H;

    /* JADX INFO: renamed from: L */
    public boolean f46395L;

    /* JADX INFO: renamed from: a */
    public byte[] f46396a;

    /* JADX INFO: renamed from: b */
    public byte[] f46397b;

    /* JADX INFO: renamed from: c */
    public byte[] f46398c;

    /* JADX INFO: renamed from: d */
    public byte[] f46399d;

    /* JADX INFO: renamed from: e */
    public InterfaceC5232d f46400e;

    /* JADX INFO: renamed from: f */
    public int f46401f;

    /* JADX INFO: renamed from: s */
    public int f46402s;

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        InterfaceC5232d interfaceC5232d = this.f46400e;
        byte[] bArr = this.f46396a;
        this.f46394H = z9;
        if (!(interfaceC5238g instanceof C1344e1)) {
            reset();
            interfaceC5232d.mo11668a(true, interfaceC5238g);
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
        interfaceC5232d.mo11668a(true, c1344e1.f5516b);
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        StringBuilder sb2;
        String str;
        InterfaceC5232d interfaceC5232d = this.f46400e;
        if (this.f46395L) {
            sb2 = new StringBuilder();
            sb2.append(interfaceC5232d.mo11669b());
            str = "/PGPCFBwithIV";
        } else {
            sb2 = new StringBuilder();
            sb2.append(interfaceC5232d.mo11669b());
            str = "/PGPCFB";
        }
        sb2.append(str);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public final byte m21786c(byte b9, int i11) {
        return (byte) (this.f46398c[i11] ^ b9);
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return this.f46400e.mo11673p();
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        int i13 = this.f46402s;
        byte[] bArr3 = this.f46397b;
        InterfaceC5232d interfaceC5232d = this.f46400e;
        byte[] bArr4 = this.f46398c;
        int i14 = 0;
        if (!this.f46395L) {
            if (this.f46394H) {
                if (i11 + i13 > bArr.length) {
                    throw new C5258q("input buffer too short");
                }
                if (i12 + i13 > bArr2.length) {
                    throw new C5231c0("output buffer too short");
                }
                interfaceC5232d.mo11674q(bArr3, bArr4, 0, 0);
                for (int i15 = 0; i15 < i13; i15++) {
                    bArr2[i12 + i15] = m21786c(bArr[i11 + i15], i15);
                }
                while (i14 < i13) {
                    bArr3[i14] = bArr2[i12 + i14];
                    i14++;
                }
                return i13;
            }
            if (i11 + i13 > bArr.length) {
                throw new C5258q("input buffer too short");
            }
            if (i12 + i13 > bArr2.length) {
                throw new C5231c0("output buffer too short");
            }
            interfaceC5232d.mo11674q(bArr3, bArr4, 0, 0);
            for (int i16 = 0; i16 < i13; i16++) {
                bArr2[i12 + i16] = m21786c(bArr[i11 + i16], i16);
            }
            while (i14 < i13) {
                bArr3[i14] = bArr[i11 + i14];
                i14++;
            }
            return i13;
        }
        if (this.f46394H) {
            byte[] bArr5 = this.f46396a;
            if (i11 + i13 > bArr.length) {
                throw new C5258q("input buffer too short");
            }
            int i17 = this.f46401f;
            if (i17 != 0) {
                if (i17 < i13 + 2) {
                    return i13;
                }
                if (i12 + i13 > bArr2.length) {
                    throw new C5231c0("output buffer too short");
                }
                interfaceC5232d.mo11674q(bArr3, bArr4, 0, 0);
                for (int i18 = 0; i18 < i13; i18++) {
                    bArr2[i12 + i18] = m21786c(bArr[i11 + i18], i18);
                }
                System.arraycopy(bArr2, i12, bArr3, 0, i13);
                return i13;
            }
            int i19 = i13 * 2;
            if (i19 + i12 + 2 > bArr2.length) {
                throw new C5231c0("output buffer too short");
            }
            interfaceC5232d.mo11674q(bArr3, bArr4, 0, 0);
            for (int i21 = 0; i21 < i13; i21++) {
                bArr2[i12 + i21] = m21786c(bArr5[i21], i21);
            }
            System.arraycopy(bArr2, i12, bArr3, 0, i13);
            interfaceC5232d.mo11674q(bArr3, bArr4, 0, 0);
            int i22 = i12 + i13;
            bArr2[i22] = m21786c(bArr5[i13 - 2], 0);
            bArr2[i22 + 1] = m21786c(bArr5[i13 - 1], 1);
            System.arraycopy(bArr2, i12 + 2, bArr3, 0, i13);
            interfaceC5232d.mo11674q(bArr3, bArr4, 0, 0);
            for (int i23 = 0; i23 < i13; i23++) {
                bArr2[i22 + 2 + i23] = m21786c(bArr[i11 + i23], i23);
            }
            System.arraycopy(bArr2, i22 + 2, bArr3, 0, i13);
            int i24 = i19 + 2;
            this.f46401f += i24;
            return i24;
        }
        byte[] bArr6 = this.f46399d;
        if (i11 + i13 > bArr.length) {
            throw new C5258q("input buffer too short");
        }
        if (i12 + i13 > bArr2.length) {
            throw new C5231c0("output buffer too short");
        }
        int i25 = this.f46401f;
        if (i25 == 0) {
            for (int i26 = 0; i26 < i13; i26++) {
                bArr3[i26] = bArr[i11 + i26];
            }
            interfaceC5232d.mo11674q(bArr3, bArr4, 0, 0);
            this.f46401f += i13;
            return 0;
        }
        if (i25 == i13) {
            System.arraycopy(bArr, i11, bArr6, 0, i13);
            int i27 = i13 - 2;
            System.arraycopy(bArr3, 2, bArr3, 0, i27);
            bArr3[i27] = bArr6[0];
            bArr3[i13 - 1] = bArr6[1];
            interfaceC5232d.mo11674q(bArr3, bArr4, 0, 0);
            for (int i28 = 0; i28 < i27; i28++) {
                bArr2[i12 + i28] = m21786c(bArr6[i28 + 2], i28);
            }
            System.arraycopy(bArr6, 2, bArr3, 0, i27);
            this.f46401f += 2;
            return i27;
        }
        if (i25 >= i13 + 2) {
            System.arraycopy(bArr, i11, bArr6, 0, i13);
            int i29 = i13 - 2;
            bArr2[i12] = m21786c(bArr6[0], i29);
            bArr2[i12 + 1] = m21786c(bArr6[1], i13 - 1);
            System.arraycopy(bArr6, 0, bArr3, i29, 2);
            interfaceC5232d.mo11674q(bArr3, bArr4, 0, 0);
            for (int i31 = 0; i31 < i29; i31++) {
                bArr2[i12 + i31 + 2] = m21786c(bArr6[i31 + 2], i31);
            }
            System.arraycopy(bArr6, 2, bArr3, 0, i29);
        }
        return i13;
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
        this.f46401f = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f46397b;
            if (i11 == bArr.length) {
                this.f46400e.reset();
                return;
            }
            if (this.f46395L) {
                bArr[i11] = 0;
            } else {
                bArr[i11] = this.f46396a[i11];
            }
            i11++;
        }
    }
}
