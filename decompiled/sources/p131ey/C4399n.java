package p131ey;

import kotlin.coroutines.Continuation;
import p081d2.C3773m2;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C4399n extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f21846e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C3773m2 f21847f;

    /* JADX INFO: renamed from: s */
    public int f21848s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4399n(C3773m2 c3773m2, Continuation continuation) {
        super(continuation);
        this.f21847f = c3773m2;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21846e = obj;
        this.f21848s |= Integer.MIN_VALUE;
        return this.f21847f.mo2071h(null, this);
    }
}
