package p153fq;

import io.grpc.ClientInterceptor;
import kotlin.jvm.internal.AbstractC6405j;
import p316n5.C7480a;
import p403qr.AbstractC8618d;
import p403qr.C8610b;
import p559xq.C12077q;

/* JADX INFO: renamed from: fq.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4836e implements ClientInterceptor {

    /* JADX INFO: renamed from: a */
    public final String f23188a;

    /* JADX INFO: renamed from: b */
    public final C12077q f23189b;

    public C4836e(String str, C12077q c12077q) {
        this.f23188a = str;
        this.f23189b = c12077q;
    }

    @Override // io.grpc.ClientInterceptor
    /* JADX INFO: renamed from: a */
    public final AbstractC8618d mo12323a(C7480a c7480a, C8610b c8610b, AbstractC8618d channel) {
        AbstractC6405j.m14278f(channel, "channel");
        return new C4835d(this, channel.mo15618w(c7480a, c8610b), 0);
    }
}
