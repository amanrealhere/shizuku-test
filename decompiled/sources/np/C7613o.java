package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C7613o extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f31904H;

    /* JADX INFO: renamed from: e */
    public C7629w f31905e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f31906f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C7629w f31907s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7613o(C7629w c7629w, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31907s = c7629w;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31906f = obj;
        this.f31904H |= Integer.MIN_VALUE;
        return this.f31907s.m16156l(this);
    }
}
