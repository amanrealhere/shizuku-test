package p605z5;

import su.AbstractC9529c;

/* JADX INFO: renamed from: z5.z */
/* JADX INFO: loaded from: classes.dex */
public final class C13023z extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f48151H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C12998b0 f48152L;

    /* JADX INFO: renamed from: M */
    public int f48153M;

    /* JADX INFO: renamed from: e */
    public Object f48154e;

    /* JADX INFO: renamed from: f */
    public Throwable f48155f;

    /* JADX INFO: renamed from: s */
    public int f48156s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13023z(C12998b0 c12998b0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f48152L = c12998b0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f48151H = obj;
        this.f48153M |= Integer.MIN_VALUE;
        return this.f48152L.m22522g(null, null, this);
    }
}
