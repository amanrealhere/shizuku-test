package p153fq;

import io.grpc.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p099dq.AbstractC4012c;
import p316n5.C7480a;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8681y;

/* JADX INFO: renamed from: fq.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4833b extends AbstractC8681y {

    /* JADX INFO: renamed from: k */
    public volatile String f23182k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C7480a f23183l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4833b(C7480a c7480a, AbstractC8618d abstractC8618d) {
        super(abstractC8618d);
        this.f23183l = c7480a;
    }

    @Override // p403qr.AbstractC8684z, p403qr.AbstractC8618d
    /* JADX INFO: renamed from: K */
    public final void mo12322K(AbstractC8618d responseListener, Metadata headers) {
        AbstractC6405j.m14278f(responseListener, "responseListener");
        AbstractC6405j.m14278f(headers, "headers");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = (String) AbstractC4837f.f23190a.get();
        if (str == null) {
            str = (String) headers.m13226c(C4834c.f23184a);
        }
        this.f23182k = str;
        C7480a c7480a = this.f23183l;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("API Call Started | RequestID: " + this.f23182k + " | API: " + c7480a.f31295b);
        AbstractC4012c.m11453e("LoggingInterceptor", sb2.toString());
        super.mo12322K(new C4832a(responseListener, jCurrentTimeMillis, this, headers, this.f23183l), headers);
    }
}
