package p593yq;

import su.AbstractC9529c;

/* JADX INFO: renamed from: yq.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C12842v extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f47523e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C12846z f47524f;

    /* JADX INFO: renamed from: s */
    public int f47525s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12842v(C12846z c12846z, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f47524f = c12846z;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f47523e = obj;
        this.f47525s |= Integer.MIN_VALUE;
        return this.f47524f.m22344k(this);
    }
}
