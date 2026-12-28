package p227iz;

import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p253jz.AbstractC6246a;
import p253jz.AbstractC6247b;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;
import p566xx.AbstractC12151a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: iz.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5906g implements InterfaceC5908i, InterfaceC5907h, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a */
    public C5919t f26511a;

    /* JADX INFO: renamed from: b */
    public long f26512b;

    @Override // p227iz.InterfaceC5907h
    /* JADX INFO: renamed from: A */
    public final /* bridge */ /* synthetic */ InterfaceC5907h mo13504A(C5909j c5909j) {
        m13519W(c5909j);
        return this;
    }

    @Override // p227iz.InterfaceC5907h
    /* JADX INFO: renamed from: C */
    public final /* bridge */ /* synthetic */ InterfaceC5907h mo13505C(String str) {
        m13537k0(str);
        return this;
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: E */
    public final String mo13506E(Charset charset) {
        return m13512L(this.f26512b, charset);
    }

    /* JADX INFO: renamed from: F */
    public final byte m13507F(long j11) {
        AbstractC5901b.m13494d(this.f26512b, j11, 1L);
        C5919t c5919t = this.f26511a;
        if (c5919t == null) {
            AbstractC6405j.m14275c(null);
            throw null;
        }
        long j12 = this.f26512b;
        if (j12 - j11 < j11) {
            while (j12 > j11) {
                c5919t = c5919t.f26549g;
                AbstractC6405j.m14275c(c5919t);
                j12 -= (long) (c5919t.f26545c - c5919t.f26544b);
            }
            return c5919t.f26543a[(int) ((((long) c5919t.f26544b) + j11) - j12)];
        }
        long j13 = 0;
        while (true) {
            int i11 = c5919t.f26545c;
            int i12 = c5919t.f26544b;
            long j14 = ((long) (i11 - i12)) + j13;
            if (j14 > j11) {
                return c5919t.f26543a[(int) ((((long) i12) + j11) - j13)];
            }
            c5919t = c5919t.f26548f;
            AbstractC6405j.m14275c(c5919t);
            j13 = j14;
        }
    }

    @Override // p227iz.InterfaceC5907h
    /* JADX INFO: renamed from: G */
    public final /* bridge */ /* synthetic */ InterfaceC5907h mo13508G(long j11) {
        m13532g0(j11);
        return this;
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: I */
    public final boolean mo13509I(long j11) {
        return this.f26512b >= j11;
    }

    /* JADX INFO: renamed from: J */
    public final long m13510J(byte b9, long j11, long j12) {
        C5919t c5919t;
        long j13 = 0;
        if (0 > j11 || j11 > j12) {
            throw new IllegalArgumentException(("size=" + this.f26512b + " fromIndex=" + j11 + " toIndex=" + j12).toString());
        }
        long j14 = this.f26512b;
        if (j12 > j14) {
            j12 = j14;
        }
        if (j11 == j12 || (c5919t = this.f26511a) == null) {
            return -1L;
        }
        if (j14 - j11 < j11) {
            while (j14 > j11) {
                c5919t = c5919t.f26549g;
                AbstractC6405j.m14275c(c5919t);
                j14 -= (long) (c5919t.f26545c - c5919t.f26544b);
            }
            while (j14 < j12) {
                byte[] bArr = c5919t.f26543a;
                int iMin = (int) Math.min(c5919t.f26545c, (((long) c5919t.f26544b) + j12) - j14);
                for (int i11 = (int) ((((long) c5919t.f26544b) + j11) - j14); i11 < iMin; i11++) {
                    if (bArr[i11] == b9) {
                        return ((long) (i11 - c5919t.f26544b)) + j14;
                    }
                }
                j14 += (long) (c5919t.f26545c - c5919t.f26544b);
                c5919t = c5919t.f26548f;
                AbstractC6405j.m14275c(c5919t);
                j11 = j14;
            }
            return -1L;
        }
        while (true) {
            long j15 = ((long) (c5919t.f26545c - c5919t.f26544b)) + j13;
            if (j15 > j11) {
                break;
            }
            c5919t = c5919t.f26548f;
            AbstractC6405j.m14275c(c5919t);
            j13 = j15;
        }
        while (j13 < j12) {
            byte[] bArr2 = c5919t.f26543a;
            int iMin2 = (int) Math.min(c5919t.f26545c, (((long) c5919t.f26544b) + j12) - j13);
            for (int i12 = (int) ((((long) c5919t.f26544b) + j11) - j13); i12 < iMin2; i12++) {
                if (bArr2[i12] == b9) {
                    return ((long) (i12 - c5919t.f26544b)) + j13;
                }
            }
            j13 += (long) (c5919t.f26545c - c5919t.f26544b);
            c5919t = c5919t.f26548f;
            AbstractC6405j.m14275c(c5919t);
            j11 = j13;
        }
        return -1L;
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: K */
    public final String mo13511K() {
        return mo13541v(Long.MAX_VALUE);
    }

    /* JADX INFO: renamed from: L */
    public final String m13512L(long j11, Charset charset) throws EOFException {
        AbstractC6405j.m14278f(charset, "charset");
        if (j11 < 0 || j11 > 2147483647L) {
            throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "byteCount: ").toString());
        }
        if (this.f26512b < j11) {
            throw new EOFException();
        }
        if (j11 == 0) {
            return "";
        }
        C5919t c5919t = this.f26511a;
        AbstractC6405j.m14275c(c5919t);
        int i11 = c5919t.f26544b;
        if (((long) i11) + j11 > c5919t.f26545c) {
            return new String(mo13514N(j11), charset);
        }
        int i12 = (int) j11;
        String str = new String(c5919t.f26543a, i11, i12, charset);
        int i13 = c5919t.f26544b + i12;
        c5919t.f26544b = i13;
        this.f26512b -= j11;
        if (i13 == c5919t.f26545c) {
            this.f26511a = c5919t.m13563a();
            AbstractC5920u.m13567a(c5919t);
        }
        return str;
    }

    /* JADX INFO: renamed from: M */
    public final String m13513M() {
        return m13512L(this.f26512b, AbstractC12151a.f46090a);
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: N */
    public final byte[] mo13514N(long j11) throws EOFException {
        if (j11 < 0 || j11 > 2147483647L) {
            throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "byteCount: ").toString());
        }
        if (this.f26512b < j11) {
            throw new EOFException();
        }
        byte[] sink = new byte[(int) j11];
        AbstractC6405j.m14278f(sink, "sink");
        int i11 = 0;
        while (i11 < sink.length) {
            int i12 = read(sink, i11, sink.length - i11);
            if (i12 == -1) {
                throw new EOFException();
            }
            i11 += i12;
        }
        return sink;
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: O */
    public final long mo2962O(C5906g sink, long j11) {
        AbstractC6405j.m14278f(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "byteCount < 0: ").toString());
        }
        long j12 = this.f26512b;
        if (j12 == 0) {
            return -1L;
        }
        if (j11 > j12) {
            j11 = j12;
        }
        sink.mo2966g(this, j11);
        return j11;
    }

    /* JADX INFO: renamed from: P */
    public final C5909j m13515P() {
        long j11 = this.f26512b;
        if (j11 <= 2147483647L) {
            return m13516T((int) j11);
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f26512b).toString());
    }

    /* JADX INFO: renamed from: T */
    public final C5909j m13516T(int i11) {
        if (i11 == 0) {
            return C5909j.f26513d;
        }
        AbstractC5901b.m13494d(this.f26512b, 0L, i11);
        C5919t c5919t = this.f26511a;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i13 < i11) {
            AbstractC6405j.m14275c(c5919t);
            int i15 = c5919t.f26545c;
            int i16 = c5919t.f26544b;
            if (i15 == i16) {
                throw new AssertionError("s.limit == s.pos");
            }
            i13 += i15 - i16;
            i14++;
            c5919t = c5919t.f26548f;
        }
        byte[][] bArr = new byte[i14][];
        int[] iArr = new int[i14 * 2];
        C5919t c5919t2 = this.f26511a;
        int i17 = 0;
        while (i12 < i11) {
            AbstractC6405j.m14275c(c5919t2);
            bArr[i17] = c5919t2.f26543a;
            i12 += c5919t2.f26545c - c5919t2.f26544b;
            iArr[i17] = Math.min(i12, i11);
            iArr[i17 + i14] = c5919t2.f26544b;
            c5919t2.f26546d = true;
            i17++;
            c5919t2 = c5919t2.f26548f;
        }
        return new C5921v(bArr, iArr);
    }

    /* JADX INFO: renamed from: U */
    public final C5919t m13517U(int i11) {
        if (i11 < 1 || i11 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        C5919t c5919t = this.f26511a;
        if (c5919t == null) {
            C5919t c5919tM13568b = AbstractC5920u.m13568b();
            this.f26511a = c5919tM13568b;
            c5919tM13568b.f26549g = c5919tM13568b;
            c5919tM13568b.f26548f = c5919tM13568b;
            return c5919tM13568b;
        }
        C5919t c5919t2 = c5919t.f26549g;
        AbstractC6405j.m14275c(c5919t2);
        if (c5919t2.f26545c + i11 <= 8192 && c5919t2.f26547e) {
            return c5919t2;
        }
        C5919t c5919tM13568b2 = AbstractC5920u.m13568b();
        c5919t2.m13564b(c5919tM13568b2);
        return c5919tM13568b2;
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: V */
    public final long mo13518V(C5906g c5906g) {
        long j11 = this.f26512b;
        if (j11 > 0) {
            c5906g.mo2966g(this, j11);
        }
        return j11;
    }

    /* JADX INFO: renamed from: W */
    public final void m13519W(C5909j byteString) {
        AbstractC6405j.m14278f(byteString, "byteString");
        byteString.mo13555n(this, byteString.mo13546c());
    }

    /* JADX INFO: renamed from: X */
    public final long m13520X(InterfaceC5924y source) {
        AbstractC6405j.m14278f(source, "source");
        long j11 = 0;
        while (true) {
            long jMo2962O = source.mo2962O(this, 8192L);
            if (jMo2962O == -1) {
                return j11;
            }
            j11 += jMo2962O;
        }
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: Y */
    public final void mo13521Y(long j11) throws EOFException {
        if (this.f26512b < j11) {
            throw new EOFException();
        }
    }

    @Override // p227iz.InterfaceC5907h
    /* JADX INFO: renamed from: Z */
    public final /* bridge */ /* synthetic */ InterfaceC5907h mo13522Z(long j11) {
        m13531f0(j11);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final void m13523a() throws EOFException {
        skip(this.f26512b);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m13524a0(int i11) {
        C5919t c5919tM13517U = m13517U(1);
        byte[] bArr = c5919tM13517U.f26543a;
        int i12 = c5919tM13517U.f26545c;
        c5919tM13517U.f26545c = i12 + 1;
        bArr[i12] = (byte) i11;
        this.f26512b++;
    }

    @Override // p227iz.InterfaceC5908i, p227iz.InterfaceC5907h
    /* JADX INFO: renamed from: b */
    public final C5906g mo13525b() {
        return this;
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: b0 */
    public final int mo13526b0(C5915p options) throws EOFException {
        AbstractC6405j.m14278f(options, "options");
        int iM14075b = AbstractC6246a.m14075b(this, options, false);
        if (iM14075b == -1) {
            return -1;
        }
        skip(options.f26529a[iM14075b].mo13546c());
        return iM14075b;
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: c */
    public final C5900a0 mo2964c() {
        return C5900a0.f26491d;
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: c0 */
    public final long mo13527c0() throws EOFException {
        int i11;
        if (this.f26512b == 0) {
            throw new EOFException();
        }
        int i12 = 0;
        boolean z9 = false;
        long j11 = 0;
        do {
            C5919t c5919t = this.f26511a;
            AbstractC6405j.m14275c(c5919t);
            byte[] bArr = c5919t.f26543a;
            int i13 = c5919t.f26544b;
            int i14 = c5919t.f26545c;
            while (i13 < i14) {
                byte b9 = bArr[i13];
                if (b9 >= 48 && b9 <= 57) {
                    i11 = b9 - 48;
                } else if (b9 >= 97 && b9 <= 102) {
                    i11 = b9 - 87;
                } else {
                    if (b9 < 65 || b9 > 70) {
                        z9 = true;
                        if (i12 != 0) {
                            break;
                        }
                        char[] cArr = AbstractC6247b.f27689a;
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b9 >> 4) & 15], cArr[b9 & 15]})));
                    }
                    i11 = b9 - 55;
                }
                if (((-1152921504606846976L) & j11) != 0) {
                    C5906g c5906g = new C5906g();
                    c5906g.m13532g0(j11);
                    c5906g.m13524a0(b9);
                    throw new NumberFormatException("Number too large: ".concat(c5906g.m13513M()));
                }
                j11 = (j11 << 4) | ((long) i11);
                i13++;
                i12++;
            }
            if (i13 == i14) {
                this.f26511a = c5919t.m13563a();
                AbstractC5920u.m13567a(c5919t);
            } else {
                c5919t.f26544b = i13;
            }
            if (z9) {
                break;
            }
        } while (this.f26511a != null);
        this.f26512b -= (long) i12;
        return j11;
    }

    public final Object clone() {
        C5906g c5906g = new C5906g();
        if (this.f26512b == 0) {
            return c5906g;
        }
        C5919t c5919t = this.f26511a;
        AbstractC6405j.m14275c(c5919t);
        C5919t c5919tM13565c = c5919t.m13565c();
        c5906g.f26511a = c5919tM13565c;
        c5919tM13565c.f26549g = c5919tM13565c;
        c5919tM13565c.f26548f = c5919tM13565c;
        for (C5919t c5919t2 = c5919t.f26548f; c5919t2 != c5919t; c5919t2 = c5919t2.f26548f) {
            C5919t c5919t3 = c5919tM13565c.f26549g;
            AbstractC6405j.m14275c(c5919t3);
            AbstractC6405j.m14275c(c5919t2);
            c5919t3.m13564b(c5919t2.m13565c());
        }
        c5906g.f26512b = this.f26512b;
        return c5906g;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, p227iz.InterfaceC5922w
    public final void close() {
    }

    /* JADX INFO: renamed from: d */
    public final long m13528d() {
        long j11 = this.f26512b;
        if (j11 == 0) {
            return 0L;
        }
        C5919t c5919t = this.f26511a;
        AbstractC6405j.m14275c(c5919t);
        C5919t c5919t2 = c5919t.f26549g;
        AbstractC6405j.m14275c(c5919t2);
        int i11 = c5919t2.f26545c;
        return (i11 >= 8192 || !c5919t2.f26547e) ? j11 : j11 - ((long) (i11 - c5919t2.f26544b));
    }

    /* JADX INFO: renamed from: e */
    public final void m13529e(C5906g out, long j11, long j12) {
        AbstractC6405j.m14278f(out, "out");
        long j13 = j11;
        AbstractC5901b.m13494d(this.f26512b, j13, j12);
        if (j12 == 0) {
            return;
        }
        out.f26512b += j12;
        C5919t c5919t = this.f26511a;
        while (true) {
            AbstractC6405j.m14275c(c5919t);
            long j14 = c5919t.f26545c - c5919t.f26544b;
            if (j13 < j14) {
                break;
            }
            j13 -= j14;
            c5919t = c5919t.f26548f;
        }
        long j15 = j12;
        while (j15 > 0) {
            AbstractC6405j.m14275c(c5919t);
            C5919t c5919tM13565c = c5919t.m13565c();
            int i11 = c5919tM13565c.f26544b + ((int) j13);
            c5919tM13565c.f26544b = i11;
            c5919tM13565c.f26545c = Math.min(i11 + ((int) j15), c5919tM13565c.f26545c);
            C5919t c5919t2 = out.f26511a;
            if (c5919t2 == null) {
                c5919tM13565c.f26549g = c5919tM13565c;
                c5919tM13565c.f26548f = c5919tM13565c;
                out.f26511a = c5919tM13565c;
            } else {
                C5919t c5919t3 = c5919t2.f26549g;
                AbstractC6405j.m14275c(c5919t3);
                c5919t3.m13564b(c5919tM13565c);
            }
            j15 -= (long) (c5919tM13565c.f26545c - c5919tM13565c.f26544b);
            c5919t = c5919t.f26548f;
            j13 = 0;
        }
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: e0 */
    public final InputStream mo13530e0() {
        return new C5905f(this, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5906g)) {
            return false;
        }
        long j11 = this.f26512b;
        C5906g c5906g = (C5906g) obj;
        if (j11 != c5906g.f26512b) {
            return false;
        }
        if (j11 == 0) {
            return true;
        }
        C5919t c5919t = this.f26511a;
        AbstractC6405j.m14275c(c5919t);
        C5919t c5919t2 = c5906g.f26511a;
        AbstractC6405j.m14275c(c5919t2);
        int i11 = c5919t.f26544b;
        int i12 = c5919t2.f26544b;
        long j12 = 0;
        while (j12 < this.f26512b) {
            long jMin = Math.min(c5919t.f26545c - i11, c5919t2.f26545c - i12);
            long j13 = 0;
            while (j13 < jMin) {
                int i13 = i11 + 1;
                int i14 = i12 + 1;
                if (c5919t.f26543a[i11] != c5919t2.f26543a[i12]) {
                    return false;
                }
                j13++;
                i11 = i13;
                i12 = i14;
            }
            if (i11 == c5919t.f26545c) {
                c5919t = c5919t.f26548f;
                AbstractC6405j.m14275c(c5919t);
                i11 = c5919t.f26544b;
            }
            if (i12 == c5919t2.f26545c) {
                c5919t2 = c5919t2.f26548f;
                AbstractC6405j.m14275c(c5919t2);
                i12 = c5919t2.f26544b;
            }
            j12 += jMin;
        }
        return true;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m13531f0(long j11) {
        boolean z9;
        if (j11 == 0) {
            m13524a0(48);
            return;
        }
        int i11 = 1;
        if (j11 < 0) {
            j11 = -j11;
            if (j11 < 0) {
                m13537k0("-9223372036854775808");
                return;
            }
            z9 = true;
        } else {
            z9 = false;
        }
        if (j11 < 100000000) {
            if (j11 < 10000) {
                if (j11 >= 100) {
                    i11 = j11 < 1000 ? 3 : 4;
                } else if (j11 >= 10) {
                    i11 = 2;
                }
            } else if (j11 < 1000000) {
                i11 = j11 < 100000 ? 5 : 6;
            } else {
                i11 = j11 < 10000000 ? 7 : 8;
            }
        } else if (j11 < 1000000000000L) {
            if (j11 < 10000000000L) {
                i11 = j11 < 1000000000 ? 9 : 10;
            } else {
                i11 = j11 < 100000000000L ? 11 : 12;
            }
        } else if (j11 < 1000000000000000L) {
            if (j11 < 10000000000000L) {
                i11 = 13;
            } else {
                i11 = j11 < 100000000000000L ? 14 : 15;
            }
        } else if (j11 < 100000000000000000L) {
            i11 = j11 < 10000000000000000L ? 16 : 17;
        } else {
            i11 = j11 < 1000000000000000000L ? 18 : 19;
        }
        if (z9) {
            i11++;
        }
        C5919t c5919tM13517U = m13517U(i11);
        byte[] bArr = c5919tM13517U.f26543a;
        int i12 = c5919tM13517U.f26545c + i11;
        while (j11 != 0) {
            long j12 = 10;
            i12--;
            bArr[i12] = AbstractC6246a.f27688a[(int) (j11 % j12)];
            j11 /= j12;
        }
        if (z9) {
            bArr[i12 - 1] = 45;
        }
        c5919tM13517U.f26545c += i11;
        this.f26512b += (long) i11;
    }

    @Override // p227iz.InterfaceC5907h, p227iz.InterfaceC5922w, java.io.Flushable
    public final void flush() {
    }

    @Override // p227iz.InterfaceC5922w
    /* JADX INFO: renamed from: g */
    public final void mo2966g(C5906g source, long j11) {
        C5919t c5919tM13568b;
        AbstractC6405j.m14278f(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        AbstractC5901b.m13494d(source.f26512b, 0L, j11);
        while (j11 > 0) {
            C5919t c5919t = source.f26511a;
            AbstractC6405j.m14275c(c5919t);
            int i11 = c5919t.f26545c;
            C5919t c5919t2 = source.f26511a;
            AbstractC6405j.m14275c(c5919t2);
            long j12 = i11 - c5919t2.f26544b;
            int i12 = 0;
            if (j11 < j12) {
                C5919t c5919t3 = this.f26511a;
                C5919t c5919t4 = c5919t3 != null ? c5919t3.f26549g : null;
                if (c5919t4 != null && c5919t4.f26547e) {
                    if ((((long) c5919t4.f26545c) + j11) - ((long) (c5919t4.f26546d ? 0 : c5919t4.f26544b)) <= 8192) {
                        C5919t c5919t5 = source.f26511a;
                        AbstractC6405j.m14275c(c5919t5);
                        c5919t5.m13566d(c5919t4, (int) j11);
                        source.f26512b -= j11;
                        this.f26512b += j11;
                        return;
                    }
                }
                C5919t c5919t6 = source.f26511a;
                AbstractC6405j.m14275c(c5919t6);
                int i13 = (int) j11;
                if (i13 <= 0 || i13 > c5919t6.f26545c - c5919t6.f26544b) {
                    throw new IllegalArgumentException("byteCount out of range");
                }
                if (i13 >= 1024) {
                    c5919tM13568b = c5919t6.m13565c();
                } else {
                    c5919tM13568b = AbstractC5920u.m13568b();
                    byte[] bArr = c5919t6.f26543a;
                    byte[] bArr2 = c5919tM13568b.f26543a;
                    int i14 = c5919t6.f26544b;
                    AbstractC7329l.m15694k(0, i14, i14 + i13, 2, bArr, bArr2);
                }
                c5919tM13568b.f26545c = c5919tM13568b.f26544b + i13;
                c5919t6.f26544b += i13;
                C5919t c5919t7 = c5919t6.f26549g;
                AbstractC6405j.m14275c(c5919t7);
                c5919t7.m13564b(c5919tM13568b);
                source.f26511a = c5919tM13568b;
            }
            C5919t c5919t8 = source.f26511a;
            AbstractC6405j.m14275c(c5919t8);
            long j13 = c5919t8.f26545c - c5919t8.f26544b;
            source.f26511a = c5919t8.m13563a();
            C5919t c5919t9 = this.f26511a;
            if (c5919t9 == null) {
                this.f26511a = c5919t8;
                c5919t8.f26549g = c5919t8;
                c5919t8.f26548f = c5919t8;
            } else {
                C5919t c5919t10 = c5919t9.f26549g;
                AbstractC6405j.m14275c(c5919t10);
                c5919t10.m13564b(c5919t8);
                C5919t c5919t11 = c5919t8.f26549g;
                if (c5919t11 == c5919t8) {
                    throw new IllegalStateException("cannot compact");
                }
                AbstractC6405j.m14275c(c5919t11);
                if (c5919t11.f26547e) {
                    int i15 = c5919t8.f26545c - c5919t8.f26544b;
                    C5919t c5919t12 = c5919t8.f26549g;
                    AbstractC6405j.m14275c(c5919t12);
                    int i16 = 8192 - c5919t12.f26545c;
                    C5919t c5919t13 = c5919t8.f26549g;
                    AbstractC6405j.m14275c(c5919t13);
                    if (!c5919t13.f26546d) {
                        C5919t c5919t14 = c5919t8.f26549g;
                        AbstractC6405j.m14275c(c5919t14);
                        i12 = c5919t14.f26544b;
                    }
                    if (i15 <= i16 + i12) {
                        C5919t c5919t15 = c5919t8.f26549g;
                        AbstractC6405j.m14275c(c5919t15);
                        c5919t8.m13566d(c5919t15, i15);
                        c5919t8.m13563a();
                        AbstractC5920u.m13567a(c5919t8);
                    }
                }
            }
            source.f26512b -= j13;
            this.f26512b += j13;
            j11 -= j13;
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m13532g0(long j11) {
        if (j11 == 0) {
            m13524a0(48);
            return;
        }
        long j12 = (j11 >>> 1) | j11;
        long j13 = j12 | (j12 >>> 2);
        long j14 = j13 | (j13 >>> 4);
        long j15 = j14 | (j14 >>> 8);
        long j16 = j15 | (j15 >>> 16);
        long j17 = j16 | (j16 >>> 32);
        long j18 = j17 - ((j17 >>> 1) & 6148914691236517205L);
        long j19 = ((j18 >>> 2) & 3689348814741910323L) + (j18 & 3689348814741910323L);
        long j21 = ((j19 >>> 4) + j19) & 1085102592571150095L;
        long j22 = j21 + (j21 >>> 8);
        long j23 = j22 + (j22 >>> 16);
        int i11 = (int) ((((j23 & 63) + ((j23 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        C5919t c5919tM13517U = m13517U(i11);
        byte[] bArr = c5919tM13517U.f26543a;
        int i12 = c5919tM13517U.f26545c;
        for (int i13 = (i12 + i11) - 1; i13 >= i12; i13--) {
            bArr[i13] = AbstractC6246a.f27688a[(int) (15 & j11)];
            j11 >>>= 4;
        }
        c5919tM13517U.f26545c += i11;
        this.f26512b += (long) i11;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m13533h0(int i11) {
        C5919t c5919tM13517U = m13517U(4);
        byte[] bArr = c5919tM13517U.f26543a;
        int i12 = c5919tM13517U.f26545c;
        bArr[i12] = (byte) ((i11 >>> 24) & ScoverState.TYPE_NFC_SMART_COVER);
        bArr[i12 + 1] = (byte) ((i11 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER);
        bArr[i12 + 2] = (byte) ((i11 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER);
        bArr[i12 + 3] = (byte) (i11 & ScoverState.TYPE_NFC_SMART_COVER);
        c5919tM13517U.f26545c = i12 + 4;
        this.f26512b += 4;
    }

    public final int hashCode() {
        C5919t c5919t = this.f26511a;
        if (c5919t == null) {
            return 0;
        }
        int i11 = 1;
        do {
            int i12 = c5919t.f26545c;
            for (int i13 = c5919t.f26544b; i13 < i12; i13++) {
                i11 = (i11 * 31) + c5919t.f26543a[i13];
            }
            c5919t = c5919t.f26548f;
            AbstractC6405j.m14275c(c5919t);
        } while (c5919t != this.f26511a);
        return i11;
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: i */
    public final C5909j mo13534i(long j11) throws EOFException {
        if (j11 < 0 || j11 > 2147483647L) {
            throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "byteCount: ").toString());
        }
        if (this.f26512b < j11) {
            throw new EOFException();
        }
        if (j11 < 4096) {
            return new C5909j(mo13514N(j11));
        }
        C5909j c5909jM13516T = m13516T((int) j11);
        skip(j11);
        return c5909jM13516T;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m13535i0(int i11) {
        C5919t c5919tM13517U = m13517U(2);
        byte[] bArr = c5919tM13517U.f26543a;
        int i12 = c5919tM13517U.f26545c;
        bArr[i12] = (byte) ((i11 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER);
        bArr[i12 + 1] = (byte) (i11 & ScoverState.TYPE_NFC_SMART_COVER);
        c5919tM13517U.f26545c = i12 + 2;
        this.f26512b += 2;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m13536j0(int i11, int i12, String string) {
        char cCharAt;
        AbstractC6405j.m14278f(string, "string");
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "beginIndex < 0: ").toString());
        }
        if (i12 < i11) {
            throw new IllegalArgumentException(AbstractC6317a.m14163g(i12, i11, "endIndex < beginIndex: ", " < ").toString());
        }
        if (i12 > string.length()) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i12, "endIndex > string.length: ", " > ");
            sbM19444j.append(string.length());
            throw new IllegalArgumentException(sbM19444j.toString().toString());
        }
        while (i11 < i12) {
            char cCharAt2 = string.charAt(i11);
            if (cCharAt2 < 128) {
                C5919t c5919tM13517U = m13517U(1);
                byte[] bArr = c5919tM13517U.f26543a;
                int i13 = c5919tM13517U.f26545c - i11;
                int iMin = Math.min(i12, 8192 - i13);
                int i14 = i11 + 1;
                bArr[i11 + i13] = (byte) cCharAt2;
                while (true) {
                    i11 = i14;
                    if (i11 >= iMin || (cCharAt = string.charAt(i11)) >= 128) {
                        break;
                    }
                    i14 = i11 + 1;
                    bArr[i11 + i13] = (byte) cCharAt;
                }
                int i15 = c5919tM13517U.f26545c;
                int i16 = (i13 + i11) - i15;
                c5919tM13517U.f26545c = i15 + i16;
                this.f26512b += (long) i16;
            } else {
                if (cCharAt2 < 2048) {
                    C5919t c5919tM13517U2 = m13517U(2);
                    byte[] bArr2 = c5919tM13517U2.f26543a;
                    int i17 = c5919tM13517U2.f26545c;
                    bArr2[i17] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i17 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    c5919tM13517U2.f26545c = i17 + 2;
                    this.f26512b += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    C5919t c5919tM13517U3 = m13517U(3);
                    byte[] bArr3 = c5919tM13517U3.f26543a;
                    int i18 = c5919tM13517U3.f26545c;
                    bArr3[i18] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i18 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i18 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    c5919tM13517U3.f26545c = i18 + 3;
                    this.f26512b += 3;
                } else {
                    int i19 = i11 + 1;
                    char cCharAt3 = i19 < i12 ? string.charAt(i19) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        m13524a0(63);
                        i11 = i19;
                    } else {
                        int i21 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + SpenSettingSelectionInfo.FIND_TYPE_LINK;
                        C5919t c5919tM13517U4 = m13517U(4);
                        byte[] bArr4 = c5919tM13517U4.f26543a;
                        int i22 = c5919tM13517U4.f26545c;
                        bArr4[i22] = (byte) ((i21 >> 18) | 240);
                        bArr4[i22 + 1] = (byte) (((i21 >> 12) & 63) | 128);
                        bArr4[i22 + 2] = (byte) (((i21 >> 6) & 63) | 128);
                        bArr4[i22 + 3] = (byte) ((i21 & 63) | 128);
                        c5919tM13517U4.f26545c = i22 + 4;
                        this.f26512b += 4;
                        i11 += 2;
                    }
                }
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final void m13537k0(String string) {
        AbstractC6405j.m14278f(string, "string");
        m13536j0(0, string.length(), string);
    }

    /* JADX INFO: renamed from: l0 */
    public final void m13538l0(int i11) {
        if (i11 < 128) {
            m13524a0(i11);
            return;
        }
        if (i11 < 2048) {
            C5919t c5919tM13517U = m13517U(2);
            byte[] bArr = c5919tM13517U.f26543a;
            int i12 = c5919tM13517U.f26545c;
            bArr[i12] = (byte) ((i11 >> 6) | 192);
            bArr[i12 + 1] = (byte) ((i11 & 63) | 128);
            c5919tM13517U.f26545c = i12 + 2;
            this.f26512b += 2;
            return;
        }
        if (55296 <= i11 && i11 < 57344) {
            m13524a0(63);
            return;
        }
        if (i11 < 65536) {
            C5919t c5919tM13517U2 = m13517U(3);
            byte[] bArr2 = c5919tM13517U2.f26543a;
            int i13 = c5919tM13517U2.f26545c;
            bArr2[i13] = (byte) ((i11 >> 12) | 224);
            bArr2[i13 + 1] = (byte) (((i11 >> 6) & 63) | 128);
            bArr2[i13 + 2] = (byte) ((i11 & 63) | 128);
            c5919tM13517U2.f26545c = i13 + 3;
            this.f26512b += 3;
            return;
        }
        if (i11 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x".concat(AbstractC5901b.m13500j(i11)));
        }
        C5919t c5919tM13517U3 = m13517U(4);
        byte[] bArr3 = c5919tM13517U3.f26543a;
        int i14 = c5919tM13517U3.f26545c;
        bArr3[i14] = (byte) ((i11 >> 18) | 240);
        bArr3[i14 + 1] = (byte) (((i11 >> 12) & 63) | 128);
        bArr3[i14 + 2] = (byte) (((i11 >> 6) & 63) | 128);
        bArr3[i14 + 3] = (byte) ((i11 & 63) | 128);
        c5919tM13517U3.f26545c = i14 + 4;
        this.f26512b += 4;
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: m */
    public final byte[] mo13539m() {
        return mo13514N(this.f26512b);
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: n */
    public final boolean mo13540n() {
        return this.f26512b == 0;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer sink) {
        AbstractC6405j.m14278f(sink, "sink");
        C5919t c5919t = this.f26511a;
        if (c5919t == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), c5919t.f26545c - c5919t.f26544b);
        sink.put(c5919t.f26543a, c5919t.f26544b, iMin);
        int i11 = c5919t.f26544b + iMin;
        c5919t.f26544b = i11;
        this.f26512b -= (long) iMin;
        if (i11 == c5919t.f26545c) {
            this.f26511a = c5919t.m13563a();
            AbstractC5920u.m13567a(c5919t);
        }
        return iMin;
    }

    @Override // p227iz.InterfaceC5908i
    public final byte readByte() {
        if (this.f26512b == 0) {
            throw new EOFException();
        }
        C5919t c5919t = this.f26511a;
        AbstractC6405j.m14275c(c5919t);
        int i11 = c5919t.f26544b;
        int i12 = c5919t.f26545c;
        int i13 = i11 + 1;
        byte b9 = c5919t.f26543a[i11];
        this.f26512b--;
        if (i13 != i12) {
            c5919t.f26544b = i13;
            return b9;
        }
        this.f26511a = c5919t.m13563a();
        AbstractC5920u.m13567a(c5919t);
        return b9;
    }

    @Override // p227iz.InterfaceC5908i
    public final int readInt() throws EOFException {
        if (this.f26512b < 4) {
            throw new EOFException();
        }
        C5919t c5919t = this.f26511a;
        AbstractC6405j.m14275c(c5919t);
        int i11 = c5919t.f26544b;
        int i12 = c5919t.f26545c;
        if (i12 - i11 < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = c5919t.f26543a;
        int i13 = i11 + 3;
        int i14 = ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11] & 255) << 24) | ((bArr[i11 + 2] & 255) << 8);
        int i15 = i11 + 4;
        int i16 = (bArr[i13] & 255) | i14;
        this.f26512b -= 4;
        if (i15 != i12) {
            c5919t.f26544b = i15;
            return i16;
        }
        this.f26511a = c5919t.m13563a();
        AbstractC5920u.m13567a(c5919t);
        return i16;
    }

    @Override // p227iz.InterfaceC5908i
    public final short readShort() throws EOFException {
        if (this.f26512b < 2) {
            throw new EOFException();
        }
        C5919t c5919t = this.f26511a;
        AbstractC6405j.m14275c(c5919t);
        int i11 = c5919t.f26544b;
        int i12 = c5919t.f26545c;
        if (i12 - i11 < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = c5919t.f26543a;
        int i13 = i11 + 1;
        int i14 = (bArr[i11] & 255) << 8;
        int i15 = i11 + 2;
        int i16 = (bArr[i13] & 255) | i14;
        this.f26512b -= 2;
        if (i15 == i12) {
            this.f26511a = c5919t.m13563a();
            AbstractC5920u.m13567a(c5919t);
        } else {
            c5919t.f26544b = i15;
        }
        return (short) i16;
    }

    @Override // p227iz.InterfaceC5908i
    public final void skip(long j11) throws EOFException {
        while (j11 > 0) {
            C5919t c5919t = this.f26511a;
            if (c5919t == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j11, c5919t.f26545c - c5919t.f26544b);
            long j12 = iMin;
            this.f26512b -= j12;
            j11 -= j12;
            int i11 = c5919t.f26544b + iMin;
            c5919t.f26544b = i11;
            if (i11 == c5919t.f26545c) {
                this.f26511a = c5919t.m13563a();
                AbstractC5920u.m13567a(c5919t);
            }
        }
    }

    public final String toString() {
        return m13515P().toString();
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: v */
    public final String mo13541v(long j11) throws EOFException {
        if (j11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "limit < 0: ").toString());
        }
        long j12 = j11 != Long.MAX_VALUE ? j11 + 1 : Long.MAX_VALUE;
        long jM13510J = m13510J((byte) 10, 0L, j12);
        if (jM13510J != -1) {
            return AbstractC6246a.m14074a(this, jM13510J);
        }
        if (j12 < this.f26512b && m13507F(j12 - 1) == 13 && m13507F(j12) == 10) {
            return AbstractC6246a.m14074a(this, j12);
        }
        C5906g c5906g = new C5906g();
        m13529e(c5906g, 0L, Math.min(32, this.f26512b));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f26512b, j11) + " content=" + c5906g.mo13534i(c5906g.f26512b).mo13547d() + (char) 8230);
    }

    @Override // p227iz.InterfaceC5907h
    public final /* bridge */ /* synthetic */ InterfaceC5907h write(byte[] bArr) {
        m22734write(bArr);
        return this;
    }

    @Override // p227iz.InterfaceC5907h
    public final /* bridge */ /* synthetic */ InterfaceC5907h writeByte(int i11) {
        m13524a0(i11);
        return this;
    }

    @Override // p227iz.InterfaceC5907h
    public final /* bridge */ /* synthetic */ InterfaceC5907h writeInt(int i11) {
        m13533h0(i11);
        return this;
    }

    @Override // p227iz.InterfaceC5907h
    public final /* bridge */ /* synthetic */ InterfaceC5907h writeShort(int i11) {
        m13535i0(i11);
        return this;
    }

    @Override // p227iz.InterfaceC5907h
    /* JADX INFO: renamed from: z */
    public final /* bridge */ /* synthetic */ InterfaceC5907h mo13542z(int i11, byte[] bArr) {
        write(bArr, 0, i11);
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer source) {
        AbstractC6405j.m14278f(source, "source");
        int iRemaining = source.remaining();
        int i11 = iRemaining;
        while (i11 > 0) {
            C5919t c5919tM13517U = m13517U(1);
            int iMin = Math.min(i11, 8192 - c5919tM13517U.f26545c);
            source.get(c5919tM13517U.f26543a, c5919tM13517U.f26545c, iMin);
            i11 -= iMin;
            c5919tM13517U.f26545c += iMin;
        }
        this.f26512b += (long) iRemaining;
        return iRemaining;
    }

    /* JADX INFO: renamed from: write, reason: collision with other method in class */
    public final void m22734write(byte[] source) {
        AbstractC6405j.m14278f(source, "source");
        write(source, 0, source.length);
    }

    public final int read(byte[] sink, int i11, int i12) {
        AbstractC6405j.m14278f(sink, "sink");
        AbstractC5901b.m13494d(sink.length, i11, i12);
        C5919t c5919t = this.f26511a;
        if (c5919t == null) {
            return -1;
        }
        int iMin = Math.min(i12, c5919t.f26545c - c5919t.f26544b);
        byte[] bArr = c5919t.f26543a;
        int i13 = c5919t.f26544b;
        AbstractC7329l.m15693j(bArr, i11, i13, sink, i13 + iMin);
        int i14 = c5919t.f26544b + iMin;
        c5919t.f26544b = i14;
        this.f26512b -= (long) iMin;
        if (i14 == c5919t.f26545c) {
            this.f26511a = c5919t.m13563a();
            AbstractC5920u.m13567a(c5919t);
        }
        return iMin;
    }

    public final void write(byte[] source, int i11, int i12) {
        AbstractC6405j.m14278f(source, "source");
        long j11 = i12;
        AbstractC5901b.m13494d(source.length, i11, j11);
        int i13 = i12 + i11;
        while (i11 < i13) {
            C5919t c5919tM13517U = m13517U(1);
            int iMin = Math.min(i13 - i11, 8192 - c5919tM13517U.f26545c);
            int i14 = i11 + iMin;
            AbstractC7329l.m15693j(source, c5919tM13517U.f26545c, i11, c5919tM13517U.f26543a, i14);
            c5919tM13517U.f26545c += iMin;
            i11 = i14;
        }
        this.f26512b += j11;
    }
}
