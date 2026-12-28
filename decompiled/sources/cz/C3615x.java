package cz;

import java.io.InterruptedIOException;
import kotlin.jvm.internal.AbstractC6405j;
import p227iz.C5900a0;
import p227iz.C5906g;
import p227iz.InterfaceC5922w;
import p535wy.AbstractC11571b;

/* JADX INFO: renamed from: cz.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C3615x implements InterfaceC5922w {

    /* JADX INFO: renamed from: a */
    public final boolean f19546a;

    /* JADX INFO: renamed from: b */
    public final C5906g f19547b = new C5906g();

    /* JADX INFO: renamed from: c */
    public boolean f19548c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3586a0 f19549d;

    public C3615x(C3586a0 c3586a0, boolean z9) {
        this.f19549d = c3586a0;
        this.f19546a = z9;
    }

    /* JADX INFO: renamed from: a */
    public final void m10857a(boolean z9) {
        long jMin;
        boolean z11;
        C3586a0 c3586a0 = this.f19549d;
        synchronized (c3586a0) {
            c3586a0.f19428l.m13501h();
            while (c3586a0.f19421e >= c3586a0.f19422f && !this.f19546a && !this.f19548c) {
                try {
                    synchronized (c3586a0) {
                        EnumC3589c enumC3589c = c3586a0.f19429m;
                        if (enumC3589c != null) {
                            break;
                        }
                        try {
                            c3586a0.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    }
                } catch (Throwable th2) {
                    c3586a0.f19428l.m10859k();
                    throw th2;
                }
            }
            c3586a0.f19428l.m10859k();
            c3586a0.m10804b();
            jMin = Math.min(c3586a0.f19422f - c3586a0.f19421e, this.f19547b.f26512b);
            c3586a0.f19421e += jMin;
            z11 = z9 && jMin == this.f19547b.f26512b;
        }
        this.f19549d.f19428l.m13501h();
        try {
            C3586a0 c3586a1 = this.f19549d;
            c3586a1.f19418b.m10848r(c3586a1.f19417a, z11, this.f19547b, jMin);
        } finally {
            this.f19549d.f19428l.m10859k();
        }
    }

    @Override // p227iz.InterfaceC5922w
    /* JADX INFO: renamed from: c */
    public final C5900a0 mo2965c() {
        return this.f19549d.f19428l;
    }

    @Override // p227iz.InterfaceC5922w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z9;
        C3586a0 c3586a0 = this.f19549d;
        byte[] bArr = AbstractC11571b.f44690a;
        synchronized (c3586a0) {
            if (this.f19548c) {
                return;
            }
            synchronized (c3586a0) {
                z9 = c3586a0.f19429m == null;
            }
            C3586a0 c3586a1 = this.f19549d;
            if (!c3586a1.f19426j.f19546a) {
                if (this.f19547b.f26512b > 0) {
                    while (this.f19547b.f26512b > 0) {
                        m10857a(true);
                    }
                } else if (z9) {
                    c3586a1.f19418b.m10848r(c3586a1.f19417a, true, null, 0L);
                }
            }
            synchronized (this.f19549d) {
                this.f19548c = true;
            }
            this.f19549d.f19418b.flush();
            this.f19549d.m10803a();
        }
    }

    @Override // p227iz.InterfaceC5922w, java.io.Flushable
    public final void flush() {
        C3586a0 c3586a0 = this.f19549d;
        byte[] bArr = AbstractC11571b.f44690a;
        synchronized (c3586a0) {
            c3586a0.m10804b();
        }
        while (this.f19547b.f26512b > 0) {
            m10857a(false);
            this.f19549d.f19418b.flush();
        }
    }

    @Override // p227iz.InterfaceC5922w
    /* JADX INFO: renamed from: g */
    public final void mo2966g(C5906g source, long j11) {
        AbstractC6405j.m14278f(source, "source");
        byte[] bArr = AbstractC11571b.f44690a;
        C5906g c5906g = this.f19547b;
        c5906g.mo2966g(source, j11);
        while (c5906g.f26512b >= 16384) {
            m10857a(false);
        }
    }
}
