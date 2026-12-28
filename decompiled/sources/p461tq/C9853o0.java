package p461tq;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: tq.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9853o0 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f40404e;

    /* JADX INFO: renamed from: f */
    public int f40405f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C9855p0 f40406s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9853o0(C9855p0 c9855p0, Continuation continuation) {
        super(continuation);
        this.f40406s = c9855p0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f40404e = obj;
        this.f40405f |= Integer.MIN_VALUE;
        return this.f40406s.mo2071h(null, this);
    }
}
