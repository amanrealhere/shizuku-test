package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C7625u extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public long f31963H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f31964L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C7629w f31965M;

    /* JADX INFO: renamed from: Q */
    public int f31966Q;

    /* JADX INFO: renamed from: e */
    public C7629w f31967e;

    /* JADX INFO: renamed from: f */
    public Object f31968f;

    /* JADX INFO: renamed from: s */
    public Object f31969s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7625u(C7629w c7629w, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31965M = c7629w;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31964L = obj;
        this.f31966Q |= Integer.MIN_VALUE;
        return this.f31965M.m16157m(this);
    }
}
