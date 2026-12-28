package md;

import c20.AbstractC1500l;
import ca.C1610h;
import ca.C1615m;
import id.C5673a;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import p115e8.C4208e;
import p227iz.AbstractC5901b;
import p227iz.C5918s;
import p403qr.AbstractC8618d;
import p403qr.C8606a;
import p403qr.C8607a0;
import p403qr.C8633i;
import p403qr.C8668t1;
import p403qr.C8671u1;
import p403qr.EnumC8659q1;
import p430rr.AbstractC9023h1;
import p430rr.AbstractC9027h5;
import p578y9.AbstractC12580pf;
import q00.C8473c;
import sr.AbstractC9505w;
import sr.C9485c;
import sr.C9495m;
import sr.C9498p;
import sr.RunnableC9496n;
import tm.C9809a;
import tr.C9883h;
import tr.EnumC9876a;

/* JADX INFO: renamed from: md.p */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7261p implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30738a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f30739b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f30740c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f30741d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f30742e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f30743f;

    public /* synthetic */ RunnableC7261p(AbstractC1500l abstractC1500l, C9809a c9809a, C4208e c4208e, Callable callable, C1610h c1610h) {
        this.f30739b = abstractC1500l;
        this.f30740c = c9809a;
        this.f30741d = c4208e;
        this.f30742e = callable;
        this.f30743f = c1610h;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        C9498p c9498p;
        RunnableC9496n runnableC9496n;
        switch (this.f30738a) {
            case 0:
                AbstractC1500l abstractC1500l = (AbstractC1500l) this.f30739b;
                C9809a c9809a = (C9809a) this.f30740c;
                C4208e c4208e = (C4208e) this.f30741d;
                Callable callable = (Callable) this.f30742e;
                C1615m c1615m = ((C1610h) this.f30743f).f6535a;
                AtomicBoolean atomicBoolean = (AtomicBoolean) abstractC1500l.f6034d;
                C1615m c1615m2 = (C1615m) c9809a.f40245b;
                try {
                    if (c1615m2.m3460e()) {
                        c4208e.m11657M();
                        return;
                    }
                    try {
                        if (!atomicBoolean.get()) {
                            abstractC1500l.mo3344d();
                            atomicBoolean.set(true);
                        }
                        if (c1615m2.m3460e()) {
                            c4208e.m11657M();
                            return;
                        }
                        Object objCall = callable.call();
                        if (c1615m2.m3460e()) {
                            c4208e.m11657M();
                            return;
                        } else {
                            c1615m.m3463h(objCall);
                            return;
                        }
                    } catch (RuntimeException e2) {
                        throw new C5673a(13, e2, "Internal error has occurred when executing ML Kit tasks");
                    }
                } catch (Exception e11) {
                    if (c1615m2.m3460e()) {
                        c4208e.m11657M();
                        return;
                    } else {
                        c1615m.m3462g(e11);
                        return;
                    }
                }
            default:
                C5918s c5918s = new C5918s(new C9495m());
                try {
                    try {
                        try {
                            ((CountDownLatch) this.f30739b).await();
                            ((CyclicBarrier) this.f30740c).await(1000L, TimeUnit.MILLISECONDS);
                        } catch (Throwable th2) {
                            th = th2;
                            C9498p c9498p2 = (C9498p) this.f30743f;
                            c9498p2.f39060i.getClass();
                            c9498p2.f39073v = new RunnableC9496n(c9498p2, new C9883h(c5918s));
                            ((CountDownLatch) this.f30742e).countDown();
                            throw th;
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    } catch (BrokenBarrierException | TimeoutException unused2) {
                        ((C9498p) this.f30743f).m18656s(0, EnumC9876a.INTERNAL_ERROR, C8668t1.f36457m.m17841h("Timed out waiting for second handshake thread. The transport executor pool may have run out of threads"));
                        c9498p = (C9498p) this.f30743f;
                        c9498p.f39060i.getClass();
                        runnableC9496n = new RunnableC9496n(c9498p, new C9883h(c5918s));
                        c9498p.f39073v = runnableC9496n;
                        ((CountDownLatch) this.f30742e).countDown();
                        return;
                    }
                    C9498p c9498p3 = (C9498p) this.f30743f;
                    C8607a0 c8607a0 = c9498p3.f39050S;
                    if (c8607a0 == null) {
                        c9498p3.f39052a = c9498p3.f39034C.createSocket(c9498p3.f39054c.getAddress(), ((C9498p) this.f30743f).f39054c.getPort());
                    } else {
                        InetSocketAddress inetSocketAddress = c8607a0.f36293a;
                        if (inetSocketAddress == null) {
                            throw new C8671u1(C8668t1.f36456l.m17841h("Unsupported SocketAddress implementation " + ((C9498p) this.f30743f).f39050S.f36293a.getClass()), null);
                        }
                        c9498p3.f39052a = C9498p.m18643g(c9498p3, c8607a0.f36294b, inetSocketAddress, c8607a0.f36296d, c8607a0.f36297e);
                    }
                    C9498p c9498p4 = (C9498p) this.f30743f;
                    SSLSocketFactory sSLSocketFactory = c9498p4.f39035D;
                    if (sSLSocketFactory != null) {
                        HostnameVerifier hostnameVerifier = c9498p4.f39036E;
                        Socket socket = c9498p4.f39052a;
                        String host = c9498p4.f39055d;
                        URI uriM18314a = AbstractC9023h1.m18314a(host);
                        if (uriM18314a.getHost() != null) {
                            host = uriM18314a.getHost();
                        }
                        SSLSocket sSLSocketM18665a = AbstractC9505w.m18665a(sSLSocketFactory, hostnameVerifier, socket, host, ((C9498p) this.f30743f).m18649k(), ((C9498p) this.f30743f).f39040I);
                        ((C9498p) this.f30743f).f39053b = sSLSocketM18665a.getSession();
                        ((C9498p) this.f30743f).f39052a = sSLSocketM18665a;
                    }
                    ((C9498p) this.f30743f).f39052a.setTcpNoDelay(true);
                    C5918s c5918s2 = new C5918s(AbstractC5901b.m13499i(((C9498p) this.f30743f).f39052a));
                    try {
                        ((C9485c) this.f30741d).m18629a(AbstractC5901b.m13497g(((C9498p) this.f30743f).f39052a), ((C9498p) this.f30743f).f39052a);
                        C9498p c9498p5 = (C9498p) this.f30743f;
                        C8606a c8606a = c9498p5.f39074w;
                        c8606a.getClass();
                        C8473c c8473c = new C8473c(c8606a);
                        c8473c.m17587y(AbstractC8618d.f36335a, ((C9498p) this.f30743f).f39052a.getRemoteSocketAddress());
                        c8473c.m17587y(AbstractC8618d.f36336b, ((C9498p) this.f30743f).f39052a.getLocalSocketAddress());
                        c8473c.m17587y(AbstractC8618d.f36337c, ((C9498p) this.f30743f).f39053b);
                        c8473c.m17587y(AbstractC9027h5.f37465a, ((C9498p) this.f30743f).f39053b == null ? EnumC8659q1.NONE : EnumC8659q1.PRIVACY_AND_INTEGRITY);
                        c9498p5.f39074w = c8473c.m17573h();
                        C9498p c9498p6 = (C9498p) this.f30743f;
                        c9498p6.f39060i.getClass();
                        c9498p6.f39073v = new RunnableC9496n(c9498p6, new C9883h(c5918s2));
                        ((CountDownLatch) this.f30742e).countDown();
                        synchronized (((C9498p) this.f30743f).f39064m) {
                            try {
                                C9498p c9498p7 = (C9498p) this.f30743f;
                                Socket socket2 = c9498p7.f39052a;
                                AbstractC12580pf.m22112i(socket2, "socket");
                                c9498p7.f39037F = socket2;
                                SSLSession sSLSession = ((C9498p) this.f30743f).f39053b;
                                if (sSLSession != null) {
                                    new C8633i(sSLSession);
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                            break;
                        }
                        return;
                    } catch (C8671u1 e12) {
                        e = e12;
                        c5918s = c5918s2;
                        ((C9498p) this.f30743f).m18656s(0, EnumC9876a.INTERNAL_ERROR, e.f36463a);
                        c9498p = (C9498p) this.f30743f;
                        c9498p.f39060i.getClass();
                        runnableC9496n = new RunnableC9496n(c9498p, new C9883h(c5918s));
                        c9498p.f39073v = runnableC9496n;
                        ((CountDownLatch) this.f30742e).countDown();
                        return;
                    } catch (Exception e13) {
                        e = e13;
                        c5918s = c5918s2;
                        ((C9498p) this.f30743f).m18653o(e);
                        c9498p = (C9498p) this.f30743f;
                        c9498p.f39060i.getClass();
                        runnableC9496n = new RunnableC9496n(c9498p, new C9883h(c5918s));
                        c9498p.f39073v = runnableC9496n;
                        ((CountDownLatch) this.f30742e).countDown();
                        return;
                    } catch (Throwable th4) {
                        th = th4;
                        c5918s = c5918s2;
                        C9498p c9498p8 = (C9498p) this.f30743f;
                        c9498p8.f39060i.getClass();
                        c9498p8.f39073v = new RunnableC9496n(c9498p8, new C9883h(c5918s));
                        ((CountDownLatch) this.f30742e).countDown();
                        throw th;
                    }
                } catch (C8671u1 e14) {
                    e = e14;
                    ((C9498p) this.f30743f).m18656s(0, EnumC9876a.INTERNAL_ERROR, e.f36463a);
                    c9498p = (C9498p) this.f30743f;
                    c9498p.f39060i.getClass();
                    runnableC9496n = new RunnableC9496n(c9498p, new C9883h(c5918s));
                    c9498p.f39073v = runnableC9496n;
                    ((CountDownLatch) this.f30742e).countDown();
                    return;
                } catch (Exception e15) {
                    e = e15;
                    ((C9498p) this.f30743f).m18653o(e);
                    c9498p = (C9498p) this.f30743f;
                    c9498p.f39060i.getClass();
                    runnableC9496n = new RunnableC9496n(c9498p, new C9883h(c5918s));
                    c9498p.f39073v = runnableC9496n;
                    ((CountDownLatch) this.f30742e).countDown();
                    return;
                }
                break;
        }
    }

    public RunnableC7261p(C9498p c9498p, CountDownLatch countDownLatch, CyclicBarrier cyclicBarrier, C9485c c9485c, CountDownLatch countDownLatch2) {
        this.f30743f = c9498p;
        this.f30739b = countDownLatch;
        this.f30740c = cyclicBarrier;
        this.f30741d = c9485c;
        this.f30742e = countDownLatch2;
    }
}
