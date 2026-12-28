package y00;

import b50.AbstractC1064d;
import c10.C1330a;
import c10.C1344e1;
import c10.C1388t0;
import g10.C5019d;
import h00.C5231c0;
import h00.C5258q;
import h00.C5265x;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: y00.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C12218q implements InterfaceC12202a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5232d f46322a;

    /* JADX INFO: renamed from: b */
    public int f46323b;

    /* JADX INFO: renamed from: c */
    public boolean f46324c;

    /* JADX INFO: renamed from: d */
    public byte[] f46325d;

    /* JADX INFO: renamed from: e */
    public byte[] f46326e;

    /* JADX INFO: renamed from: f */
    public final byte[] f46327f;

    /* JADX INFO: renamed from: g */
    public byte[] f46328g;

    /* JADX INFO: renamed from: h */
    public byte[] f46329h;

    /* JADX INFO: renamed from: i */
    public final byte[] f46330i;

    /* JADX INFO: renamed from: j */
    public final byte[] f46331j;

    /* JADX INFO: renamed from: k */
    public final byte[] f46332k;

    /* JADX INFO: renamed from: l */
    public final byte[] f46333l;

    /* JADX INFO: renamed from: m */
    public final C5019d f46334m = new C5019d((byte) 0, 6);

    /* JADX INFO: renamed from: n */
    public final C5019d f46335n = new C5019d((byte) 0, 6);

    /* JADX INFO: renamed from: o */
    public final int f46336o;

    public C12218q(InterfaceC5232d interfaceC5232d) {
        this.f46336o = 4;
        this.f46322a = interfaceC5232d;
        this.f46323b = interfaceC5232d.mo11673p();
        this.f46328g = new byte[interfaceC5232d.mo11673p()];
        this.f46325d = new byte[interfaceC5232d.mo11673p()];
        this.f46326e = new byte[interfaceC5232d.mo11673p()];
        this.f46327f = new byte[interfaceC5232d.mo11673p()];
        this.f46330i = new byte[interfaceC5232d.mo11673p()];
        this.f46331j = new byte[interfaceC5232d.mo11673p()];
        this.f46332k = new byte[interfaceC5232d.mo11673p()];
        this.f46333l = new byte[interfaceC5232d.mo11673p()];
        this.f46336o = 4;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: a */
    public final void mo21736a(boolean z9, InterfaceC5238g interfaceC5238g) throws IOException {
        C1388t0 c1388t0;
        byte[] bArrM2647h;
        byte[] bArr;
        boolean z11 = interfaceC5238g instanceof C1330a;
        InterfaceC5232d interfaceC5232d = this.f46322a;
        if (z11) {
            C1330a c1330a = (C1330a) interfaceC5238g;
            int i11 = c1330a.f5467d;
            if (i11 > 512 || i11 < 64 || i11 % 8 != 0) {
                throw new IllegalArgumentException("Invalid mac size specified");
            }
            bArrM2647h = AbstractC1064d.m2647h(c1330a.f5465b);
            this.f46323b = i11 / 8;
            this.f46325d = AbstractC1064d.m2647h(c1330a.f5464a);
            c1388t0 = c1330a.f5466c;
        } else {
            if (!(interfaceC5238g instanceof C1344e1)) {
                throw new IllegalArgumentException("invalid parameters passed to KCCM");
            }
            C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
            byte[] bArr2 = c1344e1.f5515a;
            this.f46323b = interfaceC5232d.mo11673p();
            this.f46325d = null;
            InterfaceC5238g interfaceC5238g2 = c1344e1.f5516b;
            if (interfaceC5238g2 == null) {
                c1388t0 = null;
            } else {
                if (!(interfaceC5238g2 instanceof C1388t0)) {
                    throw new IllegalArgumentException("invalid parameters passed to KCCM");
                }
                c1388t0 = (C1388t0) interfaceC5238g2;
            }
            bArrM2647h = bArr2;
        }
        if (bArrM2647h.length < interfaceC5232d.mo11673p()) {
            byte[] bArr3 = new byte[interfaceC5232d.mo11673p()];
            System.arraycopy(bArrM2647h, 0, bArr3, 0, bArrM2647h.length);
            bArrM2647h = bArr3;
        }
        if (z9 && (bArr = this.f46328g) != null && Arrays.equals(bArr, bArrM2647h)) {
            if (c1388t0 == null) {
                throw new IllegalArgumentException("cannot reuse nonce for KCCM encryption");
            }
            byte[] bArr4 = this.f46329h;
            if (bArr4 != null && AbstractC1064d.m2657r(bArr4, c1388t0.f5653a)) {
                throw new IllegalArgumentException("cannot reuse nonce for KCCM encryption");
            }
        }
        this.f46328g = bArrM2647h;
        if (c1388t0 != null) {
            this.f46329h = c1388t0.f5653a;
        }
        this.f46326e = new byte[this.f46323b];
        this.f46324c = z9;
        interfaceC5232d.mo11668a(true, c1388t0);
        m21775m();
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: b */
    public final String mo21737b() {
        return this.f46322a.mo11669b() + "/KCCM";
    }

    /* JADX WARN: Code duplicated, block: B:108:0x017e A[EDGE_INSN: B:108:0x017e->B:73:0x017e BREAK  A[LOOP:7: B:70:0x016d->B:72:0x0171], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0097 A[LOOP:0: B:34:0x0091->B:36:0x0097, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d5 A[LOOP:1: B:43:0x00d3->B:44:0x00d5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ea A[LOOP:2: B:46:0x00e4->B:48:0x00ea, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:53:0x0101 A[LOOP:3: B:51:0x00fb->B:53:0x0101, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x0113  */
    /* JADX WARN: Code duplicated, block: B:64:0x0140  */
    /* JADX WARN: Code duplicated, block: B:66:0x0147  */
    /* JADX WARN: Code duplicated, block: B:68:0x0155 A[LOOP:6: B:67:0x0153->B:68:0x0155, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x0171 A[LOOP:7: B:70:0x016d->B:72:0x0171, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x018b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0191  */
    /* JADX WARN: Code duplicated, block: B:78:0x0196  */
    /* JADX WARN: Code duplicated, block: B:80:0x019b  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a8 A[LOOP:8: B:81:0x01a6->B:82:0x01a8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:86:0x01c7 A[LOOP:9: B:84:0x01c3->B:86:0x01c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:89:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:94:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:96:0x0202  */
    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: c */
    public final int mo21738c(int i11, byte[] bArr) throws C5265x, IOException {
        String str;
        String binaryString;
        InterfaceC5232d interfaceC5232d;
        byte[] bArr2;
        boolean z9;
        byte[] bArr3;
        int i12;
        int i13;
        byte[] bArr4;
        int i14;
        int i15;
        int i16;
        byte[] bArr5;
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        byte[] bArrM12445j;
        int i24;
        int iMo11673p;
        int i25;
        int i26;
        int i27;
        C5019d c5019d = this.f46335n;
        byte[] bArrM12445j2 = c5019d.m12445j();
        int size = c5019d.size();
        if (bArrM12445j2.length < size) {
            throw new C5258q("input buffer too short");
        }
        C5019d c5019d2 = this.f46334m;
        int size2 = c5019d2.size();
        boolean z11 = size2 > 0;
        byte[] bArr6 = this.f46328g;
        int length = (bArr6.length - this.f46336o) - 1;
        byte[] bArr7 = this.f46330i;
        System.arraycopy(bArr6, 0, bArr7, 0, length);
        int size3 = c5019d.size() - (this.f46324c ? 0 : this.f46323b);
        byte[] bArr8 = this.f46331j;
        AbstractC1064d.m2618F(size3, 0, bArr8);
        System.arraycopy(bArr8, 0, bArr7, (this.f46328g.length - this.f46336o) - 1, 4);
        int length2 = bArr7.length - 1;
        int i28 = this.f46323b;
        StringBuilder sb2 = new StringBuilder();
        if (z11) {
            sb2.append("1");
        } else {
            sb2.append("0");
        }
        if (i28 == 8) {
            str = "010";
        } else if (i28 == 16) {
            str = "011";
        } else if (i28 == 32) {
            str = "100";
        } else {
            if (i28 != 48) {
                if (i28 == 64) {
                    str = "110";
                }
                binaryString = Integer.toBinaryString(this.f46336o - 1);
                while (binaryString.length() < 4) {
                    binaryString = new StringBuilder(binaryString).insert(0, "0").toString();
                }
                sb2.append(binaryString);
                bArr7[length2] = (byte) Integer.parseInt(sb2.toString(), 2);
                interfaceC5232d = this.f46322a;
                bArr2 = this.f46327f;
                interfaceC5232d.mo11674q(bArr7, bArr2, 0, 0);
                if (z11) {
                    AbstractC1064d.m2618F(size2, 0, bArr8);
                    bArrM12445j = c5019d2.m12445j();
                    if (size2 <= interfaceC5232d.mo11673p() - this.f46336o) {
                        for (i26 = 0; i26 < size2; i26++) {
                            int i29 = this.f46336o + i26;
                            bArr8[i29] = (byte) (bArr8[i29] ^ bArrM12445j[i26]);
                        }
                        for (i27 = 0; i27 < interfaceC5232d.mo11673p(); i27++) {
                            bArr2[i27] = (byte) (bArr2[i27] ^ bArr8[i27]);
                        }
                        interfaceC5232d.mo11674q(bArr2, bArr2, 0, 0);
                    } else {
                        for (i24 = 0; i24 < interfaceC5232d.mo11673p(); i24++) {
                            bArr2[i24] = (byte) (bArr2[i24] ^ bArr8[i24]);
                        }
                        interfaceC5232d.mo11674q(bArr2, bArr2, 0, 0);
                        iMo11673p = 0;
                        while (size2 > 0) {
                            for (i25 = 0; i25 < interfaceC5232d.mo11673p() && i25 < size2; i25++) {
                                bArr2[i25] = (byte) (bArr2[i25] ^ bArrM12445j[i25 + iMo11673p]);
                            }
                            interfaceC5232d.mo11674q(bArr2, bArr2, 0, 0);
                            iMo11673p += interfaceC5232d.mo11673p();
                            size2 -= interfaceC5232d.mo11673p();
                        }
                    }
                }
                z9 = this.f46324c;
                bArr3 = this.f46332k;
                if (z9) {
                    i12 = this.f46323b;
                    if (size >= i12) {
                        throw new C5265x("data too short");
                    }
                    i13 = size - i12;
                    if (bArr.length - i11 >= i13) {
                        throw new C5231c0("output buffer too short");
                    }
                    interfaceC5232d.mo11674q(this.f46328g, bArr3, 0, 0);
                    bArr4 = new byte[i13];
                    i14 = i13;
                    i15 = 0;
                    i16 = 0;
                    while (i14 > 0) {
                        int iMin = Math.min(i14, interfaceC5232d.mo11673p());
                        m21773k(bArrM12445j2, i15, iMin, bArr4, i16);
                        i14 -= iMin;
                        i15 += iMin;
                        i16 += iMin;
                    }
                    m21774l();
                    interfaceC5232d.mo11674q(bArr3, bArr8, 0, 0);
                    bArr5 = new byte[this.f46323b];
                    for (i17 = 0; i17 < this.f46323b; i17++) {
                        bArr5[i17] = (byte) (bArr8[i17] ^ bArrM12445j2[i15 + i17]);
                    }
                    m21772j(i13, bArr4);
                    System.arraycopy(bArr2, 0, this.f46326e, 0, this.f46323b);
                    if (AbstractC1064d.m2657r(this.f46326e, bArr5)) {
                        Arrays.fill(bArr4, (byte) 0);
                        throw new C5265x("mac check failed");
                    }
                    System.arraycopy(bArr4, 0, bArr, i11, i13);
                    m21775m();
                } else {
                    if (bArr.length - i11 >= this.f46323b + size) {
                        throw new C5231c0("output buffer too short");
                    }
                    m21772j(size, bArrM12445j2);
                    interfaceC5232d.mo11674q(this.f46328g, bArr3, 0, 0);
                    i18 = i11;
                    i19 = size;
                    i21 = 0;
                    while (i19 > 0) {
                        int iMin2 = Math.min(i19, interfaceC5232d.mo11673p());
                        m21773k(bArrM12445j2, i21, iMin2, bArr, i18);
                        i19 -= iMin2;
                        i21 += iMin2;
                        i18 += iMin2;
                    }
                    m21774l();
                    interfaceC5232d.mo11674q(bArr3, bArr8, 0, 0);
                    i22 = 0;
                    while (true) {
                        i23 = this.f46323b;
                        if (i22 < i23) {
                            break;
                        }
                        bArr[i18 + i22] = (byte) (bArr8[i22] ^ bArr2[i22]);
                        i22++;
                    }
                    System.arraycopy(bArr2, 0, this.f46326e, 0, i23);
                    m21775m();
                    i13 = size + this.f46323b;
                }
                m21775m();
                return i13;
            }
            str = "101";
        }
        sb2.append(str);
        binaryString = Integer.toBinaryString(this.f46336o - 1);
        while (binaryString.length() < 4) {
            binaryString = new StringBuilder(binaryString).insert(0, "0").toString();
        }
        sb2.append(binaryString);
        bArr7[length2] = (byte) Integer.parseInt(sb2.toString(), 2);
        interfaceC5232d = this.f46322a;
        bArr2 = this.f46327f;
        interfaceC5232d.mo11674q(bArr7, bArr2, 0, 0);
        if (z11) {
            AbstractC1064d.m2618F(size2, 0, bArr8);
            bArrM12445j = c5019d2.m12445j();
            if (size2 <= interfaceC5232d.mo11673p() - this.f46336o) {
                while (i26 < size2) {
                    int i210 = this.f46336o + i26;
                    bArr8[i210] = (byte) (bArr8[i210] ^ bArrM12445j[i26]);
                }
                while (i27 < interfaceC5232d.mo11673p()) {
                    bArr2[i27] = (byte) (bArr2[i27] ^ bArr8[i27]);
                }
                interfaceC5232d.mo11674q(bArr2, bArr2, 0, 0);
            } else {
                while (i24 < interfaceC5232d.mo11673p()) {
                    bArr2[i24] = (byte) (bArr2[i24] ^ bArr8[i24]);
                }
                interfaceC5232d.mo11674q(bArr2, bArr2, 0, 0);
                iMo11673p = 0;
                while (size2 > 0) {
                    while (i25 < interfaceC5232d.mo11673p()) {
                        bArr2[i25] = (byte) (bArr2[i25] ^ bArrM12445j[i25 + iMo11673p]);
                    }
                    interfaceC5232d.mo11674q(bArr2, bArr2, 0, 0);
                    iMo11673p += interfaceC5232d.mo11673p();
                    size2 -= interfaceC5232d.mo11673p();
                }
            }
        }
        z9 = this.f46324c;
        bArr3 = this.f46332k;
        if (z9) {
            i12 = this.f46323b;
            if (size >= i12) {
                throw new C5265x("data too short");
            }
            i13 = size - i12;
            if (bArr.length - i11 >= i13) {
                throw new C5231c0("output buffer too short");
            }
            interfaceC5232d.mo11674q(this.f46328g, bArr3, 0, 0);
            bArr4 = new byte[i13];
            i14 = i13;
            i15 = 0;
            i16 = 0;
            while (i14 > 0) {
                int iMin3 = Math.min(i14, interfaceC5232d.mo11673p());
                m21773k(bArrM12445j2, i15, iMin3, bArr4, i16);
                i14 -= iMin3;
                i15 += iMin3;
                i16 += iMin3;
            }
            m21774l();
            interfaceC5232d.mo11674q(bArr3, bArr8, 0, 0);
            bArr5 = new byte[this.f46323b];
            while (i17 < this.f46323b) {
                bArr5[i17] = (byte) (bArr8[i17] ^ bArrM12445j2[i15 + i17]);
            }
            m21772j(i13, bArr4);
            System.arraycopy(bArr2, 0, this.f46326e, 0, this.f46323b);
            if (AbstractC1064d.m2657r(this.f46326e, bArr5)) {
                Arrays.fill(bArr4, (byte) 0);
                throw new C5265x("mac check failed");
            }
            System.arraycopy(bArr4, 0, bArr, i11, i13);
            m21775m();
        } else {
            if (bArr.length - i11 >= this.f46323b + size) {
                throw new C5231c0("output buffer too short");
            }
            m21772j(size, bArrM12445j2);
            interfaceC5232d.mo11674q(this.f46328g, bArr3, 0, 0);
            i18 = i11;
            i19 = size;
            i21 = 0;
            while (i19 > 0) {
                int iMin4 = Math.min(i19, interfaceC5232d.mo11673p());
                m21773k(bArrM12445j2, i21, iMin4, bArr, i18);
                i19 -= iMin4;
                i21 += iMin4;
                i18 += iMin4;
            }
            m21774l();
            interfaceC5232d.mo11674q(bArr3, bArr8, 0, 0);
            i22 = 0;
            while (true) {
                i23 = this.f46323b;
                if (i22 < i23) {
                    break;
                    break;
                }
                bArr[i18 + i22] = (byte) (bArr8[i22] ^ bArr2[i22]);
                i22++;
            }
            System.arraycopy(bArr2, 0, this.f46326e, 0, i23);
            m21775m();
            i13 = size + this.f46323b;
        }
        m21775m();
        return i13;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: d */
    public final int mo21739d(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws IOException {
        if (bArr.length < i11 + i12) {
            throw new C5258q("input buffer too short");
        }
        this.f46335n.write(bArr, i11, i12);
        return 0;
    }

    @Override // y00.InterfaceC12202a
    /* JADX INFO: renamed from: e */
    public final InterfaceC5232d mo21735e() {
        return this.f46322a;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: f */
    public final int mo21740f(int i11) {
        return i11;
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: g */
    public final int mo21741g(int i11) {
        int size = this.f46335n.size() + i11;
        boolean z9 = this.f46324c;
        int i12 = this.f46323b;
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
        this.f46334m.write(bArr, i11, i12);
    }

    @Override // y00.InterfaceC12203b
    /* JADX INFO: renamed from: i */
    public final byte[] mo21743i() {
        return AbstractC1064d.m2647h(this.f46326e);
    }

    /* JADX INFO: renamed from: j */
    public final void m21772j(int i11, byte[] bArr) {
        byte[] bArr2;
        int i12 = 0;
        while (i11 > 0) {
            InterfaceC5232d interfaceC5232d = this.f46322a;
            int iMin = Math.min(i11, interfaceC5232d.mo11673p());
            int i13 = 0;
            while (true) {
                bArr2 = this.f46327f;
                if (i13 < iMin) {
                    bArr2[i13] = (byte) (bArr2[i13] ^ bArr[i12 + i13]);
                    i13++;
                }
            }
            interfaceC5232d.mo11674q(bArr2, bArr2, 0, 0);
            i11 -= iMin;
            i12 += iMin;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m21773k(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        m21774l();
        InterfaceC5232d interfaceC5232d = this.f46322a;
        byte[] bArr3 = this.f46332k;
        byte[] bArr4 = this.f46331j;
        interfaceC5232d.mo11674q(bArr3, bArr4, 0, 0);
        for (int i14 = 0; i14 < i12; i14++) {
            bArr2[i13 + i14] = (byte) (bArr4[i14] ^ bArr[i11 + i14]);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m21774l() {
        int i11 = 0;
        int i12 = 0;
        while (true) {
            byte[] bArr = this.f46333l;
            if (i11 >= bArr.length) {
                return;
            }
            byte[] bArr2 = this.f46332k;
            int i13 = (bArr2[i11] & 255) + (bArr[i11] & 255) + i12;
            bArr2[i11] = (byte) i13;
            i12 = i13 >>> 8;
            i11++;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m21775m() throws IOException {
        Arrays.fill(this.f46330i, (byte) 0);
        Arrays.fill(this.f46331j, (byte) 0);
        byte[] bArr = this.f46333l;
        Arrays.fill(bArr, (byte) 0);
        Arrays.fill(this.f46327f, (byte) 0);
        bArr[0] = 1;
        this.f46335n.reset();
        this.f46334m.reset();
        byte[] bArr2 = this.f46325d;
        if (bArr2 != null) {
            mo21742h(0, bArr2.length, bArr2);
        }
    }
}
