package p559xq;

import androidx.fragment.app.C0436e0;
import bo.AbstractC1160i;
import bo.C1156g;
import bo.C1158h;
import com.sec.spac.core.domain.model.Trace;
import gq.C5148b;
import io.grpc.ManagedChannel;
import io.grpc.Metadata;
import iq.C5825a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import jo.C6178p;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mq.C7295d;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p035bp.C1188e;
import p099dq.AbstractC4012c;
import p127eq.AbstractC4289a;
import p153fq.AbstractC4837f;
import p153fq.C4834c;
import p153fq.C4836e;
import p376pp.C8243b;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8667t0;
import p403qr.C8610b;
import p403qr.C8660r;
import p403qr.EnumC8645m;
import p430rr.C8996d2;
import p430rr.C9128w2;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10257s7;
import p500v9.C10736h;
import p560xr.AbstractC12084g;
import p560xr.EnumC12082e;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p566xx.EnumC12164n;
import p593yq.C12832l;
import sr.C9492j;
import sr.EnumC9490h;

/* JADX INFO: renamed from: xq.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C12067g {

    /* JADX INFO: renamed from: A */
    public static ManagedChannel f45920A = null;

    /* JADX INFO: renamed from: a */
    public static final C12067g f45921a = new C12067g();

    /* JADX INFO: renamed from: b */
    public static C1188e f45922b = null;

    /* JADX INFO: renamed from: c */
    public static String f45923c = "";

    /* JADX INFO: renamed from: d */
    public static List f45924d;

    /* JADX INFO: renamed from: e */
    public static String f45925e;

    /* JADX INFO: renamed from: f */
    public static ManagedChannel f45926f;

    /* JADX INFO: renamed from: g */
    public static List f45927g;

    /* JADX INFO: renamed from: h */
    public static String f45928h;

    /* JADX INFO: renamed from: i */
    public static List f45929i;

    /* JADX INFO: renamed from: j */
    public static String f45930j;

    /* JADX INFO: renamed from: k */
    public static List f45931k;

    /* JADX INFO: renamed from: l */
    public static List f45932l;

    /* JADX INFO: renamed from: m */
    public static String f45933m;

    /* JADX INFO: renamed from: n */
    public static final ConcurrentHashMap f45934n;

    /* JADX INFO: renamed from: o */
    public static final ConcurrentHashMap f45935o;

    /* JADX INFO: renamed from: p */
    public static final ConcurrentHashMap f45936p;

    /* JADX INFO: renamed from: q */
    public static final ConcurrentHashMap f45937q;

    /* JADX INFO: renamed from: r */
    public static final ConcurrentHashMap f45938r;

    /* JADX INFO: renamed from: s */
    public static final ConcurrentHashMap f45939s;

    /* JADX INFO: renamed from: t */
    public static final ConcurrentHashMap f45940t;

    /* JADX INFO: renamed from: u */
    public static String f45941u;

    /* JADX INFO: renamed from: v */
    public static String f45942v;

    /* JADX INFO: renamed from: w */
    public static volatile C12065e f45943w;

    /* JADX INFO: renamed from: x */
    public static ManagedChannel f45944x;

    /* JADX INFO: renamed from: y */
    public static Trace f45945y;

    /* JADX INFO: renamed from: z */
    public static C1158h f45946z;

    static {
        C7339v c7339v = C7339v.f30921a;
        f45924d = c7339v;
        f45925e = "";
        f45927g = c7339v;
        f45928h = "";
        f45929i = c7339v;
        f45930j = "";
        f45931k = c7339v;
        f45932l = c7339v;
        f45933m = "";
        f45934n = new ConcurrentHashMap();
        f45935o = new ConcurrentHashMap();
        f45936p = new ConcurrentHashMap();
        f45937q = new ConcurrentHashMap();
        f45938r = new ConcurrentHashMap();
        f45939s = new ConcurrentHashMap();
        f45940t = new ConcurrentHashMap();
        f45941u = "";
        f45942v = "";
    }

    /* JADX INFO: renamed from: a */
    public static ManagedChannel m21483a(String str, String input) {
        C5825a c5825a = new C5825a();
        C12065e c12065e = f45943w;
        if (c12065e == null) {
            throw new C8243b(6, (Exception) null, "OHTTP gateway key is not configured yet; no policy has been applied");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = c12065e.f45917a;
        String keyId = c12065e.f45918b;
        AbstractC6405j.m14278f(keyId, "keyId");
        String str3 = AbstractC1160i.m2829b().f31295b;
        AbstractC6405j.m14277e(str3, "getFullMethodName(...)");
        linkedHashMap.put(str3, AbstractC7329l.m15682P(new int[]{2, 4}));
        if (str2.length() <= 0) {
            throw new IllegalArgumentException("publicKey must not be empty");
        }
        if (keyId.length() <= 0) {
            throw new IllegalArgumentException("keyId must not be empty");
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        AbstractC6405j.m14277e(mapUnmodifiableMap, "unmodifiableMap(...)");
        C5148b c5148b = new C5148b(c5825a, str2, keyId, mapUnmodifiableMap);
        ArrayList arrayList = new ArrayList();
        C12070j c12070j = AbstractC12075o.f45965a.f45948a;
        arrayList.add(new C4834c());
        Pattern patternCompile = Pattern.compile("^https?://");
        AbstractC6405j.m14277e(patternCompile, "compile(...)");
        AbstractC6405j.m14278f(input, "input");
        String strReplaceAll = patternCompile.matcher(input).replaceAll("");
        AbstractC6405j.m14277e(strReplaceAll, "replaceAll(...)");
        C12832l c12832l = C12832l.f47463a;
        C4836e c4836e = new C4836e(strReplaceAll, C12832l.m22330z());
        Trace trace = f45945y;
        if (trace != null) {
            arrayList.addAll(AbstractC7333p.m15780j(c4836e, c5148b, new C12064d(trace)));
            return m21490j(str, arrayList);
        }
        AbstractC6405j.m14283k("trace");
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public static Metadata m21484c() {
        Metadata metadata = new Metadata();
        String string = UUID.randomUUID().toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        ThreadLocal threadLocal = AbstractC4837f.f23190a;
        AbstractC4837f.f23190a.set(string);
        Trace trace = f45945y;
        if (trace != null) {
            m21487f(metadata, string, trace);
            return metadata;
        }
        AbstractC6405j.m14283k("trace");
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public static String m21485d(String str, List list) {
        if (AbstractC4289a.m11760b(str)) {
            return str;
        }
        if (!AbstractC12165o.m21648C(str)) {
            AbstractC4012c.m11452d("ServiceManager", "Ignoring non-TLS selected endpoint; falling back to an allowed endpoint", null);
        }
        String str2 = (String) AbstractC7332o.m15722J(list);
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: e */
    public static void m21486e(ManagedChannel managedChannel, String str) {
        if (managedChannel != null) {
            if (managedChannel.mo13219R() || managedChannel.mo13220S()) {
                throw new C8243b(AbstractC10177l0.m19441g(str, " is shutdown or terminated"), 0, 6);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m21487f(Metadata metadata, String str, Trace trace) {
        String strM10316a = trace.m10316a();
        String strValueOf = String.valueOf(System.currentTimeMillis() / ((long) 1000));
        AbstractC10257s7.m19527a(metadata, "X-Request-Id", str);
        AbstractC10257s7.m19527a(metadata, "request-id", str);
        AbstractC10257s7.m19527a(metadata, "X-Arcane-App-Id", strM10316a);
        AbstractC10257s7.m19527a(metadata, "spac-app-id", strM10316a);
        AbstractC10257s7.m19527a(metadata, "spac-sdk-version", "0.0.60");
        AbstractC10257s7.m19527a(metadata, "spac-client-timestamp", strValueOf);
    }

    /* JADX INFO: renamed from: h */
    public static void m21488h(ConcurrentHashMap concurrentHashMap) {
        Iterator it = concurrentHashMap.values().iterator();
        while (it.hasNext()) {
            m21491l((ManagedChannel) it.next());
        }
        concurrentHashMap.clear();
    }

    /* JADX INFO: renamed from: i */
    public static void m21489i(ConcurrentHashMap concurrentHashMap, String str) {
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            ManagedChannel managedChannel = (ManagedChannel) entry.getValue();
            m21486e(managedChannel, str + "[" + str2 + "]");
            if (managedChannel != null) {
                managedChannel.mo13217P();
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static ManagedChannel m21490j(String endpoint, ArrayList arrayList) {
        List<C12071k> list = AbstractC12075o.f45966b.f45947a;
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(list, 10));
        for (C12071k c12071k : list) {
            arrayList2.add(AbstractC7313b0.m15640g(new Pair("name", c12071k.f45949a), new Pair("retryPolicy", AbstractC7313b0.m15640g(new Pair("maxAttempts", Double.valueOf(3)), new Pair("initialBackoff", "0.5s"), new Pair("maxBackoff", "3s"), new Pair("backoffMultiplier", Double.valueOf(2.0d)), new Pair("retryableStatusCodes", c12071k.f45950b.f45951a)))));
        }
        Map mapM15648b = AbstractC7315c0.m15648b(new Pair("methodConfig", arrayList2));
        int i11 = AbstractC4289a.f21542a;
        AbstractC6405j.m14278f(endpoint, "endpoint");
        AbstractC12172v.m21694o(AbstractC12165o.m21669X(endpoint).toString(), "http://", true);
        String string = AbstractC12165o.m21669X(endpoint).toString();
        if (string.length() <= 0 || AbstractC12172v.m21694o(string, "http://", true)) {
            throw new C8243b("refusing to create a plaintext gRPC channel; endpoints must use TLS", 800200, 4);
        }
        EnumC12164n option = EnumC12164n.IGNORE_CASE;
        AbstractC6405j.m14278f(option, "option");
        Pattern patternCompile = Pattern.compile("^https?://", C10736h.m20068b(option.m21645a()));
        AbstractC6405j.m14277e(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(endpoint).replaceAll("");
        AbstractC6405j.m14277e(strReplaceAll, "replaceAll(...)");
        AbstractC8667t0.m17833a();
        C9492j c9492j = new C9492j(strReplaceAll);
        C9128w2 c9128w2 = c9492j.f38986j;
        c9128w2.f37942m.addAll(arrayList);
        long nanos = TimeUnit.SECONDS.toNanos(30L);
        c9492j.f38993q = nanos;
        long jMax = Math.max(nanos, C8996d2.f37367k);
        c9492j.f38993q = jMax;
        if (jMax >= C9492j.f38984x) {
            c9492j.f38993q = Long.MAX_VALUE;
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (timeUnit.toDays(60L) >= 30) {
            c9128w2.f37949t = -1L;
        } else {
            c9128w2.f37949t = Math.max(timeUnit.toMillis(60L), C9128w2.f37923M);
        }
        c9128w2.f37929A = C9128w2.m18444Q(mapM15648b);
        c9128w2.f37954y = true;
        c9492j.f38992p = EnumC9490h.TLS;
        return c9128w2.m18445O();
    }

    /* JADX INFO: renamed from: l */
    public static void m21491l(ManagedChannel managedChannel) {
        if (managedChannel != null) {
            managedChannel.mo13222U();
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m21492n(ConcurrentHashMap concurrentHashMap, String str) {
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            ManagedChannel managedChannel = (ManagedChannel) entry.getValue();
            m21486e(managedChannel, str + "[" + str2 + "]");
            if (managedChannel != null) {
                managedChannel.mo13221T();
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public static ManagedChannel m21493o(String str) {
        ArrayList arrayList = new ArrayList();
        C12070j c12070j = AbstractC12075o.f45965a.f45948a;
        arrayList.add(new C4834c());
        Trace trace = f45945y;
        if (trace != null) {
            arrayList.add(new C12064d(trace));
            return m21490j(str, arrayList);
        }
        AbstractC6405j.m14283k("trace");
        throw null;
    }

    /* JADX INFO: renamed from: p */
    public static C7295d m21494p(String str) {
        if (!AbstractC4289a.m11760b(str)) {
            throw new C8243b("refusing to create a plaintext OHTTP channel; endpoints must use TLS", 800200, 4);
        }
        Map mapM15648b = AbstractC7315c0.m15648b(new Pair(AbstractC1160i.m2829b().f31295b, AbstractC7329l.m15683Q(new Integer[]{2, 4})));
        C12065e c12065e = f45943w;
        if (c12065e == null) {
            throw new C8243b(6, (Exception) null, "OHTTP gateway key is not configured yet; no policy has been applied");
        }
        String str2 = c12065e.f45917a;
        String str3 = c12065e.f45918b;
        C1188e c1188e = f45922b;
        if (c1188e == null) {
            c1188e = new C1188e(null, null, null, null);
        }
        return new C7295d(str, str2, str3, mapM15648b, c1188e);
    }

    /* JADX INFO: renamed from: v */
    public static C1158h m21495v() {
        ManagedChannel managedChannelM21494p;
        C12069i c12069i = AbstractC12075o.f45965a;
        EnumC12062b.f45907b.getClass();
        String lowerCase = "http2".toLowerCase(Locale.ROOT);
        AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
        EnumC12062b enumC12062b = (!lowerCase.equals("grpc") && lowerCase.equals("http2")) ? EnumC12062b.HTTP2 : EnumC12062b.GRPC;
        C1158h c1158h = null;
        if (enumC12062b == EnumC12062b.GRPC) {
            ManagedChannel managedChannel = f45944x;
            EnumC8645m enumC8645mMo13218Q = managedChannel != null ? managedChannel.mo13218Q() : null;
            int i11 = enumC8645mMo13218Q == null ? -1 : AbstractC12066f.f45919a[enumC8645mMo13218Q.ordinal()];
            if (i11 == -1 || i11 == 1) {
                managedChannelM21494p = m21483a(f45923c, f45941u);
            } else {
                if (i11 == 2) {
                    ManagedChannel managedChannel2 = f45944x;
                    if (managedChannel2 != null && C12832l.m22315h()) {
                        managedChannel2.mo13221T();
                    }
                } else if (i11 != 3 && i11 != 4 && i11 != 5) {
                    throw new C0436e0(7);
                }
                managedChannelM21494p = f45944x;
            }
        } else {
            managedChannelM21494p = m21494p(f45923c);
        }
        if (!AbstractC6405j.m14274b(managedChannelM21494p, f45920A) || f45946z == null) {
            f45944x = managedChannelM21494p;
            f45920A = managedChannelM21494p;
            if (managedChannelM21494p != null) {
                c1158h = new C1158h(AbstractC8618d.m17696s(AbstractC8618d.m17696s(managedChannelM21494p, Arrays.asList(new C12064d(m21484c()))), Arrays.asList(new C4834c())), C8610b.f36304h.m17687e(AbstractC12084g.f45995c, EnumC12082e.ASYNC));
            }
            f45946z = c1158h;
        }
        C1158h c1158h2 = f45946z;
        if (c1158h2 != null) {
            return c1158h2;
        }
        throw new C8243b("Gateway stream service channel not initialized", 0, 6);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized ManagedChannel m21496b(ConcurrentHashMap concurrentHashMap, String str, String str2) {
        ManagedChannel managedChannelM21483a;
        try {
            ManagedChannel managedChannel = (ManagedChannel) concurrentHashMap.get(str);
            EnumC8645m enumC8645mMo13218Q = managedChannel != null ? managedChannel.mo13218Q() : null;
            int i11 = enumC8645mMo13218Q == null ? -1 : AbstractC12066f.f45919a[enumC8645mMo13218Q.ordinal()];
            if (i11 == -1 || i11 == 1) {
                managedChannelM21483a = m21483a(str, str2);
            } else {
                if (i11 != 2) {
                    if (i11 != 3 && i11 != 4 && i11 != 5) {
                        throw new C0436e0(7);
                    }
                } else if (managedChannel != null && C12832l.m22315h()) {
                    managedChannel.mo13221T();
                }
                managedChannelM21483a = managedChannel;
            }
            if (managedChannelM21483a == null || managedChannelM21483a == managedChannel) {
                return managedChannelM21483a;
            }
            concurrentHashMap.put(str, managedChannelM21483a);
            return managedChannelM21483a;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final synchronized void m21497g(String selected, List list) {
        AbstractC6405j.m14278f(selected, "selected");
        List listM11759a = AbstractC4289a.m11759a("FDS", list);
        f45932l = listM11759a;
        m21502s(m21485d(selected, listM11759a));
    }

    /* JADX INFO: renamed from: k */
    public final synchronized ManagedChannel m21498k(ConcurrentHashMap concurrentHashMap, String str) {
        ManagedChannel managedChannelM21493o;
        ManagedChannel managedChannel = (ManagedChannel) concurrentHashMap.get(str);
        EnumC8645m enumC8645mMo13218Q = managedChannel != null ? managedChannel.mo13218Q() : null;
        int i11 = enumC8645mMo13218Q == null ? -1 : AbstractC12066f.f45919a[enumC8645mMo13218Q.ordinal()];
        if (i11 == -1 || i11 == 1) {
            managedChannelM21493o = m21493o(str);
        } else {
            if (i11 != 2) {
                if (i11 != 3 && i11 != 4 && i11 != 5) {
                    throw new C0436e0(7);
                }
            } else if (managedChannel != null && C12832l.m22315h()) {
                managedChannel.mo13221T();
            }
            managedChannelM21493o = managedChannel;
        }
        if (managedChannelM21493o == null || managedChannelM21493o == managedChannel) {
            return managedChannelM21493o;
        }
        concurrentHashMap.put(str, managedChannelM21493o);
        return managedChannelM21493o;
    }

    /* JADX INFO: renamed from: m */
    public final synchronized void m21499m(String str, String keyId) {
        synchronized (this) {
            AbstractC6405j.m14278f(keyId, "keyId");
            if (str.length() <= 0) {
                throw new IllegalArgumentException("ohttpGatewayPublicKey must not be empty");
            }
            if (keyId.length() <= 0) {
                throw new IllegalArgumentException("ohttpGatewayKeyId must not be empty");
            }
            C12065e c12065e = new C12065e(str, keyId);
            if (AbstractC6405j.m14274b(f45943w, c12065e)) {
                return;
            }
            AbstractC4012c.m11453e("ServiceManager", "OHTTP Gateway Key changed, shutting down OHTTP channels and clearing caches");
            f45943w = c12065e;
            m21491l(f45944x);
            f45944x = null;
            m21488h(f45935o);
            m21488h(f45938r);
            f45920A = null;
            f45946z = null;
        }
    }

    /* JADX INFO: renamed from: q */
    public final C1156g m21500q(String endpoint) {
        AbstractC6405j.m14278f(endpoint, "endpoint");
        ManagedChannel managedChannelM21498k = m21498k(f45939s, endpoint);
        if (managedChannelM21498k != null) {
            return new C1156g(managedChannelM21498k, C8610b.f36304h.m17687e(AbstractC12084g.f45995c, EnumC12082e.BLOCKING).m17686d(C8660r.m17824a(10000L, TimeUnit.MILLISECONDS)), 1);
        }
        throw new C8243b("Policy service channel not initialized", 0, 6);
    }

    /* JADX INFO: renamed from: r */
    public final C6178p m21501r(String endpoint) {
        AbstractC6405j.m14278f(endpoint, "endpoint");
        C12069i c12069i = AbstractC12075o.f45965a;
        EnumC12062b.f45907b.getClass();
        String lowerCase = "http2".toLowerCase(Locale.ROOT);
        AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
        EnumC12062b enumC12062b = (!lowerCase.equals("grpc") && lowerCase.equals("http2")) ? EnumC12062b.HTTP2 : EnumC12062b.GRPC;
        ManagedChannel managedChannelM21496b = enumC12062b == EnumC12062b.GRPC ? m21496b(f45938r, endpoint, f45942v) : m21494p(endpoint);
        if (managedChannelM21496b == null) {
            throw new C8243b("Token service channel not initialized", 0, 6);
        }
        C6178p c6178p = new C6178p(AbstractC8618d.m17696s(AbstractC8618d.m17696s(managedChannelM21496b, Arrays.asList(new C12064d(m21484c()))), Arrays.asList(new C4834c())), C8610b.f36304h.m17687e(AbstractC12084g.f45995c, EnumC12082e.BLOCKING));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        AbstractC8618d abstractC8618d = (AbstractC8618d) c6178p.f19914b;
        C8610b c8610b = (C8610b) c6178p.f19915c;
        c8610b.getClass();
        return (C6178p) c6178p.mo2822d(abstractC8618d, c8610b.m17686d(C8660r.m17824a(10000L, timeUnit)));
    }

    /* JADX INFO: renamed from: s */
    public final synchronized void m21502s(String fds) {
        synchronized (this) {
            AbstractC6405j.m14278f(fds, "fds");
            if (fds.length() == 0) {
                return;
            }
            if (!AbstractC4289a.m11760b(fds)) {
                AbstractC4012c.m11452d("ServiceManager", "Ignoring non-TLS FDS target", null);
            } else {
                if (fds.equals(f45933m)) {
                    return;
                }
                AbstractC4012c.m11453e("ServiceManager", "updateFdsServerTarget FDS: ".concat(fds));
                f45933m = fds;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final synchronized void m21503t(String gateway) {
        synchronized (this) {
            AbstractC6405j.m14278f(gateway, "gateway");
            if (gateway.length() == 0) {
                return;
            }
            if (!AbstractC4289a.m11760b(gateway)) {
                AbstractC4012c.m11452d("ServiceManager", "Ignoring non-TLS gateway target", null);
                return;
            }
            if (gateway.equals(f45923c)) {
                return;
            }
            AbstractC4012c.m11453e("ServiceManager", "updateServerTarget gateway: ".concat(gateway));
            f45923c = gateway;
            C12069i c12069i = AbstractC12075o.f45965a;
            m21491l(f45944x);
            f45944x = null;
            f45920A = null;
        }
    }

    /* JADX INFO: renamed from: u */
    public final synchronized void m21504u(String ids) {
        synchronized (this) {
            AbstractC6405j.m14278f(ids, "ids");
            if (ids.length() == 0) {
                return;
            }
            if (!AbstractC4289a.m11760b(ids)) {
                AbstractC4012c.m11452d("ServiceManager", "Ignoring non-TLS IDS target", null);
            } else {
                if (ids.equals(f45928h)) {
                    return;
                }
                AbstractC4012c.m11453e("ServiceManager", "updateIdsTarget IDS: ".concat(ids));
                f45928h = ids;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final synchronized void m21505w(String endpointAddress) {
        synchronized (this) {
            AbstractC6405j.m14278f(endpointAddress, "endpointAddress");
            if (endpointAddress.length() == 0) {
                return;
            }
            if (endpointAddress.equals(f45941u)) {
                return;
            }
            AbstractC4012c.m11453e("ServiceManager", "updateOhttpGatewayServerTarget : ".concat(endpointAddress));
            f45941u = endpointAddress;
            m21491l(f45944x);
            f45944x = null;
            m21488h(f45935o);
            f45920A = null;
        }
    }

    /* JADX INFO: renamed from: x */
    public final synchronized void m21506x(String policy) {
        synchronized (this) {
            AbstractC6405j.m14278f(policy, "policy");
            if (policy.length() == 0) {
                return;
            }
            if (!AbstractC4289a.m11760b(policy)) {
                AbstractC4012c.m11452d("ServiceManager", "Ignoring non-TLS policy target", null);
            } else {
                if (policy.equals(f45925e)) {
                    return;
                }
                AbstractC4012c.m11453e("ServiceManager", "updatePolicyTarget policy: ".concat(policy));
                f45925e = policy;
                m21491l(f45926f);
                f45926f = null;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final synchronized void m21507y(String tgs) {
        synchronized (this) {
            AbstractC6405j.m14278f(tgs, "tgs");
            if (tgs.length() == 0) {
                return;
            }
            if (!AbstractC4289a.m11760b(tgs)) {
                AbstractC4012c.m11452d("ServiceManager", "Ignoring non-TLS TGS target", null);
            } else {
                if (tgs.equals(f45930j)) {
                    return;
                }
                AbstractC4012c.m11453e("ServiceManager", "updateTgsTarget TGS: ".concat(tgs));
                f45930j = tgs;
                C12069i c12069i = AbstractC12075o.f45965a;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final synchronized void m21508z() {
        ManagedChannel managedChannel = f45926f;
        m21486e(managedChannel, "policyChannel");
        if (managedChannel != null) {
            managedChannel.mo13221T();
        }
        m21492n(f45934n, "gatewayChannel");
        m21492n(f45935o, "gatewayOhttpRelayChannel");
        m21492n(f45936p, "idsChannel");
        m21492n(f45937q, "tgsChannel");
        m21492n(f45938r, "tgsOhttpRelayChannel");
        m21492n(f45939s, "policyChannel");
        m21492n(f45940t, "fdsChannel");
    }
}
