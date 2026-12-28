package j10;

import b50.AbstractC1062b;
import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.AbstractC1333b;
import c10.C1330a;
import c10.C1331a0;
import c10.C1344e1;
import c10.C1371n1;
import c10.C1372o;
import c10.C1375p;
import c10.C1384s;
import c10.C1388t0;
import c10.C1396w;
import c10.C1399x;
import c10.C1402y;
import c10.C1405z;
import com.samsung.android.ocr.AbstractC2834b;
import g00.AbstractC5006j;
import g00.C5003g;
import g00.C5005i;
import h00.AbstractC5254o;
import h00.AbstractC5260s;
import h00.C5265x;
import j20.AbstractC6013p;
import j20.C6014q;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import m00.AbstractC7036b;
import o00.C7716a;
import o00.C7732i;
import o00.C7740m;
import p403qr.C8642l;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8808z;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8783q;
import p522w9.AbstractC11188mb;
import p522w9.AbstractC11327u0;
import p536wz.AbstractC11574c;
import p599yz.C12921t;
import p625zz.C13228a;
import q00.AbstractC8471a;
import q00.C8472b;
import x00.C11594d;
import y00.C12204c;
import y00.C12214m;
import y00.C12222u;

/* JADX INFO: renamed from: j10.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5986b {

    /* JADX INFO: renamed from: a */
    public static final byte[] f26834a = AbstractC1071k.m2676d("openssh-key-v1\u0000");

    /* JADX INFO: renamed from: a */
    public static byte[] m13692a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArrM2659t = AbstractC1064d.m2659t(0, 32, bArr);
        C7732i c7732i = new C7732i();
        c7732i.mo12719a(false, new C1344e1(new C1388t0(0, bArrM2659t.length, bArrM2659t), new byte[8], 0, 8));
        byte[] bArr4 = new byte[64];
        c7732i.mo12717d(bArr4, 0, 64, bArr4, 0);
        byte[] bArrM2658s = AbstractC1064d.m2658s(32, bArr4);
        C11594d c11594d = new C11594d();
        c11594d.mo307a(new C1388t0(0, bArrM2658s.length, bArrM2658s));
        c11594d.mo311e(0, bArr2.length, bArr2);
        byte[] bArr5 = new byte[16];
        c11594d.mo309c(0, bArr5);
        Arrays.fill(bArrM2659t, (byte) 0);
        Arrays.fill(bArrM2658s, (byte) 0);
        Arrays.fill(bArr4, (byte) 0);
        if (!AbstractC1064d.m2657r(bArr5, bArr3)) {
            throw new IllegalStateException("unable to decrypt OpenSSH private key (bad passphrase or corrupted key)");
        }
        byte[] bArr6 = new byte[bArr2.length];
        c7732i.mo12717d(bArr2, 0, bArr2.length, bArr6, 0);
        return bArr6;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m13693b(C1388t0 c1388t0, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        C12214m c12214mM21755p = C12214m.m21755p(C7716a.m16260e());
        c12214mM21755p.mo21736a(false, new C1330a(c1388t0, 128, bArr, null));
        byte[] bArrM2652m = AbstractC1064d.m2652m(bArr2, bArr3);
        byte[] bArr4 = new byte[c12214mM21755p.mo21741g(bArrM2652m.length)];
        try {
            c12214mM21755p.mo21738c(c12214mM21755p.mo21739d(bArrM2652m, 0, bArrM2652m.length, bArr4, 0), bArr4);
            return bArr4;
        } catch (C5265x unused) {
            throw new IllegalStateException("unable to decrypt OpenSSH private key (bad passphrase or corrupted key)");
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m13694c(AbstractC1333b abstractC1333b) {
        if (abstractC1333b instanceof C1371n1) {
            AbstractC8792t abstractC8792tM22411s = AbstractC5987c.m13697a(abstractC1333b, null).m22411s();
            abstractC8792tM22411s.getClass();
            return abstractC8792tM22411s.getEncoded();
        }
        boolean z9 = abstractC1333b instanceof C1399x;
        int i11 = 1;
        byte[] bArr = f26834a;
        if (z9) {
            C1399x c1399x = (C1399x) abstractC1333b;
            BigInteger bigInteger = c1399x.f5673c;
            C1384s c1384s = c1399x.f5659b;
            String strM13705a = AbstractC5991g.m13705a(c1384s);
            if (strM13705a == null) {
                throw new IllegalArgumentException("unable to derive ssh curve name for ".concat(c1384s.f5640a.getClass().getName()));
            }
            AbstractC6013p abstractC6013pM13816p = new C6014q(0).m13743w(c1384s.f5642c, bigInteger).m13816p();
            C1402y c1402y = new C1402y(abstractC6013pM13816p, c1384s);
            C8642l c8642l = new C8642l((byte) 0, 21);
            ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) c8642l.f36396b;
            try {
                byteArrayOutputStream.write(bArr);
                c8642l.m17801V(AbstractC1071k.m2676d("none"));
                c8642l.m17801V(AbstractC1071k.m2676d("none"));
                c8642l.m17801V(AbstractC1071k.m2676d(""));
                c8642l.m17799T(1);
                c8642l.m17801V(AbstractC11188mb.m20486a(c1402y));
                C8642l c8642l2 = new C8642l((byte) 0, 21);
                int iNextInt = AbstractC5254o.m12722b().nextInt();
                c8642l2.m17799T(iNextInt);
                c8642l2.m17799T(iNextInt);
                c8642l2.m17801V(AbstractC1071k.m2676d("ecdsa-sha2-".concat(strM13705a)));
                c8642l2.m17801V(AbstractC1071k.m2676d(strM13705a));
                c8642l2.m17801V(abstractC6013pM13816p.m13810h(false));
                c8642l2.m17801V(bigInteger.toByteArray());
                c8642l2.m17801V(AbstractC1071k.m2676d(""));
                ByteArrayOutputStream byteArrayOutputStream2 = (ByteArrayOutputStream) c8642l2.f36396b;
                int size = byteArrayOutputStream2.size() % 8;
                if (size != 0) {
                    int i12 = 8 - size;
                    while (i11 <= i12) {
                        byteArrayOutputStream2.write(i11);
                        i11++;
                    }
                }
                c8642l.m17801V(byteArrayOutputStream2.toByteArray());
                return byteArrayOutputStream.toByteArray();
            } catch (IOException e2) {
                throw new IllegalStateException(e2.getMessage(), e2);
            }
        }
        if (abstractC1333b instanceof C1375p) {
            C1375p c1375p = (C1375p) abstractC1333b;
            BigInteger bigInteger2 = c1375p.f5589c;
            C1372o c1372o = (C1372o) c1375p.f220b;
            BigInteger bigInteger3 = c1372o.f5583a;
            BigInteger bigInteger4 = c1372o.f5585c;
            BigInteger bigIntegerModPow = bigInteger3.modPow(bigInteger2, bigInteger4);
            C8756h c8756h = new C8756h();
            c8756h.m17969a(C8768l.f36674e);
            c8756h.m17969a(new C8768l(bigInteger4));
            c8756h.m17969a(new C8768l(c1372o.f5584b));
            c8756h.m17969a(new C8768l(c1372o.f5583a));
            c8756h.m17969a(new C8768l(bigIntegerModPow));
            c8756h.m17969a(new C8768l(bigInteger2));
            try {
                C8737a1 c8737a1 = new C8737a1(c8756h);
                c8737a1.f36616c = -1;
                return c8737a1.getEncoded();
            } catch (Exception e11) {
                throw AbstractC1064d.m2614B(e11, "unable to encode DSAPrivateKeyParameters");
            }
        }
        if (!(abstractC1333b instanceof C1405z)) {
            throw new IllegalArgumentException("unable to convert " + abstractC1333b.getClass().getName() + " to openssh private key");
        }
        C1405z c1405z = (C1405z) abstractC1333b;
        C1331a0 c1331a0M3064a = c1405z.m3064a();
        C8642l c8642l3 = new C8642l((byte) 0, 21);
        ByteArrayOutputStream byteArrayOutputStream3 = (ByteArrayOutputStream) c8642l3.f36396b;
        try {
            byteArrayOutputStream3.write(bArr);
            c8642l3.m17801V(AbstractC1071k.m2676d("none"));
            c8642l3.m17801V(AbstractC1071k.m2676d("none"));
            c8642l3.m17801V(AbstractC1071k.m2676d(""));
            c8642l3.m17799T(1);
            c8642l3.m17801V(AbstractC11188mb.m20486a(c1331a0M3064a));
            C8642l c8642l4 = new C8642l((byte) 0, 21);
            int iNextInt2 = AbstractC5254o.m12722b().nextInt();
            c8642l4.m17799T(iNextInt2);
            c8642l4.m17799T(iNextInt2);
            c8642l4.m17801V(AbstractC1071k.m2676d("ssh-ed25519"));
            byte[] encoded = c1331a0M3064a.getEncoded();
            c8642l4.m17801V(encoded);
            c8642l4.m17801V(AbstractC1064d.m2652m(AbstractC1064d.m2647h(c1405z.f5688b), encoded));
            c8642l4.m17801V(AbstractC1071k.m2676d(""));
            ByteArrayOutputStream byteArrayOutputStream4 = (ByteArrayOutputStream) c8642l4.f36396b;
            int size2 = byteArrayOutputStream4.size() % 8;
            if (size2 != 0) {
                int i13 = 8 - size2;
                while (i11 <= i13) {
                    byteArrayOutputStream4.write(i11);
                    i11++;
                }
            }
            c8642l3.m17801V(byteArrayOutputStream4.toByteArray());
            return byteArrayOutputStream3.toByteArray();
        } catch (IOException e12) {
            throw new IllegalStateException(e12.getMessage(), e12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:173:0x03df  */
    /* JADX WARN: Code duplicated, block: B:175:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:177:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:180:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:182:0x03f6 A[LOOP:2: B:182:0x03f6->B:186:0x0403, LOOP_START, PHI: r7
      0x03f6: PHI (r7v8 int) = (r7v7 int), (r7v9 int) binds: [B:176:0x03e8, B:186:0x0403] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:184:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:186:0x0403 A[LOOP:2: B:182:0x03f6->B:186:0x0403, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:220:0x0410 A[EDGE_INSN: B:220:0x0410->B:189:0x0410 BREAK  A[LOOP:2: B:182:0x03f6->B:186:0x0403], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x040a A[SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static AbstractC1333b m13695d(byte[] bArr, byte[] bArr2) {
        int i11;
        char c11;
        int i12;
        byte[] bArrM2659t;
        AbstractC5260s c12222u;
        byte[] bArrM13696e;
        int i13;
        AbstractC1333b c1371n1;
        int iM13704d;
        int length;
        int i14;
        int i15;
        int i16;
        byte[] bArr3;
        int i17;
        C1384s c1384s;
        if (bArr[0] != 48) {
            C5990f c5990f = new C5990f(f26834a, bArr);
            String strM13703c = c5990f.m13703c();
            String strM13703c2 = c5990f.m13703c();
            byte[] bArrM13702b = c5990f.m13702b();
            if (c5990f.m13704d() != 1) {
                throw new IllegalStateException("multiple keys not supported");
            }
            AbstractC11188mb.m20487b(c5990f.m13702b());
            boolean zEquals = "none".equals(strM13703c);
            if (zEquals) {
                int iM13704d2 = c5990f.m13704d();
                if (iM13704d2 != 0) {
                    if (iM13704d2 >= 0) {
                        int length2 = bArr.length;
                        int i18 = c5990f.f26838a;
                        if (iM13704d2 <= length2 - i18) {
                            if (iM13704d2 % 8 != 0) {
                                throw new IllegalArgumentException("missing padding");
                            }
                            int i19 = i18 + iM13704d2;
                            c5990f.f26838a = i19;
                            if (iM13704d2 > 0 && (i17 = bArr[i19 - 1] & 255) > 0 && i17 < 8) {
                                i19 -= i17;
                                int i21 = i19;
                                int i22 = 1;
                                while (i22 <= i17) {
                                    if (i22 != (bArr[i21] & 255)) {
                                        throw new IllegalArgumentException("incorrect padding");
                                    }
                                    i22++;
                                    i21++;
                                }
                            }
                            bArrM13696e = AbstractC1064d.m2659t(i18, i19, bArr);
                        }
                    }
                    throw new IllegalArgumentException("not enough data for block");
                }
                bArrM13696e = new byte[0];
            } else {
                if (bArr2 == null) {
                    throw new IllegalStateException("passphrase required to decrypt encrypted OpenSSH private key");
                }
                if (!"bcrypt".equals(strM13703c2)) {
                    throw new IllegalStateException("unknown KDF for encrypted OpenSSH private key: ".concat(strM13703c2));
                }
                C5990f c5990f2 = new C5990f(bArrM13702b, 0);
                byte[] bArrM13702b2 = c5990f2.m13702b();
                int iM13704d3 = c5990f2.m13704d();
                if (c5990f2.f26838a < bArrM13702b.length) {
                    throw new IllegalArgumentException("kdfoptions has trailing data");
                }
                if (iM13704d3 <= 0) {
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(iM13704d3, "illegal bcrypt rounds: "));
                }
                byte[] bArrM13702b3 = c5990f.m13702b();
                if ("chacha20-poly1305@openssh.com".equals(strM13703c)) {
                    int length3 = bArr.length;
                    int i23 = c5990f.f26838a;
                    if (16 > length3 - i23) {
                        throw new IllegalArgumentException("not enough data for raw read");
                    }
                    int i24 = i23 + 16;
                    c5990f.f26838a = i24;
                    byte[] bArrM2659t2 = AbstractC1064d.m2659t(i23, i24, bArr);
                    byte[] bArrM17566e = C8472b.m17566e(bArr2, bArrM13702b2, iM13704d3, 64);
                    try {
                        bArrM13696e = m13692a(bArrM17566e, bArrM13702b3, bArrM2659t2);
                        Arrays.fill(bArrM17566e, (byte) 0);
                    } catch (Throwable th2) {
                        Arrays.fill(bArrM17566e, (byte) 0);
                        throw th2;
                    }
                } else {
                    if ("aes128-ctr".equals(strM13703c)) {
                        c11 = 0;
                        i12 = 16;
                        i11 = 16;
                    } else if ("aes192-ctr".equals(strM13703c)) {
                        c11 = 0;
                        i11 = 16;
                        i12 = 24;
                    } else {
                        if ("aes256-ctr".equals(strM13703c)) {
                            c11 = 0;
                            i11 = 16;
                        } else {
                            if ("aes128-cbc".equals(strM13703c)) {
                                i12 = 16;
                                i11 = 16;
                            } else if ("aes192-cbc".equals(strM13703c)) {
                                i11 = 16;
                                i12 = 24;
                            } else if ("aes256-cbc".equals(strM13703c)) {
                                i11 = 16;
                                i12 = 32;
                            } else if ("3des-cbc".equals(strM13703c)) {
                                i12 = 24;
                                c11 = 2;
                                i11 = 8;
                            } else {
                                i11 = 12;
                                if ("aes128-gcm@openssh.com".equals(strM13703c)) {
                                    c11 = 3;
                                    i12 = 16;
                                } else {
                                    if (!"aes256-gcm@openssh.com".equals(strM13703c)) {
                                        throw new IllegalStateException("unsupported cipher for encrypted OpenSSH private key: ".concat(strM13703c));
                                    }
                                    c11 = 3;
                                }
                            }
                            c11 = 1;
                        }
                        i12 = 32;
                    }
                    if (c11 == 3) {
                        int length4 = bArr.length;
                        int i25 = c5990f.f26838a;
                        if (16 > length4 - i25) {
                            throw new IllegalArgumentException("not enough data for raw read");
                        }
                        int i26 = i25 + 16;
                        c5990f.f26838a = i26;
                        bArrM2659t = AbstractC1064d.m2659t(i25, i26, bArr);
                    } else {
                        bArrM2659t = null;
                    }
                    int i27 = i12 + i11;
                    byte[] bArrM17566e2 = C8472b.m17566e(bArr2, bArrM13702b2, iM13704d3, i27);
                    C1388t0 c1388t0 = new C1388t0(0, i12, bArrM17566e2);
                    byte[] bArrM2659t3 = AbstractC1064d.m2659t(i12, i27, bArrM17566e2);
                    try {
                        if (c11 == 0) {
                            c12222u = new C12222u(C7716a.m16260e());
                        } else if (c11 != 1) {
                            if (c11 != 2) {
                                bArrM13696e = m13693b(c1388t0, bArrM2659t3, bArrM13702b3, bArrM2659t);
                            } else {
                                c12222u = new C12204c(new C7740m());
                            }
                            Arrays.fill(bArrM17566e2, (byte) 0);
                            Arrays.fill(bArrM2659t3, (byte) 0);
                        } else {
                            c12222u = new C12204c(C7716a.m16260e());
                        }
                        bArrM13696e = m13696e(c12222u, c1388t0, bArrM2659t3, bArrM13702b3);
                        Arrays.fill(bArrM17566e2, (byte) 0);
                        Arrays.fill(bArrM2659t3, (byte) 0);
                    } catch (Throwable th3) {
                        Arrays.fill(bArrM17566e2, (byte) 0);
                        Arrays.fill(bArrM2659t3, (byte) 0);
                        throw th3;
                    }
                }
            }
            if (c5990f.f26838a < c5990f.f26839b.length) {
                throw new IllegalArgumentException("decoded key has trailing data");
            }
            C5990f c5990f3 = new C5990f(bArrM13696e, 0);
            if (c5990f3.m13704d() != c5990f3.m13704d()) {
                throw new IllegalStateException("private key check values are not the same");
            }
            String strM13703c3 = c5990f3.m13703c();
            if (!"ssh-ed25519".equals(strM13703c3)) {
                if (strM13703c3.startsWith("ecdsa")) {
                    C8783q c8783q = (C8783q) AbstractC5991g.f26841b.get(AbstractC1071k.m2673a(c5990f3.m13702b()));
                    if (c8783q == null) {
                        throw new IllegalStateException("OID not found for: ".concat(strM13703c3));
                    }
                    C5005i c5005iM20848b = AbstractC11574c.m20848b(c8783q);
                    if (c5005iM20848b == null) {
                        throw new IllegalStateException(AbstractC2834b.m8495l("Curve not found for: ", c8783q));
                    }
                    c5990f3.m13702b();
                    BigInteger bigInteger = new BigInteger(1, c5990f3.m13702b());
                    C1396w c1396w = new C1396w(c5005iM20848b);
                    c1396w.f5662s = c8783q;
                    c1371n1 = new C1399x(bigInteger, c1396w);
                } else if (strM13703c3.startsWith("ssh-rsa")) {
                    i13 = 1;
                    BigInteger bigInteger2 = new BigInteger(1, c5990f3.m13702b());
                    BigInteger bigInteger3 = new BigInteger(1, c5990f3.m13702b());
                    BigInteger bigInteger4 = new BigInteger(1, c5990f3.m13702b());
                    BigInteger bigInteger5 = new BigInteger(1, c5990f3.m13702b());
                    BigInteger bigInteger6 = new BigInteger(1, c5990f3.m13702b());
                    BigInteger bigInteger7 = new BigInteger(1, c5990f3.m13702b());
                    BigInteger bigInteger8 = AbstractC1062b.f4800b;
                    c1371n1 = new C1371n1(bigInteger2, bigInteger3, bigInteger4, bigInteger6, bigInteger7, bigInteger4.remainder(bigInteger6.subtract(bigInteger8)), bigInteger4.remainder(bigInteger7.subtract(bigInteger8)), bigInteger5, false);
                } else {
                    i13 = 1;
                    c1371n1 = null;
                }
                iM13704d = c5990f3.m13704d();
                if (iM13704d >= 0) {
                    length = bArrM13696e.length;
                    i14 = c5990f3.f26838a;
                    if (iM13704d <= length - i14) {
                        i15 = i14 + iM13704d;
                        c5990f3.f26838a = i15;
                        if (zEquals) {
                            while (true) {
                                i16 = c5990f3.f26838a;
                                bArr3 = c5990f3.f26839b;
                                if (i16 < bArr3.length) {
                                    break;
                                }
                                if ((bArr3[i16] & 255) == i13) {
                                    throw new IllegalArgumentException("incorrect padding");
                                }
                                i13++;
                                c5990f3.f26838a = i16 + 1;
                            }
                        } else if (i15 < bArrM13696e.length) {
                            throw new IllegalArgumentException("private key block has trailing data");
                        }
                    }
                }
                throw new IllegalArgumentException("not enough data for block");
            }
            c5990f3.m13702b();
            byte[] bArrM13702b4 = c5990f3.m13702b();
            if (bArrM13702b4.length != 64) {
                throw new IllegalStateException("private key value of wrong length");
            }
            c1371n1 = new C1405z(bArrM13702b4, 0);
            i13 = 1;
            iM13704d = c5990f3.m13704d();
            if (iM13704d >= 0) {
                length = bArrM13696e.length;
                i14 = c5990f3.f26838a;
                if (iM13704d <= length - i14) {
                    i15 = i14 + iM13704d;
                    c5990f3.f26838a = i15;
                    if (zEquals) {
                        while (true) {
                            i16 = c5990f3.f26838a;
                            bArr3 = c5990f3.f26839b;
                            if (i16 < bArr3.length) {
                                break;
                                break;
                            }
                            if ((bArr3[i16] & 255) == i13) {
                                throw new IllegalArgumentException("incorrect padding");
                            }
                            i13++;
                            c5990f3.f26838a = i16 + 1;
                        }
                    } else if (i15 < bArrM13696e.length) {
                        throw new IllegalArgumentException("private key block has trailing data");
                    }
                }
            }
            throw new IllegalArgumentException("not enough data for block");
        }
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(bArr);
        if (abstractC8801wM18046D.size() == 6) {
            int i28 = 0;
            while (true) {
                if (i28 < abstractC8801wM18046D.size()) {
                    if (!(abstractC8801wM18046D.mo18042F(i28) instanceof C8768l)) {
                        break;
                    }
                    i28++;
                } else if (C8768l.m17994B(abstractC8801wM18046D.mo18042F(0)).m17998C().equals(AbstractC1062b.f4799a)) {
                    c1371n1 = new C1375p(C8768l.m17994B(abstractC8801wM18046D.mo18042F(5)).m17998C(), new C1372o(C8768l.m17994B(abstractC8801wM18046D.mo18042F(1)).m17998C(), C8768l.m17994B(abstractC8801wM18046D.mo18042F(2)).m17998C(), C8768l.m17994B(abstractC8801wM18046D.mo18042F(3)).m17998C()));
                }
            }
            c1371n1 = null;
        } else if (abstractC8801wM18046D.size() == 9) {
            int i29 = 0;
            while (true) {
                if (i29 < abstractC8801wM18046D.size()) {
                    if (!(abstractC8801wM18046D.mo18042F(i29) instanceof C8768l)) {
                        break;
                    }
                    i29++;
                } else if (C8768l.m17994B(abstractC8801wM18046D.mo18042F(0)).m17998C().equals(AbstractC1062b.f4799a)) {
                    C12921t c12921tM22413q = C12921t.m22413q(abstractC8801wM18046D);
                    c1371n1 = new C1371n1(c12921tM22413q.f47806b, c12921tM22413q.f47807c, c12921tM22413q.f47808d, c12921tM22413q.f47809e, c12921tM22413q.f47810f, c12921tM22413q.f47811s, c12921tM22413q.f47802H, c12921tM22413q.f47803L, false);
                }
            }
            c1371n1 = null;
        } else if (abstractC8801wM18046D.size() == 4 && (abstractC8801wM18046D.mo18042F(3) instanceof AbstractC8808z) && (abstractC8801wM18046D.mo18042F(2) instanceof AbstractC8808z)) {
            C13228a c13228aM22702q = C13228a.m22702q(abstractC8801wM18046D);
            AbstractC8792t abstractC8792tM22704s = c13228aM22702q.m22704s(0, -1);
            abstractC8792tM22704s.getClass();
            AbstractC8792t abstractC8792t = C5003g.m12418q(abstractC8792tM22704s).f23585a;
            if (abstractC8792t instanceof C8783q) {
                C8783q c8783qM18012F = C8783q.m18012F(abstractC8792t);
                AbstractC5006j abstractC5006j = (AbstractC5006j) AbstractC7036b.f30146c.get(c8783qM18012F);
                C5005i c5005iM12422d = abstractC5006j == null ? null : abstractC5006j.m12422d();
                if (c5005iM12422d == null) {
                    c5005iM12422d = AbstractC11327u0.m20574c(c8783qM18012F);
                }
                c1384s = new C1396w(c8783qM18012F, c5005iM12422d);
            } else {
                c1384s = new C1384s(C5005i.m12419q(abstractC8792t));
            }
            c1371n1 = new C1399x(c13228aM22702q.m22703r(), c1384s);
        } else {
            c1371n1 = null;
        }
        if (c1371n1 != null) {
            return c1371n1;
        }
        throw new IllegalArgumentException("unable to parse key");
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m13696e(AbstractC5260s abstractC5260s, C1388t0 c1388t0, byte[] bArr, byte[] bArr2) {
        abstractC5260s.mo11668a(false, new C1344e1(c1388t0, bArr, 0, bArr.length));
        int iMo11673p = abstractC5260s.mo11673p();
        if (bArr2.length % iMo11673p != 0) {
            throw new IllegalArgumentException("encrypted private key not a multiple of the cipher block size");
        }
        byte[] bArr3 = new byte[bArr2.length];
        for (int i11 = 0; i11 < bArr2.length; i11 += iMo11673p) {
            abstractC5260s.mo11674q(bArr2, bArr3, i11, i11);
        }
        return bArr3;
    }
}
