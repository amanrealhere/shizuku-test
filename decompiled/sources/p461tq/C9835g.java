package p461tq;

import kotlin.coroutines.Continuation;
import p131ey.C4379g0;
import su.AbstractC9529c;

/* JADX INFO: renamed from: tq.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C9835g extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f40340e;

    /* JADX INFO: renamed from: f */
    public int f40341f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4379g0 f40342s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9835g(C4379g0 c4379g0, Continuation continuation) {
        super(continuation);
        this.f40342s = c4379g0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f40340e = obj;
        this.f40341f |= Integer.MIN_VALUE;
        return this.f40342s.mo2071h(null, this);
    }
}
