package p403qr;

import androidx.fragment.app.C0468m0;
import p202hx.C5502m;
import p359ow.C8055d;
import p430rr.C8978a5;
import p430rr.C9063n;
import p430rr.ExecutorC9052l2;
import p430rr.ScheduledExecutorServiceC9108t2;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: qr.h1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8632h1 {

    /* JADX INFO: renamed from: a */
    public final int f36369a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8656p1 f36370b;

    /* JADX INFO: renamed from: c */
    public final ExecutorC8686z1 f36371c;

    /* JADX INFO: renamed from: d */
    public final C8978a5 f36372d;

    /* JADX INFO: renamed from: e */
    public final ScheduledExecutorServiceC9108t2 f36373e;

    /* JADX INFO: renamed from: f */
    public final C9063n f36374f;

    /* JADX INFO: renamed from: g */
    public final ExecutorC9052l2 f36375g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC8629g1 f36376h;

    /* JADX INFO: renamed from: i */
    public final C8644l1 f36377i;

    public C8632h1(C5502m c5502m) {
        Integer num = (Integer) c5502m.f25308a;
        AbstractC12580pf.m22112i(num, "defaultPort not set");
        this.f36369a = num.intValue();
        InterfaceC8656p1 interfaceC8656p1 = (InterfaceC8656p1) c5502m.f25309b;
        AbstractC12580pf.m22112i(interfaceC8656p1, "proxyDetector not set");
        this.f36370b = interfaceC8656p1;
        ExecutorC8686z1 executorC8686z1 = (ExecutorC8686z1) c5502m.f25310c;
        AbstractC12580pf.m22112i(executorC8686z1, "syncContext not set");
        this.f36371c = executorC8686z1;
        C8978a5 c8978a5 = (C8978a5) c5502m.f25311d;
        AbstractC12580pf.m22112i(c8978a5, "serviceConfigParser not set");
        this.f36372d = c8978a5;
        this.f36373e = (ScheduledExecutorServiceC9108t2) c5502m.f25312e;
        this.f36374f = (C9063n) c5502m.f25313f;
        this.f36375g = (ExecutorC9052l2) c5502m.f25314g;
        InterfaceC8629g1 interfaceC8629g1 = (C8055d) c5502m.f25315h;
        this.f36376h = interfaceC8629g1 == null ? new C8633i(10) : interfaceC8629g1;
        this.f36377i = (C8644l1) c5502m.f25316i;
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1364b(this.f36369a, "defaultPort");
        c0468m0M22073b.m1372j(this.f36370b, "proxyDetector");
        c0468m0M22073b.m1372j(this.f36371c, "syncContext");
        c0468m0M22073b.m1372j(this.f36372d, "serviceConfigParser");
        c0468m0M22073b.m1372j(null, "customArgs");
        c0468m0M22073b.m1372j(this.f36373e, "scheduledExecutorService");
        c0468m0M22073b.m1372j(this.f36374f, "channelLogger");
        c0468m0M22073b.m1372j(this.f36375g, "executor");
        c0468m0M22073b.m1372j(null, "overrideAuthority");
        c0468m0M22073b.m1372j(this.f36376h, "metricRecorder");
        c0468m0M22073b.m1372j(this.f36377i, "nameResolverRegistry");
        return c0468m0M22073b.toString();
    }
}
