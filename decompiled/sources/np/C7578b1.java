package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.b1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7578b1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f31697H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C7608l1 f31698L;

    /* JADX INFO: renamed from: M */
    public int f31699M;

    /* JADX INFO: renamed from: e */
    public Object f31700e;

    /* JADX INFO: renamed from: f */
    public Object f31701f;

    /* JADX INFO: renamed from: s */
    public Object f31702s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7578b1(C7608l1 c7608l1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31698L = c7608l1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31697H = obj;
        this.f31699M |= Integer.MIN_VALUE;
        return this.f31698L.m16131p(this);
    }
}
