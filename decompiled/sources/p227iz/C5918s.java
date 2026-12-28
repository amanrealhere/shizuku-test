package p227iz;

import com.samsung.android.sdk.cover.ScoverState;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.AbstractC6405j;
import p253jz.AbstractC6246a;
import p578y9.AbstractC12524md;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: iz.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C5918s implements InterfaceC5908i {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5924y f26540a;

    /* JADX INFO: renamed from: b */
    public final C5906g f26541b;

    /* JADX INFO: renamed from: c */
    public boolean f26542c;

    public C5918s(InterfaceC5924y source) {
        AbstractC6405j.m14278f(source, "source");
        this.f26540a = source;
        this.f26541b = new C5906g();
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: E */
    public final String mo13506E(Charset charset) {
        InterfaceC5924y interfaceC5924y = this.f26540a;
        C5906g c5906g = this.f26541b;
        c5906g.m13520X(interfaceC5924y);
        return c5906g.m13512L(c5906g.f26512b, charset);
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: I */
    public final boolean mo13509I(long j11) {
        C5906g c5906g;
        if (j11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "byteCount < 0: ").toString());
        }
        if (this.f26542c) {
            throw new IllegalStateException("closed");
        }
        do {
            c5906g = this.f26541b;
            if (c5906g.f26512b >= j11) {
                return true;
            }
        } while (this.f26540a.mo2962O(c5906g, 8192L) != -1);
        return false;
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: K */
    public final String mo13511K() {
        return mo13541v(Long.MAX_VALUE);
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: N */
    public final byte[] mo13514N(long j11) throws EOFException {
        mo13521Y(j11);
        return this.f26541b.mo13514N(j11);
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: O */
    public final long mo2962O(C5906g sink, long j11) {
        AbstractC6405j.m14278f(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "byteCount < 0: ").toString());
        }
        if (this.f26542c) {
            throw new IllegalStateException("closed");
        }
        C5906g c5906g = this.f26541b;
        if (c5906g.f26512b == 0) {
            if (j11 == 0) {
                return 0L;
            }
            if (this.f26540a.mo2962O(c5906g, 8192L) == -1) {
                return -1L;
            }
        }
        return c5906g.mo2962O(sink, Math.min(j11, c5906g.f26512b));
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: V */
    public final long mo13518V(C5906g c5906g) {
        C5906g c5906g2;
        long j11 = 0;
        while (true) {
            InterfaceC5924y interfaceC5924y = this.f26540a;
            c5906g2 = this.f26541b;
            if (interfaceC5924y.mo2962O(c5906g2, 8192L) == -1) {
                break;
            }
            long jM13528d = c5906g2.m13528d();
            if (jM13528d > 0) {
                j11 += jM13528d;
                c5906g.mo2966g(c5906g2, jM13528d);
            }
        }
        long j12 = c5906g2.f26512b;
        if (j12 <= 0) {
            return j11;
        }
        long j13 = j11 + j12;
        c5906g.mo2966g(c5906g2, j12);
        return j13;
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: Y */
    public final void mo13521Y(long j11) throws EOFException {
        if (!mo13509I(j11)) {
            throw new EOFException();
        }
    }

    /* JADX INFO: renamed from: a */
    public final long m13560a(byte b9, long j11, long j12) {
        if (this.f26542c) {
            throw new IllegalStateException("closed");
        }
        if (0 > j12) {
            throw new IllegalArgumentException(AbstractC8471a.m17547h(j12, "fromIndex=0 toIndex=").toString());
        }
        long jMax = 0;
        while (jMax < j12) {
            C5906g c5906g = this.f26541b;
            byte b11 = b9;
            long j13 = j12;
            long jM13510J = c5906g.m13510J(b11, jMax, j13);
            if (jM13510J != -1) {
                return jM13510J;
            }
            long j14 = c5906g.f26512b;
            if (j14 >= j13 || this.f26540a.mo2962O(c5906g, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j14);
            b9 = b11;
            j12 = j13;
        }
        return -1L;
    }

    @Override // p227iz.InterfaceC5908i, p227iz.InterfaceC5907h
    /* JADX INFO: renamed from: b */
    public final C5906g mo13525b() {
        return this.f26541b;
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: b0 */
    public final int mo13526b0(C5915p options) throws EOFException {
        C5906g c5906g;
        AbstractC6405j.m14278f(options, "options");
        if (this.f26542c) {
            throw new IllegalStateException("closed");
        }
        do {
            c5906g = this.f26541b;
            int iM14075b = AbstractC6246a.m14075b(c5906g, options, true);
            if (iM14075b != -2) {
                if (iM14075b == -1) {
                    break;
                }
                c5906g.skip(options.f26529a[iM14075b].mo13546c());
                return iM14075b;
            }
        } while (this.f26540a.mo2962O(c5906g, 8192L) != -1);
        return -1;
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: c */
    public final C5900a0 mo2964c() {
        return this.f26540a.mo2964c();
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: c0 */
    public final long mo13527c0() throws EOFException {
        C5906g c5906g;
        mo13521Y(1L);
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            boolean zMo13509I = mo13509I(i12);
            c5906g = this.f26541b;
            if (!zMo13509I) {
                break;
            }
            byte bM13507F = c5906g.m13507F(i11);
            if ((bM13507F < 48 || bM13507F > 57) && ((bM13507F < 97 || bM13507F > 102) && (bM13507F < 65 || bM13507F > 70))) {
                if (i11 != 0) {
                    break;
                }
                AbstractC12524md.m22040a(16);
                String string = Integer.toString(bM13507F, 16);
                AbstractC6405j.m14277e(string, "toString(...)");
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
            }
            i11 = i12;
        }
        return c5906g.mo13527c0();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.f26542c) {
            return;
        }
        this.f26542c = true;
        this.f26540a.close();
        this.f26541b.m13523a();
    }

    /* JADX INFO: renamed from: d */
    public final long m13561d(C5909j targetBytes) {
        int i11;
        int i12;
        long j11;
        int i13;
        int i14;
        AbstractC6405j.m14278f(targetBytes, "targetBytes");
        if (this.f26542c) {
            throw new IllegalStateException("closed");
        }
        long jMax = 0;
        while (true) {
            C5906g c5906g = this.f26541b;
            c5906g.getClass();
            AbstractC6405j.m14278f(targetBytes, "targetBytes");
            long j12 = 0;
            if (jMax < 0) {
                throw new IllegalArgumentException(AbstractC8471a.m17547h(jMax, "fromIndex < 0: ").toString());
            }
            C5919t c5919t = c5906g.f26511a;
            if (c5919t == null) {
                j11 = -1;
            } else {
                long j13 = c5906g.f26512b;
                int i15 = 0;
                if (j13 - jMax < jMax) {
                    while (j13 > jMax) {
                        c5919t = c5919t.f26549g;
                        AbstractC6405j.m14275c(c5919t);
                        j13 -= (long) (c5919t.f26545c - c5919t.f26544b);
                    }
                    if (targetBytes.mo13546c() == 2) {
                        byte bMo13549f = targetBytes.mo13549f(0);
                        byte bMo13549f2 = targetBytes.mo13549f(1);
                        long j14 = jMax;
                        while (true) {
                            if (j13 < c5906g.f26512b) {
                                byte[] bArr = c5919t.f26543a;
                                i13 = (int) ((((long) c5919t.f26544b) + j14) - j13);
                                int i16 = c5919t.f26545c;
                                while (true) {
                                    if (i13 >= i16) {
                                        j14 = j13 + ((long) (c5919t.f26545c - c5919t.f26544b));
                                        c5919t = c5919t.f26548f;
                                        AbstractC6405j.m14275c(c5919t);
                                        j13 = j14;
                                    } else {
                                        byte b9 = bArr[i13];
                                        if (b9 == bMo13549f || b9 == bMo13549f2) {
                                            i14 = c5919t.f26544b;
                                            j11 = ((long) (i13 - i14)) + j13;
                                        } else {
                                            i13++;
                                        }
                                    }
                                }
                            } else {
                                j11 = -1;
                            }
                        }
                    } else {
                        byte[] bArrMo13548e = targetBytes.mo13548e();
                        long j15 = jMax;
                        while (true) {
                            if (j13 < c5906g.f26512b) {
                                byte[] bArr2 = c5919t.f26543a;
                                i13 = (int) ((((long) c5919t.f26544b) + j15) - j13);
                                int i17 = c5919t.f26545c;
                                while (true) {
                                    if (i13 < i17) {
                                        byte b11 = bArr2[i13];
                                        int length = bArrMo13548e.length;
                                        int i18 = i15;
                                        while (true) {
                                            if (i18 >= length) {
                                                i13++;
                                                i15 = 0;
                                            } else if (b11 == bArrMo13548e[i18]) {
                                                i14 = c5919t.f26544b;
                                                j11 = ((long) (i13 - i14)) + j13;
                                            } else {
                                                i18++;
                                            }
                                        }
                                    } else {
                                        j15 = ((long) (c5919t.f26545c - c5919t.f26544b)) + j13;
                                        c5919t = c5919t.f26548f;
                                        AbstractC6405j.m14275c(c5919t);
                                        j13 = j15;
                                        i15 = 0;
                                    }
                                }
                            } else {
                                j11 = -1;
                            }
                        }
                    }
                } else {
                    while (true) {
                        long j16 = ((long) (c5919t.f26545c - c5919t.f26544b)) + j12;
                        if (j16 > jMax) {
                            break;
                        }
                        c5919t = c5919t.f26548f;
                        AbstractC6405j.m14275c(c5919t);
                        j12 = j16;
                    }
                    if (targetBytes.mo13546c() == 2) {
                        byte bMo13549f3 = targetBytes.mo13549f(0);
                        byte bMo13549f4 = targetBytes.mo13549f(1);
                        long j17 = jMax;
                        while (true) {
                            if (j12 < c5906g.f26512b) {
                                byte[] bArr3 = c5919t.f26543a;
                                i11 = (int) ((((long) c5919t.f26544b) + j17) - j12);
                                int i19 = c5919t.f26545c;
                                while (true) {
                                    if (i11 >= i19) {
                                        j17 = ((long) (c5919t.f26545c - c5919t.f26544b)) + j12;
                                        c5919t = c5919t.f26548f;
                                        AbstractC6405j.m14275c(c5919t);
                                        j12 = j17;
                                    } else {
                                        byte b12 = bArr3[i11];
                                        if (b12 == bMo13549f3 || b12 == bMo13549f4) {
                                            i12 = c5919t.f26544b;
                                            j11 = ((long) (i11 - i12)) + j12;
                                        } else {
                                            i11++;
                                        }
                                    }
                                }
                            } else {
                                j11 = -1;
                            }
                        }
                    } else {
                        int i21 = 0;
                        byte[] bArrMo13548e2 = targetBytes.mo13548e();
                        long j18 = jMax;
                        while (true) {
                            if (j12 < c5906g.f26512b) {
                                byte[] bArr4 = c5919t.f26543a;
                                i11 = (int) ((((long) c5919t.f26544b) + j18) - j12);
                                int i22 = c5919t.f26545c;
                                while (true) {
                                    if (i11 < i22) {
                                        byte b13 = bArr4[i11];
                                        int length2 = bArrMo13548e2.length;
                                        int i23 = i21;
                                        while (true) {
                                            if (i23 >= length2) {
                                                i11++;
                                                i21 = 0;
                                            } else if (b13 == bArrMo13548e2[i23]) {
                                                i12 = c5919t.f26544b;
                                                j11 = ((long) (i11 - i12)) + j12;
                                            } else {
                                                i23++;
                                            }
                                        }
                                    } else {
                                        j18 = ((long) (c5919t.f26545c - c5919t.f26544b)) + j12;
                                        c5919t = c5919t.f26548f;
                                        AbstractC6405j.m14275c(c5919t);
                                        j12 = j18;
                                        i21 = 0;
                                    }
                                }
                            } else {
                                j11 = -1;
                            }
                        }
                    }
                }
            }
            if (j11 != -1) {
                return j11;
            }
            long j19 = c5906g.f26512b;
            if (this.f26540a.mo2962O(c5906g, 8192L) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j19);
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m13562e() throws EOFException {
        mo13521Y(4L);
        int i11 = this.f26541b.readInt();
        return ((i11 & ScoverState.TYPE_NFC_SMART_COVER) << 24) | (((-16777216) & i11) >>> 24) | ((16711680 & i11) >>> 8) | ((65280 & i11) << 8);
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: e0 */
    public final InputStream mo13530e0() {
        return new C5905f(this, 1);
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: i */
    public final C5909j mo13534i(long j11) throws EOFException {
        mo13521Y(j11);
        return this.f26541b.mo13534i(j11);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f26542c;
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: m */
    public final byte[] mo13539m() {
        InterfaceC5924y interfaceC5924y = this.f26540a;
        C5906g c5906g = this.f26541b;
        c5906g.m13520X(interfaceC5924y);
        return c5906g.mo13514N(c5906g.f26512b);
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: n */
    public final boolean mo13540n() {
        if (this.f26542c) {
            throw new IllegalStateException("closed");
        }
        C5906g c5906g = this.f26541b;
        return c5906g.mo13540n() && this.f26540a.mo2962O(c5906g, 8192L) == -1;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer sink) {
        AbstractC6405j.m14278f(sink, "sink");
        C5906g c5906g = this.f26541b;
        if (c5906g.f26512b == 0 && this.f26540a.mo2962O(c5906g, 8192L) == -1) {
            return -1;
        }
        return c5906g.read(sink);
    }

    @Override // p227iz.InterfaceC5908i
    public final byte readByte() {
        mo13521Y(1L);
        return this.f26541b.readByte();
    }

    @Override // p227iz.InterfaceC5908i
    public final int readInt() throws EOFException {
        mo13521Y(4L);
        return this.f26541b.readInt();
    }

    @Override // p227iz.InterfaceC5908i
    public final short readShort() throws EOFException {
        mo13521Y(2L);
        return this.f26541b.readShort();
    }

    @Override // p227iz.InterfaceC5908i
    public final void skip(long j11) throws EOFException {
        if (this.f26542c) {
            throw new IllegalStateException("closed");
        }
        while (j11 > 0) {
            C5906g c5906g = this.f26541b;
            if (c5906g.f26512b == 0 && this.f26540a.mo2962O(c5906g, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j11, c5906g.f26512b);
            c5906g.skip(jMin);
            j11 -= jMin;
        }
    }

    public final String toString() {
        return "buffer(" + this.f26540a + ')';
    }

    @Override // p227iz.InterfaceC5908i
    /* JADX INFO: renamed from: v */
    public final String mo13541v(long j11) throws EOFException {
        if (j11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "limit < 0: ").toString());
        }
        long j12 = j11 == Long.MAX_VALUE ? Long.MAX_VALUE : j11 + 1;
        long jM13560a = m13560a((byte) 10, 0L, j12);
        C5906g c5906g = this.f26541b;
        if (jM13560a != -1) {
            return AbstractC6246a.m14074a(c5906g, jM13560a);
        }
        if (j12 < Long.MAX_VALUE && mo13509I(j12) && c5906g.m13507F(j12 - 1) == 13 && mo13509I(j12 + 1) && c5906g.m13507F(j12) == 10) {
            return AbstractC6246a.m14074a(c5906g, j12);
        }
        C5906g c5906g2 = new C5906g();
        c5906g.m13529e(c5906g2, 0L, Math.min(32, c5906g.f26512b));
        throw new EOFException("\\n not found: limit=" + Math.min(c5906g.f26512b, j11) + " content=" + c5906g2.mo13534i(c5906g2.f26512b).mo13547d() + (char) 8230);
    }
}
