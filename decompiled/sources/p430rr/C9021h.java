package p430rr;

import java.util.List;
import java.util.Map;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8658q0;
import p403qr.C8635i1;
import p403qr.C8643l0;
import p403qr.C8646m0;
import p403qr.C8661r0;
import p403qr.C8668t1;
import p403qr.EnumC8645m;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C9021h extends AbstractC8658q0 {

    /* JADX INFO: renamed from: k */
    public final C8661r0 f37421k;

    /* JADX INFO: renamed from: l */
    public final AbstractC8658q0 f37422l;

    public C9021h(String str) {
        C8661r0 c8661r0M17827a = C8661r0.m17827a();
        AbstractC12580pf.m22112i(c8661r0M17827a, "registry");
        this.f37421k = c8661r0M17827a;
        AbstractC12580pf.m22112i(str, "defaultPolicy");
        AbstractC8658q0 abstractC8658q0M17828b = c8661r0M17827a.m17828b(str);
        if (abstractC8658q0M17828b == null) {
            C8668t1 c8668t1M17841h = C8668t1.f36456l.m17841h("Could not find policy '" + str + "'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files.");
            abstractC8658q0M17828b = new C8974a1(EnumC8645m.TRANSIENT_FAILURE, new C8643l0(C8646m0.m17812a(c8668t1M17841h)), c8668t1M17841h);
        }
        this.f37422l = abstractC8658q0M17828b;
    }

    @Override // p403qr.AbstractC8658q0
    /* JADX INFO: renamed from: O */
    public final String mo13233O() {
        return "auto_configured_internal";
    }

    @Override // p403qr.AbstractC8658q0
    /* JADX INFO: renamed from: P */
    public final C8635i1 mo13234P(Map map) {
        List listM18341s;
        if (map != null) {
            try {
                listM18341s = AbstractC9027h5.m18341s(AbstractC9027h5.m18332g(map));
            } catch (RuntimeException e2) {
                return new C8635i1(C8668t1.f36451g.m17841h("can't parse load balancer configuration").m17840g(e2));
            }
        } else {
            listM18341s = null;
        }
        if (listM18341s == null || listM18341s.isEmpty()) {
            return null;
        }
        return AbstractC9027h5.m18340r(listM18341s, this.f37421k);
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: x */
    public final AbstractC8618d mo13235x(AbstractC8618d abstractC8618d) {
        return new C9014g(this, abstractC8618d);
    }
}
