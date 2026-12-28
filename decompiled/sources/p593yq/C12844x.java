package p593yq;

import su.AbstractC9529c;

/* JADX INFO: renamed from: yq.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C12844x extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f47530H;

    /* JADX INFO: renamed from: e */
    public C12846z f47531e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f47532f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C12846z f47533s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12844x(C12846z c12846z, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f47533s = c12846z;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f47532f = obj;
        this.f47530H |= Integer.MIN_VALUE;
        return this.f47533s.m22347n(this);
    }
}
