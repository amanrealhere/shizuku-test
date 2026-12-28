package p131ey;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C4429z extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C4361a0 f21944H;

    /* JADX INFO: renamed from: L */
    public int f21945L;

    /* JADX INFO: renamed from: e */
    public C4361a0 f21946e;

    /* JADX INFO: renamed from: f */
    public Object f21947f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f21948s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4429z(C4361a0 c4361a0, Continuation continuation) {
        super(continuation);
        this.f21944H = c4361a0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21948s = obj;
        this.f21945L |= Integer.MIN_VALUE;
        return this.f21944H.mo2071h(null, this);
    }
}
