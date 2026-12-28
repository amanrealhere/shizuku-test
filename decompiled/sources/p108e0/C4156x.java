package p108e0;

import su.AbstractC9529c;

/* JADX INFO: renamed from: e0.x */
/* JADX INFO: loaded from: classes.dex */
public final class C4156x extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f21223H;

    /* JADX INFO: renamed from: e */
    public AbstractC4097b0 f21224e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f21225f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ AbstractC4097b0 f21226s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4156x(AbstractC4097b0 abstractC4097b0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f21226s = abstractC4097b0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21225f = obj;
        this.f21223H |= Integer.MIN_VALUE;
        return AbstractC4097b0.m11534y0(this.f21226s, this);
    }
}
