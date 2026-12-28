package p233j4;

import kotlin.coroutines.Continuation;
import p131ey.C4379g0;
import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.o */
/* JADX INFO: loaded from: classes.dex */
public final class C6073o extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f27082e;

    /* JADX INFO: renamed from: f */
    public int f27083f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4379g0 f27084s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6073o(C4379g0 c4379g0, Continuation continuation) {
        super(continuation);
        this.f27084s = c4379g0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f27082e = obj;
        this.f27083f |= Integer.MIN_VALUE;
        return this.f27084s.mo2071h(null, this);
    }
}
