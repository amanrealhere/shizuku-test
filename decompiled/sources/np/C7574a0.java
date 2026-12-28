package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7574a0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f31676H;

    /* JADX INFO: renamed from: e */
    public C7586e0 f31677e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f31678f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C7586e0 f31679s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7574a0(C7586e0 c7586e0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31679s = c7586e0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31678f = obj;
        this.f31676H |= Integer.MIN_VALUE;
        return this.f31679s.m16114j(this);
    }
}
