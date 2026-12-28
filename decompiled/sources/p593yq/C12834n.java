package p593yq;

import su.AbstractC9529c;

/* JADX INFO: renamed from: yq.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C12834n extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f47491e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C12846z f47492f;

    /* JADX INFO: renamed from: s */
    public int f47493s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12834n(C12846z c12846z, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f47492f = c12846z;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f47491e = obj;
        this.f47493s |= Integer.MIN_VALUE;
        return this.f47492f.m22336b(this);
    }
}
