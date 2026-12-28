package lt;

import at.C0776a;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC6405j;
import mt.AbstractC7309c;
import mt.C7308b;
import p247jt.AbstractC6191b;
import p257k3.AbstractC6317a;
import p326nt.InterfaceC7650g;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC10964ae;
import p522w9.AbstractC11059fe;
import p522w9.AbstractC11210ne;
import p566xx.AbstractC12151a;

/* JADX INFO: renamed from: lt.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6845c implements Appendable, Closeable {

    /* JADX INFO: renamed from: H */
    public int f29801H;

    /* JADX INFO: renamed from: a */
    public final InterfaceC7650g f29802a;

    /* JADX INFO: renamed from: b */
    public C7308b f29803b;

    /* JADX INFO: renamed from: c */
    public C7308b f29804c;

    /* JADX INFO: renamed from: d */
    public ByteBuffer f29805d;

    /* JADX INFO: renamed from: e */
    public int f29806e;

    /* JADX INFO: renamed from: f */
    public int f29807f;

    /* JADX INFO: renamed from: s */
    public int f29808s;

    public C6845c() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C7308b.f30888i;
        C6849g pool = AbstractC6844b.f29800a;
        AbstractC6405j.m14278f(pool, "pool");
        this.f29802a = pool;
        this.f29805d = AbstractC6191b.f27533a;
    }

    /* JADX INFO: renamed from: a */
    public final void m15026a() {
        C7308b c7308b = this.f29804c;
        if (c7308b != null) {
            this.f29806e = c7308b.f29796c;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        InterfaceC7650g pool = this.f29802a;
        C7308b c7308bM15034t = m15034t();
        if (c7308bM15034t == null) {
            return;
        }
        C7308b c7308bM15624i = c7308bM15034t;
        do {
            try {
                ByteBuffer source = c7308bM15624i.f29794a;
                AbstractC6405j.m14278f(source, "source");
                c7308bM15624i = c7308bM15624i.m15624i();
            } finally {
                AbstractC6405j.m14278f(pool, "pool");
                while (c7308bM15034t != null) {
                    C7308b c7308bM15622g = c7308bM15034t.m15622g();
                    c7308bM15034t.m15626k(pool);
                    c7308bM15034t = c7308bM15622g;
                }
            }
        } while (c7308bM15624i != null);
    }

    @Override // java.lang.Appendable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final C6845c append(CharSequence charSequence, int i11, int i12) {
        if (charSequence == null) {
            return append("null", i11, i12);
        }
        AbstractC11210ne.m20509e(this, charSequence, i11, i12, AbstractC12151a.f46090a);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final void m15028e(CharSequence charSequence) {
        if (charSequence == null) {
            append("null", 0, 4);
        } else {
            append(charSequence, 0, charSequence.length());
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m15029h(C7308b c7308b) {
        C7308b c7308b2 = c7308b;
        while (true) {
            C7308b c7308bM15624i = c7308b2.m15624i();
            if (c7308bM15624i == null) {
                break;
            } else {
                c7308b2 = c7308bM15624i;
            }
        }
        long jM20383a = AbstractC11059fe.m20383a(c7308b) - ((long) (c7308b2.f29796c - c7308b2.f29795b));
        if (jM20383a >= 2147483647L) {
            throw new IllegalArgumentException(AbstractC10177l0.m19438d(jM20383a, "Long value ", " of total size increase doesn't fit into 32-bit integer"));
        }
        m15030j(c7308b, c7308b2, (int) jM20383a);
    }

    /* JADX INFO: renamed from: j */
    public final void m15030j(C7308b c7308b, C7308b c7308b2, int i11) {
        C7308b c7308b3 = this.f29804c;
        if (c7308b3 == null) {
            this.f29803b = c7308b;
            this.f29801H = 0;
        } else {
            c7308b3.m15628m(c7308b);
            int i12 = this.f29806e;
            c7308b3.m15021b(i12);
            this.f29801H = (i12 - this.f29808s) + this.f29801H;
        }
        this.f29804c = c7308b2;
        this.f29801H += i11;
        this.f29805d = c7308b2.f29794a;
        this.f29806e = c7308b2.f29796c;
        this.f29808s = c7308b2.f29795b;
        this.f29807f = c7308b2.f29798e;
    }

    /* JADX INFO: renamed from: l */
    public final C7308b m15031l() {
        C7308b c7308b = (C7308b) this.f29802a.mo13350k();
        c7308b.m15025f();
        if (c7308b.m15624i() != null) {
            throw new IllegalStateException("It should be a single buffer chunk.");
        }
        m15030j(c7308b, c7308b, 0);
        return c7308b;
    }

    /* JADX INFO: renamed from: r */
    public final C6846d m15032r() {
        int i11 = (this.f29806e - this.f29808s) + this.f29801H;
        C7308b c7308bM15034t = m15034t();
        return c7308bM15034t == null ? C6846d.f29809H : new C6846d(c7308bM15034t, i11, this.f29802a);
    }

    /* JADX INFO: renamed from: s */
    public final C7308b m15033s(int i11) {
        C7308b c7308b;
        int i12 = this.f29807f;
        int i13 = this.f29806e;
        if (i12 - i13 < i11 || (c7308b = this.f29804c) == null) {
            return m15031l();
        }
        c7308b.m15021b(i13);
        return c7308b;
    }

    /* JADX INFO: renamed from: t */
    public final C7308b m15034t() {
        C7308b c7308b = this.f29803b;
        if (c7308b == null) {
            return null;
        }
        C7308b c7308b2 = this.f29804c;
        if (c7308b2 != null) {
            c7308b2.m15021b(this.f29806e);
        }
        this.f29803b = null;
        this.f29804c = null;
        this.f29806e = 0;
        this.f29807f = 0;
        this.f29808s = 0;
        this.f29801H = 0;
        this.f29805d = AbstractC6191b.f27533a;
        return c7308b;
    }

    public final String toString() {
        return "BytePacketBuilder[0x" + hashCode() + ']';
    }

    /* JADX INFO: renamed from: x */
    public final void m15035x(byte b9) throws C0776a {
        int i11 = this.f29806e;
        if (i11 < this.f29807f) {
            this.f29806e = i11 + 1;
            this.f29805d.put(i11, b9);
            return;
        }
        C7308b c7308bM15031l = m15031l();
        int i12 = c7308bM15031l.f29796c;
        if (i12 == c7308bM15031l.f29798e) {
            throw new C0776a("No free space in the buffer to write a byte");
        }
        c7308bM15031l.f29794a.put(i12, b9);
        c7308bM15031l.f29796c = i12 + 1;
        this.f29806e++;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX INFO: renamed from: y */
    public final void m15036y(C6846d packet) {
        AbstractC6405j.m14278f(packet, "packet");
        C7308b c7308bM15045j = packet.m15045j();
        C7308b c7308b = C7308b.f30891l;
        if (c7308bM15045j == c7308b) {
            c7308bM15045j = null;
        } else {
            packet.m15051y(c7308b);
            packet.m15050x(0L);
        }
        if (c7308bM15045j == null) {
            packet.m15048s();
            return;
        }
        C7308b c7308b2 = this.f29804c;
        if (c7308b2 == null) {
            m15029h(c7308bM15045j);
            return;
        }
        InterfaceC7650g interfaceC7650g = packet.f29814a;
        c7308b2.m15021b(this.f29806e);
        int i11 = c7308b2.f29799f;
        int i12 = c7308b2.f29796c;
        int i13 = i12 - c7308b2.f29795b;
        int i14 = c7308bM15045j.f29796c - c7308bM15045j.f29795b;
        int i15 = AbstractC6851i.f29821a;
        if (i14 < i15) {
            int i16 = c7308b2.f29798e;
            if (i14 > (i16 - i12) + (i11 - i16)) {
                i14 = -1;
            }
        } else {
            i14 = -1;
        }
        if (i13 >= i15 || i13 > c7308bM15045j.f29797d || c7308bM15045j.m15625j() != 1) {
            i13 = -1;
        }
        if (i14 == -1 && i13 == -1) {
            m15029h(c7308bM15045j);
            return;
        }
        if (i13 == -1 || i14 <= i13) {
            int i17 = c7308b2.f29798e;
            AbstractC10964ae.m20329a(c7308b2, c7308bM15045j, (i11 - i17) + (i17 - c7308b2.f29796c));
            m15026a();
            C7308b c7308bM15622g = c7308bM15045j.m15622g();
            if (c7308bM15622g != null) {
                m15029h(c7308bM15622g);
            }
            c7308bM15045j.m15626k(interfaceC7650g);
            return;
        }
        if (i14 != -1 && i13 >= i14) {
            throw new IllegalStateException(AbstractC6317a.m14163g(i13, i14, "prep = ", ", app = "));
        }
        int i18 = c7308b2.f29796c;
        int i19 = c7308b2.f29795b;
        int i21 = i18 - i19;
        int i22 = c7308bM15045j.f29795b;
        if (i22 < i21) {
            throw new IllegalArgumentException("Not enough space in the beginning to prepend bytes");
        }
        int i23 = i22 - i21;
        AbstractC6191b.m14007a(c7308b2.f29794a, c7308bM15045j.f29794a, i19, i21, i23);
        c7308b2.m15022c(i21);
        c7308bM15045j.m15024e(i23);
        C7308b c7308b3 = this.f29803b;
        if (c7308b3 == null) {
            throw new IllegalStateException("head should't be null since it is already handled in the fast-path");
        }
        if (c7308b3 == c7308b2) {
            this.f29803b = c7308bM15045j;
        } else {
            while (true) {
                C7308b c7308bM15624i = c7308b3.m15624i();
                AbstractC6405j.m14275c(c7308bM15624i);
                if (c7308bM15624i == c7308b2) {
                    break;
                } else {
                    c7308b3 = c7308bM15624i;
                }
            }
            c7308b3.m15628m(c7308bM15045j);
        }
        c7308b2.m15626k(this.f29802a);
        while (true) {
            C7308b c7308bM15624i2 = c7308bM15045j.m15624i();
            if (c7308bM15624i2 == null) {
                this.f29804c = c7308bM15045j;
                return;
            }
            c7308bM15045j = c7308bM15624i2;
        }
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        m15028e(charSequence);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c11) {
        int i11 = this.f29806e;
        int i12 = 4;
        if (this.f29807f - i11 >= 3) {
            ByteBuffer byteBuffer = this.f29805d;
            if (c11 >= 0 && c11 < 128) {
                byteBuffer.put(i11, (byte) c11);
                i12 = 1;
            } else if (128 <= c11 && c11 < 2048) {
                byteBuffer.put(i11, (byte) (((c11 >> 6) & 31) | 192));
                byteBuffer.put(i11 + 1, (byte) ((c11 & '?') | 128));
                i12 = 2;
            } else if (2048 <= c11 && c11 < 0) {
                byteBuffer.put(i11, (byte) (((c11 >> '\f') & 15) | 224));
                byteBuffer.put(i11 + 1, (byte) (((c11 >> 6) & 63) | 128));
                byteBuffer.put(i11 + 2, (byte) ((c11 & '?') | 128));
                i12 = 3;
            } else {
                if (0 > c11 || c11 >= 0) {
                    AbstractC7309c.m15632c(c11);
                    throw null;
                }
                byteBuffer.put(i11, (byte) (((c11 >> 18) & 7) | 240));
                byteBuffer.put(i11 + 1, (byte) (((c11 >> '\f') & 63) | 128));
                byteBuffer.put(i11 + 2, (byte) (((c11 >> 6) & 63) | 128));
                byteBuffer.put(i11 + 3, (byte) ((c11 & '?') | 128));
            }
            this.f29806e = i11 + i12;
            return this;
        }
        C7308b c7308bM15033s = m15033s(3);
        try {
            ByteBuffer byteBuffer2 = c7308bM15033s.f29794a;
            int i13 = c7308bM15033s.f29796c;
            if (c11 >= 0 && c11 < 128) {
                byteBuffer2.put(i13, (byte) c11);
                i12 = 1;
            } else if (128 <= c11 && c11 < 2048) {
                byteBuffer2.put(i13, (byte) (((c11 >> 6) & 31) | 192));
                byteBuffer2.put(i13 + 1, (byte) ((c11 & '?') | 128));
                i12 = 2;
            } else if (2048 <= c11 && c11 < 0) {
                byteBuffer2.put(i13, (byte) (((c11 >> '\f') & 15) | 224));
                byteBuffer2.put(i13 + 1, (byte) (((c11 >> 6) & 63) | 128));
                byteBuffer2.put(i13 + 2, (byte) ((c11 & '?') | 128));
                i12 = 3;
            } else {
                if (0 > c11 || c11 >= 0) {
                    AbstractC7309c.m15632c(c11);
                    throw null;
                }
                byteBuffer2.put(i13, (byte) (((c11 >> 18) & 7) | 240));
                byteBuffer2.put(i13 + 1, (byte) (((c11 >> '\f') & 63) | 128));
                byteBuffer2.put(i13 + 2, (byte) (((c11 >> 6) & 63) | 128));
                byteBuffer2.put(i13 + 3, (byte) ((c11 & '?') | 128));
            }
            c7308bM15033s.m15020a(i12);
            m15026a();
            return this;
        } catch (Throwable th2) {
            m15026a();
            throw th2;
        }
    }
}
