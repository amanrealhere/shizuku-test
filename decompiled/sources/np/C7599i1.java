package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.i1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7599i1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public boolean f31814H;

    /* JADX INFO: renamed from: L */
    public boolean f31815L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f31816M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C7608l1 f31817Q;

    /* JADX INFO: renamed from: X */
    public int f31818X;

    /* JADX INFO: renamed from: e */
    public Object f31819e;

    /* JADX INFO: renamed from: f */
    public Object f31820f;

    /* JADX INFO: renamed from: s */
    public Object f31821s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7599i1(C7608l1 c7608l1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31817Q = c7608l1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31816M = obj;
        this.f31818X |= Integer.MIN_VALUE;
        return this.f31817Q.m16124h(null, null, false, false, this);
    }
}
