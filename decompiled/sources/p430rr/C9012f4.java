package p430rr;

import java.net.SocketAddress;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import p578y9.AbstractC12580pf;
import sr.C9491i;

/* JADX INFO: renamed from: rr.f4 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9012f4 implements InterfaceC8980b0 {

    /* JADX INFO: renamed from: a */
    public final C9491i f37403a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f37404b = new AtomicInteger(1);

    public C9012f4(C9491i c9491i) {
        this.f37403a = c9491i;
    }

    @Override // p430rr.InterfaceC8980b0
    /* JADX INFO: renamed from: Q */
    public final ScheduledExecutorService mo18264Q() {
        return this.f37403a.f38978d;
    }

    @Override // p430rr.InterfaceC8980b0
    /* JADX INFO: renamed from: S */
    public final InterfaceC9001e0 mo18265S(SocketAddress socketAddress, C8973a0 c8973a0, C9121v1 c9121v1) {
        return this.f37403a.mo18265S(socketAddress, c8973a0, c9121v1);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int iDecrementAndGet = this.f37404b.decrementAndGet();
        AbstractC12580pf.m22115l(iDecrementAndGet, "Reference count has gone negative: %s", iDecrementAndGet >= 0);
        if (iDecrementAndGet == 0) {
            this.f37403a.close();
        }
    }
}
