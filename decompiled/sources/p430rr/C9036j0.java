package p430rr;

import io.grpc.Metadata;
import p403qr.AbstractC8618d;
import p403qr.C8668t1;

/* JADX INFO: renamed from: rr.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9036j0 extends AbstractRunnableC9008f0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f37488c = 1;

    /* JADX INFO: renamed from: d */
    public final AbstractC8618d f37489d;

    /* JADX INFO: renamed from: e */
    public final C8668t1 f37490e;

    public C9036j0(C9087q2 c9087q2, AbstractC8618d abstractC8618d, C8668t1 c8668t1) {
        super(0, c9087q2.f37676m);
        this.f37489d = abstractC8618d;
        this.f37490e = c8668t1;
    }

    @Override // p430rr.AbstractRunnableC9008f0
    /* JADX INFO: renamed from: b */
    public final void mo18309b() {
        switch (this.f37488c) {
            case 0:
                this.f37489d.mo12320y(this.f37490e, new Metadata());
                break;
            default:
                this.f37489d.mo12320y(this.f37490e, new Metadata());
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9036j0(C9045k2 c9045k2, AbstractC8618d abstractC8618d, C8668t1 c8668t1) {
        super(0, c9045k2.f37556n);
        this.f37489d = abstractC8618d;
        this.f37490e = c8668t1;
    }
}
