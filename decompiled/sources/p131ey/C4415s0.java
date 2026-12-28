package p131ey;

import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ey.s0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4415s0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Object f21903H;

    /* JADX INFO: renamed from: L */
    public InterfaceC4390k f21904L;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f21905e;

    /* JADX INFO: renamed from: f */
    public int f21906f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4373e0 f21907s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4415s0(C4373e0 c4373e0, Continuation continuation) {
        super(continuation);
        this.f21907s = c4373e0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21905e = obj;
        this.f21906f |= Integer.MIN_VALUE;
        return this.f21907s.mo2071h(null, this);
    }
}
