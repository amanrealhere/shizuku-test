package p160fy;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: fy.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C4924n extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f23390e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4925o f23391f;

    /* JADX INFO: renamed from: s */
    public int f23392s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4924n(C4925o c4925o, Continuation continuation) {
        super(continuation);
        this.f23391f = c4925o;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f23390e = obj;
        this.f23392s |= Integer.MIN_VALUE;
        return this.f23391f.mo2071h(null, this);
    }
}
