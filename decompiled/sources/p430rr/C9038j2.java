package p430rr;

import aq.C0726b0;
import bw.C1219i;
import com.samsung.android.lib.episode.EternalContract;
import io.grpc.Metadata;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;
import je.C6146a;
import p040c0.C1308v0;
import p107e.C4091a;
import p306m8.C7238b;
import p316n5.C7480a;
import p359ow.C8056e;
import p367p5.RunnableC8139i;
import p403qr.AbstractC8608a1;
import p403qr.AbstractC8630h;
import p403qr.AbstractC8675w;
import p403qr.C8610b;
import p403qr.C8633i;
import p403qr.C8657q;
import p403qr.C8660r;
import p403qr.C8666t;
import p403qr.C8668t1;
import p403qr.C8676w0;
import p403qr.ExecutorC8686z1;
import p403qr.InterfaceC8620d1;
import p403qr.InterfaceC8636j;
import p578y9.AbstractC12580pf;
import q00.C8473c;

/* JADX INFO: renamed from: rr.j2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9038j2 implements InterfaceC9125w {

    /* JADX INFO: renamed from: E */
    public static final C8676w0 f37494E;

    /* JADX INFO: renamed from: F */
    public static final C8676w0 f37495F;

    /* JADX INFO: renamed from: G */
    public static final C8668t1 f37496G;

    /* JADX INFO: renamed from: H */
    public static final Random f37497H;

    /* JADX INFO: renamed from: I */
    public static final boolean f37498I;

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ C7480a f37499A;

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ C8610b f37500B;

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ C8657q f37501C;

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ C4091a f37502D;

    /* JADX INFO: renamed from: a */
    public final C7480a f37503a;

    /* JADX INFO: renamed from: b */
    public final Executor f37504b;

    /* JADX INFO: renamed from: c */
    public final ExecutorC8686z1 f37505c;

    /* JADX INFO: renamed from: d */
    public final ScheduledExecutorService f37506d;

    /* JADX INFO: renamed from: e */
    public final Metadata f37507e;

    /* JADX INFO: renamed from: f */
    public final C9136x4 f37508f;

    /* JADX INFO: renamed from: g */
    public final C9044k1 f37509g;

    /* JADX INFO: renamed from: h */
    public final boolean f37510h;

    /* JADX INFO: renamed from: i */
    public final Object f37511i;

    /* JADX INFO: renamed from: j */
    public final C8056e f37512j;

    /* JADX INFO: renamed from: k */
    public final long f37513k;

    /* JADX INFO: renamed from: l */
    public final long f37514l;

    /* JADX INFO: renamed from: m */
    public final C9130w4 f37515m;

    /* JADX INFO: renamed from: n */
    public final C1308v0 f37516n;

    /* JADX INFO: renamed from: o */
    public volatile C9110t4 f37517o;

    /* JADX INFO: renamed from: p */
    public final AtomicBoolean f37518p;

    /* JADX INFO: renamed from: q */
    public final AtomicInteger f37519q;

    /* JADX INFO: renamed from: r */
    public final AtomicInteger f37520r;

    /* JADX INFO: renamed from: s */
    public C7238b f37521s;

    /* JADX INFO: renamed from: t */
    public long f37522t;

    /* JADX INFO: renamed from: u */
    public InterfaceC9137y f37523u;

    /* JADX INFO: renamed from: v */
    public C6146a f37524v;

    /* JADX INFO: renamed from: w */
    public C6146a f37525w;

    /* JADX INFO: renamed from: x */
    public long f37526x;

    /* JADX INFO: renamed from: y */
    public C8668t1 f37527y;

    /* JADX INFO: renamed from: z */
    public boolean f37528z;

    static {
        C8633i c8633i = Metadata.f25846e;
        BitSet bitSet = AbstractC8608a1.f36298d;
        f37494E = new C8676w0("grpc-previous-rpc-attempts", c8633i);
        f37495F = new C8676w0("grpc-retry-pushback-ms", c8633i);
        f37496G = C8668t1.f36450f.m17841h("Stream thrown away because RetriableStream committed");
        f37497H = new Random();
        Logger logger = AbstractC9023h1.f37425a;
        f37498I = AbstractC8675w.m17843a("GRPC_EXPERIMENTAL_XDS_RLS_LB", true);
    }

    public C9038j2(C4091a c4091a, C7480a c7480a, Metadata metadata, C8610b c8610b, C9136x4 c9136x4, C9044k1 c9044k1, C8657q c8657q) {
        this.f37502D = c4091a;
        this.f37499A = c7480a;
        this.f37500B = c8610b;
        this.f37501C = c8657q;
        C9122v2 c9122v2 = (C9122v2) c4091a.f20988a;
        C8056e c8056e = c9122v2.f37842f0;
        long j11 = c9122v2.f37843g0;
        long j12 = c9122v2.f37844h0;
        Executor executor = c8610b.f36306b;
        executor = executor == null ? c9122v2.f37860s : executor;
        ScheduledExecutorService scheduledExecutorServiceMo18264Q = c9122v2.f37858q.f37571a.mo18264Q();
        C9130w4 c9130w4 = (C9130w4) c4091a.f20989b;
        this.f37505c = new ExecutorC8686z1(new C9040j4());
        this.f37511i = new Object();
        this.f37516n = new C1308v0(1);
        this.f37517o = new C9110t4(new ArrayList(8), Collections.EMPTY_LIST, null, null, false, false, false, 0);
        this.f37518p = new AtomicBoolean();
        this.f37519q = new AtomicInteger();
        this.f37520r = new AtomicInteger();
        this.f37503a = c7480a;
        this.f37512j = c8056e;
        this.f37513k = j11;
        this.f37514l = j12;
        this.f37504b = executor;
        this.f37506d = scheduledExecutorServiceMo18264Q;
        this.f37507e = metadata;
        this.f37508f = c9136x4;
        if (c9136x4 != null) {
            this.f37526x = c9136x4.f37974b;
        }
        this.f37509g = c9044k1;
        AbstractC12580pf.m22108e(c9136x4 == null || c9044k1 == null, "Should not provide both retryPolicy and hedgingPolicy");
        this.f37510h = c9044k1 != null;
        this.f37515m = c9130w4;
    }

    /* JADX INFO: renamed from: n */
    public static void m18360n(C9038j2 c9038j2, Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() < 0) {
            c9038j2.m18365s();
            return;
        }
        synchronized (c9038j2.f37511i) {
            try {
                C6146a c6146a = c9038j2.f37525w;
                if (c6146a == null) {
                    return;
                }
                c6146a.f27438a = true;
                Future future = (Future) c6146a.f27440c;
                C6146a c6146a2 = new C6146a(c9038j2.f37511i);
                c9038j2.f37525w = c6146a2;
                if (future != null) {
                    future.cancel(false);
                }
                c6146a2.m13932l(c9038j2.f37506d.schedule(new RunnableC9043k0(15, c9038j2, c6146a2), num.intValue(), TimeUnit.MILLISECONDS));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p430rr.InterfaceC9069n5
    /* JADX INFO: renamed from: a */
    public final void mo18302a(int i11) {
        C9110t4 c9110t4 = this.f37517o;
        if (c9110t4.f37736a) {
            c9110t4.f37741f.f37884a.mo18302a(i11);
        } else {
            m18363q(new C9068n4(i11, 2));
        }
    }

    @Override // p430rr.InterfaceC9069n5
    /* JADX INFO: renamed from: b */
    public final void mo18303b(InterfaceC8636j interfaceC8636j) {
        m18363q(new C9054l4(0, interfaceC8636j));
    }

    @Override // p430rr.InterfaceC9069n5
    /* JADX INFO: renamed from: c */
    public final boolean mo18273c() {
        Iterator it = this.f37517o.f37738c.iterator();
        while (it.hasNext()) {
            if (((C9124v4) it.next()).f37884a.mo18273c()) {
                return true;
            }
        }
        return false;
    }

    @Override // p430rr.InterfaceC9069n5
    /* JADX INFO: renamed from: d */
    public final void mo18304d(InputStream inputStream) {
        throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    }

    @Override // p430rr.InterfaceC9069n5
    /* JADX INFO: renamed from: e */
    public final void mo18305e() {
        m18363q(new C9061m4(2));
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: f */
    public final void mo18274f(int i11) {
        m18363q(new C9068n4(i11, 1));
    }

    @Override // p430rr.InterfaceC9069n5
    public final void flush() {
        C9110t4 c9110t4 = this.f37517o;
        if (c9110t4.f37736a) {
            c9110t4.f37741f.f37884a.flush();
        } else {
            m18363q(new C9061m4(0));
        }
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: g */
    public final void mo18275g(C8668t1 c8668t1) {
        C9124v4 c9124v4;
        C9124v4 c9124v5 = new C9124v4(0);
        c9124v5.f37884a = new C9046k3();
        RunnableC9047k4 runnableC9047k4M18361o = m18361o(c9124v5);
        if (runnableC9047k4M18361o != null) {
            synchronized (this.f37511i) {
                this.f37517o = this.f37517o.m18414e(c9124v5);
            }
            runnableC9047k4M18361o.run();
            m18367u(c8668t1, EnumC9131x.PROCESSED, new Metadata());
            return;
        }
        synchronized (this.f37511i) {
            try {
                if (this.f37517o.f37738c.contains(this.f37517o.f37741f)) {
                    c9124v4 = this.f37517o.f37741f;
                } else {
                    this.f37527y = c8668t1;
                    c9124v4 = null;
                }
                C9110t4 c9110t4 = this.f37517o;
                this.f37517o = new C9110t4(c9110t4.f37737b, c9110t4.f37738c, c9110t4.f37739d, c9110t4.f37741f, true, c9110t4.f37736a, c9110t4.f37743h, c9110t4.f37740e);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c9124v4 != null) {
            c9124v4.f37884a.mo18275g(c8668t1);
        }
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: h */
    public final void mo18276h() {
        m18363q(new C9061m4(1));
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: i */
    public final void mo18277i(int i11) {
        m18363q(new C9068n4(i11, 0));
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: j */
    public final void mo18278j(C8660r c8660r) {
        m18363q(new C9054l4(1, c8660r));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0068 A[Catch: all -> 0x0072, TryCatch #0 {all -> 0x0072, blocks: (B:27:0x0047, B:29:0x0057, B:31:0x005b, B:35:0x0068, B:38:0x0074), top: B:50:0x0047 }] */
    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: k */
    public final void mo18279k(InterfaceC9137y interfaceC9137y) {
        C8668t1 c8668t1;
        C6146a c6146a;
        this.f37523u = interfaceC9137y;
        C0726b0 c0726b0 = ((C9122v2) this.f37502D.f20988a).f37825O;
        synchronized (c0726b0.f3519b) {
            try {
                c8668t1 = (C8668t1) c0726b0.f3521d;
                c6146a = null;
                if (c8668t1 == null) {
                    ((HashSet) c0726b0.f3520c).add(this);
                    c8668t1 = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c8668t1 != null) {
            mo18275g(c8668t1);
            return;
        }
        synchronized (this.f37511i) {
            this.f37517o.f37737b.add(new C9103s4(this));
        }
        C9124v4 c9124v4M18362p = m18362p(0, false, false);
        if (c9124v4M18362p == null) {
            return;
        }
        if (this.f37510h) {
            synchronized (this.f37511i) {
                try {
                    this.f37517o = this.f37517o.m18410a(c9124v4M18362p);
                    if (m18366t(this.f37517o)) {
                        C9130w4 c9130w4 = this.f37515m;
                        if (c9130w4 == null) {
                            c6146a = new C6146a(this.f37511i);
                            this.f37525w = c6146a;
                        } else {
                            if (c9130w4.f37960d.get() > c9130w4.f37958b) {
                                c6146a = new C6146a(this.f37511i);
                                this.f37525w = c6146a;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (c6146a != null) {
                c6146a.m13932l(this.f37506d.schedule(new RunnableC9043k0(15, this, c6146a), this.f37509g.f37550b, TimeUnit.NANOSECONDS));
            }
        }
        m18364r(c9124v4M18362p);
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: l */
    public final void mo18280l(C1308v0 c1308v0) {
        C9110t4 c9110t4;
        synchronized (this.f37511i) {
            c1308v0.m3029b(this.f37516n, "closed");
            c9110t4 = this.f37517o;
        }
        if (c9110t4.f37741f != null) {
            C1308v0 c1308v1 = new C1308v0(1);
            c9110t4.f37741f.f37884a.mo18280l(c1308v1);
            c1308v0.m3029b(c1308v1, "committed");
            return;
        }
        C1308v0 c1308v2 = new C1308v0(1);
        for (C9124v4 c9124v4 : c9110t4.f37738c) {
            C1308v0 c1308v3 = new C1308v0(1);
            c9124v4.f37884a.mo18280l(c1308v3);
            c1308v2.f5413b.add(String.valueOf(c1308v3));
        }
        c1308v0.m3029b(c1308v2, EternalContract.METHOD_OPEN);
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: m */
    public final void mo18281m(C8666t c8666t) {
        m18363q(new C9054l4(2, c8666t));
    }

    /* JADX INFO: renamed from: o */
    public final RunnableC9047k4 m18361o(C9124v4 c9124v4) {
        List list;
        boolean z9;
        Collection collectionSingleton;
        Future future;
        Future future2;
        synchronized (this.f37511i) {
            try {
                if (this.f37517o.f37741f != null) {
                    return null;
                }
                Collection collection = this.f37517o.f37738c;
                C9110t4 c9110t4 = this.f37517o;
                AbstractC12580pf.m22117n("Already committed", c9110t4.f37741f == null);
                List list2 = c9110t4.f37737b;
                if (c9110t4.f37738c.contains(c9124v4)) {
                    list = null;
                    collectionSingleton = Collections.singleton(c9124v4);
                    z9 = true;
                } else {
                    list = list2;
                    z9 = false;
                    collectionSingleton = Collections.EMPTY_LIST;
                }
                this.f37517o = new C9110t4(list, collectionSingleton, c9110t4.f37739d, c9124v4, c9110t4.f37742g, z9, c9110t4.f37743h, c9110t4.f37740e);
                ((AtomicLong) this.f37512j.f34116b).addAndGet(-this.f37522t);
                C6146a c6146a = this.f37524v;
                boolean z11 = c6146a != null ? c6146a.f27438a : false;
                boolean z12 = c6146a != null;
                if (z12) {
                    c6146a.f27438a = true;
                    future = (Future) c6146a.f27440c;
                    this.f37524v = null;
                } else {
                    future = null;
                }
                C6146a c6146a2 = this.f37525w;
                if (c6146a2 != null) {
                    c6146a2.f27438a = true;
                    Future future3 = (Future) c6146a2.f27440c;
                    this.f37525w = null;
                    future2 = future3;
                } else {
                    future2 = null;
                }
                return new RunnableC9047k4(this, collection, c9124v4, z12, future, z11, future2);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final C9124v4 m18362p(int i11, boolean z9, boolean z11) {
        AtomicInteger atomicInteger;
        int i12;
        do {
            atomicInteger = this.f37520r;
            i12 = atomicInteger.get();
            if (i12 < 0) {
                return null;
            }
        } while (!atomicInteger.compareAndSet(i12, i12 + 1));
        C9124v4 c9124v4 = new C9124v4(i11);
        C9082p4 c9082p4 = new C9082p4(new C9096r4(this, c9124v4));
        Metadata metadata = new Metadata();
        metadata.m13229f(this.f37507e);
        if (i11 > 0) {
            metadata.m13231h(f37494E, String.valueOf(i11));
        }
        C8610b c8610b = this.f37500B;
        c8610b.getClass();
        List list = c8610b.f36308d;
        ArrayList arrayList = new ArrayList(list.size() + 1);
        arrayList.addAll(list);
        arrayList.add(c9082p4);
        C1219i c1219iM17683c = C8610b.m17683c(c8610b);
        c1219iM17683c.f5123f = Collections.unmodifiableList(arrayList);
        C8610b c8610b2 = new C8610b(c1219iM17683c);
        AbstractC8630h[] abstractC8630hArrM18316c = AbstractC9023h1.m18316c(c8610b2, metadata, i11, z9, z11);
        C8657q c8657q = this.f37501C;
        C8657q c8657qM17822a = c8657q.m17822a();
        try {
            InterfaceC9125w interfaceC9125wMo18375c = ((C9122v2) this.f37502D.f20988a).f37824N.mo18375c(this.f37499A, metadata, c8610b2, abstractC8630hArrM18316c);
            c8657q.m17823c(c8657qM17822a);
            c9124v4.f37884a = interfaceC9125wMo18375c;
            return c9124v4;
        } catch (Throwable th2) {
            c8657q.m17823c(c8657qM17822a);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m18363q(InterfaceC9089q4 interfaceC9089q4) {
        Collection collection;
        synchronized (this.f37511i) {
            try {
                if (!this.f37517o.f37736a) {
                    this.f37517o.f37737b.add(interfaceC9089q4);
                }
                collection = this.f37517o.f37738c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            interfaceC9089q4.mo18380a((C9124v4) it.next());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x008d, code lost:
    
        r0 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0095, code lost:
    
        if (r0.hasNext() == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0097, code lost:
    
        r4 = (p430rr.InterfaceC9089q4) r0.next();
        r4.mo18380a(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a2, code lost:
    
        if ((r4 instanceof p430rr.C9103s4) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a4, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a5, code lost:
    
        r4 = r8.f37517o;
        r5 = r4.f37741f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a9, code lost:
    
        if (r5 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ab, code lost:
    
        if (r5 == r9) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00b0, code lost:
    
        if (r4.f37742g == false) goto L67;
     */
    /* JADX INFO: renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m18364r(C9124v4 c9124v4) {
        int iMin;
        int i11 = 0;
        RunnableC8139i runnableC8139i = null;
        boolean z9 = false;
        ArrayList arrayList = null;
        while (true) {
            synchronized (this.f37511i) {
                try {
                    C9110t4 c9110t4 = this.f37517o;
                    C9124v4 c9124v5 = c9110t4.f37741f;
                    if (c9124v5 == null || c9124v5 == c9124v4) {
                        if (!c9110t4.f37742g) {
                            if (i11 == c9110t4.f37737b.size()) {
                                this.f37517o = c9110t4.m18414e(c9124v4);
                                if (!mo18273c()) {
                                    return;
                                } else {
                                    runnableC8139i = new RunnableC8139i(10, this);
                                }
                            } else {
                                if (c9124v4.f37885b) {
                                    return;
                                }
                                iMin = Math.min(i11 + 128, c9110t4.f37737b.size());
                                if (arrayList == null) {
                                    arrayList = new ArrayList(c9110t4.f37737b.subList(i11, iMin));
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(c9110t4.f37737b.subList(i11, iMin));
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            i11 = iMin;
        }
        if (runnableC8139i != null) {
            this.f37505c.execute(runnableC8139i);
            return;
        }
        if (!z9) {
            c9124v4.f37884a.mo18279k(new C8473c(22, this, c9124v4, false));
        }
        c9124v4.f37884a.mo18275g(this.f37517o.f37741f == c9124v4 ? this.f37527y : f37496G);
    }

    /* JADX INFO: renamed from: s */
    public final void m18365s() {
        Future future;
        synchronized (this.f37511i) {
            try {
                C6146a c6146a = this.f37525w;
                future = null;
                if (c6146a != null) {
                    c6146a.f27438a = true;
                    Future future2 = (Future) c6146a.f27440c;
                    this.f37525w = null;
                    future = future2;
                }
                C9110t4 c9110t4 = this.f37517o;
                if (!c9110t4.f37743h) {
                    c9110t4 = new C9110t4(c9110t4.f37737b, c9110t4.f37738c, c9110t4.f37739d, c9110t4.f37741f, c9110t4.f37742g, c9110t4.f37736a, true, c9110t4.f37740e);
                }
                this.f37517o = c9110t4;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (future != null) {
            future.cancel(false);
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m18366t(C9110t4 c9110t4) {
        return c9110t4.f37741f == null && c9110t4.f37740e < this.f37509g.f37549a && !c9110t4.f37743h;
    }

    /* JADX INFO: renamed from: u */
    public final void m18367u(C8668t1 c8668t1, EnumC9131x enumC9131x, Metadata metadata) {
        this.f37521s = new C7238b(c8668t1, enumC9131x, metadata, 19);
        if (this.f37520r.addAndGet(Integer.MIN_VALUE) == Integer.MIN_VALUE) {
            this.f37505c.execute(new RunnableC8972a(this, c8668t1, enumC9131x, metadata, 2));
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m18368v(Object obj) {
        C9110t4 c9110t4 = this.f37517o;
        if (c9110t4.f37736a) {
            c9110t4.f37741f.f37884a.mo18304d(((InterfaceC8620d1) this.f37503a.f31299f).mo12326b(obj));
        } else {
            m18363q(new C9075o4(this, obj));
        }
    }
}
