package p593yq;

import su.AbstractC9529c;

/* JADX INFO: renamed from: yq.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C12824d extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f47423e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C12832l f47424f;

    /* JADX INFO: renamed from: s */
    public int f47425s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12824d(C12832l c12832l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f47424f = c12832l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f47423e = obj;
        this.f47425s |= Integer.MIN_VALUE;
        return this.f47424f.m22332u(this);
    }
}
