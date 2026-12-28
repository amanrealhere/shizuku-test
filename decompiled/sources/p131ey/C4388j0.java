package p131ey;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C6415t;
import p160fy.C4910a;

/* JADX INFO: renamed from: ey.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4388j0 implements InterfaceC4390k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21811a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6415t f21812b;

    public /* synthetic */ C4388j0(C6415t c6415t, int i11) {
        this.f21811a = i11;
        this.f21812b = c6415t;
    }

    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    public final Object mo2071h(Object obj, Continuation continuation) {
        switch (this.f21811a) {
            case 0:
                this.f21812b.f28155a = obj;
                throw new C4910a(this);
            default:
                this.f21812b.f28155a = obj;
                throw new C4910a(this);
        }
    }
}
