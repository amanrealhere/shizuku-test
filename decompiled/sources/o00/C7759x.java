package o00;

import b50.AbstractC1064d;
import c10.C1344e1;
import c10.C1347f1;
import c10.C1388t0;
import h00.AbstractC5254o;
import h00.C5231c0;
import h00.C5248l;
import h00.C5258q;
import h00.C5265x;
import h00.EnumC5244j;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import h00.InterfaceC5255o0;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: o00.x */
/* JADX INFO: loaded from: classes2.dex */
public class C7759x implements InterfaceC5255o0, InterfaceC5232d {

    /* JADX INFO: renamed from: s */
    public static final byte[] f32493s = {-90, -90, -90, -90, -90, -90, -90, -90};

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32494a;

    /* JADX INFO: renamed from: b */
    public boolean f32495b;

    /* JADX INFO: renamed from: c */
    public boolean f32496c;

    /* JADX INFO: renamed from: d */
    public Object f32497d;

    /* JADX INFO: renamed from: e */
    public Object f32498e;

    /* JADX INFO: renamed from: f */
    public Object f32499f;

    /* JADX INFO: renamed from: d */
    public static int m16442d(int i11, byte[] bArr) {
        int i12 = ((bArr[i11 + 1] & 255) << 16) | (bArr[i11] << 24);
        return (bArr[i11 + 3] & 255) | i12 | ((bArr[i11 + 2] & 255) << 8);
    }

    /* JADX INFO: renamed from: e */
    public static void m16443e(int i11, int i12, byte[] bArr) {
        bArr[i12] = (byte) (i11 >>> 24);
        bArr[i12 + 1] = (byte) (i11 >>> 16);
        bArr[i12 + 2] = (byte) (i11 >>> 8);
        bArr[i12 + 3] = (byte) i11;
    }

    @Override // h00.InterfaceC5255o0
    /* JADX INFO: renamed from: a */
    public final void mo12725a(boolean z9, InterfaceC5238g interfaceC5238g) {
        switch (this.f32494a) {
            case 0:
                byte[] bArr = (byte[]) this.f32498e;
                this.f32496c = z9;
                if (interfaceC5238g instanceof C1347f1) {
                    interfaceC5238g = ((C1347f1) interfaceC5238g).f5522b;
                }
                if (interfaceC5238g instanceof C1388t0) {
                    this.f32499f = (C1388t0) interfaceC5238g;
                    System.arraycopy(f32493s, 0, bArr, 0, 8);
                    return;
                }
                if (!(interfaceC5238g instanceof C1344e1)) {
                    throw new IllegalArgumentException("invalid parameter passed to " + ((InterfaceC5232d) this.f32497d).mo11669b() + " init - " + interfaceC5238g.getClass().getName());
                }
                C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
                byte[] bArr2 = c1344e1.f5515a;
                if (bArr2.length != 8) {
                    throw new IllegalArgumentException("IV not equal to 8");
                }
                this.f32499f = (C1388t0) c1344e1.f5516b;
                System.arraycopy(bArr2, 0, bArr, 0, 8);
                return;
            default:
                if (!(interfaceC5238g instanceof C1388t0)) {
                    throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "invalid parameter passed to TEA init - "));
                }
                this.f32496c = z9;
                this.f32495b = true;
                byte[] bArr3 = ((C1388t0) interfaceC5238g).f5653a;
                int[] iArr = (int[]) this.f32497d;
                if (bArr3.length != 16) {
                    throw new IllegalArgumentException("Key size must be 128 bits.");
                }
                int i11 = 0;
                int i12 = 0;
                while (i11 < 4) {
                    iArr[i11] = m16442d(i12, bArr3);
                    i11++;
                    i12 += 4;
                }
                int i13 = 0;
                for (int i14 = 0; i14 < 32; i14++) {
                    ((int[]) this.f32498e)[i14] = iArr[i13 & 3] + i13;
                    i13 -= 1640531527;
                    ((int[]) this.f32499f)[i14] = iArr[(i13 >>> 11) & 3] + i13;
                }
                if (interfaceC5238g instanceof EnumC5244j) {
                    throw new IllegalArgumentException("params should not be CryptoServicePurpose");
                }
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                return;
        }
    }

    @Override // h00.InterfaceC5255o0
    /* JADX INFO: renamed from: b */
    public final String mo12726b() {
        switch (this.f32494a) {
            case 0:
                return ((InterfaceC5232d) this.f32497d).mo11669b();
            default:
                return "XTEA";
        }
    }

    @Override // h00.InterfaceC5255o0
    /* JADX INFO: renamed from: c */
    public byte[] mo12727c(int i11, byte[] bArr) {
        InterfaceC5232d interfaceC5232d = (InterfaceC5232d) this.f32497d;
        byte[] bArr2 = (byte[]) this.f32498e;
        if (!this.f32496c) {
            throw new IllegalStateException("not set for wrapping");
        }
        if (i11 < 8) {
            throw new C5258q("wrap data must be at least 8 bytes");
        }
        int i12 = i11 / 8;
        if (i12 * 8 != i11) {
            throw new C5258q("wrap data must be a multiple of 8 bytes");
        }
        interfaceC5232d.mo11668a(this.f32495b, (C1388t0) this.f32499f);
        byte[] bArr3 = new byte[bArr2.length + i11];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, 0, bArr3, bArr2.length, i11);
        if (i12 == 1) {
            interfaceC5232d.mo11674q(bArr3, bArr3, 0, 0);
            return bArr3;
        }
        byte[] bArr4 = new byte[bArr2.length + 8];
        for (int i13 = 0; i13 != 6; i13++) {
            for (int i14 = 1; i14 <= i12; i14++) {
                System.arraycopy(bArr3, 0, bArr4, 0, bArr2.length);
                int i15 = i14 * 8;
                System.arraycopy(bArr3, i15, bArr4, bArr2.length, 8);
                interfaceC5232d.mo11674q(bArr4, bArr4, 0, 0);
                int i16 = (i12 * i13) + i14;
                int i17 = 1;
                while (i16 != 0) {
                    int length = bArr2.length - i17;
                    bArr4[length] = (byte) (((byte) i16) ^ bArr4[length]);
                    i16 >>>= 8;
                    i17++;
                }
                System.arraycopy(bArr4, 0, bArr3, 0, 8);
                System.arraycopy(bArr4, 8, bArr3, i15, 8);
            }
        }
        return bArr3;
    }

    @Override // h00.InterfaceC5255o0
    /* JADX INFO: renamed from: g */
    public byte[] mo12728g(int i11, int i12, byte[] bArr) throws C5265x {
        int i13;
        InterfaceC5232d interfaceC5232d = (InterfaceC5232d) this.f32497d;
        byte[] bArr2 = (byte[]) this.f32498e;
        if (this.f32496c) {
            throw new IllegalStateException("not set for unwrapping");
        }
        if (i12 < 16) {
            throw new C5265x("unwrap data too short");
        }
        int i14 = i12 / 8;
        if (i14 * 8 != i12) {
            throw new C5265x("unwrap data must be a multiple of 8 bytes");
        }
        int i15 = 1;
        interfaceC5232d.mo11668a(!this.f32495b, (C1388t0) this.f32499f);
        byte[] bArr3 = new byte[i12 - bArr2.length];
        byte[] bArr4 = new byte[bArr2.length];
        int i16 = 8;
        byte[] bArr5 = new byte[bArr2.length + 8];
        int i17 = i14 - 1;
        if (i17 == 1) {
            interfaceC5232d.mo11674q(bArr, bArr5, i11, 0);
            System.arraycopy(bArr5, 0, bArr4, 0, bArr2.length);
            System.arraycopy(bArr5, bArr2.length, bArr3, 0, 8);
        } else {
            System.arraycopy(bArr, i11, bArr4, 0, bArr2.length);
            System.arraycopy(bArr, bArr2.length + i11, bArr3, 0, i12 - bArr2.length);
            int i18 = 5;
            while (i18 >= 0) {
                int i19 = i17;
                while (i19 >= i15) {
                    System.arraycopy(bArr4, 0, bArr5, 0, bArr2.length);
                    int i21 = (i19 - 1) * i16;
                    System.arraycopy(bArr3, i21, bArr5, bArr2.length, i16);
                    int i22 = (i17 * i18) + i19;
                    int i23 = i15;
                    while (true) {
                        i13 = i15;
                        if (i22 != 0) {
                            int length = bArr2.length - i23;
                            bArr5[length] = (byte) (bArr5[length] ^ ((byte) i22));
                            i22 >>>= 8;
                            i23++;
                            i15 = i13;
                        }
                    }
                    interfaceC5232d.mo11674q(bArr5, bArr5, 0, 0);
                    System.arraycopy(bArr5, 0, bArr4, 0, 8);
                    System.arraycopy(bArr5, 8, bArr3, i21, 8);
                    i19--;
                    i15 = i13;
                    i16 = 8;
                }
                i18--;
                i16 = 8;
            }
        }
        if (i17 != i15) {
            if (!AbstractC1064d.m2657r(bArr4, bArr2)) {
                throw new C5265x("checksum failed");
            }
        } else if (!AbstractC1064d.m2657r(bArr4, bArr2)) {
            System.arraycopy(bArr, i11, bArr4, 0, bArr2.length);
            System.arraycopy(bArr, i11 + bArr2.length, bArr3, 0, i12 - bArr2.length);
            for (int i24 = 5; i24 >= 0; i24--) {
                System.arraycopy(bArr4, 0, bArr5, 0, bArr2.length);
                System.arraycopy(bArr3, 0, bArr5, bArr2.length, 8);
                int i25 = (i17 * i24) + 1;
                int i26 = 1;
                while (i25 != 0) {
                    int length2 = bArr2.length - i26;
                    bArr5[length2] = (byte) (((byte) i25) ^ bArr5[length2]);
                    i25 >>>= 8;
                    i26++;
                }
                interfaceC5232d.mo11674q(bArr5, bArr5, 0, 0);
                System.arraycopy(bArr5, 0, bArr4, 0, 8);
                System.arraycopy(bArr5, 8, bArr3, 0, 8);
            }
            if (!AbstractC1064d.m2657r(bArr4, bArr2)) {
                throw new C5265x("checksum failed");
            }
        }
        return bArr3;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public int mo11673p() {
        return 8;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        int[] iArr = (int[]) this.f32499f;
        int[] iArr2 = (int[]) this.f32498e;
        if (!this.f32495b) {
            throw new IllegalStateException("XTEA not initialised");
        }
        if (i11 + 8 > bArr.length) {
            throw new C5258q("input buffer too short");
        }
        if (i12 + 8 > bArr2.length) {
            throw new C5231c0("output buffer too short");
        }
        if (this.f32496c) {
            int iM16442d = m16442d(i11, bArr);
            int iM16442d2 = m16442d(i11 + 4, bArr);
            for (int i13 = 0; i13 < 32; i13++) {
                iM16442d += (((iM16442d2 << 4) ^ (iM16442d2 >>> 5)) + iM16442d2) ^ iArr2[i13];
                iM16442d2 += (((iM16442d << 4) ^ (iM16442d >>> 5)) + iM16442d) ^ iArr[i13];
            }
            m16443e(iM16442d, i12, bArr2);
            m16443e(iM16442d2, i12 + 4, bArr2);
            return 8;
        }
        int iM16442d3 = m16442d(i11, bArr);
        int iM16442d4 = m16442d(i11 + 4, bArr);
        for (int i14 = 31; i14 >= 0; i14--) {
            iM16442d4 -= (((iM16442d3 << 4) ^ (iM16442d3 >>> 5)) + iM16442d3) ^ iArr[i14];
            iM16442d3 -= (((iM16442d4 << 4) ^ (iM16442d4 >>> 5)) + iM16442d4) ^ iArr2[i14];
        }
        m16443e(iM16442d3, i12, bArr2);
        m16443e(iM16442d4, i12 + 4, bArr2);
        return 8;
    }

    @Override // h00.InterfaceC5232d
    public void reset() {
    }

    public C7759x(InterfaceC5232d interfaceC5232d) {
        this.f32494a = 0;
        this.f32498e = new byte[8];
        this.f32499f = null;
        this.f32496c = true;
        this.f32497d = interfaceC5232d;
        this.f32495b = true;
    }
}
