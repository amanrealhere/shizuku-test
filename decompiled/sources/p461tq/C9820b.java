package p461tq;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: tq.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C9820b extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f40285e;

    /* JADX INFO: renamed from: f */
    public int f40286f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C9823c f40287s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9820b(C9823c c9823c, Continuation continuation) {
        super(continuation);
        this.f40287s = c9823c;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f40285e = obj;
        this.f40286f |= Integer.MIN_VALUE;
        return this.f40287s.mo2071h(null, this);
    }
}
