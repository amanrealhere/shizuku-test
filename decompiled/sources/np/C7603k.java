package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C7603k extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f31839H;

    /* JADX INFO: renamed from: e */
    public C7629w f31840e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f31841f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C7629w f31842s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7603k(C7629w c7629w, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31842s = c7629w;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31841f = obj;
        this.f31839H |= Integer.MIN_VALUE;
        return this.f31842s.m16160p(this);
    }
}
