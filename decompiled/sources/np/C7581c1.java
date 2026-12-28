package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.c1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7581c1 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f31716e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C7608l1 f31717f;

    /* JADX INFO: renamed from: s */
    public int f31718s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7581c1(C7608l1 c7608l1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31717f = c7608l1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31716e = obj;
        this.f31718s |= Integer.MIN_VALUE;
        return this.f31717f.m16121e(null, null, this);
    }
}
