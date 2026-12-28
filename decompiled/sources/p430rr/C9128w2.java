package p430rr;

import bw.C1219i;
import com.samsung.android.ocr.AbstractC2834b;
import io.grpc.ClientInterceptor;
import io.grpc.ManagedChannel;
import io.grpc.internal.DnsNameResolverProvider;
import io.grpc.okhttp.internal.C5705k;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import p028b5.C1029k;
import p20.C8114d;
import p334o2.C7783n;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8641k1;
import p403qr.AbstractC8675w;
import p403qr.C8617c2;
import p403qr.C8619d0;
import p403qr.C8639k;
import p403qr.C8642l;
import p403qr.C8644l1;
import p403qr.C8666t;
import p578y9.AbstractC12580pf;
import q00.C8473c;
import r50.C8886s;
import sr.AbstractC9489g;
import sr.C9491i;
import sr.C9492j;

/* JADX INFO: renamed from: rr.w2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9128w2 extends AbstractC8618d {

    /* JADX INFO: renamed from: K */
    public static final Logger f37921K = Logger.getLogger(C9128w2.class.getName());

    /* JADX INFO: renamed from: L */
    public static final long f37922L = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: M */
    public static final long f37923M = TimeUnit.SECONDS.toMillis(1);

    /* JADX INFO: renamed from: N */
    public static final C7783n f37924N = new C7783n(AbstractC9023h1.f37440p);

    /* JADX INFO: renamed from: O */
    public static final C8666t f37925O = C8666t.f36445d;

    /* JADX INFO: renamed from: P */
    public static final C8639k f37926P = C8639k.f36388b;

    /* JADX INFO: renamed from: Q */
    public static final Pattern f37927Q = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");

    /* JADX INFO: renamed from: R */
    public static final Method f37928R;

    /* JADX INFO: renamed from: A */
    public Map f37929A;

    /* JADX INFO: renamed from: B */
    public final boolean f37930B;

    /* JADX INFO: renamed from: C */
    public final boolean f37931C;

    /* JADX INFO: renamed from: D */
    public final boolean f37932D;

    /* JADX INFO: renamed from: E */
    public final boolean f37933E;

    /* JADX INFO: renamed from: F */
    public final boolean f37934F;

    /* JADX INFO: renamed from: G */
    public final boolean f37935G;

    /* JADX INFO: renamed from: H */
    public final ArrayList f37936H;

    /* JADX INFO: renamed from: I */
    public final C8886s f37937I;

    /* JADX INFO: renamed from: J */
    public final C8114d f37938J;

    /* JADX INFO: renamed from: j */
    public final C1029k f37939j = new C1029k(29);

    /* JADX INFO: renamed from: k */
    public final C7783n f37940k;

    /* JADX INFO: renamed from: l */
    public final C7783n f37941l;

    /* JADX INFO: renamed from: m */
    public final ArrayList f37942m;

    /* JADX INFO: renamed from: n */
    public final C8644l1 f37943n;

    /* JADX INFO: renamed from: o */
    public final ArrayList f37944o;

    /* JADX INFO: renamed from: p */
    public final String f37945p;

    /* JADX INFO: renamed from: q */
    public final String f37946q;

    /* JADX INFO: renamed from: r */
    public final C8666t f37947r;

    /* JADX INFO: renamed from: s */
    public final C8639k f37948s;

    /* JADX INFO: renamed from: t */
    public long f37949t;

    /* JADX INFO: renamed from: u */
    public final int f37950u;

    /* JADX INFO: renamed from: v */
    public final int f37951v;

    /* JADX INFO: renamed from: w */
    public final long f37952w;

    /* JADX INFO: renamed from: x */
    public final long f37953x;

    /* JADX INFO: renamed from: y */
    public boolean f37954y;

    /* JADX INFO: renamed from: z */
    public final C8619d0 f37955z;

    static {
        Method declaredMethod;
        try {
            Class<?> cls = Class.forName("io.grpc.census.InternalCensusStatsAccessor");
            Class cls2 = Boolean.TYPE;
            declaredMethod = cls.getDeclaredMethod("getClientInterceptor", cls2, cls2, cls2, cls2);
        } catch (ClassNotFoundException e2) {
            f37921K.log(Level.FINE, "Unable to apply census stats", (Throwable) e2);
            declaredMethod = null;
        } catch (NoSuchMethodException e11) {
            f37921K.log(Level.FINE, "Unable to apply census stats", (Throwable) e11);
            declaredMethod = null;
        }
        f37928R = declaredMethod;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x0087  */
    public C9128w2(String str, C8886s c8886s, C8114d c8114d) {
        List list;
        Iterator it;
        C7783n c7783n = f37924N;
        this.f37940k = c7783n;
        this.f37941l = c7783n;
        this.f37942m = new ArrayList();
        this.f37943n = C8644l1.m17809a();
        this.f37944o = new ArrayList();
        this.f37946q = "pick_first";
        this.f37947r = f37925O;
        this.f37948s = f37926P;
        this.f37949t = f37922L;
        this.f37950u = 5;
        this.f37951v = 5;
        this.f37952w = 16777216L;
        this.f37953x = 1048576L;
        this.f37954y = true;
        this.f37955z = C8619d0.f36345e;
        this.f37930B = true;
        this.f37931C = true;
        this.f37932D = true;
        this.f37933E = true;
        this.f37934F = true;
        this.f37935G = true;
        this.f37936H = new ArrayList();
        AbstractC12580pf.m22112i(str, "target");
        this.f37945p = str;
        this.f37937I = c8886s;
        this.f37938J = c8114d;
        this.f37943n = C8644l1.m17809a();
        C8642l c8642lM17780P = C8642l.m17780P();
        synchronized (c8642lM17780P) {
            synchronized (c8642lM17780P) {
                try {
                    list = (List) c8642lM17780P.f36396b;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            it = list.iterator();
            if (!it.hasNext()) {
                throw AbstractC2834b.m8490g(it);
            }
        }
        it = list.iterator();
        if (!it.hasNext()) {
            throw AbstractC2834b.m8490g(it);
        }
    }

    /* JADX INFO: renamed from: P */
    public static List m18443P(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (Object obj : list) {
            if (obj == null) {
                arrayList.add(null);
            } else if (obj instanceof Map) {
                arrayList.add(m18444Q((Map) obj));
            } else if (obj instanceof List) {
                arrayList.add(m18443P((List) obj));
            } else if (obj instanceof String) {
                arrayList.add(obj);
            } else if (obj instanceof Number) {
                arrayList.add(Double.valueOf(((Number) obj).doubleValue()));
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("The entry '" + obj + "' is of type '" + obj.getClass() + "', which is not supported");
                }
                arrayList.add(obj);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: Q */
    public static Map m18444Q(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            AbstractC12580pf.m22106c("The key of the entry '%s' is not of String type", entry, entry.getKey() instanceof String);
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                linkedHashMap.put(str, null);
            } else if (value instanceof Map) {
                linkedHashMap.put(str, m18444Q((Map) value));
            } else if (value instanceof List) {
                linkedHashMap.put(str, m18443P((List) value));
            } else if (value instanceof String) {
                linkedHashMap.put(str, value);
            } else if (value instanceof Number) {
                linkedHashMap.put(str, Double.valueOf(((Number) value).doubleValue()));
            } else {
                if (!(value instanceof Boolean)) {
                    throw new IllegalArgumentException("The value of the map entry '" + entry + "' is of type '" + value.getClass() + "', which is not supported");
                }
                linkedHashMap.put(str, value);
            }
        }
        return Collections.unmodifiableMap(linkedHashMap);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x025a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0294  */
    /* JADX WARN: Code duplicated, block: B:115:0x0297  */
    /* JADX WARN: Code duplicated, block: B:134:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:155:0x025e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x029f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: O */
    public final ManagedChannel m18445O() {
        SSLSocketFactory sSLSocketFactory;
        URI uri;
        C8473c c8473c;
        String str;
        ClientInterceptor clientInterceptor;
        Method method;
        ClientInterceptor clientInterceptor2;
        C8617c2 c8617c2M2926c;
        String str2;
        C9492j c9492j = (C9492j) this.f37937I.f37036a;
        boolean z9 = c9492j.f38993q != Long.MAX_VALUE;
        C7783n c7783n = c9492j.f38988l;
        C7783n c7783n2 = c9492j.f38989m;
        int i11 = AbstractC9489g.f38967b[c9492j.f38992p.ordinal()];
        if (i11 == 1) {
            sSLSocketFactory = null;
        } else {
            if (i11 != 2) {
                throw new RuntimeException("Unknown negotiation type: " + c9492j.f38992p);
            }
            try {
                if (c9492j.f38990n == null) {
                    c9492j.f38990n = SSLContext.getInstance("Default", C5705k.f25884d.f25885a).getSocketFactory();
                }
                sSLSocketFactory = c9492j.f38990n;
            } catch (GeneralSecurityException e2) {
                throw new RuntimeException("TLS Provider failure", e2);
            }
        }
        C9491i c9491i = new C9491i(c7783n, c7783n2, sSLSocketFactory, c9492j.f38991o, c9492j.f38996t, z9, c9492j.f38993q, c9492j.f38994r, c9492j.f38995s, c9492j.f38997u, c9492j.f38987k);
        int i12 = 21;
        if (AbstractC8675w.f36478a) {
            String str3 = this.f37945p;
            C8644l1 c8644l1 = this.f37943n;
            String str4 = "";
            StringBuilder sb2 = new StringBuilder();
            try {
                try {
                    c8617c2M2926c = C8617c2.m17691c(str3);
                } catch (IllegalArgumentException e11) {
                    throw new URISyntaxException(str3, e11.getMessage());
                }
            } catch (URISyntaxException e12) {
                sb2.append(e12.getMessage());
                c8617c2M2926c = null;
            }
            AbstractC8641k1 abstractC8641k1M17810b = c8617c2M2926c != null ? c8644l1.m17810b(c8617c2M2926c.f36328a) : null;
            if (abstractC8641k1M17810b == null && !f37927Q.matcher(str3).matches()) {
                synchronized (c8644l1) {
                    str2 = c8644l1.f36400a;
                }
                BitSet bitSet = C8617c2.f36317h;
                C1219i c1219i = new C1219i(7);
                Locale locale = Locale.ROOT;
                c1219i.m2934v(str2.toLowerCase(locale));
                c1219i.f5124s = C8617c2.m17690a("".toLowerCase(locale), C8617c2.f36321l);
                String strM8492i = AbstractC2834b.m8492i("/", str3);
                AbstractC12580pf.m22108e(strM8492i != null, "Path can be empty but not null");
                c1219i.f5120c = C8617c2.m17690a(strM8492i, C8617c2.f36324o);
                c8617c2M2926c = c1219i.m2926c();
                abstractC8641k1M17810b = c8644l1.m17810b(c8617c2M2926c.f36328a);
            }
            if (abstractC8641k1M17810b == null) {
                if (sb2.length() > 0) {
                    str4 = " (" + ((Object) sb2) + ")";
                }
                throw new IllegalArgumentException(AbstractC2834b.m8493j("Could not find a NameResolverProvider for ", str3, str4));
            }
            c8473c = new C8473c(i12, new C9104s5(c8617c2M2926c), abstractC8641k1M17810b);
        } else {
            String str5 = this.f37945p;
            C8644l1 c8644l2 = this.f37943n;
            String str6 = "";
            StringBuilder sb3 = new StringBuilder();
            try {
                uri = new URI(str5);
            } catch (URISyntaxException e13) {
                sb3.append(e13.getMessage());
                uri = null;
            }
            AbstractC8641k1 abstractC8641k1M17810b2 = uri != null ? c8644l2.m17810b(uri.getScheme()) : null;
            if (abstractC8641k1M17810b2 == null && !f37927Q.matcher(str5).matches()) {
                synchronized (c8644l2) {
                    str = c8644l2.f36400a;
                }
                try {
                    URI uri2 = new URI(str, "", "/" + str5, null);
                    abstractC8641k1M17810b2 = c8644l2.m17810b(uri2.getScheme());
                    uri = uri2;
                } catch (URISyntaxException e14) {
                    throw new IllegalArgumentException(e14);
                }
            }
            if (abstractC8641k1M17810b2 == null) {
                if (sb3.length() > 0) {
                    str6 = " (" + ((Object) sb3) + ")";
                }
                throw new IllegalArgumentException(AbstractC2834b.m8493j("Could not find a NameResolverProvider for ", str5, str6));
            }
            c8473c = new C8473c(i12, new C9111t5(uri), abstractC8641k1M17810b2);
        }
        Set setSingleton = Collections.singleton(InetSocketAddress.class);
        AbstractC8641k1 abstractC8641k1 = (AbstractC8641k1) c8473c.f35951b;
        if (setSingleton != null) {
            ((DnsNameResolverProvider) abstractC8641k1).getClass();
            if (!setSingleton.containsAll(Collections.singleton(InetSocketAddress.class))) {
                abstractC8641k1.getClass();
                throw new IllegalArgumentException(String.format("Address types of NameResolver '%s' for '%s' not supported by transport", "dns", (InterfaceC9118u5) c8473c.f35952c));
            }
        }
        InterfaceC9118u5 interfaceC9118u5 = (InterfaceC9118u5) c8473c.f35952c;
        AbstractC8641k1 abstractC8641k2 = (AbstractC8641k1) c8473c.f35951b;
        C9035j c9035j = new C9035j(6);
        C7783n c7783n3 = new C7783n(AbstractC9023h1.f37440p);
        C9035j c9035j2 = AbstractC9023h1.f37442r;
        interfaceC9118u5.toString();
        ArrayList arrayList = new ArrayList(this.f37942m.size());
        Iterator it = this.f37942m.iterator();
        while (it.hasNext()) {
            arrayList.add((ClientInterceptor) it.next());
        }
        C8642l c8642lM17780P = C8642l.m17780P();
        synchronized (c8642lM17780P) {
            synchronized (c8642lM17780P) {
            }
            if (this.f37931C) {
                method = f37928R;
                if (method != null) {
                    try {
                        clientInterceptor2 = (ClientInterceptor) method.invoke(null, Boolean.valueOf(this.f37932D), Boolean.valueOf(this.f37933E), Boolean.FALSE, Boolean.valueOf(this.f37934F));
                    } catch (IllegalAccessException e15) {
                        f37921K.log(Level.FINE, "Unable to apply census stats", (Throwable) e15);
                        clientInterceptor2 = null;
                    } catch (InvocationTargetException e16) {
                        f37921K.log(Level.FINE, "Unable to apply census stats", (Throwable) e16);
                        clientInterceptor2 = null;
                    }
                } else {
                    clientInterceptor2 = null;
                }
                if (clientInterceptor2 != null) {
                    arrayList.add(0, clientInterceptor2);
                }
            }
            if (this.f37935G) {
                try {
                    clientInterceptor = (ClientInterceptor) Class.forName("io.grpc.census.InternalCensusTracingAccessor").getDeclaredMethod("getClientInterceptor", null).invoke(null, null);
                } catch (ClassNotFoundException e17) {
                    f37921K.log(Level.FINE, "Unable to apply census stats", (Throwable) e17);
                    clientInterceptor = null;
                } catch (IllegalAccessException e18) {
                    f37921K.log(Level.FINE, "Unable to apply census stats", (Throwable) e18);
                    clientInterceptor = null;
                } catch (NoSuchMethodException e19) {
                    f37921K.log(Level.FINE, "Unable to apply census stats", (Throwable) e19);
                    clientInterceptor = null;
                } catch (InvocationTargetException e21) {
                    f37921K.log(Level.FINE, "Unable to apply census stats", (Throwable) e21);
                    clientInterceptor = null;
                }
                if (clientInterceptor != null) {
                    arrayList.add(0, clientInterceptor);
                }
            }
            return new C9140y2(new C9122v2(this, c9491i, interfaceC9118u5, abstractC8641k2, c9035j, c7783n3, c9035j2, arrayList, InterfaceC9083p5.f37663K0));
        }
        if (this.f37931C) {
            method = f37928R;
            if (method != null) {
                clientInterceptor2 = (ClientInterceptor) method.invoke(null, Boolean.valueOf(this.f37932D), Boolean.valueOf(this.f37933E), Boolean.FALSE, Boolean.valueOf(this.f37934F));
            } else {
                clientInterceptor2 = null;
            }
            if (clientInterceptor2 != null) {
                arrayList.add(0, clientInterceptor2);
            }
        }
        if (this.f37935G) {
            clientInterceptor = (ClientInterceptor) Class.forName("io.grpc.census.InternalCensusTracingAccessor").getDeclaredMethod("getClientInterceptor", null).invoke(null, null);
            if (clientInterceptor != null) {
                arrayList.add(0, clientInterceptor);
            }
        }
        return new C9140y2(new C9122v2(this, c9491i, interfaceC9118u5, abstractC8641k2, c9035j, c7783n3, c9035j2, arrayList, InterfaceC9083p5.f37663K0));
    }
}
