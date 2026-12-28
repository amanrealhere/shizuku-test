package p131ey;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C4419u extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f21918H;

    /* JADX INFO: renamed from: e */
    public C4378g f21919e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f21920f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4378g f21921s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4419u(C4378g c4378g, Continuation continuation) {
        super(continuation);
        this.f21921s = c4378g;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21920f = obj;
        this.f21918H |= Integer.MIN_VALUE;
        return this.f21921s.mo2071h(null, this);
    }
}
