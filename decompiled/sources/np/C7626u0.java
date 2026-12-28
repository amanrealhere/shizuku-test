package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.u0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7626u0 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f31970e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C7608l1 f31971f;

    /* JADX INFO: renamed from: s */
    public int f31972s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7626u0(C7608l1 c7608l1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31971f = c7608l1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31970e = obj;
        this.f31972s |= Integer.MIN_VALUE;
        return this.f31971f.m16130o(this);
    }
}
