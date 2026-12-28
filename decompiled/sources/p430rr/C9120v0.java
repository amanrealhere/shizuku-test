package p430rr;

import androidx.fragment.app.C0436e0;
import java.io.IOException;
import java.io.StringReader;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import p004a3.AbstractC0073a;
import p162g.C4938a;
import p193hd.C5412a;
import p306m8.C7238b;
import p334o2.C7783n;
import p403qr.AbstractC8618d;
import p403qr.C8606a;
import p403qr.C8632h1;
import p403qr.C8635i1;
import p403qr.C8638j1;
import p403qr.C8668t1;
import p403qr.C8672v;
import p403qr.C8674v1;
import p403qr.ExecutorC8686z1;
import p403qr.InterfaceC8656p1;
import p578y9.AbstractC12580pf;
import p578y9.AbstractC12598qf;
import p578y9.AbstractC12616rf;
import p609zb.C13083j;

/* JADX INFO: renamed from: rr.v0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9120v0 extends AbstractC8618d {

    /* JADX INFO: renamed from: A */
    public static final Logger f37779A;

    /* JADX INFO: renamed from: B */
    public static final Set f37780B;

    /* JADX INFO: renamed from: C */
    public static final boolean f37781C;

    /* JADX INFO: renamed from: D */
    public static final boolean f37782D;

    /* JADX INFO: renamed from: E */
    public static final boolean f37783E;

    /* JADX INFO: renamed from: F */
    public static String f37784F;

    /* JADX INFO: renamed from: j */
    public final InterfaceC8656p1 f37785j;

    /* JADX INFO: renamed from: k */
    public final Random f37786k = new Random();

    /* JADX INFO: renamed from: l */
    public volatile EnumC9106t0 f37787l = EnumC9106t0.INSTANCE;

    /* JADX INFO: renamed from: m */
    public final AtomicReference f37788m = new AtomicReference();

    /* JADX INFO: renamed from: n */
    public final String f37789n;

    /* JADX INFO: renamed from: o */
    public final String f37790o;

    /* JADX INFO: renamed from: p */
    public final int f37791p;

    /* JADX INFO: renamed from: q */
    public final InterfaceC9053l3 f37792q;

    /* JADX INFO: renamed from: r */
    public final long f37793r;

    /* JADX INFO: renamed from: s */
    public final ExecutorC8686z1 f37794s;

    /* JADX INFO: renamed from: t */
    public final C8978a5 f37795t;

    /* JADX INFO: renamed from: u */
    public final C13083j f37796u;

    /* JADX INFO: renamed from: v */
    public boolean f37797v;

    /* JADX INFO: renamed from: w */
    public boolean f37798w;

    /* JADX INFO: renamed from: x */
    public Executor f37799x;

    /* JADX INFO: renamed from: y */
    public boolean f37800y;

    /* JADX INFO: renamed from: z */
    public AbstractC8618d f37801z;

    static {
        Logger logger = Logger.getLogger(C9120v0.class.getName());
        f37779A = logger;
        f37780B = Collections.unmodifiableSet(new HashSet(Arrays.asList("clientLanguage", "percentage", "clientHostname", "serviceConfig")));
        String property = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
        String property2 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", "false");
        String property3 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", "false");
        f37781C = Boolean.parseBoolean(property);
        f37782D = Boolean.parseBoolean(property2);
        f37783E = Boolean.parseBoolean(property3);
        try {
            try {
                try {
                    if (Class.forName("rr.x1", true, C9120v0.class.getClassLoader()).asSubclass(InterfaceC9113u0.class).getConstructor(null).newInstance(null) == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (Exception e2) {
                    logger.log(Level.FINE, "Can't construct JndiResourceResolverFactory, skipping.", (Throwable) e2);
                }
            } catch (Exception e11) {
                logger.log(Level.FINE, "Can't find JndiResourceResolverFactory ctor, skipping.", (Throwable) e11);
            }
        } catch (ClassCastException e12) {
            logger.log(Level.FINE, "Unable to cast JndiResourceResolverFactory, skipping.", (Throwable) e12);
        } catch (ClassNotFoundException e13) {
            logger.log(Level.FINE, "Unable to find JndiResourceResolverFactory, skipping.", (Throwable) e13);
        }
    }

    public C9120v0(String str, C8632h1 c8632h1, InterfaceC9041j5 interfaceC9041j5, C13083j c13083j, boolean z9) {
        AbstractC12580pf.m22112i(c8632h1, "args");
        AbstractC12580pf.m22112i(str, "name");
        URI uriCreate = URI.create("//".concat(str));
        AbstractC12580pf.m22106c("Invalid DNS name: %s", str, uriCreate.getHost() != null);
        String authority = uriCreate.getAuthority();
        if (authority == null) {
            throw new NullPointerException(AbstractC12598qf.m22132a("nameUri (%s) doesn't have an authority", uriCreate));
        }
        this.f37789n = authority;
        this.f37790o = uriCreate.getHost();
        if (uriCreate.getPort() == -1) {
            this.f37791p = c8632h1.f36369a;
        } else {
            this.f37791p = uriCreate.getPort();
        }
        InterfaceC8656p1 interfaceC8656p1 = c8632h1.f36370b;
        AbstractC12580pf.m22112i(interfaceC8656p1, "proxyDetector");
        this.f37785j = interfaceC8656p1;
        ExecutorC9052l2 executorC9052l2 = c8632h1.f36375g;
        if (executorC9052l2 != null) {
            C4938a c4938a = new C4938a();
            AbstractC12580pf.m22112i(executorC9052l2, "object");
            c4938a.f23426a = executorC9052l2;
            this.f37792q = c4938a;
        } else {
            this.f37792q = new C7783n(interfaceC9041j5);
        }
        long nanos = 30;
        if (z9) {
            nanos = TimeUnit.SECONDS.toNanos(30L);
        } else {
            String property = System.getProperty("networkaddress.cache.ttl");
            if (property != null) {
                try {
                    nanos = Long.parseLong(property);
                } catch (NumberFormatException unused) {
                    f37779A.log(Level.WARNING, "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{"networkaddress.cache.ttl", property, 30L});
                }
            }
            if (nanos > 0) {
                nanos = TimeUnit.SECONDS.toNanos(nanos);
            }
        }
        this.f37793r = nanos;
        this.f37796u = c13083j;
        ExecutorC8686z1 executorC8686z1 = c8632h1.f36371c;
        AbstractC12580pf.m22112i(executorC8686z1, "syncContext");
        this.f37794s = executorC8686z1;
        C8978a5 c8978a5 = c8632h1.f36372d;
        AbstractC12580pf.m22112i(c8978a5, "serviceConfigParser");
        this.f37795t = c8978a5;
    }

    /* JADX INFO: renamed from: P */
    public static Map m18418P(Map map, Random random, String str) {
        for (Map.Entry entry : map.entrySet()) {
            AbstractC12616rf.m22144a("Bad key: %s", entry, f37780B.contains(entry.getKey()));
        }
        List listM18331f = AbstractC9027h5.m18331f("clientLanguage", map);
        if (listM18331f != null && !listM18331f.isEmpty()) {
            Iterator it = listM18331f.iterator();
            while (it.hasNext()) {
                if ("java".equalsIgnoreCase((String) it.next())) {
                }
            }
            return null;
        }
        Double dM18333h = AbstractC9027h5.m18333h("percentage", map);
        if (dM18333h != null) {
            int iIntValue = dM18333h.intValue();
            AbstractC12616rf.m22144a("Bad percentage: %s", dM18333h, iIntValue >= 0 && iIntValue <= 100);
            if (random.nextInt(100) >= iIntValue) {
                return null;
            }
        }
        List listM18331f2 = AbstractC9027h5.m18331f("clientHostname", map);
        if (listM18331f2 != null && !listM18331f2.isEmpty()) {
            Iterator it2 = listM18331f2.iterator();
            while (it2.hasNext()) {
                if (((String) it2.next()).equals(str)) {
                }
            }
            return null;
        }
        Map mapM18335j = AbstractC9027h5.m18335j("serviceConfig", map);
        if (mapM18335j != null) {
            return mapM18335j;
        }
        throw new C0436e0(String.format("key '%s' missing in '%s'", map, "serviceConfig"), 16);
    }

    /* JADX INFO: renamed from: Q */
    public static ArrayList m18419Q() {
        List<String> list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str.startsWith("grpc_config=")) {
                String strSubstring = str.substring(12);
                Logger logger = AbstractC9145z1.f37994a;
                C5412a c5412a = new C5412a(new StringReader(strSubstring));
                try {
                    Object objM18449a = AbstractC9145z1.m18449a(c5412a);
                    try {
                        c5412a.close();
                    } catch (IOException e2) {
                        logger.log(Level.WARNING, "Failed to close", (Throwable) e2);
                    }
                    if (!(objM18449a instanceof List)) {
                        throw new ClassCastException(AbstractC0073a.m158j(objM18449a, "wrong type "));
                    }
                    List list2 = (List) objM18449a;
                    AbstractC9027h5.m18326a(list2);
                    arrayList.addAll(list2);
                } catch (Throwable th2) {
                    try {
                        c5412a.close();
                    } catch (IOException e11) {
                        logger.log(Level.WARNING, "Failed to close", (Throwable) e11);
                    }
                    throw th2;
                }
            } else {
                f37779A.log(Level.FINE, "Ignoring non service config {0}", new Object[]{str});
            }
        }
        return arrayList;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: D */
    public final void mo17699D() {
        AbstractC12580pf.m22117n("not started", this.f37801z != null);
        m18421R();
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: I */
    public final void mo17702I() {
        if (this.f37798w) {
            return;
        }
        this.f37798w = true;
        Executor executor = this.f37799x;
        if (executor != null) {
            this.f37792q.mo12373d(executor);
            this.f37799x = null;
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: J */
    public final void mo17703J(AbstractC8618d abstractC8618d) {
        AbstractC12580pf.m22117n("already started", this.f37801z == null);
        this.f37799x = (Executor) this.f37792q.mo12372a();
        this.f37801z = abstractC8618d;
        m18421R();
    }

    /* JADX INFO: renamed from: O */
    public final C8638j1 m18420O() {
        C8635i1 c8635i1;
        String str = this.f37790o;
        Logger logger = f37779A;
        C7238b c7238bM17776a = C8638j1.m17776a();
        C8635i1 c8635i2 = null;
        try {
            c7238bM17776a.f30697b = new C8674v1(null, m18422S());
        } catch (Exception e2) {
            logger.log(Level.FINE, "Address resolution failure", (Throwable) e2);
            C8668t1 c8668t1M17840g = C8668t1.f36457m.m17841h("Unable to resolve host " + str).m17840g(e2);
            C8674v1 c8674v1 = new C8674v1(c8668t1M17840g, null);
            AbstractC12580pf.m22106c("cannot use OK status: %s", c8668t1M17840g, c8668t1M17840g.m17839f() ^ true);
            c7238bM17776a.f30697b = c8674v1;
        }
        if (f37783E) {
            List list = Collections.EMPTY_LIST;
            boolean z9 = false;
            if (f37781C) {
                if ("localhost".equalsIgnoreCase(str)) {
                    z9 = f37782D;
                } else if (!str.contains(":")) {
                    boolean z11 = true;
                    for (int i11 = 0; i11 < str.length(); i11++) {
                        char cCharAt = str.charAt(i11);
                        if (cCharAt != '.') {
                            z11 &= cCharAt >= '0' && cCharAt <= '9';
                        }
                    }
                    z9 = !z11;
                }
            }
            if (z9 && this.f37788m.get() != null) {
                throw new ClassCastException();
            }
            if (list.isEmpty()) {
                logger.log(Level.FINE, "No TXT records found for {0}", new Object[]{str});
            } else {
                Random random = this.f37786k;
                if (f37784F == null) {
                    try {
                        f37784F = InetAddress.getLocalHost().getHostName();
                    } catch (UnknownHostException e11) {
                        throw new RuntimeException(e11);
                    }
                }
                String str2 = f37784F;
                try {
                    Iterator it = m18419Q().iterator();
                    Map mapM18418P = null;
                    while (it.hasNext()) {
                        try {
                            mapM18418P = m18418P((Map) it.next(), random, str2);
                            if (mapM18418P != null) {
                                break;
                            }
                        } catch (RuntimeException e12) {
                            c8635i1 = new C8635i1(C8668t1.f36451g.m17841h("failed to pick service config choice").m17840g(e12));
                        }
                    }
                    c8635i1 = mapM18418P == null ? null : new C8635i1(mapM18418P);
                } catch (IOException | RuntimeException e13) {
                    c8635i1 = new C8635i1(C8668t1.f36451g.m17841h("failed to parse TXT records").m17840g(e13));
                }
                if (c8635i1 != null) {
                    C8668t1 c8668t1 = c8635i1.f36383a;
                    c8635i2 = c8668t1 != null ? new C8635i1(c8668t1) : this.f37795t.m18255a((Map) c8635i1.f36384b);
                }
            }
            c7238bM17776a.f30699d = c8635i2;
        }
        return new C8638j1((C8674v1) c7238bM17776a.f30697b, (C8606a) c7238bM17776a.f30698c, (C8635i1) c7238bM17776a.f30699d);
    }

    /* JADX INFO: renamed from: R */
    public final void m18421R() {
        if (this.f37800y || this.f37798w) {
            return;
        }
        if (this.f37797v) {
            long j11 = this.f37793r;
            if (j11 != 0) {
                if (j11 <= 0) {
                    return;
                }
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                if (this.f37796u.m22559a() <= j11) {
                    return;
                }
            }
        }
        this.f37800y = true;
        this.f37799x.execute(new RunnableC9043k0(this, this.f37801z));
    }

    /* JADX INFO: renamed from: S */
    public final List m18422S() {
        EnumC9106t0 enumC9106t0 = this.f37787l;
        String str = this.f37790o;
        enumC9106t0.getClass();
        List listUnmodifiableList = Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(str)));
        ArrayList arrayList = new ArrayList(listUnmodifiableList.size());
        Iterator it = listUnmodifiableList.iterator();
        while (it.hasNext()) {
            arrayList.add(new C8672v(new InetSocketAddress((InetAddress) it.next(), this.f37791p)));
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: o */
    public final String mo17714o() {
        return this.f37789n;
    }
}
