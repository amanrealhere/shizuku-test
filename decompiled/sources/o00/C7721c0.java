package o00;

import b50.AbstractC1062b;
import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import c10.AbstractC1393v;
import c10.C1344e1;
import c10.C1347f1;
import c10.C1350g1;
import c10.C1384s;
import c10.C1388t0;
import c10.C1399x;
import c10.C1402y;
import h00.AbstractC5254o;
import h00.C5248l;
import h00.C5258q;
import h00.C5265x;
import h00.EnumC5244j;
import h00.InterfaceC5227a0;
import h00.InterfaceC5238g;
import h00.InterfaceC5263v;
import h00.InterfaceC5264w;
import j20.AbstractC5996a0;
import j20.AbstractC6013p;
import j20.C6014q;
import java.io.Serializable;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Arrays;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11246pc;

/* JADX INFO: renamed from: o00.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7721c0 implements InterfaceC5227a0 {

    /* JADX INFO: renamed from: a */
    public int f32249a;

    /* JADX INFO: renamed from: b */
    public boolean f32250b;

    /* JADX INFO: renamed from: c */
    public Object f32251c;

    /* JADX INFO: renamed from: d */
    public final Serializable f32252d;

    /* JADX INFO: renamed from: e */
    public Object f32253e;

    /* JADX INFO: renamed from: f */
    public Object f32254f;

    /* JADX INFO: renamed from: s */
    public Serializable f32255s;

    /* JADX WARN: Type inference failed for: r0v3, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r1v0, types: [byte[], java.io.Serializable] */
    public C7721c0() {
        this.f32250b = true;
        this.f32253e = null;
        this.f32254f = null;
        this.f32255s = new byte[]{9, 6, 3, 2, 8, 11, 1, 7, 10, 4, 14, 15, 12, 0, 13, 5, 3, 7, 14, 9, 8, 10, 15, 0, 5, 2, 6, 12, 11, 4, 13, 1, 14, 4, 6, 2, 11, 3, 13, 8, 12, 15, 5, 10, 0, 7, 1, 9, 14, 7, 10, 12, 13, 1, 3, 9, 0, 2, 11, 4, 15, 8, 5, 6, 11, 5, 1, 9, 8, 13, 15, 0, 14, 4, 2, 3, 12, 7, 10, 6, 3, 10, 13, 12, 1, 2, 0, 11, 7, 5, 9, 4, 8, 15, 14, 6, 1, 13, 2, 9, 7, 10, 6, 0, 8, 12, 4, 5, 15, 3, 11, 14, 11, 10, 15, 5, 0, 12, 14, 8, 6, 2, 3, 9, 1, 7, 13, 4};
        this.f32252d = new byte[8];
        this.f32251c = new byte[8];
        this.f32249a = 0;
    }

    /* JADX INFO: renamed from: f */
    public static void m16275f(int i11, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        for (int i12 = 0; i12 < 8; i12++) {
            bArr3[i12] = (byte) (bArr[i11 + i12] ^ bArr2[i12]);
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: a */
    public void mo307a(InterfaceC5238g interfaceC5238g) {
        reset();
        this.f32251c = new byte[8];
        this.f32254f = null;
        m16281m(interfaceC5238g);
        if (interfaceC5238g instanceof EnumC5244j) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: b */
    public String mo308b() {
        return "GOST28147Mac";
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: c */
    public int mo309c(int i11, byte[] bArr) {
        byte[] bArr2 = (byte[]) this.f32252d;
        while (true) {
            int i12 = this.f32249a;
            if (i12 >= 8) {
                break;
            }
            ((byte[]) this.f32251c)[i12] = 0;
            this.f32249a = i12 + 1;
        }
        byte[] bArr3 = (byte[]) this.f32251c;
        byte[] bArr4 = new byte[bArr3.length];
        if (this.f32250b) {
            this.f32250b = false;
            System.arraycopy(bArr3, 0, bArr4, 0, bArr2.length);
        } else {
            m16275f(0, bArr3, bArr2, bArr4);
        }
        m16277h((int[]) this.f32253e, bArr4, bArr2);
        System.arraycopy(bArr2, (bArr2.length / 2) - 4, bArr, i11, 4);
        reset();
        return 4;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: d */
    public void mo310d(byte b9) {
        byte[] bArr = (byte[]) this.f32252d;
        int i11 = this.f32249a;
        byte[] bArr2 = (byte[]) this.f32251c;
        if (i11 == bArr2.length) {
            byte[] bArr3 = new byte[bArr2.length];
            if (this.f32250b) {
                this.f32250b = false;
                byte[] bArr4 = (byte[]) this.f32254f;
                if (bArr4 != null) {
                    m16275f(0, bArr2, bArr4, bArr3);
                } else {
                    System.arraycopy(bArr2, 0, bArr3, 0, bArr.length);
                }
            } else {
                m16275f(0, bArr2, bArr, bArr3);
            }
            m16277h((int[]) this.f32253e, bArr3, bArr);
            this.f32249a = 0;
        }
        byte[] bArr5 = (byte[]) this.f32251c;
        int i12 = this.f32249a;
        this.f32249a = i12 + 1;
        bArr5[i12] = b9;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: e */
    public void mo311e(int i11, int i12, byte[] bArr) {
        byte[] bArr2 = (byte[]) this.f32252d;
        if (i12 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
        int i13 = this.f32249a;
        int i14 = 8 - i13;
        if (i12 > i14) {
            System.arraycopy(bArr, i11, (byte[]) this.f32251c, i13, i14);
            byte[] bArr3 = (byte[]) this.f32251c;
            byte[] bArr4 = new byte[bArr3.length];
            if (this.f32250b) {
                this.f32250b = false;
                byte[] bArr5 = (byte[]) this.f32254f;
                if (bArr5 != null) {
                    m16275f(0, bArr3, bArr5, bArr4);
                } else {
                    System.arraycopy(bArr3, 0, bArr4, 0, bArr2.length);
                }
            } else {
                m16275f(0, bArr3, bArr2, bArr4);
            }
            m16277h((int[]) this.f32253e, bArr4, bArr2);
            this.f32249a = 0;
            i12 -= i14;
            i11 += i14;
            while (i12 > 8) {
                m16275f(i11, bArr, bArr2, bArr4);
                m16277h((int[]) this.f32253e, bArr4, bArr2);
                i12 -= 8;
                i11 += 8;
            }
        }
        System.arraycopy(bArr, i11, (byte[]) this.f32251c, this.f32249a, i12);
        this.f32249a += i12;
    }

    /* JADX INFO: renamed from: g */
    public void m16276g(InterfaceC5263v interfaceC5263v, AbstractC5996a0 abstractC5996a0) {
        byte[] bArrM2605c = AbstractC1062b.m2605c(this.f32249a, abstractC5996a0.mo13729L());
        interfaceC5263v.mo11227e(0, bArrM2605c.length, bArrM2605c);
    }

    /* JADX INFO: renamed from: h */
    public void m16277h(int[] iArr, byte[] bArr, byte[] bArr2) {
        int iM2621I = AbstractC1064d.m2621I(0, bArr);
        int iM2621I2 = AbstractC1064d.m2621I(4, bArr);
        for (int i11 = 0; i11 < 2; i11++) {
            int i12 = 0;
            while (i12 < 8) {
                int i13 = iArr[i12] + iM2621I;
                byte[] bArr3 = (byte[]) this.f32255s;
                int i14 = bArr3[i13 & 15] + (bArr3[((i13 >> 4) & 15) + 16] << 4) + (bArr3[((i13 >> 8) & 15) + 32] << 8) + (bArr3[((i13 >> 12) & 15) + 48] << 12) + (bArr3[((i13 >> 16) & 15) + 64] << 16) + (bArr3[((i13 >> 20) & 15) + 80] << 20) + (bArr3[((i13 >> 24) & 15) + 96] << 24) + (bArr3[((i13 >> 28) & 15) + 112] << 28);
                i12++;
                int i15 = iM2621I;
                iM2621I = iM2621I2 ^ ((i14 << 11) | (i14 >>> 21));
                iM2621I2 = i15;
            }
        }
        AbstractC1064d.m2618F(iM2621I, 0, bArr2);
        AbstractC1064d.m2618F(iM2621I2, 4, bArr2);
    }

    /* JADX INFO: renamed from: i */
    public void m16278i(boolean z9, InterfaceC5238g interfaceC5238g) {
        this.f32250b = z9;
        if (z9) {
            C1347f1 c1347f1 = (C1347f1) interfaceC5238g;
            AbstractC1393v abstractC1393v = (AbstractC1393v) c1347f1.f5522b;
            this.f32253e = abstractC1393v;
            C1384s c1384s = abstractC1393v.f5659b;
            this.f32254f = c1384s;
            if (((C1402y) abstractC1393v).f5684c.m13815n(c1384s.f5644e).m13813l()) {
                throw new IllegalArgumentException("invalid key: [h]Q at infinity");
            }
            this.f32255s = c1347f1.f5521a;
        } else {
            AbstractC1393v abstractC1393v2 = (AbstractC1393v) interfaceC5238g;
            this.f32253e = abstractC1393v2;
            this.f32254f = abstractC1393v2.f5659b;
        }
        this.f32249a = ((C1384s) this.f32254f).f5640a.mo13767k();
        AbstractC11246pc.m20524a(((C1384s) this.f32254f).f5640a);
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    /* JADX INFO: renamed from: j */
    public void m16279j(InterfaceC5263v interfaceC5263v, AbstractC6013p abstractC6013p, byte[] bArr) {
        InterfaceC1065e interfaceC1065e;
        InterfaceC1065e interfaceC1065eCopy;
        int iMo11228i = interfaceC5263v.mo11228i();
        byte[] bArr2 = new byte[Math.max(4, iMo11228i)];
        if (interfaceC5263v instanceof InterfaceC1065e) {
            abstractC6013p.m13806b();
            m16276g(interfaceC5263v, abstractC6013p.f26912b);
            m16276g(interfaceC5263v, abstractC6013p.m13808e());
            interfaceC1065e = (InterfaceC1065e) interfaceC5263v;
            interfaceC1065eCopy = interfaceC1065e.copy();
        } else {
            interfaceC1065e = null;
            interfaceC1065eCopy = null;
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < bArr.length) {
            if (interfaceC1065e != null) {
                interfaceC1065e.mo2666f(interfaceC1065eCopy);
            } else {
                abstractC6013p.m13806b();
                m16276g(interfaceC5263v, abstractC6013p.f26912b);
                m16276g(interfaceC5263v, abstractC6013p.m13808e());
            }
            i12++;
            AbstractC1064d.m2615C(i12, 0, bArr2);
            interfaceC5263v.mo11227e(0, 4, bArr2);
            interfaceC5263v.mo11225c(0, bArr2);
            int iMin = Math.min(iMo11228i, bArr.length - i11);
            AbstractC1064d.m2640a0(bArr2, iMin, 0, bArr, i11);
            i11 += iMin;
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: k */
    public int mo314k() {
        return 4;
    }

    /* JADX INFO: renamed from: l */
    public byte[] m16280l(int i11, byte[] bArr) throws C5265x {
        int i12;
        BigInteger bigIntegerM2606d;
        byte[] bArrM13810h;
        AbstractC6013p abstractC6013pM13816p;
        EnumC7719b0 enumC7719b0 = (EnumC7719b0) this.f32252d;
        InterfaceC5263v interfaceC5263v = (InterfaceC5263v) this.f32251c;
        if (i11 > bArr.length || i11 == 0) {
            throw new C5258q("input buffer too short");
        }
        if (this.f32250b) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, 0, bArr2, 0, i11);
            C6014q c6014q = new C6014q(0);
            loop0: while (true) {
                int iBitLength = ((C1384s) this.f32254f).f5643d.bitLength();
                while (true) {
                    bigIntegerM2606d = AbstractC1062b.m2606d(iBitLength, (SecureRandom) this.f32255s);
                    if (!bigIntegerM2606d.equals(AbstractC1062b.f4799a) && bigIntegerM2606d.compareTo(((C1384s) this.f32254f).f5643d) < 0) {
                        break;
                    }
                }
                bArrM13810h = c6014q.m13743w(((C1384s) this.f32254f).f5642c, bigIntegerM2606d).m13816p().m13810h(false);
                abstractC6013pM13816p = ((C1402y) ((AbstractC1393v) this.f32253e)).f5684c.m13815n(bigIntegerM2606d).m13816p();
                m16279j(interfaceC5263v, abstractC6013pM13816p, bArr2);
                for (int i13 = 0; i13 != i11; i13++) {
                    if (bArr2[i13] != bArr[i13]) {
                        break loop0;
                    }
                }
            }
            byte[] bArr3 = new byte[interfaceC5263v.mo11228i()];
            abstractC6013pM13816p.m13806b();
            m16276g(interfaceC5263v, abstractC6013pM13816p.f26912b);
            interfaceC5263v.mo11227e(0, i11, bArr);
            m16276g(interfaceC5263v, abstractC6013pM13816p.m13808e());
            interfaceC5263v.mo11225c(0, bArr3);
            return enumC7719b0.ordinal() != 1 ? AbstractC1064d.m2653n(bArrM13810h, bArr2, bArr3) : AbstractC1064d.m2653n(bArrM13810h, bArr3, bArr2);
        }
        int i14 = (this.f32249a * 2) + 1;
        byte[] bArr4 = new byte[i14];
        System.arraycopy(bArr, 0, bArr4, 0, i14);
        AbstractC6013p abstractC6013pM13765g = ((C1384s) this.f32254f).f5640a.m13765g(bArr4);
        if (abstractC6013pM13765g.m13815n(((C1384s) this.f32254f).f5644e).m13813l()) {
            throw new C5265x("[h]C1 at infinity");
        }
        AbstractC6013p abstractC6013pM13816p2 = abstractC6013pM13765g.m13815n(((C1399x) ((AbstractC1393v) this.f32253e)).f5673c).m13816p();
        int iMo11228i = interfaceC5263v.mo11228i();
        int i15 = (i11 - i14) - iMo11228i;
        byte[] bArr5 = new byte[i15];
        EnumC7719b0 enumC7719b1 = EnumC7719b0.C1C3C2;
        if (enumC7719b0 == enumC7719b1) {
            System.arraycopy(bArr, iMo11228i + i14, bArr5, 0, i15);
        } else {
            System.arraycopy(bArr, i14, bArr5, 0, i15);
        }
        m16279j(interfaceC5263v, abstractC6013pM13816p2, bArr5);
        int iMo11228i2 = interfaceC5263v.mo11228i();
        byte[] bArr6 = new byte[iMo11228i2];
        abstractC6013pM13816p2.m13806b();
        m16276g(interfaceC5263v, abstractC6013pM13816p2.f26912b);
        interfaceC5263v.mo11227e(0, i15, bArr5);
        m16276g(interfaceC5263v, abstractC6013pM13816p2.m13808e());
        interfaceC5263v.mo11225c(0, bArr6);
        int i16 = 0;
        if (enumC7719b0 == enumC7719b1) {
            i12 = 0;
            while (i16 != iMo11228i2) {
                i12 |= bArr6[i16] ^ bArr[i14 + i16];
                i16++;
            }
        } else {
            for (int i17 = 0; i17 != iMo11228i2; i17++) {
                i16 |= bArr6[i17] ^ bArr[(i14 + i15) + i17];
            }
            i12 = i16;
        }
        Arrays.fill(bArr4, (byte) 0);
        Arrays.fill(bArr6, (byte) 0);
        if (i12 == 0) {
            return bArr5;
        }
        Arrays.fill(bArr5, (byte) 0);
        throw new C5265x("invalid cipher text");
    }

    /* JADX INFO: renamed from: m */
    public void m16281m(InterfaceC5238g interfaceC5238g) {
        InterfaceC5238g interfaceC5238g2;
        if (interfaceC5238g == null) {
            return;
        }
        if (interfaceC5238g instanceof C1350g1) {
            C1350g1 c1350g1 = (C1350g1) interfaceC5238g;
            byte[] bArr = c1350g1.f5526b;
            System.arraycopy(bArr, 0, (byte[]) this.f32255s, 0, bArr.length);
            interfaceC5238g2 = c1350g1.f5525a;
        } else if (interfaceC5238g instanceof C1388t0) {
            byte[] bArr2 = ((C1388t0) interfaceC5238g).f5653a;
            if (bArr2.length != 32) {
                throw new IllegalArgumentException("Key length invalid. Key needs to be 32 byte - 256 bit!!!");
            }
            int[] iArr = new int[8];
            for (int i11 = 0; i11 != 8; i11++) {
                iArr[i11] = AbstractC1064d.m2621I(i11 * 4, bArr2);
            }
            this.f32253e = iArr;
            interfaceC5238g2 = null;
        } else {
            if (!(interfaceC5238g instanceof C1344e1)) {
                throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "invalid parameter passed to GOST28147 init - "));
            }
            C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
            byte[] bArr3 = c1344e1.f5515a;
            byte[] bArr4 = (byte[]) this.f32252d;
            System.arraycopy(bArr3, 0, bArr4, 0, bArr4.length);
            this.f32254f = bArr3;
            interfaceC5238g2 = c1344e1.f5516b;
        }
        m16281m(interfaceC5238g2);
    }

    @Override // h00.InterfaceC5227a0
    public void reset() {
        int i11 = 0;
        while (true) {
            byte[] bArr = (byte[]) this.f32251c;
            if (i11 >= bArr.length) {
                this.f32249a = 0;
                this.f32250b = true;
                return;
            } else {
                bArr[i11] = 0;
                i11++;
            }
        }
    }

    public C7721c0(InterfaceC5264w interfaceC5264w, EnumC7719b0 enumC7719b0) {
        if (enumC7719b0 == null) {
            throw new IllegalArgumentException("mode cannot be NULL");
        }
        this.f32251c = interfaceC5264w;
        this.f32252d = enumC7719b0;
    }
}
