package io.grpc.internal;

import java.util.Map;
import java.util.logging.Logger;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8658q0;
import p403qr.AbstractC8675w;
import p403qr.C8635i1;
import p403qr.C8668t1;
import p430rr.AbstractC9023h1;
import p430rr.AbstractC9027h5;
import p430rr.C9095r3;
import p430rr.C9123v3;
import p430rr.C9135x3;
import p430rr.C9147z3;

/* JADX INFO: loaded from: classes2.dex */
public final class PickFirstLoadBalancerProvider extends AbstractC8658q0 {

    /* JADX INFO: renamed from: k */
    public static final boolean f25851k;

    static {
        Logger logger = AbstractC9023h1.f37425a;
        f25851k = AbstractC8675w.m17843a("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST", false);
    }

    @Override // p403qr.AbstractC8658q0
    /* JADX INFO: renamed from: O */
    public final String mo13233O() {
        return "pick_first";
    }

    @Override // p403qr.AbstractC8658q0
    /* JADX INFO: renamed from: P */
    public final C8635i1 mo13234P(Map map) {
        try {
            Boolean boolM18328c = AbstractC9027h5.m18328c("shuffleAddressList", map);
            return new C8635i1(f25851k ? new C9095r3(boolM18328c) : new C9135x3(boolM18328c));
        } catch (RuntimeException e2) {
            return new C8635i1(C8668t1.f36457m.m17840g(e2).m17841h("Failed parsing configuration for pick_first"));
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: x */
    public final AbstractC8618d mo13235x(AbstractC8618d abstractC8618d) {
        return f25851k ? new C9123v3(abstractC8618d) : new C9147z3(abstractC8618d);
    }
}
