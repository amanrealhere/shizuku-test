package p430rr;

import androidx.fragment.app.C0468m0;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import ec.C4223b;
import io.grpc.Metadata;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import p005a4.RunnableC0089a;
import p005a4.RunnableC0090b;
import p316n5.C7480a;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8630h;
import p403qr.C8610b;
import p403qr.C8657q;
import p403qr.C8660r;
import p403qr.C8668t1;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.q2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9087q2 extends AbstractC8618d {

    /* JADX INFO: renamed from: j */
    public final String f37673j;

    /* JADX INFO: renamed from: k */
    public final ScheduledFuture f37674k;

    /* JADX INFO: renamed from: l */
    public final Executor f37675l;

    /* JADX INFO: renamed from: m */
    public final C8657q f37676m;

    /* JADX INFO: renamed from: n */
    public volatile boolean f37677n;

    /* JADX INFO: renamed from: o */
    public AbstractC8618d f37678o;

    /* JADX INFO: renamed from: p */
    public Metadata f37679p;

    /* JADX INFO: renamed from: q */
    public AbstractC8618d f37680q;

    /* JADX INFO: renamed from: r */
    public C8668t1 f37681r;

    /* JADX INFO: renamed from: s */
    public List f37682s;

    /* JADX INFO: renamed from: t */
    public C9050l0 f37683t;

    /* JADX INFO: renamed from: u */
    public final C8657q f37684u;

    /* JADX INFO: renamed from: v */
    public final C7480a f37685v;

    /* JADX INFO: renamed from: w */
    public final C8610b f37686w;

    /* JADX INFO: renamed from: x */
    public final long f37687x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ C9094r2 f37688y;

    /* JADX INFO: renamed from: z */
    public static final Logger f37672z = Logger.getLogger(C9087q2.class.getName());

    /* JADX INFO: renamed from: A */
    public static final C9029i0 f37671A = new C9029i0(0);

    public C9087q2(C9094r2 c9094r2, C8657q c8657q, C7480a c7480a, C8610b c8610b) {
        ScheduledFuture<?> scheduledFutureSchedule;
        this.f37688y = c9094r2;
        C9122v2 c9122v2 = c9094r2.f37708m;
        Logger logger = C9122v2.f37803o0;
        Executor executor = c8610b.f36306b;
        executor = executor == null ? c9122v2.f37860s : executor;
        ScheduledExecutorServiceC9108t2 scheduledExecutorServiceC9108t2 = c9122v2.f37859r;
        C8660r c8660r = c8610b.f36305a;
        this.f37682s = new ArrayList();
        this.f37673j = "name_resolver";
        AbstractC12580pf.m22112i(executor, "callExecutor");
        this.f37675l = executor;
        AbstractC12580pf.m22112i(scheduledExecutorServiceC9108t2, "scheduler");
        C8657q c8657qM17821b = C8657q.m17821b();
        this.f37676m = c8657qM17821b;
        c8657qM17821b.getClass();
        if (c8660r != null) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long jM17826c = c8660r.m17826c();
            scheduledFutureSchedule = scheduledExecutorServiceC9108t2.f37731a.schedule(new RunnableC9015g0(this, jM17826c), jM17826c, timeUnit);
        } else {
            scheduledFutureSchedule = null;
        }
        this.f37674k = scheduledFutureSchedule;
        this.f37684u = c8657q;
        this.f37685v = c7480a;
        this.f37686w = c8610b;
        c9122v2.f37847j0.getClass();
        this.f37687x = System.nanoTime();
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: F */
    public final void mo12612F(int i11) {
        if (this.f37677n) {
            this.f37680q.mo12612F(i11);
        } else {
            m18397P(new RunnableC0090b(i11, 6, this));
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: H */
    public final void mo12613H(Object obj) {
        if (this.f37677n) {
            this.f37680q.mo12613H(obj);
        } else {
            m18397P(new RunnableC0089a(28, this, obj, false));
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: K */
    public final void mo12322K(AbstractC8618d abstractC8618d, Metadata metadata) {
        C8668t1 c8668t1;
        boolean z9;
        AbstractC12580pf.m22112i(metadata, Contract.HEADERS);
        AbstractC12580pf.m22117n("already started", this.f37678o == null);
        synchronized (this) {
            try {
                AbstractC12580pf.m22112i(abstractC8618d, "listener");
                this.f37678o = abstractC8618d;
                c8668t1 = this.f37681r;
                z9 = this.f37677n;
                if (!z9) {
                    C9050l0 c9050l0 = new C9050l0(this, abstractC8618d);
                    this.f37683t = c9050l0;
                    this.f37679p = metadata;
                    abstractC8618d = c9050l0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c8668t1 != null) {
            this.f37675l.execute(new C9036j0(this, abstractC8618d, c8668t1));
        } else if (z9) {
            this.f37680q.mo12322K(abstractC8618d, metadata);
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m18396O(C8668t1 c8668t1, boolean z9) {
        AbstractC8618d abstractC8618d;
        synchronized (this) {
            try {
                AbstractC8618d abstractC8618d2 = this.f37680q;
                boolean z11 = true;
                if (abstractC8618d2 == null) {
                    C9029i0 c9029i0 = f37671A;
                    if (abstractC8618d2 != null) {
                        z11 = false;
                    }
                    AbstractC12580pf.m22116m("realCall already set to %s", abstractC8618d2, z11);
                    ScheduledFuture scheduledFuture = this.f37674k;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f37680q = c9029i0;
                    abstractC8618d = this.f37678o;
                    this.f37681r = c8668t1;
                    z11 = false;
                } else if (z9) {
                    return;
                } else {
                    abstractC8618d = null;
                }
                if (z11) {
                    m18397P(new RunnableC0089a(27, this, c8668t1, false));
                } else {
                    if (abstractC8618d != null) {
                        this.f37675l.execute(new C9036j0(this, abstractC8618d, c8668t1));
                    }
                    Metadata metadata = this.f37679p;
                    this.f37679p = null;
                    C8657q c8657q = this.f37676m;
                    C8657q c8657qM17822a = c8657q.m17822a();
                    try {
                        this.f37680q.mo12322K(abstractC8618d, metadata);
                        c8657q.m17823c(c8657qM17822a);
                        m18398Q();
                    } catch (Throwable th2) {
                        c8657q.m17823c(c8657qM17822a);
                        throw th2;
                    }
                }
                this.f37688y.f37708m.f37865x.execute(new RunnableC9022h0(this, 1));
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m18397P(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.f37677n) {
                    runnable.run();
                } else {
                    this.f37682s.add(runnable);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r0.hasNext() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX INFO: renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m18398Q() {
        C9050l0 c9050l0;
        List list;
        List arrayList = new ArrayList();
        while (true) {
            synchronized (this) {
                if (this.f37682s.isEmpty()) {
                    break;
                }
                list = this.f37682s;
                this.f37682s = arrayList;
            }
            if (c9050l0 != null) {
                this.f37675l.execute(new C9112u(this, c9050l0));
            }
            list.clear();
            arrayList = list;
        }
        this.f37682s = null;
        this.f37677n = true;
        c9050l0 = this.f37683t;
        if (c9050l0 != null) {
            this.f37675l.execute(new C9112u(this, c9050l0));
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m18399R() {
        C9112u c9112u;
        C8657q c8657qM17822a = this.f37684u.m17822a();
        try {
            C8610b c8610b = this.f37686w;
            C4223b c4223b = AbstractC8630h.f36366a;
            this.f37688y.f37708m.f37847j0.getClass();
            AbstractC8618d abstractC8618dM18404O = this.f37688y.m18404O(this.f37685v, c8610b.m17687e(c4223b, Long.valueOf(System.nanoTime() - this.f37687x)));
            this.f37684u.m17823c(c8657qM17822a);
            synchronized (this) {
                try {
                    AbstractC8618d abstractC8618d = this.f37680q;
                    c9112u = null;
                    if (abstractC8618d == null) {
                        AbstractC12580pf.m22116m("realCall already set to %s", abstractC8618d, abstractC8618d == null);
                        ScheduledFuture scheduledFuture = this.f37674k;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        this.f37680q = abstractC8618dM18404O;
                        C9050l0 c9050l0 = this.f37683t;
                        if (c9050l0 == null) {
                            this.f37682s = null;
                            this.f37677n = true;
                        } else {
                            Metadata metadata = this.f37679p;
                            this.f37679p = null;
                            C8657q c8657q = this.f37676m;
                            C8657q c8657qM17822a2 = c8657q.m17822a();
                            try {
                                this.f37680q.mo12322K(c9050l0, metadata);
                                c8657q.m17823c(c8657qM17822a2);
                                c9112u = new C9112u(this, this.f37676m);
                            } catch (Throwable th2) {
                                c8657q.m17823c(c8657qM17822a2);
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (c9112u == null) {
                this.f37688y.f37708m.f37865x.execute(new RunnableC9022h0(this, 1));
                return;
            }
            C9122v2 c9122v2 = this.f37688y.f37708m;
            Executor executor = this.f37686w.f36306b;
            if (executor == null) {
                executor = c9122v2.f37860s;
            }
            executor.execute(new RunnableC9043k0(13, this, c9112u));
        } catch (Throwable th4) {
            this.f37684u.m17823c(c8657qM17822a);
            throw th4;
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: h */
    public final void mo12614h(String str, Throwable th2) {
        C8668t1 c8668t1 = C8668t1.f36450f;
        C8668t1 c8668t1M17841h = str != null ? c8668t1.m17841h(str) : c8668t1.m17841h("Call cancelled without message");
        if (th2 != null) {
            c8668t1M17841h = c8668t1M17841h.m17840g(th2);
        }
        m18396O(c8668t1M17841h, false);
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: q */
    public final void mo12615q() {
        m18397P(new RunnableC9022h0(this, 0));
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f37680q, "realCall");
        return c0468m0M22073b.toString();
    }
}
