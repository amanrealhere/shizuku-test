package p131ey;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4403o0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C4394l0 f21862H;

    /* JADX INFO: renamed from: L */
    public Object f21863L;

    /* JADX INFO: renamed from: e */
    public C4394l0 f21864e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f21865f;

    /* JADX INFO: renamed from: s */
    public int f21866s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4403o0(C4394l0 c4394l0, Continuation continuation) {
        super(continuation);
        this.f21862H = c4394l0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21865f = obj;
        this.f21866s |= Integer.MIN_VALUE;
        return this.f21862H.mo2071h(null, this);
    }
}
