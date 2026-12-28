package p108e0;

import su.AbstractC9529c;

/* JADX INFO: renamed from: e0.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4124k0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f21106H;

    /* JADX INFO: renamed from: e */
    public C4127l0 f21107e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f21108f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4127l0 f21109s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4124k0(C4127l0 c4127l0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f21109s = c4127l0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21108f = obj;
        this.f21106H |= Integer.MIN_VALUE;
        return this.f21109s.m11558d(this);
    }
}
