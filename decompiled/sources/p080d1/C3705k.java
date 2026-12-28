package p080d1;

import c10.C1344e1;
import g10.C5031p;
import h00.InterfaceC5227a0;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import h00.InterfaceC5263v;
import mu.AbstractC7329l;

/* JADX INFO: renamed from: d1.k */
/* JADX INFO: loaded from: classes.dex */
public final class C3705k implements InterfaceC5227a0 {

    /* JADX INFO: renamed from: a */
    public int f19835a;

    /* JADX INFO: renamed from: b */
    public int f19836b;

    /* JADX INFO: renamed from: c */
    public Object f19837c;

    /* JADX INFO: renamed from: d */
    public Object f19838d;

    /* JADX INFO: renamed from: e */
    public Object f19839e;

    public C3705k(InterfaceC5232d interfaceC5232d) {
        int iMo11673p = (interfaceC5232d.mo11673p() * 8) / 2;
        if (iMo11673p % 8 != 0) {
            throw new IllegalArgumentException("MAC size must be multiple of 8");
        }
        this.f19837c = new byte[interfaceC5232d.mo11673p()];
        C5031p c5031p = new C5031p(10);
        c5031p.f23749e = interfaceC5232d;
        c5031p.f23746b = 1;
        c5031p.f23750f = new byte[interfaceC5232d.mo11673p()];
        c5031p.f23747c = new byte[interfaceC5232d.mo11673p()];
        c5031p.f23748d = new byte[interfaceC5232d.mo11673p()];
        this.f19839e = c5031p;
        this.f19836b = iMo11673p / 8;
        this.f19838d = new byte[1];
        this.f19835a = 0;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: a */
    public void mo307a(InterfaceC5238g interfaceC5238g) {
        reset();
        C5031p c5031p = (C5031p) this.f19839e;
        InterfaceC5232d interfaceC5232d = (InterfaceC5232d) c5031p.f23749e;
        InterfaceC5232d interfaceC5232d2 = (InterfaceC5232d) c5031p.f23749e;
        byte[] bArr = (byte[]) c5031p.f23747c;
        byte[] bArr2 = (byte[]) c5031p.f23750f;
        if (!(interfaceC5238g instanceof C1344e1)) {
            System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
            interfaceC5232d2.reset();
            interfaceC5232d.mo11668a(true, interfaceC5238g);
            return;
        }
        C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
        byte[] bArr3 = c1344e1.f5515a;
        if (bArr3.length < bArr2.length) {
            System.arraycopy(bArr3, 0, bArr2, bArr2.length - bArr3.length, bArr3.length);
        } else {
            System.arraycopy(bArr3, 0, bArr2, 0, bArr2.length);
        }
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        interfaceC5232d2.reset();
        interfaceC5232d.mo11668a(true, c1344e1.f5516b);
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: b */
    public String mo308b() {
        C5031p c5031p = (C5031p) this.f19839e;
        return ((InterfaceC5232d) c5031p.f23749e).mo11669b() + "/CFB" + (c5031p.f23746b * 8);
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: c */
    public int mo309c(int i11, byte[] bArr) {
        int i12 = this.f19836b;
        byte[] bArr2 = (byte[]) this.f19837c;
        byte[] bArr3 = (byte[]) this.f19838d;
        C5031p c5031p = (C5031p) this.f19839e;
        int i13 = c5031p.f23746b;
        while (true) {
            int i14 = this.f19835a;
            if (i14 >= i13) {
                c5031p.m12489J(0, bArr3, bArr2);
                ((InterfaceC5232d) c5031p.f23749e).mo11674q((byte[]) c5031p.f23747c, bArr2, 0, 0);
                System.arraycopy(bArr2, 0, bArr, 0, i12);
                reset();
                return i12;
            }
            bArr3[i14] = 0;
            this.f19835a = i14 + 1;
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: d */
    public void mo310d(byte b9) {
        int i11 = this.f19835a;
        byte[] bArr = (byte[]) this.f19838d;
        if (i11 == bArr.length) {
            ((C5031p) this.f19839e).m12489J(0, bArr, (byte[]) this.f19837c);
            this.f19835a = 0;
        }
        int i12 = this.f19835a;
        this.f19835a = i12 + 1;
        bArr[i12] = b9;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: e */
    public void mo311e(int i11, int i12, byte[] bArr) {
        byte[] bArr2 = (byte[]) this.f19837c;
        byte[] bArr3 = (byte[]) this.f19838d;
        C5031p c5031p = (C5031p) this.f19839e;
        if (i12 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
        int i13 = c5031p.f23746b;
        int i14 = this.f19835a;
        int i15 = i13 - i14;
        if (i12 > i15) {
            System.arraycopy(bArr, i11, bArr3, i14, i15);
            c5031p.m12489J(0, bArr3, bArr2);
            this.f19835a = 0;
            i12 -= i15;
            i11 += i15;
            while (i12 > i13) {
                c5031p.m12489J(i11, bArr, bArr2);
                i12 -= i13;
                i11 += i13;
            }
        }
        System.arraycopy(bArr, i11, bArr3, this.f19835a, i12);
        this.f19835a += i12;
    }

    /* JADX INFO: renamed from: f */
    public int m10951f(int i11) {
        int i12 = this.f19835a + 1;
        int[] iArr = (int[]) this.f19837c;
        int length = iArr.length;
        if (i12 > length) {
            int i13 = length * 2;
            int[] iArr2 = new int[i13];
            int[] iArr3 = new int[i13];
            AbstractC7329l.m15696m(0, 0, iArr, iArr2, 14);
            AbstractC7329l.m15696m(0, 0, (int[]) this.f19838d, iArr3, 14);
            this.f19837c = iArr2;
            this.f19838d = iArr3;
        }
        int i14 = this.f19835a;
        this.f19835a = i14 + 1;
        int length2 = ((int[]) this.f19839e).length;
        if (this.f19836b >= length2) {
            int i15 = length2 * 2;
            int[] iArr4 = new int[i15];
            int i16 = 0;
            while (i16 < i15) {
                int i17 = i16 + 1;
                iArr4[i16] = i17;
                i16 = i17;
            }
            AbstractC7329l.m15696m(0, 0, (int[]) this.f19839e, iArr4, 14);
            this.f19839e = iArr4;
        }
        int i18 = this.f19836b;
        int[] iArr5 = (int[]) this.f19839e;
        this.f19836b = iArr5[i18];
        int[] iArr6 = (int[]) this.f19837c;
        iArr6[i14] = i11;
        ((int[]) this.f19838d)[i14] = i18;
        iArr5[i18] = i14;
        int i19 = iArr6[i14];
        while (i14 > 0) {
            int i21 = ((i14 + 1) >> 1) - 1;
            if (iArr6[i21] <= i19) {
                break;
            }
            m10954i(i21, i14);
            i14 = i21;
        }
        return i18;
    }

    /* JADX INFO: renamed from: g */
    public void m10952g(int i11, boolean z9, byte[] bArr) {
        int length = bArr.length - i11;
        InterfaceC5263v interfaceC5263v = (InterfaceC5263v) this.f19839e;
        if (length < interfaceC5263v.mo11228i()) {
            throw new IllegalArgumentException("target length is less than digest size.");
        }
        byte[] bArr2 = (byte[]) this.f19837c;
        interfaceC5263v.mo11227e(0, bArr2.length, bArr2);
        interfaceC5263v.mo11226d((byte) (this.f19835a >>> 24));
        interfaceC5263v.mo11226d((byte) (this.f19835a >>> 16));
        interfaceC5263v.mo11226d((byte) (this.f19835a >>> 8));
        interfaceC5263v.mo11226d((byte) this.f19835a);
        interfaceC5263v.mo11226d((byte) (this.f19836b >>> 8));
        interfaceC5263v.mo11226d((byte) this.f19836b);
        interfaceC5263v.mo11226d((byte) -1);
        byte[] bArr3 = (byte[]) this.f19838d;
        interfaceC5263v.mo11227e(0, bArr3.length, bArr3);
        interfaceC5263v.mo11225c(i11, bArr);
        if (z9) {
            this.f19836b++;
        }
    }

    /* JADX INFO: renamed from: h */
    public void m10953h(int i11) {
        int i12 = this.f19836b;
        if (i11 < 0 || i11 >= i12) {
            throw new IllegalArgumentException(("lineIndex(" + i11 + ") is out of bounds [0, " + i12 + ')').toString());
        }
    }

    /* JADX INFO: renamed from: i */
    public void m10954i(int i11, int i12) {
        int[] iArr = (int[]) this.f19837c;
        int[] iArr2 = (int[]) this.f19838d;
        int[] iArr3 = (int[]) this.f19839e;
        int i13 = iArr[i11];
        iArr[i11] = iArr[i12];
        iArr[i12] = i13;
        int i14 = iArr2[i11];
        iArr2[i11] = iArr2[i12];
        iArr2[i12] = i14;
        iArr3[iArr2[i11]] = i11;
        iArr3[iArr2[i12]] = i12;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: k */
    public int mo314k() {
        return this.f19836b;
    }

    @Override // h00.InterfaceC5227a0
    public void reset() {
        int i11 = 0;
        while (true) {
            byte[] bArr = (byte[]) this.f19838d;
            if (i11 >= bArr.length) {
                this.f19835a = 0;
                C5031p c5031p = (C5031p) this.f19839e;
                byte[] bArr2 = (byte[]) c5031p.f23750f;
                System.arraycopy(bArr2, 0, (byte[]) c5031p.f23747c, 0, bArr2.length);
                ((InterfaceC5232d) c5031p.f23749e).reset();
                return;
            }
            bArr[i11] = 0;
            i11++;
        }
    }

    public C3705k(byte[] bArr, byte[] bArr2, InterfaceC5263v interfaceC5263v) {
        this.f19837c = bArr;
        this.f19838d = bArr2;
        this.f19839e = interfaceC5263v;
    }
}
