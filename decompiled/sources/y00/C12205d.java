package y00;

import b50.AbstractC1064d;
import c10.C1330a;
import c10.C1344e1;
import c10.C1388t0;
import com.samsung.android.sdk.cover.ScoverState;
import g10.C5019d;
import h00.C5231c0;
import h00.C5258q;
import h00.C5265x;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.io.IOException;
import java.util.Arrays;
import p257k3.AbstractC6317a;
import p513vy.C10874m;

/* JADX INFO: renamed from: y00.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C12205d implements InterfaceC12202a {

    /* JADX INFO: renamed from: a */
    public InterfaceC5232d f46193a;

    /* JADX INFO: renamed from: b */
    public int f46194b;

    /* JADX INFO: renamed from: c */
    public boolean f46195c;

    /* JADX INFO: renamed from: d */
    public byte[] f46196d;

    /* JADX INFO: renamed from: e */
    public byte[] f46197e;

    /* JADX INFO: renamed from: f */
    public int f46198f;

    /* JADX INFO: renamed from: g */
    public InterfaceC5238g f46199g;

    /* JADX INFO: renamed from: h */
    public byte[] f46200h;

    /* JADX INFO: renamed from: i */
    public byte[] f46201i;

    /* JADX INFO: renamed from: j */
    public C5019d f46202j;

    /* JADX INFO: renamed from: k */
    public C5019d f46203k;

    /* JADX INFO: renamed from: k */
    public static C12205d m21744k(InterfaceC5232d interfaceC5232d) {
        C12205d c12205d = new C12205d();
        c12205d.f46202j = new C5019d((byte) 0, 4);
        c12205d.f46203k = new C5019d((byte) 0, 4);
        c12205d.f46193a = interfaceC5232d;
        int iMo11673p = interfaceC5232d.mo11673p();
        c12205d.f46194b = iMo11673p;
        c12205d.f46201i = new byte[iMo11673p];
        if (iMo11673p == 16) {
            return c12205d;
        }
        throw new IllegalArgumentException("cipher required with a block size of 16.");
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: a */
    public final void mo21736a(boolean z9, InterfaceC5238g interfaceC5238g) {
        byte[] bArrM2647h;
        InterfaceC5238g interfaceC5238g2;
        byte[] bArr;
        this.f46195c = z9;
        if (interfaceC5238g instanceof C1330a) {
            C1330a c1330a = (C1330a) interfaceC5238g;
            bArrM2647h = AbstractC1064d.m2647h(c1330a.f5465b);
            this.f46197e = AbstractC1064d.m2647h(c1330a.f5464a);
            int i11 = c1330a.f5467d;
            if (i11 < 32 || i11 > 128 || (i11 & 15) != 0) {
                throw new IllegalArgumentException("tag length in octets must be one of {4,6,8,10,12,14,16}");
            }
            this.f46198f = i11 >>> 3;
            interfaceC5238g2 = c1330a.f5466c;
        } else {
            if (!(interfaceC5238g instanceof C1344e1)) {
                throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "invalid parameters passed to CCM: "));
            }
            C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
            bArrM2647h = c1344e1.f5515a;
            this.f46197e = null;
            this.f46198f = 8;
            interfaceC5238g2 = c1344e1.f5516b;
        }
        if (z9 && (bArr = this.f46196d) != null && Arrays.equals(bArr, bArrM2647h)) {
            if (interfaceC5238g2 == null) {
                throw new IllegalArgumentException("cannot reuse nonce for CCM encryption");
            }
            if ((interfaceC5238g2 instanceof C1388t0) && Arrays.equals(this.f46200h, ((C1388t0) interfaceC5238g2).f5653a)) {
                throw new IllegalArgumentException("cannot reuse nonce for CCM encryption");
            }
        }
        this.f46196d = bArrM2647h;
        if (interfaceC5238g2 != null) {
            this.f46199g = interfaceC5238g2;
            if (interfaceC5238g2 instanceof C1388t0) {
                this.f46200h = ((C1388t0) interfaceC5238g2).f5653a;
            }
        }
        if (bArrM2647h == null || bArrM2647h.length < 7 || bArrM2647h.length > 13) {
            throw new IllegalArgumentException("nonce must have length from 7 to 13 octets");
        }
        this.f46193a.reset();
        this.f46202j.reset();
        this.f46203k.reset();
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: b */
    public final String mo21737b() {
        return this.f46193a.mo11669b() + "/CCM";
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: c */
    public final int mo21738c(int i11, byte[] bArr) throws C5265x {
        int i12;
        InterfaceC5232d interfaceC5232d = this.f46193a;
        C5019d c5019d = this.f46203k;
        byte[] bArrM12445j = c5019d.m12445j();
        int size = c5019d.size();
        byte[] bArr2 = this.f46201i;
        int i13 = this.f46194b;
        if (this.f46199g == null) {
            throw new IllegalStateException("CCM cipher unitialized.");
        }
        byte[] bArr3 = this.f46196d;
        int length = bArr3.length;
        int i14 = 15 - length;
        if (i14 < 4) {
            if (size - (!this.f46195c ? 16 : 0) >= (1 << (i14 * 8))) {
                throw new IllegalStateException("CCM packet too large for choice of q");
            }
        }
        byte[] bArr4 = new byte[i13];
        bArr4[0] = (byte) ((14 - length) & 7);
        System.arraycopy(bArr3, 0, bArr4, 1, bArr3.length);
        C12222u c12222u = new C12222u(interfaceC5232d);
        c12222u.mo11668a(this.f46195c, new C1344e1(this.f46199g, bArr4, 0, i13));
        if (this.f46195c) {
            i12 = this.f46198f + size;
            if (bArr.length < i12 + i11) {
                throw new C5231c0("Output buffer too short.");
            }
            m21745j(size, bArrM12445j, bArr2);
            byte[] bArr5 = new byte[i13];
            c12222u.mo11674q(bArr2, bArr5, 0, 0);
            int i15 = i11;
            int i16 = 0;
            while (i16 < size - i13) {
                c12222u.mo11674q(bArrM12445j, bArr, i16, i15);
                i15 += i13;
                i16 += i13;
            }
            byte[] bArr6 = new byte[i13];
            int i17 = size - i16;
            System.arraycopy(bArrM12445j, i16, bArr6, 0, i17);
            c12222u.mo11674q(bArr6, bArr6, 0, 0);
            System.arraycopy(bArr6, 0, bArr, i15, i17);
            System.arraycopy(bArr5, 0, bArr, i11 + size, this.f46198f);
        } else {
            int i18 = this.f46198f;
            if (size < i18) {
                throw new C5265x("data too short");
            }
            int i19 = size - i18;
            if (bArr.length < i19 + i11) {
                throw new C5231c0("Output buffer too short.");
            }
            System.arraycopy(bArrM12445j, i19, bArr2, 0, i18);
            c12222u.mo11674q(bArr2, bArr2, 0, 0);
            for (int i21 = this.f46198f; i21 != bArr2.length; i21++) {
                bArr2[i21] = 0;
            }
            byte[] bArr7 = new byte[i19];
            int i22 = 0;
            int i23 = 0;
            while (i22 < i19 - i13) {
                c12222u.mo11674q(bArrM12445j, bArr7, i22, i23);
                i23 += i13;
                i22 += i13;
            }
            byte[] bArr8 = new byte[i13];
            int i24 = i19 - i22;
            System.arraycopy(bArrM12445j, i22, bArr8, 0, i24);
            c12222u.mo11674q(bArr8, bArr8, 0, 0);
            System.arraycopy(bArr8, 0, bArr7, i23, i24);
            byte[] bArr9 = new byte[i13];
            m21745j(i19, bArr7, bArr9);
            if (!AbstractC1064d.m2657r(bArr2, bArr9)) {
                Arrays.fill(bArr7, (byte) 0);
                throw new C5265x("mac check in CCM failed");
            }
            System.arraycopy(bArr7, 0, bArr, i11, i19);
            i12 = i19;
        }
        interfaceC5232d.reset();
        this.f46202j.reset();
        c5019d.reset();
        return i12;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: d */
    public final int mo21739d(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws IOException {
        if (bArr.length < i11 + i12) {
            throw new C5258q("Input buffer too short");
        }
        this.f46203k.write(bArr, i11, i12);
        return 0;
    }

    @Override // y00.InterfaceC12202a
    /* JADX INFO: renamed from: e */
    public final InterfaceC5232d mo21735e() {
        return this.f46193a;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: f */
    public final int mo21740f(int i11) {
        return 0;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: g */
    public final int mo21741g(int i11) {
        int size = this.f46203k.size() + i11;
        boolean z9 = this.f46195c;
        int i12 = this.f46198f;
        if (z9) {
            return size + i12;
        }
        if (size < i12) {
            return 0;
        }
        return size - i12;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: h */
    public final void mo21742h(int i11, int i12, byte[] bArr) throws IOException {
        this.f46202j.write(bArr, i11, i12);
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: i */
    public final byte[] mo21743i() {
        int i11 = this.f46198f;
        byte[] bArr = new byte[i11];
        System.arraycopy(this.f46201i, 0, bArr, 0, i11);
        return bArr;
    }

    /* JADX INFO: renamed from: j */
    public final void m21745j(int i11, byte[] bArr, byte[] bArr2) {
        C5019d c5019d = this.f46202j;
        C10874m c10874m = new C10874m(this.f46193a, this.f46198f * 8, null);
        c10874m.mo307a(this.f46199g);
        byte[] bArr3 = new byte[16];
        int size = c5019d.size();
        byte[] bArr4 = this.f46197e;
        if (size + (bArr4 == null ? 0 : bArr4.length) > 0) {
            bArr3[0] = (byte) (bArr3[0] | 64);
        }
        int i12 = 2;
        byte b9 = (byte) (bArr3[0] | ((((c10874m.f43305b - 2) / 2) & 7) << 3));
        bArr3[0] = b9;
        byte[] bArr5 = this.f46196d;
        bArr3[0] = (byte) (b9 | ((14 - bArr5.length) & 7));
        System.arraycopy(bArr5, 0, bArr3, 1, bArr5.length);
        int i13 = i11;
        int i14 = 1;
        while (i13 > 0) {
            bArr3[16 - i14] = (byte) (i13 & ScoverState.TYPE_NFC_SMART_COVER);
            i13 >>>= 8;
            i14++;
        }
        c10874m.mo311e(0, 16, bArr3);
        int size2 = c5019d.size();
        byte[] bArr6 = this.f46197e;
        if (size2 + (bArr6 == null ? 0 : bArr6.length) > 0) {
            int size3 = c5019d.size();
            byte[] bArr7 = this.f46197e;
            int length = size3 + (bArr7 == null ? 0 : bArr7.length);
            if (length < 65280) {
                c10874m.mo310d((byte) (length >> 8));
                c10874m.mo310d((byte) length);
            } else {
                c10874m.mo310d((byte) -1);
                c10874m.mo310d((byte) -2);
                c10874m.mo310d((byte) (length >> 24));
                c10874m.mo310d((byte) (length >> 16));
                c10874m.mo310d((byte) (length >> 8));
                c10874m.mo310d((byte) length);
                i12 = 6;
            }
            byte[] bArr8 = this.f46197e;
            if (bArr8 != null) {
                c10874m.mo311e(0, bArr8.length, bArr8);
            }
            if (c5019d.size() > 0) {
                c10874m.mo311e(0, c5019d.size(), c5019d.m12445j());
            }
            int i15 = (i12 + length) % 16;
            if (i15 != 0) {
                while (i15 != 16) {
                    c10874m.mo310d((byte) 0);
                    i15++;
                }
            }
        }
        c10874m.mo311e(0, i11, bArr);
        c10874m.mo309c(0, bArr2);
    }
}
