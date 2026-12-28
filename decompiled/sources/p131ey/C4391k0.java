package p131ey;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4391k0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C4394l0 f21814H;

    /* JADX INFO: renamed from: L */
    public Object f21815L;

    /* JADX INFO: renamed from: e */
    public C4394l0 f21816e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f21817f;

    /* JADX INFO: renamed from: s */
    public int f21818s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4391k0(C4394l0 c4394l0, Continuation continuation) {
        super(continuation);
        this.f21814H = c4394l0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21817f = obj;
        this.f21818s |= Integer.MIN_VALUE;
        return this.f21814H.mo2071h(null, this);
    }
}
