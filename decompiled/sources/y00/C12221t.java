package y00;

import b50.AbstractC1064d;
import c10.C1330a;
import c10.C1344e1;
import c10.C1388t0;
import h00.C5231c0;
import h00.C5258q;
import h00.C5265x;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.util.Arrays;
import java.util.Vector;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: y00.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C12221t implements InterfaceC12202a {

    /* JADX INFO: renamed from: a */
    public InterfaceC5232d f46356a;

    /* JADX INFO: renamed from: b */
    public InterfaceC5232d f46357b;

    /* JADX INFO: renamed from: c */
    public boolean f46358c;

    /* JADX INFO: renamed from: d */
    public int f46359d;

    /* JADX INFO: renamed from: e */
    public byte[] f46360e;

    /* JADX INFO: renamed from: f */
    public Vector f46361f;

    /* JADX INFO: renamed from: g */
    public byte[] f46362g;

    /* JADX INFO: renamed from: h */
    public byte[] f46363h;

    /* JADX INFO: renamed from: i */
    public byte[] f46364i;

    /* JADX INFO: renamed from: j */
    public byte[] f46365j;

    /* JADX INFO: renamed from: k */
    public byte[] f46366k;

    /* JADX INFO: renamed from: l */
    public byte[] f46367l;

    /* JADX INFO: renamed from: m */
    public byte[] f46368m;

    /* JADX INFO: renamed from: n */
    public byte[] f46369n;

    /* JADX INFO: renamed from: o */
    public byte[] f46370o;

    /* JADX INFO: renamed from: p */
    public int f46371p;

    /* JADX INFO: renamed from: q */
    public int f46372q;

    /* JADX INFO: renamed from: r */
    public long f46373r;

    /* JADX INFO: renamed from: s */
    public long f46374s;

    /* JADX INFO: renamed from: t */
    public byte[] f46375t;

    /* JADX INFO: renamed from: u */
    public byte[] f46376u;

    /* JADX INFO: renamed from: v */
    public byte[] f46377v;

    /* JADX INFO: renamed from: w */
    public byte[] f46378w;

    /* JADX INFO: renamed from: x */
    public byte[] f46379x;

    /* JADX INFO: renamed from: j */
    public static byte[] m21779j(byte[] bArr) {
        int i11 = 16;
        byte[] bArr2 = new byte[16];
        int i12 = 0;
        while (true) {
            i11--;
            if (i11 < 0) {
                bArr2[15] = (byte) (bArr2[15] ^ (135 >>> ((1 - i12) << 3)));
                return bArr2;
            }
            int i13 = bArr[i11] & 255;
            bArr2[i11] = (byte) (i12 | (i13 << 1));
            i12 = (i13 >>> 7) & 1;
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m21780k(int i11, byte[] bArr) {
        bArr[i11] = -128;
        while (true) {
            i11++;
            if (i11 >= 16) {
                return;
            } else {
                bArr[i11] = 0;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m21781m(byte[] bArr, byte[] bArr2) {
        AbstractC1064d.m2638Z(16, bArr2, bArr);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: a */
    public final void mo21736a(boolean z9, InterfaceC5238g interfaceC5238g) {
        byte[] bArrM2647h;
        C1388t0 c1388t0;
        byte[] bArr;
        byte[] bArr2 = this.f46366k;
        byte[] bArr3 = this.f46365j;
        InterfaceC5232d interfaceC5232d = this.f46356a;
        boolean z11 = this.f46358c;
        this.f46358c = z9;
        this.f46379x = null;
        if (interfaceC5238g instanceof C1330a) {
            C1330a c1330a = (C1330a) interfaceC5238g;
            bArrM2647h = AbstractC1064d.m2647h(c1330a.f5465b);
            this.f46360e = AbstractC1064d.m2647h(c1330a.f5464a);
            int i11 = c1330a.f5467d;
            if (i11 < 64 || i11 > 128 || i11 % 8 != 0) {
                throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Invalid value for MAC size: "));
            }
            this.f46359d = i11 / 8;
            c1388t0 = c1330a.f5466c;
        } else {
            if (!(interfaceC5238g instanceof C1344e1)) {
                throw new IllegalArgumentException("invalid parameters passed to OCB");
            }
            C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
            bArrM2647h = c1344e1.f5515a;
            this.f46360e = null;
            this.f46359d = 16;
            c1388t0 = (C1388t0) c1344e1.f5516b;
        }
        this.f46369n = new byte[16];
        this.f46370o = new byte[z9 ? 16 : this.f46359d + 16];
        if (bArrM2647h == null) {
            bArrM2647h = new byte[0];
        }
        if (bArrM2647h.length > 15) {
            throw new IllegalArgumentException("IV must be no more than 15 bytes");
        }
        if (z9 && (bArr = this.f46367l) != null && Arrays.equals(bArr, bArrM2647h)) {
            if (c1388t0 == null) {
                throw new IllegalArgumentException("cannot reuse nonce for OCB encryption");
            }
            if (Arrays.equals(this.f46368m, c1388t0.f5653a)) {
                throw new IllegalArgumentException("cannot reuse nonce for OCB encryption");
            }
        }
        this.f46367l = bArrM2647h;
        if (c1388t0 != null) {
            this.f46368m = c1388t0.f5653a;
        }
        if (c1388t0 != null) {
            interfaceC5232d.mo11668a(true, c1388t0);
            this.f46357b.mo11668a(z9, c1388t0);
            this.f46364i = null;
        } else if (z11 != z9) {
            throw new IllegalArgumentException("cannot change encrypting state without providing key.");
        }
        byte[] bArr4 = new byte[16];
        this.f46362g = bArr4;
        interfaceC5232d.mo11674q(bArr4, bArr4, 0, 0);
        this.f46363h = m21779j(this.f46362g);
        Vector vector = new Vector();
        this.f46361f = vector;
        vector.addElement(m21779j(this.f46363h));
        byte[] bArr5 = new byte[16];
        System.arraycopy(bArrM2647h, 0, bArr5, 16 - bArrM2647h.length, bArrM2647h.length);
        bArr5[0] = (byte) (this.f46359d << 4);
        int length = 15 - bArrM2647h.length;
        bArr5[length] = (byte) (bArr5[length] | 1);
        byte b9 = bArr5[15];
        int i12 = b9 & 63;
        bArr5[15] = (byte) (b9 & 192);
        byte[] bArr6 = this.f46364i;
        if (bArr6 == null || !Arrays.equals(bArr5, bArr6)) {
            byte[] bArr7 = new byte[16];
            this.f46364i = bArr5;
            interfaceC5232d.mo11674q(bArr5, bArr7, 0, 0);
            System.arraycopy(bArr7, 0, bArr3, 0, 16);
            int i13 = 0;
            while (i13 < 8) {
                int i14 = i13 + 16;
                byte b11 = bArr7[i13];
                i13++;
                bArr3[i14] = (byte) (b11 ^ bArr7[i13]);
            }
        }
        int i15 = i12 % 8;
        int i16 = i12 / 8;
        if (i15 == 0) {
            System.arraycopy(bArr3, i16, bArr2, 0, 16);
        } else {
            for (int i17 = 0; i17 < 16; i17++) {
                int i18 = bArr3[i16] & 255;
                i16++;
                bArr2[i17] = (byte) ((i18 << i15) | ((bArr3[i16] & 255) >>> (8 - i15)));
            }
        }
        this.f46371p = 0;
        this.f46372q = 0;
        this.f46373r = 0L;
        this.f46374s = 0L;
        this.f46375t = new byte[16];
        this.f46376u = new byte[16];
        System.arraycopy(bArr2, 0, this.f46377v, 0, 16);
        this.f46378w = new byte[16];
        byte[] bArr8 = this.f46360e;
        if (bArr8 != null) {
            mo21742h(0, bArr8.length, bArr8);
        }
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: b */
    public final String mo21737b() {
        return this.f46357b.mo11669b() + "/OCB";
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: c */
    public final int mo21738c(int i11, byte[] bArr) throws C5265x {
        byte[] bArr2;
        InterfaceC5232d interfaceC5232d = this.f46356a;
        byte[] bArr3 = this.f46377v;
        if (this.f46358c) {
            bArr2 = null;
        } else {
            int i12 = this.f46372q;
            int i13 = this.f46359d;
            if (i12 < i13) {
                throw new C5265x("data too short");
            }
            int i14 = i12 - i13;
            this.f46372q = i14;
            bArr2 = new byte[i13];
            System.arraycopy(this.f46370o, i14, bArr2, 0, i13);
        }
        int i15 = this.f46371p;
        if (i15 > 0) {
            m21780k(i15, this.f46369n);
            m21781m(this.f46375t, this.f46362g);
            m21781m(this.f46369n, this.f46375t);
            byte[] bArr4 = this.f46369n;
            interfaceC5232d.mo11674q(bArr4, bArr4, 0, 0);
            m21781m(this.f46376u, this.f46369n);
        }
        int i16 = this.f46372q;
        if (i16 > 0) {
            if (this.f46358c) {
                m21780k(i16, this.f46370o);
                m21781m(this.f46378w, this.f46370o);
            }
            m21781m(bArr3, this.f46362g);
            byte[] bArr5 = new byte[16];
            interfaceC5232d.mo11674q(bArr3, bArr5, 0, 0);
            m21781m(this.f46370o, bArr5);
            int length = bArr.length;
            int i17 = this.f46372q;
            if (length < i11 + i17) {
                throw new C5231c0("Output buffer too short");
            }
            System.arraycopy(this.f46370o, 0, bArr, i11, i17);
            if (!this.f46358c) {
                m21780k(this.f46372q, this.f46370o);
                m21781m(this.f46378w, this.f46370o);
            }
        }
        m21781m(this.f46378w, bArr3);
        m21781m(this.f46378w, this.f46363h);
        byte[] bArr6 = this.f46378w;
        interfaceC5232d.mo11674q(bArr6, bArr6, 0, 0);
        m21781m(this.f46378w, this.f46376u);
        int i18 = this.f46359d;
        byte[] bArr7 = new byte[i18];
        this.f46379x = bArr7;
        System.arraycopy(this.f46378w, 0, bArr7, 0, i18);
        int i19 = this.f46372q;
        if (this.f46358c) {
            int length2 = bArr.length;
            int i21 = i11 + i19;
            int i22 = this.f46359d;
            if (length2 < i21 + i22) {
                throw new C5231c0("Output buffer too short");
            }
            System.arraycopy(this.f46379x, 0, bArr, i21, i22);
            i19 += this.f46359d;
        } else if (!AbstractC1064d.m2657r(this.f46379x, bArr2)) {
            throw new C5265x("mac check in OCB failed");
        }
        interfaceC5232d.reset();
        this.f46357b.reset();
        byte[] bArr8 = this.f46369n;
        if (bArr8 != null) {
            Arrays.fill(bArr8, (byte) 0);
        }
        byte[] bArr9 = this.f46370o;
        if (bArr9 != null) {
            Arrays.fill(bArr9, (byte) 0);
        }
        this.f46371p = 0;
        this.f46372q = 0;
        this.f46373r = 0L;
        this.f46374s = 0L;
        byte[] bArr10 = this.f46375t;
        if (bArr10 != null) {
            Arrays.fill(bArr10, (byte) 0);
        }
        byte[] bArr11 = this.f46376u;
        if (bArr11 != null) {
            Arrays.fill(bArr11, (byte) 0);
        }
        System.arraycopy(this.f46366k, 0, bArr3, 0, 16);
        byte[] bArr12 = this.f46378w;
        if (bArr12 != null) {
            Arrays.fill(bArr12, (byte) 0);
        }
        byte[] bArr13 = this.f46360e;
        if (bArr13 != null) {
            mo21742h(0, bArr13.length, bArr13);
        }
        return i19;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: d */
    public final int mo21739d(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        if (bArr.length < i11 + i12) {
            throw new C5258q("Input buffer too short");
        }
        if (bArr == bArr2 && AbstractC1064d.m2633U(i11, i12, i13, mo21740f(i12))) {
            bArr = new byte[i12];
            System.arraycopy(bArr2, i11, bArr, 0, i12);
            i11 = 0;
        }
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15++) {
            byte[] bArr3 = this.f46370o;
            int i16 = this.f46372q;
            bArr3[i16] = bArr[i11 + i15];
            int i17 = i16 + 1;
            this.f46372q = i17;
            if (i17 == bArr3.length) {
                int i18 = i13 + i14;
                byte[] bArr4 = this.f46377v;
                if (bArr2.length < i18 + 16) {
                    throw new C5231c0("Output buffer too short");
                }
                if (this.f46358c) {
                    m21781m(this.f46378w, bArr3);
                    this.f46372q = 0;
                }
                long j11 = this.f46374s + 1;
                this.f46374s = j11;
                m21781m(bArr4, m21782l(Long.numberOfTrailingZeros(j11)));
                m21781m(this.f46370o, bArr4);
                InterfaceC5232d interfaceC5232d = this.f46357b;
                byte[] bArr5 = this.f46370o;
                interfaceC5232d.mo11674q(bArr5, bArr5, 0, 0);
                m21781m(this.f46370o, bArr4);
                System.arraycopy(this.f46370o, 0, bArr2, i18, 16);
                if (!this.f46358c) {
                    m21781m(this.f46378w, this.f46370o);
                    byte[] bArr6 = this.f46370o;
                    System.arraycopy(bArr6, 16, bArr6, 0, this.f46359d);
                    this.f46372q = this.f46359d;
                }
                i14 += 16;
            }
        }
        return i14;
    }

    @Override // y00.InterfaceC12202a
    /* JADX INFO: renamed from: e */
    public final InterfaceC5232d mo21735e() {
        return this.f46357b;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: f */
    public final int mo21740f(int i11) {
        int i12 = i11 + this.f46372q;
        if (!this.f46358c) {
            int i13 = this.f46359d;
            if (i12 < i13) {
                return 0;
            }
            i12 -= i13;
        }
        return i12 - (i12 % 16);
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: g */
    public final int mo21741g(int i11) {
        int i12 = i11 + this.f46372q;
        boolean z9 = this.f46358c;
        int i13 = this.f46359d;
        if (z9) {
            return i12 + i13;
        }
        if (i12 < i13) {
            return 0;
        }
        return i12 - i13;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: h */
    public final void mo21742h(int i11, int i12, byte[] bArr) {
        for (int i13 = 0; i13 < i12; i13++) {
            byte[] bArr2 = this.f46369n;
            int i14 = this.f46371p;
            bArr2[i14] = bArr[i11 + i13];
            int i15 = i14 + 1;
            this.f46371p = i15;
            if (i15 == bArr2.length) {
                long j11 = this.f46373r + 1;
                this.f46373r = j11;
                m21781m(this.f46375t, m21782l(Long.numberOfTrailingZeros(j11)));
                m21781m(this.f46369n, this.f46375t);
                InterfaceC5232d interfaceC5232d = this.f46356a;
                byte[] bArr3 = this.f46369n;
                interfaceC5232d.mo11674q(bArr3, bArr3, 0, 0);
                m21781m(this.f46376u, this.f46369n);
                this.f46371p = 0;
            }
        }
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: i */
    public final byte[] mo21743i() {
        byte[] bArr = this.f46379x;
        return bArr == null ? new byte[this.f46359d] : AbstractC1064d.m2647h(bArr);
    }

    /* JADX INFO: renamed from: l */
    public final byte[] m21782l(int i11) {
        while (i11 >= this.f46361f.size()) {
            Vector vector = this.f46361f;
            vector.addElement(m21779j((byte[]) vector.lastElement()));
        }
        return (byte[]) this.f46361f.elementAt(i11);
    }
}
