package p430rr;

import io.grpc.Metadata;
import p316n5.C7480a;
import p403qr.AbstractC8624f;
import p403qr.AbstractC8630h;
import p403qr.C8610b;
import p403qr.C8627g;
import p403qr.C8628g0;
import p403qr.C8668t1;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.y0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9138y0 implements InterfaceC9143z {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37979a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f37980b;

    /* JADX INFO: renamed from: c */
    public final Object f37981c;

    public C9138y0(C8668t1 c8668t1, EnumC9131x enumC9131x) {
        AbstractC12580pf.m22108e(!c8668t1.m17839f(), "error must not be OK");
        this.f37980b = c8668t1;
        this.f37981c = enumC9131x;
    }

    @Override // p430rr.InterfaceC9143z
    /* JADX INFO: renamed from: c */
    public final InterfaceC9125w mo18375c(C7480a c7480a, Metadata metadata, C8610b c8610b, AbstractC8630h[] abstractC8630hArr) {
        int i11 = this.f37979a;
        Object obj = this.f37981c;
        Object obj2 = this.f37980b;
        switch (i11) {
            case 0:
                return new C9132x0((C8668t1) obj2, (EnumC9131x) obj, abstractC8630hArr);
            default:
                C8610b c8610b2 = C8610b.f36304h;
                AbstractC12580pf.m22112i(c8610b, "callOptions cannot be null");
                AbstractC8630h abstractC8630hMo17720a = ((AbstractC8624f) obj2).mo17720a(new C8627g(c8610b, 0, false, false), metadata);
                AbstractC12580pf.m22117n("lb tracer already assigned", abstractC8630hArr[abstractC8630hArr.length - 1] == AbstractC9023h1.f37439o);
                abstractC8630hArr[abstractC8630hArr.length - 1] = abstractC8630hMo17720a;
                return ((InterfaceC8997d3) obj).mo18375c(c7480a, metadata, c8610b, abstractC8630hArr);
        }
    }

    @Override // p403qr.InterfaceC8625f0
    /* JADX INFO: renamed from: e */
    public final C8628g0 mo17721e() {
        switch (this.f37979a) {
            case 0:
                throw new UnsupportedOperationException("Not a real transport");
            default:
                return ((InterfaceC8997d3) this.f37981c).mo17721e();
        }
    }

    public C9138y0(AbstractC8624f abstractC8624f, InterfaceC8997d3 interfaceC8997d3) {
        this.f37980b = abstractC8624f;
        this.f37981c = interfaceC8997d3;
    }
}
