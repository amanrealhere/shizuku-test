package p430rr;

import java.io.IOException;
import java.net.SocketAddress;
import java.util.concurrent.ScheduledExecutorService;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C9049l implements InterfaceC8980b0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8980b0 f37571a;

    public C9049l(InterfaceC8980b0 interfaceC8980b0, ExecutorC9052l2 executorC9052l2) {
        AbstractC12580pf.m22112i(interfaceC8980b0, "delegate");
        this.f37571a = interfaceC8980b0;
    }

    @Override // p430rr.InterfaceC8980b0
    /* JADX INFO: renamed from: Q */
    public final ScheduledExecutorService mo18264Q() {
        return this.f37571a.mo18264Q();
    }

    @Override // p430rr.InterfaceC8980b0
    /* JADX INFO: renamed from: S */
    public final InterfaceC9001e0 mo18265S(SocketAddress socketAddress, C8973a0 c8973a0, C9121v1 c9121v1) {
        return new C9042k(this, this.f37571a.mo18265S(socketAddress, c8973a0, c9121v1), c8973a0.f37299a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f37571a.close();
    }
}
