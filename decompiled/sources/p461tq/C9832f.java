package p461tq;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: tq.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C9832f extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f40331e;

    /* JADX INFO: renamed from: f */
    public int f40332f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C9823c f40333s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9832f(C9823c c9823c, Continuation continuation) {
        super(continuation);
        this.f40333s = c9823c;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f40331e = obj;
        this.f40332f |= Integer.MIN_VALUE;
        return this.f40333s.mo2071h(null, this);
    }
}
