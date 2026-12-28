package bz;

import kotlin.jvm.internal.AbstractC6405j;
import p227iz.C5900a0;
import p227iz.C5906g;
import p227iz.C5911l;
import p227iz.InterfaceC5907h;
import p227iz.InterfaceC5922w;

/* JADX INFO: renamed from: bz.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C1229c implements InterfaceC5922w {

    /* JADX INFO: renamed from: a */
    public final C5911l f5148a;

    /* JADX INFO: renamed from: b */
    public boolean f5149b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1234h f5150c;

    public C1229c(C1234h c1234h) {
        this.f5150c = c1234h;
        this.f5148a = new C5911l(((InterfaceC5907h) c1234h.f5166f).mo2965c());
    }

    @Override // p227iz.InterfaceC5922w
    /* JADX INFO: renamed from: c */
    public final C5900a0 mo2965c() {
        return this.f5148a;
    }

    @Override // p227iz.InterfaceC5922w, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f5149b) {
            return;
        }
        this.f5149b = true;
        ((InterfaceC5907h) this.f5150c.f5166f).mo13505C("0\r\n\r\n");
        C5911l c5911l = this.f5148a;
        C5900a0 c5900a0 = c5911l.f26518e;
        c5911l.f26518e = C5900a0.f26491d;
        c5900a0.mo13484a();
        c5900a0.mo13485b();
        this.f5150c.f5162b = 3;
    }

    @Override // p227iz.InterfaceC5922w, java.io.Flushable
    public final synchronized void flush() {
        if (this.f5149b) {
            return;
        }
        ((InterfaceC5907h) this.f5150c.f5166f).flush();
    }

    @Override // p227iz.InterfaceC5922w
    /* JADX INFO: renamed from: g */
    public final void mo2966g(C5906g source, long j11) {
        InterfaceC5907h interfaceC5907h = (InterfaceC5907h) this.f5150c.f5166f;
        AbstractC6405j.m14278f(source, "source");
        if (this.f5149b) {
            throw new IllegalStateException("closed");
        }
        if (j11 == 0) {
            return;
        }
        interfaceC5907h.mo13508G(j11);
        interfaceC5907h.mo13505C("\r\n");
        interfaceC5907h.mo2966g(source, j11);
        interfaceC5907h.mo13505C("\r\n");
    }
}
