package p559xq;

import com.sec.spac.core.domain.model.Trace;
import io.grpc.Metadata;
import java.util.UUID;
import kotlin.jvm.internal.AbstractC6405j;
import p099dq.AbstractC4012c;
import p153fq.AbstractC4837f;
import p316n5.C7480a;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8681y;

/* JADX INFO: renamed from: xq.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C12063c extends AbstractC8681y {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C7480a f45913k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C12064d f45914l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12063c(C7480a c7480a, C12064d c12064d, AbstractC8618d abstractC8618d) {
        super(abstractC8618d);
        this.f45913k = c7480a;
        this.f45914l = c12064d;
    }

    @Override // p403qr.AbstractC8684z, p403qr.AbstractC8618d
    /* JADX INFO: renamed from: K */
    public final void mo12322K(AbstractC8618d abstractC8618d, Metadata headers) {
        AbstractC6405j.m14278f(headers, "headers");
        String string = UUID.randomUUID().toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        ThreadLocal threadLocal = AbstractC4837f.f23190a;
        AbstractC4837f.f23190a.set(string);
        C7480a c7480a = this.f45913k;
        if (c7480a != null) {
            AbstractC4012c.m11453e("GrpcClientRequestInterceptor", c7480a.f31295b + " - uuid : " + string);
        }
        C12067g c12067g = C12067g.f45921a;
        C12067g.m21487f(headers, string, (Trace) this.f45914l.f45916b);
        super.mo12322K(abstractC8618d, headers);
    }
}
