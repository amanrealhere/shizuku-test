package np;

import su.AbstractC9529c;

/* JADX INFO: renamed from: np.v0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7628v0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C7608l1 f31979H;

    /* JADX INFO: renamed from: L */
    public int f31980L;

    /* JADX INFO: renamed from: e */
    public Object f31981e;

    /* JADX INFO: renamed from: f */
    public boolean f31982f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f31983s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7628v0(C7608l1 c7608l1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31979H = c7608l1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31983s = obj;
        this.f31980L |= Integer.MIN_VALUE;
        return this.f31979H.m16119c(null, null, false, this);
    }
}
