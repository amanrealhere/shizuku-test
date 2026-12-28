package np;

import my.C7414b;
import p035bp.C1189f;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.m0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7610m0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f31878H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C7612n0 f31879L;

    /* JADX INFO: renamed from: M */
    public int f31880M;

    /* JADX INFO: renamed from: e */
    public Object f31881e;

    /* JADX INFO: renamed from: f */
    public C1189f f31882f;

    /* JADX INFO: renamed from: s */
    public C7414b f31883s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7610m0(C7612n0 c7612n0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31879L = c7612n0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31878H = obj;
        this.f31880M |= Integer.MIN_VALUE;
        return this.f31879L.m16136a(null, this);
    }
}
