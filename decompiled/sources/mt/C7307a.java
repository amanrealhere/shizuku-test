package mt;

import kotlin.jvm.internal.AbstractC6405j;
import p326nt.InterfaceC7650g;

/* JADX INFO: renamed from: mt.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7307a implements InterfaceC7650g {
    @Override // p326nt.InterfaceC7650g
    /* JADX INFO: renamed from: R */
    public final void mo13349R(Object obj) {
        C7308b instance = (C7308b) obj;
        AbstractC6405j.m14278f(instance, "instance");
        if (instance != C7308b.f30891l) {
            throw new IllegalArgumentException("Only ChunkBuffer.Empty instance could be recycled.");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // p326nt.InterfaceC7650g
    /* JADX INFO: renamed from: k */
    public final Object mo13350k() {
        return C7308b.f30891l;
    }
}
