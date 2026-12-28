package p560xr;

import bw.C1219i;
import ec.C4223b;
import io.grpc.Metadata;
import io.grpc.stub.StreamObserver;
import java.util.concurrent.ExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;
import p316n5.C7480a;
import p403qr.AbstractC8618d;
import p403qr.C8610b;
import p403qr.C8668t1;
import p403qr.C8671u1;
import p403qr.C8677w1;
import p578y9.AbstractC12562of;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: xr.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12084g {

    /* JADX INFO: renamed from: a */
    public static final Logger f45993a = Logger.getLogger(AbstractC12084g.class.getName());

    /* JADX INFO: renamed from: b */
    public static final boolean f45994b;

    /* JADX INFO: renamed from: c */
    public static final C4223b f45995c;

    static {
        f45994b = !AbstractC12562of.m22086a(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE")) && Boolean.parseBoolean(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"));
        f45995c = new C4223b("internal-stub-type", 2);
    }

    /* JADX INFO: renamed from: a */
    public static C12079b m21519a(AbstractC8618d abstractC8618d, StreamObserver streamObserver) {
        C12079b c12079b = new C12079b(abstractC8618d, true);
        C12081d c12081d = new C12081d(streamObserver, c12079b);
        abstractC8618d.mo12322K(c12081d, new Metadata());
        c12081d.m21517Q();
        return c12079b;
    }

    /* JADX INFO: renamed from: b */
    public static Object m21520b(AbstractC8618d abstractC8618d, C7480a c7480a, C8610b c8610b, Object obj) throws Throwable {
        ExecutorC12083f executorC12083f = new ExecutorC12083f();
        C1219i c1219iM17683c = C8610b.m17683c(c8610b.m17687e(f45995c, EnumC12082e.BLOCKING));
        c1219iM17683c.f5120c = executorC12083f;
        AbstractC8618d abstractC8618dMo15618w = abstractC8618d.mo15618w(c7480a, new C8610b(c1219iM17683c));
        boolean z9 = false;
        try {
            try {
                C12080c c12080cM21522d = m21522d(abstractC8618dMo15618w, obj);
                while (!c12080cM21522d.isDone()) {
                    try {
                        executorC12083f.m21518e();
                    } catch (InterruptedException e2) {
                        try {
                            abstractC8618dMo15618w.mo12614h("Thread interrupted", e2);
                            z9 = true;
                        } catch (Error | RuntimeException e11) {
                            e = e11;
                            z9 = true;
                            m21521c(abstractC8618dMo15618w, e);
                            throw null;
                        } catch (Throwable th2) {
                            th = th2;
                            z9 = true;
                            if (z9) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    }
                }
                executorC12083f.shutdown();
                Object objM21523e = m21523e(c12080cM21522d);
                if (z9) {
                    Thread.currentThread().interrupt();
                }
                return objM21523e;
            } catch (Error | RuntimeException e12) {
                e = e12;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m21521c(AbstractC8618d abstractC8618d, Throwable th2) {
        try {
            abstractC8618d.mo12614h(null, th2);
        } catch (Error | RuntimeException e2) {
            f45993a.log(Level.SEVERE, "RuntimeException encountered while closing call", e2);
        }
        if (th2 instanceof RuntimeException) {
            throw ((RuntimeException) th2);
        }
        if (!(th2 instanceof Error)) {
            throw new AssertionError(th2);
        }
        throw ((Error) th2);
    }

    /* JADX INFO: renamed from: d */
    public static C12080c m21522d(AbstractC8618d abstractC8618d, Object obj) {
        C12080c c12080c = new C12080c(abstractC8618d);
        C12081d c12081d = new C12081d(c12080c);
        abstractC8618d.mo12322K(c12081d, new Metadata());
        c12081d.m21517Q();
        try {
            abstractC8618d.mo12613H(obj);
            abstractC8618d.mo12615q();
            return c12080c;
        } catch (Error | RuntimeException e2) {
            m21521c(abstractC8618d, e2);
            throw null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static Object m21523e(C12080c c12080c) {
        try {
            return c12080c.get();
        } catch (InterruptedException e2) {
            Thread.currentThread().interrupt();
            throw C8668t1.f36450f.m17841h("Thread interrupted").m17840g(e2).m17837a();
        } catch (ExecutionException e11) {
            Throwable cause = e11.getCause();
            AbstractC12580pf.m22112i(cause, "t");
            for (Throwable cause2 = cause; cause2 != null; cause2 = cause2.getCause()) {
                if (cause2 instanceof C8671u1) {
                    C8671u1 c8671u1 = (C8671u1) cause2;
                    throw new C8677w1(c8671u1.f36463a, c8671u1.f36464b);
                }
                if (cause2 instanceof C8677w1) {
                    C8677w1 c8677w1 = (C8677w1) cause2;
                    throw new C8677w1(c8677w1.f36480a, c8677w1.f36481b);
                }
            }
            throw C8668t1.f36451g.m17841h("unexpected exception").m17840g(cause).m17837a();
        }
    }
}
