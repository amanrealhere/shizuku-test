package o00;

import b50.AbstractC1062b;
import b50.AbstractC1064d;
import c10.C1344e1;
import c10.C1347f1;
import c10.C1362k1;
import c10.C1368m1;
import c10.C1388t0;
import com.samsung.android.sdk.cover.ScoverState;
import h00.AbstractC5254o;
import h00.C5265x;
import h00.InterfaceC5226a;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import h00.InterfaceC5255o0;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Arrays;
import y00.C12204c;

/* JADX INFO: renamed from: o00.y */
/* JADX INFO: loaded from: classes2.dex */
public class C7760y implements InterfaceC5255o0, InterfaceC5226a {

    /* JADX INFO: renamed from: f */
    public static final byte[] f32500f = {-90, 89, 89, -90};

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32501a;

    /* JADX INFO: renamed from: b */
    public boolean f32502b;

    /* JADX INFO: renamed from: c */
    public Object f32503c;

    /* JADX INFO: renamed from: d */
    public Object f32504d;

    /* JADX INFO: renamed from: e */
    public Object f32505e;

    @Override // h00.InterfaceC5255o0
    /* JADX INFO: renamed from: a */
    public final void mo12725a(boolean z9, InterfaceC5238g interfaceC5238g) {
        switch (this.f32501a) {
            case 0:
                byte[] bArr = (byte[]) this.f32504d;
                this.f32502b = z9;
                if (interfaceC5238g instanceof C1347f1) {
                    interfaceC5238g = ((C1347f1) interfaceC5238g).f5522b;
                }
                if (interfaceC5238g instanceof C1388t0) {
                    this.f32505e = (C1388t0) interfaceC5238g;
                    System.arraycopy(f32500f, 0, bArr, 0, 4);
                    return;
                }
                if (!(interfaceC5238g instanceof C1344e1)) {
                    throw new IllegalArgumentException("invalid parameter passed to " + ((InterfaceC5232d) this.f32503c).mo11669b() + " init - " + interfaceC5238g.getClass().getName());
                }
                C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
                byte[] bArr2 = c1344e1.f5515a;
                if (bArr2.length != 4) {
                    throw new IllegalArgumentException("IV length not equal to 4");
                }
                this.f32505e = (C1388t0) c1344e1.f5516b;
                System.arraycopy(bArr2, 0, bArr, 0, 4);
                return;
            case 1:
                this.f32502b = z9;
                if (!(interfaceC5238g instanceof C1347f1)) {
                    if (z9) {
                        this.f32505e = AbstractC5254o.m12722b();
                    }
                    if (!(interfaceC5238g instanceof C1344e1)) {
                        throw new IllegalArgumentException("RFC3211Wrap requires an IV");
                    }
                    this.f32504d = (C1344e1) interfaceC5238g;
                    return;
                }
                C1347f1 c1347f1 = (C1347f1) interfaceC5238g;
                this.f32505e = c1347f1.f5521a;
                InterfaceC5238g interfaceC5238g2 = c1347f1.f5522b;
                if (!(interfaceC5238g2 instanceof C1344e1)) {
                    throw new IllegalArgumentException("RFC3211Wrap requires an IV");
                }
                this.f32504d = (C1344e1) interfaceC5238g2;
                return;
            default:
                if (interfaceC5238g instanceof C1347f1) {
                    interfaceC5238g = ((C1347f1) interfaceC5238g).f5522b;
                }
                C1362k1 c1362k1 = (C1362k1) interfaceC5238g;
                ((C7756u) this.f32503c).mo11668a(z9, c1362k1.f5559a);
                this.f32502b = z9;
                this.f32504d = c1362k1.f5559a;
                this.f32505e = c1362k1.f5560b;
                return;
        }
    }

    @Override // h00.InterfaceC5255o0
    /* JADX INFO: renamed from: b */
    public String mo12726b() {
        switch (this.f32501a) {
            case 0:
                return ((InterfaceC5232d) this.f32503c).mo11669b();
            default:
                return ((C12204c) this.f32503c).f46191e.mo11669b() + "/RFC3211Wrap";
        }
    }

    @Override // h00.InterfaceC5255o0
    /* JADX INFO: renamed from: c */
    public byte[] mo12727c(int i11, byte[] bArr) {
        switch (this.f32501a) {
            case 0:
                InterfaceC5232d interfaceC5232d = (InterfaceC5232d) this.f32503c;
                if (!this.f32502b) {
                    throw new IllegalStateException("not set for wrapping");
                }
                byte[] bArr2 = new byte[8];
                System.arraycopy((byte[]) this.f32504d, 0, bArr2, 0, 4);
                AbstractC1064d.m2615C(i11, 4, bArr2);
                byte[] bArr3 = new byte[i11];
                System.arraycopy(bArr, 0, bArr3, 0, i11);
                int i12 = (8 - (i11 % 8)) % 8;
                int i13 = i11 + i12;
                byte[] bArr4 = new byte[i13];
                System.arraycopy(bArr3, 0, bArr4, 0, i11);
                if (i12 != 0) {
                    System.arraycopy(new byte[i12], 0, bArr4, i11, i12);
                }
                if (i13 != 8) {
                    C7759x c7759x = new C7759x(interfaceC5232d);
                    c7759x.mo12725a(true, new C1344e1((C1388t0) this.f32505e, bArr2, 0, 8));
                    return c7759x.mo12727c(i13, bArr4);
                }
                int i14 = i13 + 8;
                byte[] bArr5 = new byte[i14];
                System.arraycopy(bArr2, 0, bArr5, 0, 8);
                System.arraycopy(bArr4, 0, bArr5, 8, i13);
                interfaceC5232d.mo11668a(true, (C1388t0) this.f32505e);
                int iMo11673p = interfaceC5232d.mo11673p();
                for (int i15 = 0; i15 < i14; i15 += iMo11673p) {
                    interfaceC5232d.mo11674q(bArr5, bArr5, i15, i15);
                }
                return bArr5;
            default:
                C12204c c12204c = (C12204c) this.f32503c;
                if (!this.f32502b) {
                    throw new IllegalStateException("not set for wrapping");
                }
                if (i11 > 255 || i11 < 0) {
                    throw new IllegalArgumentException("input must be from 0 to 255 bytes");
                }
                c12204c.mo11668a(true, (C1344e1) this.f32504d);
                int iMo11673p2 = c12204c.f46191e.mo11673p();
                int i16 = i11 + 4;
                int i17 = iMo11673p2 * 2;
                if (i16 >= i17) {
                    i17 = i16 % iMo11673p2 == 0 ? i16 : ((i16 / iMo11673p2) + 1) * iMo11673p2;
                }
                byte[] bArr6 = new byte[i17];
                bArr6[0] = (byte) i11;
                System.arraycopy(bArr, 0, bArr6, 4, i11);
                int length = bArr6.length - i16;
                byte[] bArr7 = new byte[length];
                ((SecureRandom) this.f32505e).nextBytes(bArr7);
                System.arraycopy(bArr7, 0, bArr6, i16, length);
                bArr6[1] = (byte) (~bArr6[4]);
                bArr6[2] = (byte) (~bArr6[5]);
                bArr6[3] = (byte) (~bArr6[6]);
                for (int i18 = 0; i18 < bArr6.length; i18 += iMo11673p2) {
                    c12204c.mo11674q(bArr6, bArr6, i18, i18);
                }
                for (int i19 = 0; i19 < bArr6.length; i19 += iMo11673p2) {
                    c12204c.mo11674q(bArr6, bArr6, i19, i19);
                }
                return bArr6;
        }
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: d */
    public int mo3110d() {
        return ((C7756u) this.f32503c).m16438k();
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: e */
    public byte[] mo3111e(int i11, int i12, byte[] bArr) {
        BigInteger bigIntegerMod;
        C7756u c7756u = (C7756u) this.f32503c;
        BigInteger bigIntegerM16436h = c7756u.m16436h(i11, i12, bArr);
        if (this.f32502b) {
            BigInteger bigInteger = (BigInteger) this.f32505e;
            C1368m1 c1368m1 = (C1368m1) this.f32504d;
            bigIntegerMod = bigIntegerM16436h.multiply(bigInteger.modPow(c1368m1.f5572c, c1368m1.f5571b)).mod(((C1368m1) this.f32504d).f5571b);
        } else {
            BigInteger bigInteger2 = ((C1368m1) this.f32504d).f5571b;
            bigIntegerMod = bigIntegerM16436h.multiply(AbstractC1062b.m2611i(bigInteger2, (BigInteger) this.f32505e)).mod(bigInteger2);
        }
        return c7756u.m16437i(bigIntegerMod);
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: f */
    public int mo3112f() {
        return ((C7756u) this.f32503c).m16439l();
    }

    @Override // h00.InterfaceC5255o0
    /* JADX INFO: renamed from: g */
    public byte[] mo12728g(int i11, int i12, byte[] bArr) throws C5265x {
        byte[] bArr2;
        switch (this.f32501a) {
            case 0:
                InterfaceC5232d interfaceC5232d = (InterfaceC5232d) this.f32503c;
                if (this.f32502b) {
                    throw new IllegalStateException("not set for unwrapping");
                }
                int i13 = i12 / 8;
                if (i13 * 8 != i12) {
                    throw new C5265x("unwrap data must be a multiple of 8 bytes");
                }
                int i14 = 1;
                if (i13 <= 1) {
                    throw new C5265x("unwrap data must be at least 16 bytes");
                }
                byte[] bArr3 = new byte[i12];
                System.arraycopy(bArr, i11, bArr3, 0, i12);
                byte[] bArr4 = new byte[i12];
                byte[] bArr5 = new byte[8];
                if (i13 == 2) {
                    interfaceC5232d.mo11668a(false, (C1388t0) this.f32505e);
                    int iMo11673p = interfaceC5232d.mo11673p();
                    for (int i15 = 0; i15 < i12; i15 += iMo11673p) {
                        interfaceC5232d.mo11674q(bArr3, bArr4, i15, i15);
                    }
                    System.arraycopy(bArr4, 0, bArr5, 0, 8);
                    int i16 = i12 - 8;
                    bArr2 = new byte[i16];
                    System.arraycopy(bArr4, 8, bArr2, 0, i16);
                } else {
                    int i17 = i12 - 8;
                    byte[] bArr6 = new byte[i17];
                    byte[] bArr7 = new byte[16];
                    System.arraycopy(bArr, i11, bArr7, 0, 8);
                    System.arraycopy(bArr, i11 + 8, bArr6, 0, i17);
                    interfaceC5232d.mo11668a(false, (C1388t0) this.f32505e);
                    int i18 = i13 - 1;
                    for (int i19 = 5; i19 >= 0; i19--) {
                        for (int i21 = i18; i21 >= i14; i21--) {
                            int i22 = (i21 - 1) * 8;
                            System.arraycopy(bArr6, i22, bArr7, 8, 8);
                            int i23 = (i18 * i19) + i21;
                            int i24 = i14;
                            while (i23 != 0) {
                                int i25 = 8 - i24;
                                bArr7[i25] = (byte) (((byte) i23) ^ bArr7[i25]);
                                i23 >>>= 8;
                                i24++;
                                i14 = i14;
                            }
                            interfaceC5232d.mo11674q(bArr7, bArr7, 0, 0);
                            System.arraycopy(bArr7, 8, bArr6, i22, 8);
                        }
                    }
                    System.arraycopy(bArr7, 0, bArr5, 0, 8);
                    bArr2 = bArr6;
                }
                int i26 = 4;
                byte[] bArr8 = new byte[4];
                System.arraycopy(bArr5, 0, bArr8, 0, 4);
                int iM2643d = AbstractC1064d.m2643d(4, bArr5);
                boolean zM2657r = AbstractC1064d.m2657r(bArr8, (byte[]) this.f32504d);
                int length = bArr2.length;
                if (iM2643d <= length - 8) {
                    zM2657r = false;
                }
                if (iM2643d > length) {
                    zM2657r = false;
                }
                int i27 = length - iM2643d;
                if (i27 >= 8 || i27 < 0) {
                    zM2657r = false;
                } else {
                    i26 = i27;
                }
                byte[] bArr9 = new byte[i26];
                System.arraycopy(bArr2, bArr2.length - i26, bArr9, 0, i26);
                if (!AbstractC1064d.m2657r(bArr9, new byte[i26])) {
                    zM2657r = false;
                }
                if (!zM2657r) {
                    throw new C5265x("checksum failed");
                }
                byte[] bArr10 = new byte[iM2643d];
                System.arraycopy(bArr2, 0, bArr10, 0, iM2643d);
                return bArr10;
            default:
                C12204c c12204c = (C12204c) this.f32503c;
                if (this.f32502b) {
                    throw new IllegalStateException("not set for unwrapping");
                }
                int iMo11673p2 = c12204c.f46191e.mo11673p();
                if (i12 < iMo11673p2 * 2) {
                    throw new C5265x("input too short");
                }
                byte[] bArr11 = new byte[i12];
                byte[] bArr12 = new byte[iMo11673p2];
                System.arraycopy(bArr, i11, bArr11, 0, i12);
                System.arraycopy(bArr, i11, bArr12, 0, iMo11673p2);
                c12204c.mo11668a(false, new C1344e1(((C1344e1) this.f32504d).f5516b, bArr12, 0, iMo11673p2));
                for (int i28 = iMo11673p2; i28 < i12; i28 += iMo11673p2) {
                    c12204c.mo11674q(bArr11, bArr11, i28, i28);
                }
                System.arraycopy(bArr11, i12 - iMo11673p2, bArr12, 0, iMo11673p2);
                c12204c.mo11668a(false, new C1344e1(((C1344e1) this.f32504d).f5516b, bArr12, 0, iMo11673p2));
                c12204c.mo11674q(bArr11, bArr11, 0, 0);
                c12204c.mo11668a(false, (C1344e1) this.f32504d);
                for (int i29 = 0; i29 < i12; i29 += iMo11673p2) {
                    c12204c.mo11674q(bArr11, bArr11, i29, i29);
                }
                int i31 = bArr11[0] & ScoverState.TYPE_NFC_SMART_COVER;
                int i32 = i12 - 4;
                boolean z9 = i31 > i32;
                byte[] bArr13 = z9 ? new byte[i32] : new byte[i31];
                System.arraycopy(bArr11, 4, bArr13, 0, bArr13.length);
                int i33 = 0;
                int i34 = 0;
                while (i33 != 3) {
                    int i35 = i33 + 1;
                    i34 |= bArr11[i33 + 4] ^ ((byte) (~bArr11[i35]));
                    i33 = i35;
                }
                Arrays.fill(bArr11, (byte) 0);
                if (!(i34 != 0) && !z9) {
                    return bArr13;
                }
                throw new C5265x("wrapped key corrupted");
        }
    }

    public C7760y(InterfaceC5232d interfaceC5232d, int i11) {
        this.f32501a = i11;
        switch (i11) {
            case 1:
                this.f32503c = new C12204c(interfaceC5232d);
                break;
            default:
                this.f32504d = new byte[4];
                this.f32505e = null;
                this.f32502b = true;
                this.f32503c = interfaceC5232d;
                break;
        }
    }
}
