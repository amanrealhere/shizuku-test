package p559xq;

import com.sec.spac.core.domain.model.Trace;
import io.grpc.ClientInterceptor;
import io.grpc.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p153fq.C4835d;
import p316n5.C7480a;
import p403qr.AbstractC8618d;
import p403qr.C8610b;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: xq.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C12064d implements ClientInterceptor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45915a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f45916b;

    public C12064d(Trace trace) {
        AbstractC6405j.m14278f(trace, "trace");
        this.f45916b = trace;
    }

    @Override // io.grpc.ClientInterceptor
    /* JADX INFO: renamed from: a */
    public final AbstractC8618d mo12323a(C7480a c7480a, C8610b c8610b, AbstractC8618d channel) {
        switch (this.f45915a) {
            case 0:
                AbstractC6405j.m14278f(channel, "channel");
                return new C12063c(c7480a, this, channel.mo15618w(c7480a, c8610b));
            default:
                return new C4835d(this, channel.mo15618w(c7480a, c8610b), 1);
        }
    }

    public C12064d(Metadata metadata) {
        AbstractC12580pf.m22112i(metadata, "extraHeaders");
        this.f45916b = metadata;
    }
}
