package p461tq;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: tq.w0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9869w0 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f40476e;

    /* JADX INFO: renamed from: f */
    public int f40477f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C9855p0 f40478s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9869w0(C9855p0 c9855p0, Continuation continuation) {
        super(continuation);
        this.f40478s = c9855p0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f40476e = obj;
        this.f40477f |= Integer.MIN_VALUE;
        return this.f40478s.mo2071h(null, this);
    }
}
