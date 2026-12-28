package p131ey;

import bt.C1200d;
import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C4425x extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f21936e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1200d f21937f;

    /* JADX INFO: renamed from: s */
    public int f21938s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4425x(C1200d c1200d, Continuation continuation) {
        super(continuation);
        this.f21937f = c1200d;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21936e = obj;
        this.f21938s |= Integer.MIN_VALUE;
        return this.f21937f.mo2071h(null, this);
    }
}
