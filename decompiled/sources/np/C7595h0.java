package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7595h0 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f31797e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C7612n0 f31798f;

    /* JADX INFO: renamed from: s */
    public int f31799s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7595h0(C7612n0 c7612n0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31798f = c7612n0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31797e = obj;
        this.f31799s |= Integer.MIN_VALUE;
        return this.f31798f.m16141f(this);
    }
}
