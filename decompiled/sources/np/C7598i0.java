package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.i0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7598i0 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f31811e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C7612n0 f31812f;

    /* JADX INFO: renamed from: s */
    public int f31813s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7598i0(C7612n0 c7612n0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31812f = c7612n0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31811e = obj;
        this.f31813s |= Integer.MIN_VALUE;
        return this.f31812f.m16138c(null, null, null, this);
    }
}
