package sr;

import bz.C1227a;
import io.grpc.okhttp.internal.C5697c;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import javax.net.ssl.SSLSocketFactory;
import p20.C8114d;
import p334o2.C7783n;
import p367p5.RunnableC8139i;
import p430rr.C8973a0;
import p430rr.C9007f;
import p430rr.C9121v1;
import p430rr.InterfaceC8980b0;
import p430rr.InterfaceC9001e0;
import p430rr.InterfaceC9053l3;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: sr.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C9491i implements InterfaceC8980b0 {

    /* JADX INFO: renamed from: H */
    public final int f38968H;

    /* JADX INFO: renamed from: L */
    public final boolean f38969L;

    /* JADX INFO: renamed from: M */
    public final C9007f f38970M;

    /* JADX INFO: renamed from: Q */
    public final long f38971Q;

    /* JADX INFO: renamed from: X */
    public final int f38972X;

    /* JADX INFO: renamed from: Y */
    public final int f38973Y;

    /* JADX INFO: renamed from: Z */
    public boolean f38974Z;

    /* JADX INFO: renamed from: a */
    public final InterfaceC9053l3 f38975a;

    /* JADX INFO: renamed from: b */
    public final Executor f38976b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9053l3 f38977c;

    /* JADX INFO: renamed from: d */
    public final ScheduledExecutorService f38978d;

    /* JADX INFO: renamed from: e */
    public final C8114d f38979e;

    /* JADX INFO: renamed from: f */
    public final SSLSocketFactory f38980f;

    /* JADX INFO: renamed from: s */
    public final C5697c f38981s;

    public C9491i(InterfaceC9053l3 interfaceC9053l3, C7783n c7783n, SSLSocketFactory sSLSocketFactory, C5697c c5697c, int i11, boolean z9, long j11, long j12, int i12, int i13, C8114d c8114d) {
        this.f38975a = interfaceC9053l3;
        this.f38976b = (Executor) interfaceC9053l3.mo12372a();
        this.f38977c = c7783n;
        this.f38978d = (ScheduledExecutorService) c7783n.mo12372a();
        this.f38980f = sSLSocketFactory;
        this.f38981s = c5697c;
        this.f38968H = i11;
        this.f38969L = z9;
        this.f38970M = new C9007f(j11);
        this.f38971Q = j12;
        this.f38972X = i12;
        this.f38973Y = i13;
        AbstractC12580pf.m22112i(c8114d, "transportTracerFactory");
        this.f38979e = c8114d;
    }

    @Override // p430rr.InterfaceC8980b0
    /* JADX INFO: renamed from: Q */
    public final ScheduledExecutorService mo18264Q() {
        return this.f38978d;
    }

    @Override // p430rr.InterfaceC8980b0
    /* JADX INFO: renamed from: S */
    public final InterfaceC9001e0 mo18265S(SocketAddress socketAddress, C8973a0 c8973a0, C9121v1 c9121v1) {
        if (this.f38974Z) {
            throw new IllegalStateException("The transport factory is closed.");
        }
        C9007f c9007f = this.f38970M;
        long j11 = c9007f.f37395b.get();
        C9498p c9498p = new C9498p(this, (InetSocketAddress) socketAddress, c8973a0.f37299a, c8973a0.f37300b, c8973a0.f37301c, new RunnableC8139i(14, new C1227a(c9007f, j11, 3)));
        if (this.f38969L) {
            c9498p.f39042K = true;
            c9498p.f39043L = j11;
            c9498p.f39044M = this.f38971Q;
        }
        return c9498p;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f38974Z) {
            return;
        }
        this.f38974Z = true;
        this.f38975a.mo12373d(this.f38976b);
        this.f38977c.mo12373d(this.f38978d);
    }
}
