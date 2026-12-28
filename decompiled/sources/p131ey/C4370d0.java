package p131ey;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4370d0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C4373e0 f21768H;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f21769e;

    /* JADX INFO: renamed from: f */
    public int f21770f;

    /* JADX INFO: renamed from: s */
    public InterfaceC4390k f21771s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4370d0(C4373e0 c4373e0, Continuation continuation) {
        super(continuation);
        this.f21768H = c4373e0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21769e = obj;
        this.f21770f |= Integer.MIN_VALUE;
        return this.f21768H.mo2071h(null, this);
    }
}
