package p403qr;

import io.grpc.ClientInterceptor;
import p316n5.C7480a;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: qr.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C8621e extends AbstractC8618d {

    /* JADX INFO: renamed from: j */
    public final AbstractC8618d f36349j;

    /* JADX INFO: renamed from: k */
    public final ClientInterceptor f36350k;

    public C8621e(AbstractC8618d abstractC8618d, ClientInterceptor clientInterceptor) {
        this.f36349j = abstractC8618d;
        AbstractC12580pf.m22112i(clientInterceptor, "interceptor");
        this.f36350k = clientInterceptor;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: g */
    public final String mo15617g() {
        return this.f36349j.mo15617g();
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: w */
    public final AbstractC8618d mo15618w(C7480a c7480a, C8610b c8610b) {
        return this.f36350k.mo12323a(c7480a, c8610b, this.f36349j);
    }
}
