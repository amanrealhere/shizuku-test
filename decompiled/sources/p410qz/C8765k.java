package p410qz;

import b50.AbstractC1068h;
import com.samsung.android.lib.episode.EpisodeConstant;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import p036bq.C1192c;
import p233j4.C6095z;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10256s6;
import p545x9.AbstractC11793l7;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: qz.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C8765k extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    public final int f36663a;

    /* JADX INFO: renamed from: b */
    public final int f36664b;

    /* JADX INFO: renamed from: c */
    public final boolean f36665c;

    /* JADX INFO: renamed from: d */
    public final byte[] f36666d;

    public C8765k(InputStream inputStream) {
        this(inputStream, AbstractC11793l7.m21099b(inputStream), false);
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC8792t m17987d(int i11, C8785q1 c8785q1, byte[] bArr) throws IOException {
        boolean z9;
        try {
            switch (i11) {
                case 1:
                    if (c8785q1.m18024d() != 1) {
                        throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
                    }
                    byte b9 = (byte) c8785q1.read();
                    if (b9 == 0) {
                        return C8747e.f36633c;
                    }
                    return b9 == -1 ? C8747e.f36634d : new C8747e(b9);
                case 2:
                    return new C8768l(c8785q1.m18026h());
                case 3:
                    return AbstractC8741c.m17952B(c8785q1.m18026h());
                case 4:
                    return new C8805x0(c8785q1.m18026h());
                case 5:
                    if (c8785q1.m18024d() == 0) {
                        return C8799v0.f36735b;
                    }
                    throw new IllegalStateException("malformed NULL encoding encountered");
                case 6:
                    C8735a c8735a = C8783q.f36698c;
                    int iM18024d = c8785q1.m18024d();
                    C8783q.m18010C(iM18024d);
                    z9 = iM18024d <= bArr.length;
                    if (z9) {
                        c8785q1.m18025e(bArr);
                    } else {
                        bArr = c8785q1.m18026h();
                    }
                    return C8783q.m18011D(iM18024d, z9, bArr);
                case 7:
                    return new C8777o(new C8793t0(c8785q1.m18026h()));
                case 8:
                case 9:
                case 11:
                case 15:
                case 16:
                case 17:
                case 29:
                default:
                    throw new IOException("unknown tag " + i11 + " encountered");
                case 10:
                    return C8759i.m17973B(c8785q1);
                case 12:
                    return new C8749e1(c8785q1.m18026h());
                case 13:
                    C8735a c8735a2 = C8795u.f36725c;
                    int iM18024d2 = c8785q1.m18024d();
                    if (iM18024d2 > 4096) {
                        throw new IllegalArgumentException("exceeded relative OID contents length limit");
                    }
                    z9 = iM18024d2 <= bArr.length;
                    if (z9) {
                        c8785q1.m18025e(bArr);
                    } else {
                        bArr = c8785q1.m18026h();
                    }
                    return C8795u.m18035B(iM18024d2, z9, bArr);
                case 14:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case EpisodeConstant.B_VERSION_CODE /* 36 */:
                    throw new IOException("unsupported tag " + i11 + " encountered");
                case 18:
                    return new C8802w0(c8785q1.m18026h());
                case 19:
                    return new C8809z0(c8785q1.m18026h());
                case 20:
                    return new C8743c1(c8785q1.m18026h());
                case 21:
                    return new C8755g1(c8785q1.m18026h());
                case 22:
                    return new C8796u0(c8785q1.m18026h());
                case 23:
                    return C8736a0.m17937B(c8785q1.m18026h());
                case 24:
                    return C8762j.m17977D(c8785q1.m18026h());
                case 25:
                    return new C8793t0(c8785q1.m18026h());
                case 26:
                    return new C8758h1(c8785q1.m18026h());
                case 27:
                    return new C8787r0(c8785q1.m18026h());
                case 28:
                    return new C8752f1(c8785q1.m18026h());
                case 30:
                    return C8775n0.m18008B(c8785q1);
            }
        } catch (IllegalArgumentException e2) {
            throw new C6095z(1, e2, e2.getMessage());
        } catch (IllegalStateException e11) {
            throw new C6095z(1, e11, e11.getMessage());
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m17988h(InputStream inputStream, int i11) {
        int i12 = i11 & 31;
        if (i12 != 31) {
            return i12;
        }
        int i13 = inputStream.read();
        if (i13 < 31) {
            if (i13 < 0) {
                throw new EOFException("EOF found inside tag value.");
            }
            throw new IOException("corrupted stream - high tag number < 31 found");
        }
        int i14 = i13 & 127;
        if (i14 == 0) {
            throw new IOException("corrupted stream - invalid high tag number found");
        }
        while ((i13 & 128) != 0) {
            if ((i14 >>> 24) != 0) {
                throw new IOException("Tag number more than 31 bits");
            }
            int i15 = i14 << 7;
            int i16 = inputStream.read();
            if (i16 < 0) {
                throw new EOFException("EOF found inside tag value.");
            }
            i14 = i15 | (i16 & 127);
            i13 = i16;
        }
        return i14;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC8792t m17989a(int i11, int i12, int i13) throws IOException {
        int i14 = this.f36664b;
        if (i13 > i14) {
            throw new C6095z(AbstractC6317a.m14163g(i13, i14, "corrupted stream - out of bounds length found: ", " > "));
        }
        C8785q1 c8785q1 = new C8785q1(this, i13, i13);
        if ((i11 & 224) == 0) {
            return m17987d(i12, c8785q1, this.f36666d);
        }
        int i15 = i11 & 192;
        int i16 = 0;
        if (i15 != 0) {
            if ((i11 & 32) == 0) {
                return new C8779o1(4, i15, i12, new C8805x0(c8785q1.m18026h()));
            }
            C8756h c8756hM17992l = m17992l(c8785q1);
            return c8756hM17992l.f36649b == 1 ? new C8779o1(3, i15, i12, c8756hM17992l.m17970c(0)) : new C8779o1(4, i15, i12, AbstractC8767k1.m17993a(c8756hM17992l));
        }
        if (i12 == 3) {
            C8756h c8756hM17992l2 = m17992l(c8785q1);
            int i17 = c8756hM17992l2.f36649b;
            AbstractC8741c[] abstractC8741cArr = new AbstractC8741c[i17];
            while (i16 != i17) {
                InterfaceC8753g interfaceC8753gM17970c = c8756hM17992l2.m17970c(i16);
                if (!(interfaceC8753gM17970c instanceof AbstractC8741c)) {
                    throw new C6095z("unknown object encountered in constructed BIT STRING: " + interfaceC8753gM17970c.getClass());
                }
                abstractC8741cArr[i16] = (AbstractC8741c) interfaceC8753gM17970c;
                i16++;
            }
            return new C8739b0(abstractC8741cArr);
        }
        if (i12 == 4) {
            C8756h c8756hM17992l3 = m17992l(c8785q1);
            int i18 = c8756hM17992l3.f36649b;
            AbstractC8786r[] abstractC8786rArr = new AbstractC8786r[i18];
            while (i16 != i18) {
                InterfaceC8753g interfaceC8753gM17970c2 = c8756hM17992l3.m17970c(i16);
                if (!(interfaceC8753gM17970c2 instanceof AbstractC8786r)) {
                    throw new C6095z("unknown object encountered in constructed OCTET STRING: " + interfaceC8753gM17970c2.getClass());
                }
                abstractC8786rArr[i16] = (AbstractC8786r) interfaceC8753gM17970c2;
                i16++;
            }
            return new C8748e0(C8748e0.m17964C(abstractC8786rArr), abstractC8786rArr);
        }
        if (i12 == 8) {
            return new C8784q0(AbstractC8767k1.m17993a(m17992l(c8785q1)), 1);
        }
        if (i12 != 16) {
            if (i12 != 17) {
                throw new IOException(AbstractC8471a.m17546g(i12, "unknown tag ", " encountered"));
            }
            C8756h c8756hM17992l4 = m17992l(c8785q1);
            C8773m1 c8773m1 = AbstractC8767k1.f36670a;
            if (c8756hM17992l4.f36649b < 1) {
                return AbstractC8767k1.f36671b;
            }
            C8776n1 c8776n1 = new C8776n1(c8756hM17992l4, false);
            c8776n1.f36691d = -1;
            return c8776n1;
        }
        if (c8785q1.m18024d() < 1) {
            return AbstractC8767k1.f36670a;
        }
        if (!this.f36665c) {
            return AbstractC8767k1.m17993a(m17992l(c8785q1));
        }
        byte[] bArrM18026h = c8785q1.m18026h();
        int i19 = this.f36663a;
        if (i19 > 0) {
            return new C8797u1(bArrM18026h, i19 - 1);
        }
        throw new C6095z("maximum nested construction level reached");
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC8792t m17990e() {
        int i11 = read();
        if (i11 <= 0) {
            if (i11 != 0) {
                return null;
            }
            throw new IOException("unexpected end-of-contents marker");
        }
        int iM17988h = m17988h(this, i11);
        int i12 = read();
        if ((i12 >>> 7) != 0) {
            if (128 == i12) {
                i12 = -1;
            } else {
                if (i12 < 0) {
                    throw new EOFException("EOF found when length expected");
                }
                if (255 == i12) {
                    throw new IOException("invalid long form definite-length 0xFF");
                }
                int i13 = i12 & 127;
                int i14 = 0;
                int i15 = 0;
                do {
                    int i16 = read();
                    if (i16 < 0) {
                        throw new EOFException("EOF found reading length");
                    }
                    if ((i14 >>> 23) != 0) {
                        throw new IOException("long form definite-length more than 31 bits");
                    }
                    i14 = (i14 << 8) + i16;
                    i15++;
                } while (i15 < i13);
                i12 = i14;
            }
        }
        if (i12 >= 0) {
            try {
                return m17989a(i11, iM17988h, i12);
            } catch (IllegalArgumentException e2) {
                throw new C6095z(1, e2, "corrupted stream detected");
            }
        }
        if ((i11 & 32) == 0) {
            throw new IOException("indefinite-length primitive encoding encountered");
        }
        int i17 = this.f36664b;
        C8791s1 c8791s1 = new C8791s1(this, i17);
        int i18 = this.f36663a;
        if (i18 <= 0) {
            throw new C6095z("maximum nested construction level reached");
        }
        C1192c c1192c = new C1192c(c8791s1, i18 - 1, i17, this.f36666d);
        int i19 = i11 & 192;
        if (i19 != 0) {
            return c1192c.m2882n(i19, iM17988h);
        }
        if (iM17988h == 3) {
            return C8742c0.m17960a(c1192c);
        }
        if (iM17988h == 4) {
            return new C8748e0(AbstractC10256s6.m19524a(new C8772m0(c1192c)), null);
        }
        if (iM17988h == 8) {
            return C8757h0.m17972a(c1192c);
        }
        if (iM17988h == 16) {
            return new C8754g0(c1192c.m2884q());
        }
        if (iM17988h == 17) {
            return new C8760i0(c1192c.m2884q(), false);
        }
        throw new IOException("unknown BER object encountered");
    }

    /* JADX INFO: renamed from: j */
    public final C8756h m17991j() {
        AbstractC8792t abstractC8792tM17990e = m17990e();
        if (abstractC8792tM17990e == null) {
            return new C8756h(0);
        }
        C8756h c8756h = new C8756h();
        do {
            c8756h.m17969a(abstractC8792tM17990e);
            abstractC8792tM17990e = m17990e();
        } while (abstractC8792tM17990e != null);
        return c8756h;
    }

    /* JADX INFO: renamed from: l */
    public final C8756h m17992l(C8785q1 c8785q1) throws C6095z {
        int iM18024d = c8785q1.m18024d();
        if (iM18024d < 1) {
            return new C8756h(0);
        }
        int i11 = this.f36663a;
        if (i11 <= 0) {
            throw new C6095z("maximum nested construction level reached");
        }
        return new C8765k(c8785q1, i11 - 1, iM18024d, this.f36665c, this.f36666d).m17991j();
    }

    public C8765k(InputStream inputStream, int i11, int i12, boolean z9, byte[] bArr) {
        super(inputStream);
        this.f36663a = i11;
        this.f36664b = i12;
        this.f36665c = z9;
        this.f36666d = bArr;
    }

    public C8765k(InputStream inputStream, int i11, boolean z9) {
        this(inputStream, Math.max(0, AbstractC1068h.m2667a(64, "org.bouncycastle.asn1.max_cons_depth")), i11, z9, new byte[16]);
    }

    public C8765k(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length, false);
    }

    public C8765k(byte[] bArr, int i11) {
        this(new ByteArrayInputStream(bArr), i11, bArr.length, true, new byte[16]);
    }
}
