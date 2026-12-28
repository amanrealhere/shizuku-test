package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C7609m extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f31874H;

    /* JADX INFO: renamed from: e */
    public C7629w f31875e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f31876f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C7629w f31877s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7609m(C7629w c7629w, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31877s = c7629w;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31876f = obj;
        this.f31874H |= Integer.MIN_VALUE;
        return this.f31877s.m16158n(this);
    }
}
