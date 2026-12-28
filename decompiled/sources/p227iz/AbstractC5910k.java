package p227iz;

import java.io.IOException;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: iz.k */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5910k implements InterfaceC5924y {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5924y f26517a;

    public AbstractC5910k(InterfaceC5924y delegate) {
        AbstractC6405j.m14278f(delegate, "delegate");
        this.f26517a = delegate;
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: c */
    public final C5900a0 mo2964c() {
        return this.f26517a.mo2964c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f26517a.close();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f26517a + ')';
    }
}
