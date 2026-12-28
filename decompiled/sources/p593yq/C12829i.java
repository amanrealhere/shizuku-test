package p593yq;

import su.AbstractC9529c;

/* JADX INFO: renamed from: yq.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C12829i extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f47436H;

    /* JADX INFO: renamed from: e */
    public long f47437e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f47438f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C12832l f47439s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12829i(C12832l c12832l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f47439s = c12832l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f47438f = obj;
        this.f47436H |= Integer.MIN_VALUE;
        return this.f47439s.m22333v(this);
    }
}
