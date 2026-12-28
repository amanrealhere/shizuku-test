package g10;

import c10.C1347f1;
import c10.C1362k1;
import c10.C1368m1;
import com.samsung.android.sdk.cover.ScoverState;
import h00.AbstractC5254o;
import h00.InterfaceC5226a;
import h00.InterfaceC5238g;
import h00.InterfaceC5249l0;
import h00.InterfaceC5257p0;
import h00.InterfaceC5263v;
import java.security.SecureRandom;
import java.util.Arrays;
import o00.C7761z;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: g10.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C5026k implements InterfaceC5249l0 {

    /* JADX INFO: renamed from: H */
    public final int f23707H;

    /* JADX INFO: renamed from: L */
    public int f23708L;

    /* JADX INFO: renamed from: M */
    public final byte[] f23709M;

    /* JADX INFO: renamed from: Q */
    public final byte[] f23710Q;

    /* JADX INFO: renamed from: X */
    public byte[] f23711X;

    /* JADX INFO: renamed from: Y */
    public final byte f23712Y;

    /* JADX INFO: renamed from: a */
    public final InterfaceC5263v f23713a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC5263v f23714b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC5263v f23715c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC5226a f23716d;

    /* JADX INFO: renamed from: e */
    public SecureRandom f23717e;

    /* JADX INFO: renamed from: f */
    public final int f23718f;

    /* JADX INFO: renamed from: s */
    public final int f23719s;

    public C5026k(C7761z c7761z, InterfaceC5263v interfaceC5263v, InterfaceC5263v interfaceC5263v2, int i11, byte b9) {
        this.f23716d = c7761z;
        this.f23713a = interfaceC5263v;
        this.f23714b = interfaceC5263v;
        this.f23715c = interfaceC5263v2;
        int iMo11228i = interfaceC5263v.mo11228i();
        this.f23718f = iMo11228i;
        this.f23719s = interfaceC5263v2.mo11228i();
        this.f23707H = i11;
        this.f23709M = new byte[i11];
        this.f23710Q = new byte[i11 + 8 + iMo11228i];
        this.f23712Y = b9;
    }

    /* JADX INFO: renamed from: b */
    public static void m12470b(int i11, byte[] bArr) {
        bArr[0] = (byte) (i11 >>> 24);
        bArr[1] = (byte) (i11 >>> 16);
        bArr[2] = (byte) (i11 >>> 8);
        bArr[3] = (byte) i11;
    }

    /* JADX INFO: renamed from: c */
    public static void m12471c(byte[] bArr) {
        for (int i11 = 0; i11 != bArr.length; i11++) {
            bArr[i11] = 0;
        }
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: a */
    public final void mo1363a(boolean z9, InterfaceC5238g interfaceC5238g) {
        InterfaceC5238g interfaceC5238g2;
        C1368m1 c1368m1;
        if (interfaceC5238g instanceof C1347f1) {
            C1347f1 c1347f1 = (C1347f1) interfaceC5238g;
            interfaceC5238g2 = c1347f1.f5522b;
            this.f23717e = c1347f1.f5521a;
        } else {
            if (z9) {
                this.f23717e = AbstractC5254o.m12722b();
            }
            interfaceC5238g2 = interfaceC5238g;
        }
        boolean z11 = interfaceC5238g2 instanceof C1362k1;
        InterfaceC5226a interfaceC5226a = this.f23716d;
        if (z11) {
            c1368m1 = ((C1362k1) interfaceC5238g2).f5559a;
            interfaceC5226a.mo3107a(z9, interfaceC5238g);
        } else {
            c1368m1 = (C1368m1) interfaceC5238g2;
            interfaceC5226a.mo3107a(z9, interfaceC5238g2);
        }
        int iBitLength = c1368m1.f5571b.bitLength();
        int i11 = iBitLength - 1;
        this.f23708L = i11;
        if (i11 < AbstractC10177l0.m19434B(this.f23707H, 8, this.f23718f * 8, 9)) {
            throw new IllegalArgumentException("key too small for specified hash and salt lengths");
        }
        this.f23711X = new byte[(iBitLength + 6) / 8];
        this.f23713a.reset();
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: d */
    public final void mo1366d(byte b9) {
        this.f23713a.mo11226d(b9);
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: e */
    public final void mo1367e(int i11, int i12, byte[] bArr) {
        this.f23713a.mo11227e(i11, i12, bArr);
    }

    /* JADX INFO: renamed from: f */
    public final byte[] m12472f(byte[] bArr, int i11, int i12, int i13) {
        InterfaceC5263v interfaceC5263v = this.f23715c;
        if (interfaceC5263v instanceof InterfaceC5257p0) {
            byte[] bArr2 = new byte[i13];
            interfaceC5263v.mo11227e(i11, i12, bArr);
            ((InterfaceC5257p0) interfaceC5263v).mo12729h(0, i13, bArr2);
            return bArr2;
        }
        byte[] bArr3 = new byte[i13];
        int i14 = this.f23719s;
        byte[] bArr4 = new byte[i14];
        byte[] bArr5 = new byte[4];
        interfaceC5263v.reset();
        int i15 = 0;
        while (i15 < i13 / i14) {
            m12470b(i15, bArr5);
            interfaceC5263v.mo11227e(i11, i12, bArr);
            interfaceC5263v.mo11227e(0, 4, bArr5);
            interfaceC5263v.mo11225c(0, bArr4);
            System.arraycopy(bArr4, 0, bArr3, i15 * i14, i14);
            i15++;
        }
        int i16 = i14 * i15;
        if (i16 < i13) {
            m12470b(i15, bArr5);
            interfaceC5263v.mo11227e(i11, i12, bArr);
            interfaceC5263v.mo11227e(0, 4, bArr5);
            interfaceC5263v.mo11225c(0, bArr4);
            System.arraycopy(bArr4, 0, bArr3, i16, i13 - i16);
        }
        return bArr3;
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: i */
    public final boolean mo1371i(byte[] bArr) {
        InterfaceC5263v interfaceC5263v = this.f23713a;
        int iMo11228i = interfaceC5263v.mo11228i();
        int i11 = this.f23718f;
        if (iMo11228i != i11) {
            throw new IllegalStateException();
        }
        byte[] bArr2 = this.f23710Q;
        int length = bArr2.length - i11;
        int i12 = this.f23707H;
        interfaceC5263v.mo11225c(length - i12, bArr2);
        try {
            byte[] bArrMo3111e = this.f23716d.mo3111e(0, bArr.length, bArr);
            byte[] bArr3 = this.f23711X;
            Arrays.fill(bArr3, 0, bArr3.length - bArrMo3111e.length, (byte) 0);
            byte[] bArr4 = this.f23711X;
            System.arraycopy(bArrMo3111e, 0, bArr4, bArr4.length - bArrMo3111e.length, bArrMo3111e.length);
            byte[] bArr5 = this.f23711X;
            int length2 = ScoverState.TYPE_NFC_SMART_COVER >>> ((bArr5.length * 8) - this.f23708L);
            byte b9 = bArr5[0];
            if ((b9 & 255) != (b9 & length2) || bArr5[bArr5.length - 1] != this.f23712Y) {
                m12471c(bArr5);
                return false;
            }
            byte[] bArrM12472f = m12472f(bArr5, (bArr5.length - i11) - 1, i11, (bArr5.length - i11) - 1);
            for (int i13 = 0; i13 != bArrM12472f.length; i13++) {
                byte[] bArr6 = this.f23711X;
                bArr6[i13] = (byte) (bArr6[i13] ^ bArrM12472f[i13]);
            }
            byte[] bArr7 = this.f23711X;
            bArr7[0] = (byte) (length2 & bArr7[0]);
            int i14 = 0;
            while (true) {
                byte[] bArr8 = this.f23711X;
                if (i14 == ((bArr8.length - i11) - i12) - 2) {
                    if (bArr8[((bArr8.length - i11) - i12) - 2] != 1) {
                        m12471c(bArr8);
                        return false;
                    }
                    System.arraycopy(bArr8, ((bArr8.length - i12) - i11) - 1, bArr2, bArr2.length - i12, i12);
                    int length3 = bArr2.length;
                    InterfaceC5263v interfaceC5263v2 = this.f23714b;
                    interfaceC5263v2.mo11227e(0, length3, bArr2);
                    interfaceC5263v2.mo11225c(bArr2.length - i11, bArr2);
                    int length4 = (this.f23711X.length - i11) - 1;
                    for (int length5 = bArr2.length - i11; length5 != bArr2.length; length5++) {
                        if ((this.f23711X[length4] ^ bArr2[length5]) != 0) {
                            m12471c(bArr2);
                            m12471c(this.f23711X);
                            return false;
                        }
                        length4++;
                    }
                    m12471c(bArr2);
                    m12471c(this.f23711X);
                    return true;
                }
                if (bArr8[i14] != 0) {
                    m12471c(bArr8);
                    return false;
                }
                i14++;
            }
        } catch (Exception unused) {
        }
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: k */
    public final byte[] mo1373k() {
        InterfaceC5263v interfaceC5263v = this.f23713a;
        int iMo11228i = interfaceC5263v.mo11228i();
        int i11 = this.f23718f;
        if (iMo11228i != i11) {
            throw new IllegalStateException();
        }
        byte[] bArr = this.f23710Q;
        int length = bArr.length - i11;
        int i12 = this.f23707H;
        interfaceC5263v.mo11225c(length - i12, bArr);
        byte[] bArr2 = this.f23709M;
        if (i12 != 0) {
            this.f23717e.nextBytes(bArr2);
            System.arraycopy(bArr2, 0, bArr, bArr.length - i12, i12);
        }
        byte[] bArr3 = new byte[i11];
        int length2 = bArr.length;
        InterfaceC5263v interfaceC5263v2 = this.f23714b;
        interfaceC5263v2.mo11227e(0, length2, bArr);
        interfaceC5263v2.mo11225c(0, bArr3);
        byte[] bArr4 = this.f23711X;
        bArr4[(((bArr4.length - i12) - 1) - i11) - 1] = 1;
        System.arraycopy(bArr2, 0, bArr4, ((bArr4.length - i12) - i11) - 1, i12);
        byte[] bArrM12472f = m12472f(bArr3, 0, i11, (this.f23711X.length - i11) - 1);
        for (int i13 = 0; i13 != bArrM12472f.length; i13++) {
            byte[] bArr5 = this.f23711X;
            bArr5[i13] = (byte) (bArr5[i13] ^ bArrM12472f[i13]);
        }
        byte[] bArr6 = this.f23711X;
        System.arraycopy(bArr3, 0, bArr6, (bArr6.length - i11) - 1, i11);
        byte[] bArr7 = this.f23711X;
        bArr7[0] = (byte) ((ScoverState.TYPE_NFC_SMART_COVER >>> ((bArr7.length * 8) - this.f23708L)) & bArr7[0]);
        bArr7[bArr7.length - 1] = this.f23712Y;
        byte[] bArrMo3111e = this.f23716d.mo3111e(0, bArr7.length, bArr7);
        m12471c(this.f23711X);
        return bArrMo3111e;
    }
}
