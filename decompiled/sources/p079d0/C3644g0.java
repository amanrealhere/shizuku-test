package p079d0;

import su.AbstractC9529c;

/* JADX INFO: renamed from: d0.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3644g0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f19644H;

    /* JADX INFO: renamed from: e */
    public C3650i0 f19645e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f19646f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C3650i0 f19647s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3644g0(C3650i0 c3650i0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19647s = c3650i0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19646f = obj;
        this.f19644H |= Integer.MIN_VALUE;
        return C3650i0.m10885w0(this.f19647s, this);
    }
}
