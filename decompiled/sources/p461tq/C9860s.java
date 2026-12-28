package p461tq;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: tq.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C9860s extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f40434e;

    /* JADX INFO: renamed from: f */
    public int f40435f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C9862t f40436s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9860s(C9862t c9862t, Continuation continuation) {
        super(continuation);
        this.f40436s = c9862t;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f40434e = obj;
        this.f40435f |= Integer.MIN_VALUE;
        return this.f40436s.mo2071h(null, this);
    }
}
