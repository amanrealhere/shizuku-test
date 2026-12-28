package p131ey;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4375f extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f21788e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4378g f21789f;

    /* JADX INFO: renamed from: s */
    public int f21790s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4375f(C4378g c4378g, Continuation continuation) {
        super(continuation);
        this.f21789f = c4378g;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21788e = obj;
        this.f21790s |= Integer.MIN_VALUE;
        return this.f21789f.mo2071h(null, this);
    }
}
