package p131ey;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C6415t;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.u0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4420u0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C4361a0 f21922H;

    /* JADX INFO: renamed from: L */
    public int f21923L;

    /* JADX INFO: renamed from: e */
    public C4361a0 f21924e;

    /* JADX INFO: renamed from: f */
    public C6415t f21925f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f21926s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4420u0(C4361a0 c4361a0, Continuation continuation) {
        super(continuation);
        this.f21922H = c4361a0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21926s = obj;
        this.f21923L |= Integer.MIN_VALUE;
        return this.f21922H.mo2071h(null, this);
    }
}
