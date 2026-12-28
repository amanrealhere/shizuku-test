package p079d0;

import su.AbstractC9529c;

/* JADX INFO: renamed from: d0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3637e extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C3643g f19609H;

    /* JADX INFO: renamed from: L */
    public int f19610L;

    /* JADX INFO: renamed from: e */
    public C3643g f19611e;

    /* JADX INFO: renamed from: f */
    public long f19612f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f19613s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3637e(C3643g c3643g, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19609H = c3643g;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19613s = obj;
        this.f19610L |= Integer.MIN_VALUE;
        return this.f19609H.mo10874e(0L, null, this);
    }
}
