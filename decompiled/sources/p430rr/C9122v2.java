package p430rr;

import ac.AbstractC0220f;
import androidx.fragment.app.C0468m0;
import aq.C0726b0;
import com.samsung.android.ocr.AbstractC2834b;
import io.grpc.ManagedChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import p028b5.C1029k;
import p107e.C4091a;
import p20.C8114d;
import p202hx.C5502m;
import p316n5.C7480a;
import p334o2.C7783n;
import p359ow.C8055d;
import p359ow.C8056e;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8641k1;
import p403qr.C8610b;
import p403qr.C8619d0;
import p403qr.C8626f1;
import p403qr.C8628g0;
import p403qr.C8632h1;
import p403qr.C8633i;
import p403qr.C8635i1;
import p403qr.C8639k;
import p403qr.C8643l0;
import p403qr.C8646m0;
import p403qr.C8660r;
import p403qr.C8666t;
import p403qr.C8668t1;
import p403qr.EnumC8614c;
import p403qr.EnumC8645m;
import p403qr.ExecutorC8686z1;
import p403qr.InterfaceC8625f0;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;
import p609zb.C13083j;
import p609zb.InterfaceC13084k;
import sr.AbstractC9489g;
import sr.C9491i;
import sr.C9492j;

/* JADX INFO: renamed from: rr.v2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9122v2 extends ManagedChannel implements InterfaceC8625f0 {

    /* JADX INFO: renamed from: o0 */
    public static final Logger f37803o0 = Logger.getLogger(C9122v2.class.getName());

    /* JADX INFO: renamed from: p0 */
    public static final C8668t1 f37804p0;

    /* JADX INFO: renamed from: q0 */
    public static final C8668t1 f37805q0;

    /* JADX INFO: renamed from: r0 */
    public static final C8668t1 f37806r0;

    /* JADX INFO: renamed from: s0 */
    public static final C8983b3 f37807s0;

    /* JADX INFO: renamed from: t0 */
    public static final C9017g2 f37808t0;

    /* JADX INFO: renamed from: u0 */
    public static final C9035j f37809u0;

    /* JADX INFO: renamed from: v0 */
    public static final C9029i0 f37810v0;

    /* JADX INFO: renamed from: A */
    public final InterfaceC13084k f37811A;

    /* JADX INFO: renamed from: B */
    public final long f37812B;

    /* JADX INFO: renamed from: C */
    public final C4091a f37813C;

    /* JADX INFO: renamed from: D */
    public final C9035j f37814D;

    /* JADX INFO: renamed from: E */
    public final AbstractC8618d f37815E;

    /* JADX INFO: renamed from: F */
    public final ArrayList f37816F;

    /* JADX INFO: renamed from: G */
    public C9148z4 f37817G;

    /* JADX INFO: renamed from: H */
    public boolean f37818H;

    /* JADX INFO: renamed from: I */
    public C9059m2 f37819I;

    /* JADX INFO: renamed from: J */
    public boolean f37820J;

    /* JADX INFO: renamed from: K */
    public final HashSet f37821K;

    /* JADX INFO: renamed from: L */
    public LinkedHashSet f37822L;

    /* JADX INFO: renamed from: M */
    public final Object f37823M;

    /* JADX INFO: renamed from: N */
    public final C9071o0 f37824N;

    /* JADX INFO: renamed from: O */
    public final C0726b0 f37825O;

    /* JADX INFO: renamed from: P */
    public final AtomicBoolean f37826P;

    /* JADX INFO: renamed from: Q */
    public boolean f37827Q;

    /* JADX INFO: renamed from: R */
    public boolean f37828R;

    /* JADX INFO: renamed from: S */
    public volatile boolean f37829S;

    /* JADX INFO: renamed from: T */
    public final CountDownLatch f37830T;

    /* JADX INFO: renamed from: U */
    public final C7783n f37831U;

    /* JADX INFO: renamed from: V */
    public final C0726b0 f37832V;

    /* JADX INFO: renamed from: W */
    public final C9084q f37833W;

    /* JADX INFO: renamed from: X */
    public final C9063n f37834X;

    /* JADX INFO: renamed from: Y */
    public final C8619d0 f37835Y;

    /* JADX INFO: renamed from: Z */
    public final C9094r2 f37836Z;

    /* JADX INFO: renamed from: a0 */
    public EnumC9101s2 f37837a0;

    /* JADX INFO: renamed from: b0 */
    public C8983b3 f37838b0;

    /* JADX INFO: renamed from: c0 */
    public final C8983b3 f37839c0;

    /* JADX INFO: renamed from: d0 */
    public boolean f37840d0;

    /* JADX INFO: renamed from: e0 */
    public final boolean f37841e0;

    /* JADX INFO: renamed from: f0 */
    public final C8056e f37842f0;

    /* JADX INFO: renamed from: g0 */
    public final long f37843g0;

    /* JADX INFO: renamed from: h0 */
    public final long f37844h0;

    /* JADX INFO: renamed from: i0 */
    public final boolean f37845i0;

    /* JADX INFO: renamed from: j */
    public final C8628g0 f37846j;

    /* JADX INFO: renamed from: j0 */
    public final C8633i f37847j0;

    /* JADX INFO: renamed from: k */
    public final String f37848k;

    /* JADX INFO: renamed from: k0 */
    public final C9079p1 f37849k0;

    /* JADX INFO: renamed from: l */
    public final InterfaceC9118u5 f37850l;

    /* JADX INFO: renamed from: l0 */
    public final C4091a f37851l0;

    /* JADX INFO: renamed from: m */
    public final AbstractC8641k1 f37852m;

    /* JADX INFO: renamed from: m0 */
    public final C9033i4 f37853m0;

    /* JADX INFO: renamed from: n */
    public final C8632h1 f37854n;

    /* JADX INFO: renamed from: n0 */
    public final C8055d f37855n0;

    /* JADX INFO: renamed from: o */
    public final C9021h f37856o;

    /* JADX INFO: renamed from: p */
    public final C9012f4 f37857p;

    /* JADX INFO: renamed from: q */
    public final C9049l f37858q;

    /* JADX INFO: renamed from: r */
    public final ScheduledExecutorServiceC9108t2 f37859r;

    /* JADX INFO: renamed from: s */
    public final Executor f37860s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC9053l3 f37861t;

    /* JADX INFO: renamed from: u */
    public final ExecutorC9052l2 f37862u;

    /* JADX INFO: renamed from: v */
    public final ExecutorC9052l2 f37863v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC9083p5 f37864w;

    /* JADX INFO: renamed from: x */
    public final ExecutorC8686z1 f37865x;

    /* JADX INFO: renamed from: y */
    public final C8666t f37866y;

    /* JADX INFO: renamed from: z */
    public final C8639k f37867z;

    static {
        C8668t1 c8668t1 = C8668t1.f36457m;
        f37804p0 = c8668t1.m17841h("Channel shutdownNow invoked");
        f37805q0 = c8668t1.m17841h("Channel shutdown invoked");
        f37806r0 = c8668t1.m17841h("Subchannel shutdown invoked");
        f37807s0 = new C8983b3(null, new HashMap(), new HashMap(), null, null, null);
        f37808t0 = new C9017g2();
        f37809u0 = new C9035j(14);
        f37810v0 = new C9029i0(1);
    }

    public C9122v2(C9128w2 c9128w2, C9491i c9491i, InterfaceC9118u5 interfaceC9118u5, AbstractC8641k1 abstractC8641k1, C9035j c9035j, C7783n c7783n, InterfaceC13084k interfaceC13084k, ArrayList arrayList, InterfaceC9083p5 interfaceC9083p5) {
        int i11;
        ExecutorC8686z1 executorC8686z1 = new ExecutorC8686z1(new C9031i2(this));
        this.f37865x = executorC8686z1;
        C4091a c4091a = new C4091a();
        c4091a.f20988a = new ArrayList();
        c4091a.f20989b = EnumC8645m.IDLE;
        this.f37813C = c4091a;
        this.f37821K = new HashSet(16, 0.75f);
        this.f37823M = new Object();
        this.f37825O = new C0726b0(this);
        this.f37826P = new AtomicBoolean(false);
        this.f37830T = new CountDownLatch(1);
        this.f37837a0 = EnumC9101s2.NO_RESOLUTION;
        this.f37838b0 = f37807s0;
        this.f37840d0 = false;
        this.f37842f0 = new C8056e((byte) 0, 11);
        this.f37847j0 = C8660r.f36427d;
        C8114d c8114d = new C8114d(7, this);
        this.f37849k0 = new C9079p1(this, 1);
        C4091a c4091a2 = new C4091a();
        c4091a2.f20988a = this;
        this.f37851l0 = c4091a2;
        C1029k c1029k = c9128w2.f37939j;
        String str = c9128w2.f37945p;
        AbstractC12580pf.m22112i(str, "target");
        this.f37848k = str;
        C8628g0 c8628g0 = new C8628g0("Channel", str, C8628g0.f36362d.incrementAndGet());
        this.f37846j = c8628g0;
        AbstractC12580pf.m22112i(interfaceC9083p5, "timeProvider");
        this.f37864w = interfaceC9083p5;
        C7783n c7783n2 = c9128w2.f37940k;
        AbstractC12580pf.m22112i(c7783n2, "executorPool");
        this.f37861t = c7783n2;
        Executor executor = (Executor) c7783n2.mo12372a();
        AbstractC12580pf.m22112i(executor, "executor");
        this.f37860s = executor;
        this.f37857p = new C9012f4(c9491i);
        C7783n c7783n3 = c9128w2.f37941l;
        AbstractC12580pf.m22112i(c7783n3, "offloadExecutorPool");
        ExecutorC9052l2 executorC9052l2 = new ExecutorC9052l2(c7783n3);
        this.f37863v = executorC9052l2;
        C9049l c9049l = new C9049l(this.f37857p, executorC9052l2);
        this.f37858q = c9049l;
        ScheduledExecutorServiceC9108t2 scheduledExecutorServiceC9108t2 = new ScheduledExecutorServiceC9108t2(c9049l.f37571a.mo18264Q());
        this.f37859r = scheduledExecutorServiceC9108t2;
        C9084q c9084q = new C9084q(c8628g0, interfaceC9083p5.mo18358c(), AbstractC2834b.m8493j("Channel for '", str, "'"));
        this.f37833W = c9084q;
        C9063n c9063n = new C9063n(c9084q, interfaceC9083p5);
        this.f37834X = c9063n;
        C8984b4 c8984b4 = AbstractC9023h1.f37437m;
        boolean z9 = c9128w2.f37954y;
        this.f37845i0 = z9;
        C9021h c9021h = new C9021h(c9128w2.f37946q);
        this.f37856o = c9021h;
        AbstractC12580pf.m22112i(interfaceC9118u5, "targetUri");
        this.f37850l = interfaceC9118u5;
        AbstractC12580pf.m22112i(abstractC8641k1, "nameResolverProvider");
        this.f37852m = abstractC8641k1;
        C8978a5 c8978a5 = new C8978a5(z9, c9128w2.f37950u, c9128w2.f37951v, c9021h);
        ArrayList arrayList2 = c9128w2.f37936H;
        C8626f1.m17725o();
        C8055d c8055d = new C8055d();
        c8055d.f34114a = AbstractC0220f.m522s(arrayList2);
        this.f37855n0 = c8055d;
        C5502m c5502m = new C5502m();
        C9492j c9492j = (C9492j) c9128w2.f37938J.f34309b;
        c9492j.getClass();
        int i12 = AbstractC9489g.f38967b[c9492j.f38992p.ordinal()];
        if (i12 == 1) {
            i11 = 80;
        } else {
            if (i12 != 2) {
                throw new AssertionError(c9492j.f38992p + " not handled");
            }
            i11 = 443;
        }
        c5502m.f25308a = Integer.valueOf(i11);
        c8984b4.getClass();
        c5502m.f25309b = c8984b4;
        c5502m.f25310c = executorC8686z1;
        c5502m.f25312e = scheduledExecutorServiceC9108t2;
        c5502m.f25311d = c8978a5;
        c5502m.f25313f = c9063n;
        c5502m.f25314g = executorC9052l2;
        c5502m.f25315h = c8055d;
        c5502m.f25316i = c9128w2.f37943n;
        C8632h1 c8632h1 = new C8632h1(c5502m);
        this.f37854n = c8632h1;
        this.f37817G = m18426b0(interfaceC9118u5, abstractC8641k1, c8632h1);
        this.f37862u = new ExecutorC9052l2(c7783n);
        C9071o0 c9071o0 = new C9071o0(executor, executorC8686z1);
        this.f37824N = c9071o0;
        c9071o0.mo18268d(c8114d);
        this.f37814D = c9035j;
        Map map = c9128w2.f37929A;
        if (map != null) {
            C8635i1 c8635i1M18255a = c8978a5.m18255a(map);
            C8668t1 c8668t1 = c8635i1M18255a.f36383a;
            AbstractC12580pf.m22116m("Default config is invalid: %s", c8668t1, c8668t1 == null);
            C8983b3 c8983b3 = (C8983b3) c8635i1M18255a.f36384b;
            this.f37839c0 = c8983b3;
            c4091a2.f20989b = c8983b3.f37337d;
        } else {
            this.f37839c0 = null;
        }
        boolean z11 = c9128w2.f37930B;
        this.f37841e0 = z11;
        C9094r2 c9094r2 = new C9094r2(this, this.f37817G.mo17714o());
        this.f37836Z = c9094r2;
        this.f37815E = AbstractC8618d.m17696s(c9094r2, arrayList);
        this.f37816F = new ArrayList(c9128w2.f37944o);
        AbstractC12580pf.m22112i(interfaceC13084k, "stopwatchSupplier");
        this.f37811A = interfaceC13084k;
        long j11 = c9128w2.f37949t;
        if (j11 == -1) {
            this.f37812B = j11;
        } else {
            AbstractC12580pf.m22109f(j11 >= C9128w2.f37923M, "invalid idleTimeoutMillis %s", j11);
            this.f37812B = c9128w2.f37949t;
        }
        this.f37853m0 = new C9033i4(new RunnableC9024h2(this, 5), executorC8686z1, c9049l.f37571a.mo18264Q(), (C13083j) interfaceC13084k.get());
        C8666t c8666t = c9128w2.f37947r;
        AbstractC12580pf.m22112i(c8666t, "decompressorRegistry");
        this.f37866y = c8666t;
        C8639k c8639k = c9128w2.f37948s;
        AbstractC12580pf.m22112i(c8639k, "compressorRegistry");
        this.f37867z = c8639k;
        this.f37844h0 = c9128w2.f37952w;
        this.f37843g0 = c9128w2.f37953x;
        C7783n c7783n4 = new C7783n(interfaceC9083p5);
        this.f37831U = c7783n4;
        this.f37832V = c7783n4.m16477n();
        C8619d0 c8619d0 = c9128w2.f37955z;
        c8619d0.getClass();
        this.f37835Y = c8619d0;
        if (z11) {
            return;
        }
        if (this.f37839c0 != null) {
            c9063n.mo17717u(EnumC8614c.INFO, "Service config look-up disabled, using default service config");
        }
        this.f37840d0 = true;
    }

    /* JADX INFO: renamed from: W */
    public static void m18423W(C9122v2 c9122v2) {
        if (c9122v2.f37827Q) {
            for (C9127w1 c9127w1 : c9122v2.f37821K) {
                ExecutorC8686z1 executorC8686z1 = c9127w1.f37907m;
                C8668t1 c8668t1 = f37804p0;
                executorC8686z1.execute(new RunnableC9093r1(c9127w1, c8668t1, 0));
                c9127w1.f37907m.execute(new RunnableC9093r1(c9127w1, c8668t1, 1));
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public static void m18424X(C9122v2 c9122v2) {
        if (!c9122v2.f37829S && c9122v2.f37826P.get() && c9122v2.f37821K.isEmpty()) {
            c9122v2.f37834X.mo17717u(EnumC8614c.INFO, "Terminated");
            c9122v2.f37861t.mo12373d(c9122v2.f37860s);
            c9122v2.f37862u.m18379a();
            c9122v2.f37863v.m18379a();
            c9122v2.f37858q.close();
            c9122v2.f37829S = true;
            c9122v2.f37830T.countDown();
        }
    }

    /* JADX INFO: renamed from: Y */
    public static void m18425Y(C9122v2 c9122v2) {
        c9122v2.m18432f0(true);
        C9071o0 c9071o0 = c9122v2.f37824N;
        c9071o0.m18393i(null);
        c9122v2.f37834X.mo17717u(EnumC8614c.INFO, "Entering IDLE state");
        c9122v2.f37813C.m11532a(EnumC8645m.IDLE);
        C9079p1 c9079p1 = c9122v2.f37849k0;
        Object[] objArr = {c9122v2.f37823M, c9071o0};
        c9079p1.getClass();
        for (int i11 = 0; i11 < 2; i11++) {
            if (((Set) c9079p1.f4851b).contains(objArr[i11])) {
                c9122v2.m18428a0();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: b0 */
    public static C9148z4 m18426b0(InterfaceC9118u5 interfaceC9118u5, AbstractC8641k1 abstractC8641k1, C8632h1 c8632h1) {
        C9120v0 c9120v0Mo18407a = interfaceC9118u5.mo18407a(abstractC8641k1, c8632h1);
        if (c9120v0Mo18407a == null) {
            throw new IllegalArgumentException("cannot create a NameResolver for " + interfaceC9118u5);
        }
        C9035j c9035j = new C9035j(6);
        ScheduledExecutorServiceC9108t2 scheduledExecutorServiceC9108t2 = c8632h1.f36373e;
        if (scheduledExecutorServiceC9108t2 != null) {
            return new C9148z4(c9120v0Mo18407a, new C9028i(c9035j, scheduledExecutorServiceC9108t2, c8632h1.f36371c));
        }
        throw new IllegalStateException("ScheduledExecutorService not set in Builder");
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: O */
    public final boolean mo13216O() {
        return this.f37830T.await(3L, TimeUnit.SECONDS);
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: P */
    public final void mo13217P() {
        this.f37865x.execute(new RunnableC9024h2(this, 1));
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: Q */
    public final EnumC8645m mo13218Q() {
        EnumC8645m enumC8645m = (EnumC8645m) this.f37813C.f20989b;
        if (enumC8645m != null) {
            return enumC8645m;
        }
        throw new UnsupportedOperationException("Channel state API is not implemented");
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: R */
    public final boolean mo13219R() {
        return this.f37826P.get();
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: S */
    public final boolean mo13220S() {
        return this.f37829S;
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: T */
    public final void mo13221T() {
        this.f37865x.execute(new RunnableC9024h2(this, 2));
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: U */
    public final /* bridge */ /* synthetic */ ManagedChannel mo13222U() {
        m18431e0();
        return this;
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: V */
    public final ManagedChannel mo13223V() {
        this.f37834X.mo17717u(EnumC8614c.DEBUG, "shutdownNow() called");
        m18431e0();
        C9094r2 c9094r2 = this.f37836Z;
        c9094r2.f37708m.f37865x.execute(new RunnableC9080p2(c9094r2, 1));
        this.f37865x.execute(new RunnableC9024h2(this, 4));
        return this;
    }

    /* JADX INFO: renamed from: Z */
    public final void m18427Z(boolean z9) {
        ScheduledFuture scheduledFuture;
        C9033i4 c9033i4 = this.f37853m0;
        c9033i4.f37482f = false;
        if (!z9 || (scheduledFuture = c9033i4.f37483g) == null) {
            return;
        }
        scheduledFuture.cancel(false);
        c9033i4.f37483g = null;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m18428a0() {
        this.f37865x.m17848d();
        if (this.f37826P.get() || this.f37820J) {
            return;
        }
        if (((Set) this.f37849k0.f4851b).isEmpty()) {
            m18430d0();
        } else {
            m18427Z(false);
        }
        if (this.f37819I != null) {
            return;
        }
        this.f37834X.mo17717u(EnumC8614c.INFO, "Exiting idle mode");
        C9059m2 c9059m2 = new C9059m2(this);
        C9021h c9021h = this.f37856o;
        c9021h.getClass();
        c9059m2.f37591j = new C9014g(c9021h, c9059m2);
        this.f37819I = c9059m2;
        this.f37813C.m11532a(EnumC8645m.CONNECTING);
        this.f37817G.mo17703J(new C9066n2(this, c9059m2, this.f37817G));
        this.f37818H = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: c0 */
    public final void m18429c0(Throwable th2) {
        C9071o0 c9071o0 = this.f37824N;
        C4091a c4091a = this.f37813C;
        C9063n c9063n = this.f37834X;
        C9094r2 c9094r2 = this.f37836Z;
        if (this.f37820J) {
            return;
        }
        this.f37820J = true;
        try {
            m18427Z(true);
            m18432f0(false);
        } finally {
            C8668t1 c8668t1M17840g = C8668t1.f36456l.m17841h("Panic! This is a bug!").m17840g(th2);
            C8646m0 c8646m0 = C8646m0.f36403g;
            AbstractC12580pf.m22108e(!c8668t1M17840g.m17839f(), "drop status shouldn't be OK");
            c9071o0.m18393i(new C8643l0(new C8646m0(null, c8668t1M17840g, true)));
            c9094r2.m18405P(null);
            c9063n.mo17717u(EnumC8614c.ERROR, "PANIC! Entering TRANSIENT_FAILURE");
            c4091a.m11532a(EnumC8645m.TRANSIENT_FAILURE);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m18430d0() {
        long j11 = this.f37812B;
        if (j11 == -1) {
            return;
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        C9033i4 c9033i4 = this.f37853m0;
        c9033i4.getClass();
        long nanos = timeUnit.toNanos(j11);
        C13083j c13083j = c9033i4.f37480d;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long jM22559a = c13083j.m22559a() + nanos;
        c9033i4.f37482f = true;
        if (jM22559a - c9033i4.f37481e < 0 || c9033i4.f37483g == null) {
            ScheduledFuture scheduledFuture = c9033i4.f37483g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            c9033i4.f37483g = c9033i4.f37477a.schedule(new RunnableC9026h4(c9033i4, 1), nanos, timeUnit2);
        }
        c9033i4.f37481e = jM22559a;
    }

    @Override // p403qr.InterfaceC8625f0
    /* JADX INFO: renamed from: e */
    public final C8628g0 mo17721e() {
        return this.f37846j;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m18431e0() {
        this.f37834X.mo17717u(EnumC8614c.DEBUG, "shutdown() called");
        if (this.f37826P.compareAndSet(false, true)) {
            RunnableC9024h2 runnableC9024h2 = new RunnableC9024h2(this, 3);
            ExecutorC8686z1 executorC8686z1 = this.f37865x;
            executorC8686z1.execute(runnableC9024h2);
            C9094r2 c9094r2 = this.f37836Z;
            c9094r2.f37708m.f37865x.execute(new RunnableC9080p2(c9094r2, 0));
            executorC8686z1.execute(new RunnableC9024h2(this, 0));
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m18432f0(boolean z9) {
        this.f37865x.m17848d();
        if (z9) {
            AbstractC12580pf.m22117n("nameResolver is not started", this.f37818H);
            AbstractC12580pf.m22117n("lbHelper is null", this.f37819I != null);
        }
        C9148z4 c9148z4 = this.f37817G;
        if (c9148z4 != null) {
            c9148z4.mo17702I();
            this.f37818H = false;
            if (z9) {
                this.f37817G = m18426b0(this.f37850l, this.f37852m, this.f37854n);
            } else {
                this.f37817G = null;
            }
        }
        C9059m2 c9059m2 = this.f37819I;
        if (c9059m2 != null) {
            c9059m2.f37591j.mo17702I();
            this.f37819I = null;
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: g */
    public final String mo15617g() {
        return this.f37815E.mo15617g();
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1368f(this.f37846j.f36365c, "logId");
        c0468m0M22073b.m1372j(this.f37848k, "target");
        return c0468m0M22073b.toString();
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: w */
    public final AbstractC8618d mo15618w(C7480a c7480a, C8610b c8610b) {
        return this.f37815E.mo15618w(c7480a, c8610b);
    }
}
