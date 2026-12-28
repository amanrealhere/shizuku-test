package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.d1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7584d1 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f31738e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C7608l1 f31739f;

    /* JADX INFO: renamed from: s */
    public int f31740s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7584d1(C7608l1 c7608l1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31739f = c7608l1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31738e = obj;
        this.f31740s |= Integer.MIN_VALUE;
        return this.f31739f.m16118b(null, null, null, this);
    }
}
