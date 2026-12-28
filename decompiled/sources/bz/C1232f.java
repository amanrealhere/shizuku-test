package bz;

import kotlin.jvm.internal.AbstractC6405j;
import p227iz.C5900a0;
import p227iz.C5906g;
import p227iz.C5911l;
import p227iz.InterfaceC5907h;
import p227iz.InterfaceC5922w;
import p535wy.AbstractC11571b;

/* JADX INFO: renamed from: bz.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C1232f implements InterfaceC5922w {

    /* JADX INFO: renamed from: a */
    public final C5911l f5157a;

    /* JADX INFO: renamed from: b */
    public boolean f5158b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1234h f5159c;

    public C1232f(C1234h c1234h) {
        this.f5159c = c1234h;
        this.f5157a = new C5911l(((InterfaceC5907h) c1234h.f5166f).mo2965c());
    }

    @Override // p227iz.InterfaceC5922w
    /* JADX INFO: renamed from: c */
    public final C5900a0 mo2965c() {
        return this.f5157a;
    }

    @Override // p227iz.InterfaceC5922w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f5158b) {
            return;
        }
        this.f5158b = true;
        C5911l c5911l = this.f5157a;
        C5900a0 c5900a0 = c5911l.f26518e;
        c5911l.f26518e = C5900a0.f26491d;
        c5900a0.mo13484a();
        c5900a0.mo13485b();
        this.f5159c.f5162b = 3;
    }

    @Override // p227iz.InterfaceC5922w, java.io.Flushable
    public final void flush() {
        if (this.f5158b) {
            return;
        }
        ((InterfaceC5907h) this.f5159c.f5166f).flush();
    }

    @Override // p227iz.InterfaceC5922w
    /* JADX INFO: renamed from: g */
    public final void mo2966g(C5906g source, long j11) {
        AbstractC6405j.m14278f(source, "source");
        if (this.f5158b) {
            throw new IllegalStateException("closed");
        }
        AbstractC11571b.m20823c(source.f26512b, 0L, j11);
        ((InterfaceC5907h) this.f5159c.f5166f).mo2966g(source, j11);
    }
}
