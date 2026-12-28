package p108e0;

import su.AbstractC9529c;

/* JADX INFO: renamed from: e0.z */
/* JADX INFO: loaded from: classes.dex */
public final class C4160z extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ AbstractC4097b0 f21237H;

    /* JADX INFO: renamed from: L */
    public int f21238L;

    /* JADX INFO: renamed from: e */
    public AbstractC4097b0 f21239e;

    /* JADX INFO: renamed from: f */
    public C4144r f21240f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f21241s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4160z(AbstractC4097b0 abstractC4097b0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f21237H = abstractC4097b0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21241s = obj;
        this.f21238L |= Integer.MIN_VALUE;
        return AbstractC4097b0.m11533A0(this.f21237H, null, this);
    }
}
