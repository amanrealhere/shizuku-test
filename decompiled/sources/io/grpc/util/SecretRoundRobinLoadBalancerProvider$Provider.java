package io.grpc.util;

import java.util.Map;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8658q0;
import p403qr.C8635i1;
import p594yr.C12852c0;

/* JADX INFO: loaded from: classes2.dex */
public final class SecretRoundRobinLoadBalancerProvider$Provider extends AbstractC8658q0 {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f25888k = 0;

    @Override // p403qr.AbstractC8658q0
    /* JADX INFO: renamed from: O */
    public final String mo13233O() {
        return "round_robin";
    }

    @Override // p403qr.AbstractC8658q0
    /* JADX INFO: renamed from: P */
    public final C8635i1 mo13234P(Map map) {
        return new C8635i1("no service config");
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: x */
    public final AbstractC8618d mo13235x(AbstractC8618d abstractC8618d) {
        return new C12852c0(abstractC8618d);
    }
}
