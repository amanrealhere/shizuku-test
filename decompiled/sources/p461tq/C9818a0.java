package p461tq;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: tq.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9818a0 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f40279e;

    /* JADX INFO: renamed from: f */
    public int f40280f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C9862t f40281s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9818a0(C9862t c9862t, Continuation continuation) {
        super(continuation);
        this.f40281s = c9862t;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f40279e = obj;
        this.f40280f |= Integer.MIN_VALUE;
        return this.f40281s.mo2071h(null, this);
    }
}
