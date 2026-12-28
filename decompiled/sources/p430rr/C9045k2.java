package p430rr;

import bw.C1219i;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import io.grpc.Metadata;
import java.util.concurrent.Executor;
import p316n5.C7480a;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8622e0;
import p403qr.AbstractC8684z;
import p403qr.C8610b;
import p403qr.C8657q;
import p403qr.C8668t1;
import p578y9.AbstractC12580pf;
import q00.C8473c;

/* JADX INFO: renamed from: rr.k2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9045k2 extends AbstractC8684z {

    /* JADX INFO: renamed from: j */
    public final AbstractC8622e0 f37552j;

    /* JADX INFO: renamed from: k */
    public final AbstractC8618d f37553k;

    /* JADX INFO: renamed from: l */
    public final Executor f37554l;

    /* JADX INFO: renamed from: m */
    public final C7480a f37555m;

    /* JADX INFO: renamed from: n */
    public final C8657q f37556n;

    /* JADX INFO: renamed from: o */
    public C8610b f37557o;

    /* JADX INFO: renamed from: p */
    public AbstractC8618d f37558p;

    public C9045k2(AbstractC8622e0 abstractC8622e0, C9073o2 c9073o2, Executor executor, C7480a c7480a, C8610b c8610b) {
        this.f37552j = abstractC8622e0;
        this.f37553k = c9073o2;
        this.f37555m = c7480a;
        Executor executor2 = c8610b.f36306b;
        executor = executor2 != null ? executor2 : executor;
        this.f37554l = executor;
        C1219i c1219iM17683c = C8610b.m17683c(c8610b);
        c1219iM17683c.f5120c = executor;
        this.f37557o = new C8610b(c1219iM17683c);
        this.f37556n = C8657q.m17821b();
    }

    @Override // p403qr.AbstractC8684z, p403qr.AbstractC8618d
    /* JADX INFO: renamed from: K */
    public final void mo12322K(AbstractC8618d abstractC8618d, Metadata metadata) {
        C8610b c8610b = this.f37557o;
        C9035j c9035j = C9122v2.f37809u0;
        C7480a c7480a = this.f37555m;
        AbstractC12580pf.m22112i(c7480a, "method");
        AbstractC12580pf.m22112i(metadata, Contract.HEADERS);
        AbstractC12580pf.m22112i(c8610b, "callOptions");
        AbstractC12580pf.m22112i(c9035j, "pickDetailsConsumer");
        C8473c c8473cMo17719a = this.f37552j.mo17719a();
        C8668t1 c8668t1 = (C8668t1) c8473cMo17719a.f35952c;
        if (!c8668t1.m17839f()) {
            this.f37554l.execute(new C9036j0(this, abstractC8618d, AbstractC9023h1.m18320g(c8668t1)));
            this.f37558p = C9122v2.f37810v0;
            return;
        }
        C8983b3 c8983b3 = (C8983b3) c8473cMo17719a.f35951b;
        C9146z2 c9146z2 = (C9146z2) c8983b3.f37335b.get(c7480a.f31295b);
        if (c9146z2 == null) {
            c9146z2 = (C9146z2) c8983b3.f37336c.get((String) c7480a.f31298e);
        }
        if (c9146z2 == null) {
            c9146z2 = c8983b3.f37334a;
        }
        if (c9146z2 != null) {
            this.f37557o = this.f37557o.m17687e(C9146z2.f37995g, c9146z2);
        }
        AbstractC8618d abstractC8618dMo15618w = this.f37553k.mo15618w(c7480a, this.f37557o);
        this.f37558p = abstractC8618dMo15618w;
        abstractC8618dMo15618w.mo12322K(abstractC8618d, metadata);
    }

    @Override // p403qr.AbstractC8684z
    /* JADX INFO: renamed from: O */
    public final AbstractC8618d mo17844O() {
        return this.f37558p;
    }

    @Override // p403qr.AbstractC8684z, p403qr.AbstractC8618d
    /* JADX INFO: renamed from: h */
    public final void mo12614h(String str, Throwable th2) {
        AbstractC8618d abstractC8618d = this.f37558p;
        if (abstractC8618d != null) {
            abstractC8618d.mo12614h(str, th2);
        }
    }
}
