package p461tq;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: tq.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9851n0 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f40397e;

    /* JADX INFO: renamed from: f */
    public int f40398f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C9823c f40399s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9851n0(C9823c c9823c, Continuation continuation) {
        super(continuation);
        this.f40399s = c9823c;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f40397e = obj;
        this.f40398f |= Integer.MIN_VALUE;
        return this.f40399s.mo2071h(null, this);
    }
}
