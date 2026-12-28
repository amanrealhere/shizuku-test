package p131ey;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C4408q extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Object f21882H;

    /* JADX INFO: renamed from: L */
    public InterfaceC4390k f21883L;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f21884e;

    /* JADX INFO: renamed from: f */
    public int f21885f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4411r f21886s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4408q(C4411r c4411r, Continuation continuation) {
        super(continuation);
        this.f21886s = c4411r;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21884e = obj;
        this.f21885f |= Integer.MIN_VALUE;
        return this.f21886s.mo2086c(null, this);
    }
}
