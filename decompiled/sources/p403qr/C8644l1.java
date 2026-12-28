package p403qr;

import ac.C0236v;
import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;
import io.grpc.internal.DnsNameResolverProvider;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.ServiceConfigurationError;
import java.util.logging.Logger;
import p312n1.C7441d;

/* JADX INFO: renamed from: qr.l1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8644l1 {

    /* JADX INFO: renamed from: d */
    public static final Logger f36398d = Logger.getLogger(C8644l1.class.getName());

    /* JADX INFO: renamed from: e */
    public static C8644l1 f36399e;

    /* JADX INFO: renamed from: a */
    public String f36400a = ModelDownloader.MODEL_FEATURE_UNKNOWN;

    /* JADX INFO: renamed from: b */
    public final LinkedHashSet f36401b = new LinkedHashSet();

    /* JADX INFO: renamed from: c */
    public C0236v f36402c = C0236v.f713s;

    /* JADX INFO: renamed from: a */
    public static synchronized C8644l1 m17809a() {
        try {
            if (f36399e == null) {
                try {
                    List<AbstractC8641k1> listM17697t = AbstractC8618d.m17697t(AbstractC8641k1.class, Arrays.asList(new DnsNameResolverProvider()).iterator(), new C7441d(10), new C8633i(11));
                    if (listM17697t.isEmpty()) {
                        f36398d.warning("No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
                    }
                    f36399e = new C8644l1();
                    for (AbstractC8641k1 abstractC8641k1 : listM17697t) {
                        f36398d.fine("Service loader found " + abstractC8641k1);
                        C8644l1 c8644l1 = f36399e;
                        synchronized (c8644l1) {
                            abstractC8641k1.getClass();
                            c8644l1.f36401b.add(abstractC8641k1);
                        }
                    }
                    f36399e.m17811c();
                } catch (Throwable th2) {
                    throw new ServiceConfigurationError(th2.getMessage(), th2);
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return f36399e;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC8641k1 m17810b(String str) {
        C0236v c0236v;
        if (str == null) {
            return null;
        }
        synchronized (this) {
            c0236v = this.f36402c;
        }
        return (AbstractC8641k1) c0236v.get(str.toLowerCase(Locale.US));
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m17811c() {
        try {
            HashMap map = new HashMap();
            String str = ModelDownloader.MODEL_FEATURE_UNKNOWN;
            byte b9 = -2147483648;
            for (AbstractC8641k1 abstractC8641k1 : this.f36401b) {
                abstractC8641k1.getClass();
                if (((AbstractC8641k1) map.get("dns")) == null) {
                    map.put("dns", abstractC8641k1);
                }
                if (b9 < 5) {
                    str = "dns";
                    b9 = 5;
                }
            }
            this.f36402c = C0236v.m556a(map);
            this.f36400a = str;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
