package p403qr;

import androidx.fragment.app.C0436e0;
import io.grpc.okhttp.OkHttpChannelProvider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ServiceConfigurationError;
import java.util.logging.Logger;
import p312n1.C7441d;

/* JADX INFO: renamed from: qr.t0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8667t0 {
    /* JADX INFO: renamed from: a */
    public static void m17833a() {
        C8673v0 c8673v0;
        List list;
        Logger logger = C8673v0.f36472c;
        synchronized (C8673v0.class) {
            try {
                if (C8673v0.f36473d == null) {
                    try {
                        List<AbstractC8667t0> listM17697t = AbstractC8618d.m17697t(AbstractC8667t0.class, Arrays.asList(new OkHttpChannelProvider()).iterator(), new C7441d(9), new C8633i(7));
                        C8673v0.f36473d = new C8673v0();
                        for (AbstractC8667t0 abstractC8667t0 : listM17697t) {
                            C8673v0.f36472c.fine("Service loader found " + abstractC8667t0);
                            C8673v0 c8673v1 = C8673v0.f36473d;
                            synchronized (c8673v1) {
                                abstractC8667t0.getClass();
                                c8673v1.f36474a.add(abstractC8667t0);
                            }
                        }
                        C8673v0 c8673v2 = C8673v0.f36473d;
                        synchronized (c8673v2) {
                            ArrayList arrayList = new ArrayList(c8673v2.f36474a);
                            Collections.sort(arrayList, Collections.reverseOrder(new C8670u0()));
                            c8673v2.f36475b = Collections.unmodifiableList(arrayList);
                        }
                    } catch (Throwable th2) {
                        throw new ServiceConfigurationError(th2.getMessage(), th2);
                    }
                }
                c8673v0 = C8673v0.f36473d;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        synchronized (c8673v0) {
            list = c8673v0.f36475b;
        }
        if ((list.isEmpty() ? null : (AbstractC8667t0) list.get(0)) == null) {
            throw new C0436e0("No functional channel service provider found. Try adding a dependency on the grpc-okhttp, grpc-netty, or grpc-netty-shaded artifact", 10);
        }
    }
}
