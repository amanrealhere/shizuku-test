package np;

import p035bp.C1189f;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7592g0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f31782H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C7612n0 f31783L;

    /* JADX INFO: renamed from: M */
    public int f31784M;

    /* JADX INFO: renamed from: e */
    public C1189f f31785e;

    /* JADX INFO: renamed from: f */
    public C7612n0 f31786f;

    /* JADX INFO: renamed from: s */
    public int f31787s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7592g0(C7612n0 c7612n0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f31783L = c7612n0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f31782H = obj;
        this.f31784M |= Integer.MIN_VALUE;
        return this.f31783L.m16144i(this);
    }
}
