package p461tq;

import su.AbstractC9529c;

/* JADX INFO: renamed from: tq.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C9866v extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f40466H;

    /* JADX INFO: renamed from: e */
    public C9868w f40467e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f40468f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C9868w f40469s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9866v(C9868w c9868w, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f40469s = c9868w;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f40468f = obj;
        this.f40466H |= Integer.MIN_VALUE;
        return this.f40469s.m19080c(null, null, this);
    }
}
