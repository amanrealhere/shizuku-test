package p560xr;

import androidx.fragment.app.C0468m0;
import com.google.common.util.concurrent.AbstractFuture;
import p403qr.AbstractC8618d;
import p578y9.AbstractC12544nf;

/* JADX INFO: renamed from: xr.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C12080c extends AbstractFuture {

    /* JADX INFO: renamed from: a */
    public final AbstractC8618d f45985a;

    public C12080c(AbstractC8618d abstractC8618d) {
        this.f45985a = abstractC8618d;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final void interruptTask() {
        this.f45985a.mo12614h("GrpcFuture was cancelled", null);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final String pendingToString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f45985a, "clientCall");
        return c0468m0M22073b.toString();
    }
}
