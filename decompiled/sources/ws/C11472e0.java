package ws;

import su.AbstractC9529c;

/* JADX INFO: renamed from: ws.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11472e0 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f44430e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C11478h0 f44431f;

    /* JADX INFO: renamed from: s */
    public int f44432s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11472e0(C11478h0 c11478h0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f44431f = c11478h0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f44430e = obj;
        this.f44432s |= Integer.MIN_VALUE;
        return this.f44431f.m20713j(this);
    }
}
