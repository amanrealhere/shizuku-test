package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7573a extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f31672H;

    /* JADX INFO: renamed from: e */
    public String f31673e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f31674f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C7582d f31675s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7573a(C7582d c7582d, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31675s = c7582d;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31674f = obj;
        this.f31672H |= Integer.MIN_VALUE;
        return this.f31675s.m16104c(null, this);
    }
}
