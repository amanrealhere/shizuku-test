package p594yr;

import io.grpc.internal.PickFirstLoadBalancerProvider;
import p403qr.AbstractC8618d;
import p403qr.AbstractC8652o0;
import p403qr.C8643l0;
import p403qr.C8646m0;
import p403qr.EnumC8645m;

/* JADX INFO: renamed from: yr.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C12848a0 {

    /* JADX INFO: renamed from: a */
    public final Object f47548a;

    /* JADX INFO: renamed from: b */
    public final AbstractC8618d f47549b;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C12852c0 f47552e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C12852c0 f47553f;

    /* JADX INFO: renamed from: d */
    public AbstractC8652o0 f47551d = new C8643l0(C8646m0.f36403g);

    /* JADX INFO: renamed from: c */
    public EnumC8645m f47550c = EnumC8645m.CONNECTING;

    public C12848a0(C12852c0 c12852c0, Object obj, PickFirstLoadBalancerProvider pickFirstLoadBalancerProvider) {
        this.f47553f = c12852c0;
        this.f47552e = c12852c0;
        this.f47548a = obj;
        this.f47549b = pickFirstLoadBalancerProvider.mo13235x(new C12853d(this));
    }

    public final String toString() {
        return "Address = " + this.f47548a + ", state = " + this.f47550c + ", picker type: " + this.f47551d.getClass() + ", lb: " + this.f47549b;
    }
}
