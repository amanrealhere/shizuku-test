package p233j4;

import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6072n0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f27076H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C6076p0 f27077L;

    /* JADX INFO: renamed from: M */
    public int f27078M;

    /* JADX INFO: renamed from: e */
    public Object f27079e;

    /* JADX INFO: renamed from: f */
    public Object f27080f;

    /* JADX INFO: renamed from: s */
    public AutoCloseable f27081s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6072n0(C6076p0 c6076p0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f27077L = c6076p0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f27076H = obj;
        this.f27078M |= Integer.MIN_VALUE;
        return this.f27077L.mo13853c(null, this);
    }
}
