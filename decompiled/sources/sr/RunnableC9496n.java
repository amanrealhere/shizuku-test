package sr;

import java.io.IOException;
import java.util.Map;
import java.util.logging.Level;
import p403qr.C8668t1;
import p430rr.C8996d2;
import q00.C8473c;
import tr.C9883h;
import tr.EnumC9876a;

/* JADX INFO: renamed from: sr.n */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC9496n implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C8473c f39024a;

    /* JADX INFO: renamed from: b */
    public final C9883h f39025b;

    /* JADX INFO: renamed from: c */
    public boolean f39026c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9498p f39027d;

    public RunnableC9496n(C9498p c9498p, C9883h c9883h) {
        this.f39027d = c9498p;
        Level level = Level.FINE;
        this.f39024a = new C8473c();
        this.f39026c = true;
        this.f39025b = c9883h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8668t1 c8668t1M17841h;
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName("OkHttpClientTransport");
        while (this.f39025b.m19114a(this)) {
            try {
                C8996d2 c8996d2 = this.f39027d.f39041J;
                if (c8996d2 != null) {
                    c8996d2.m18300a();
                }
            } catch (Throwable th2) {
                try {
                    C9498p c9498p = this.f39027d;
                    EnumC9876a enumC9876a = EnumC9876a.PROTOCOL_ERROR;
                    C8668t1 c8668t1M17840g = C8668t1.f36456l.m17841h("error in frame handler").m17840g(th2);
                    Map map = C9498p.f39029U;
                    c9498p.m18656s(0, enumC9876a, c8668t1M17840g);
                    try {
                        this.f39025b.close();
                    } catch (IOException e2) {
                        e = e2;
                        C9498p.f39030V.log(Level.INFO, "Exception closing frame reader", (Throwable) e);
                    } catch (RuntimeException e11) {
                        if (!"bio == null".equals(e11.getMessage())) {
                            throw e11;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        this.f39025b.close();
                    } catch (IOException e12) {
                        C9498p.f39030V.log(Level.INFO, "Exception closing frame reader", (Throwable) e12);
                    } catch (RuntimeException e13) {
                        if (!"bio == null".equals(e13.getMessage())) {
                            throw e13;
                        }
                    }
                    this.f39027d.f39061j.m594r();
                    Thread.currentThread().setName(name);
                    throw th3;
                }
            }
        }
        synchronized (this.f39027d.f39064m) {
            c8668t1M17841h = this.f39027d.f39075x;
        }
        if (c8668t1M17841h == null) {
            c8668t1M17841h = C8668t1.f36457m.m17841h("End of stream or IOException");
        }
        this.f39027d.m18656s(0, EnumC9876a.INTERNAL_ERROR, c8668t1M17841h);
        try {
            this.f39025b.close();
        } catch (IOException e14) {
            e = e14;
            C9498p.f39030V.log(Level.INFO, "Exception closing frame reader", (Throwable) e);
        } catch (RuntimeException e15) {
            if (!"bio == null".equals(e15.getMessage())) {
                throw e15;
            }
        }
        this.f39027d.f39061j.m594r();
        Thread.currentThread().setName(name);
    }
}
