package p227iz;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: iz.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C5917r implements InterfaceC5907h {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5922w f26537a;

    /* JADX INFO: renamed from: b */
    public final C5906g f26538b;

    /* JADX INFO: renamed from: c */
    public boolean f26539c;

    public C5917r(InterfaceC5922w sink) {
        AbstractC6405j.m14278f(sink, "sink");
        this.f26537a = sink;
        this.f26538b = new C5906g();
    }

    @Override // p227iz.InterfaceC5907h
    /* JADX INFO: renamed from: A */
    public final InterfaceC5907h mo13504A(C5909j byteString) {
        AbstractC6405j.m14278f(byteString, "byteString");
        if (this.f26539c) {
            throw new IllegalStateException("closed");
        }
        this.f26538b.m13519W(byteString);
        m13559a();
        return this;
    }

    @Override // p227iz.InterfaceC5907h
    /* JADX INFO: renamed from: C */
    public final InterfaceC5907h mo13505C(String string) {
        AbstractC6405j.m14278f(string, "string");
        if (this.f26539c) {
            throw new IllegalStateException("closed");
        }
        this.f26538b.m13537k0(string);
        m13559a();
        return this;
    }

    @Override // p227iz.InterfaceC5907h
    /* JADX INFO: renamed from: G */
    public final InterfaceC5907h mo13508G(long j11) {
        if (this.f26539c) {
            throw new IllegalStateException("closed");
        }
        this.f26538b.m13532g0(j11);
        m13559a();
        return this;
    }

    @Override // p227iz.InterfaceC5907h
    /* JADX INFO: renamed from: Z */
    public final InterfaceC5907h mo13522Z(long j11) {
        if (this.f26539c) {
            throw new IllegalStateException("closed");
        }
        this.f26538b.m13531f0(j11);
        m13559a();
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC5907h m13559a() {
        if (this.f26539c) {
            throw new IllegalStateException("closed");
        }
        C5906g c5906g = this.f26538b;
        long jM13528d = c5906g.m13528d();
        if (jM13528d > 0) {
            this.f26537a.mo2966g(c5906g, jM13528d);
        }
        return this;
    }

    @Override // p227iz.InterfaceC5907h
    /* JADX INFO: renamed from: b */
    public final C5906g mo13525b() {
        return this.f26538b;
    }

    @Override // p227iz.InterfaceC5922w
    /* JADX INFO: renamed from: c */
    public final C5900a0 mo2965c() {
        return this.f26537a.mo2965c();
    }

    @Override // p227iz.InterfaceC5922w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        InterfaceC5922w interfaceC5922w = this.f26537a;
        if (this.f26539c) {
            return;
        }
        C5906g c5906g = this.f26538b;
        long j11 = c5906g.f26512b;
        if (j11 > 0) {
            interfaceC5922w.mo2966g(c5906g, j11);
        }
        th = null;
        try {
            interfaceC5922w.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f26539c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // p227iz.InterfaceC5907h, p227iz.InterfaceC5922w, java.io.Flushable
    public final void flush() {
        if (this.f26539c) {
            throw new IllegalStateException("closed");
        }
        C5906g c5906g = this.f26538b;
        long j11 = c5906g.f26512b;
        InterfaceC5922w interfaceC5922w = this.f26537a;
        if (j11 > 0) {
            interfaceC5922w.mo2966g(c5906g, j11);
        }
        interfaceC5922w.flush();
    }

    @Override // p227iz.InterfaceC5922w
    /* JADX INFO: renamed from: g */
    public final void mo2966g(C5906g source, long j11) {
        AbstractC6405j.m14278f(source, "source");
        if (this.f26539c) {
            throw new IllegalStateException("closed");
        }
        this.f26538b.mo2966g(source, j11);
        m13559a();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f26539c;
    }

    public final String toString() {
        return "buffer(" + this.f26537a + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer source) {
        AbstractC6405j.m14278f(source, "source");
        if (this.f26539c) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f26538b.write(source);
        m13559a();
        return iWrite;
    }

    @Override // p227iz.InterfaceC5907h
    public final InterfaceC5907h writeByte(int i11) {
        if (this.f26539c) {
            throw new IllegalStateException("closed");
        }
        this.f26538b.m13524a0(i11);
        m13559a();
        return this;
    }

    @Override // p227iz.InterfaceC5907h
    public final InterfaceC5907h writeInt(int i11) {
        if (this.f26539c) {
            throw new IllegalStateException("closed");
        }
        this.f26538b.m13533h0(i11);
        m13559a();
        return this;
    }

    @Override // p227iz.InterfaceC5907h
    public final InterfaceC5907h writeShort(int i11) {
        if (this.f26539c) {
            throw new IllegalStateException("closed");
        }
        this.f26538b.m13535i0(i11);
        m13559a();
        return this;
    }

    @Override // p227iz.InterfaceC5907h
    /* JADX INFO: renamed from: z */
    public final InterfaceC5907h mo13542z(int i11, byte[] bArr) {
        if (this.f26539c) {
            throw new IllegalStateException("closed");
        }
        this.f26538b.write(bArr, 0, i11);
        m13559a();
        return this;
    }

    @Override // p227iz.InterfaceC5907h
    public final InterfaceC5907h write(byte[] source) {
        AbstractC6405j.m14278f(source, "source");
        if (!this.f26539c) {
            this.f26538b.m22734write(source);
            m13559a();
            return this;
        }
        throw new IllegalStateException("closed");
    }
}
