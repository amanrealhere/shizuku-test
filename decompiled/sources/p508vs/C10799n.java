package p508vs;

import su.AbstractC9529c;

/* JADX INFO: renamed from: vs.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C10799n extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f43093H;

    /* JADX INFO: renamed from: e */
    public C10800o f43094e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f43095f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C10800o f43096s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10799n(C10800o c10800o, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f43096s = c10800o;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f43095f = obj;
        this.f43093H |= Integer.MIN_VALUE;
        return this.f43096s.m20139x(null, this);
    }
}
