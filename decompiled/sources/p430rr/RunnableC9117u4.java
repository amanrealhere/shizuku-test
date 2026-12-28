package p430rr;

import io.grpc.Metadata;
import p306m8.C7238b;
import p403qr.C8668t1;
import q00.C8473c;

/* JADX INFO: renamed from: rr.u4 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC9117u4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37761a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8473c f37762b;

    public /* synthetic */ RunnableC9117u4(C8473c c8473c, int i11) {
        this.f37761a = i11;
        this.f37762b = c8473c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f37761a) {
            case 0:
                C9038j2 c9038j2 = (C9038j2) this.f37762b.f35951b;
                c9038j2.f37528z = true;
                InterfaceC9137y interfaceC9137y = c9038j2.f37523u;
                C7238b c7238b = c9038j2.f37521s;
                interfaceC9137y.mo15556g((C8668t1) c7238b.f30697b, (EnumC9131x) c7238b.f30698c, (Metadata) c7238b.f30699d);
                break;
            default:
                C9038j2 c9038j3 = (C9038j2) this.f37762b.f35951b;
                if (!c9038j3.f37528z) {
                    c9038j3.f37523u.mo15554d();
                }
                break;
        }
    }
}
