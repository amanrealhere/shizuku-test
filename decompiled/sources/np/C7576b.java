package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C7576b extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Object f31683H;

    /* JADX INFO: renamed from: L */
    public int f31684L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f31685M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C7582d f31686Q;

    /* JADX INFO: renamed from: X */
    public int f31687X;

    /* JADX INFO: renamed from: e */
    public Object f31688e;

    /* JADX INFO: renamed from: f */
    public String f31689f;

    /* JADX INFO: renamed from: s */
    public Object f31690s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7576b(C7582d c7582d, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31686Q = c7582d;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31685M = obj;
        this.f31687X |= Integer.MIN_VALUE;
        return this.f31686Q.m16103b(null, this);
    }
}
