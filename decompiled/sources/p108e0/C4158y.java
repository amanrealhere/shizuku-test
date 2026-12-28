package p108e0;

import p134f0.C4455b;
import su.AbstractC9529c;

/* JADX INFO: renamed from: e0.y */
/* JADX INFO: loaded from: classes.dex */
public final class C4158y extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f21227H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ AbstractC4097b0 f21228L;

    /* JADX INFO: renamed from: M */
    public int f21229M;

    /* JADX INFO: renamed from: e */
    public AbstractC4097b0 f21230e;

    /* JADX INFO: renamed from: f */
    public C4141q f21231f;

    /* JADX INFO: renamed from: s */
    public C4455b f21232s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4158y(AbstractC4097b0 abstractC4097b0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f21228L = abstractC4097b0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21227H = obj;
        this.f21229M |= Integer.MIN_VALUE;
        return AbstractC4097b0.m11535z0(this.f21228L, null, this);
    }
}
