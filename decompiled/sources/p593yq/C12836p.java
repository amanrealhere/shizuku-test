package p593yq;

import su.AbstractC9529c;

/* JADX INFO: renamed from: yq.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C12836p extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f47497e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C12846z f47498f;

    /* JADX INFO: renamed from: s */
    public int f47499s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12836p(C12846z c12846z, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f47498f = c12846z;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f47497e = obj;
        this.f47499s |= Integer.MIN_VALUE;
        return this.f47498f.m22340f(this);
    }
}
