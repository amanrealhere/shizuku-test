package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7604k0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f31843H;

    /* JADX INFO: renamed from: e */
    public C7612n0 f31844e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f31845f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C7612n0 f31846s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7604k0(C7612n0 c7612n0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31846s = c7612n0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31845f = obj;
        this.f31843H |= Integer.MIN_VALUE;
        return this.f31846s.m16139d(null, null, null, null, false, null, null, this);
    }
}
