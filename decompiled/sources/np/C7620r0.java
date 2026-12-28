package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.r0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7620r0 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f31939e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C7608l1 f31940f;

    /* JADX INFO: renamed from: s */
    public int f31941s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7620r0(C7608l1 c7608l1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31940f = c7608l1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31939e = obj;
        this.f31941s |= Integer.MIN_VALUE;
        return this.f31940f.m16120d(null, this);
    }
}
