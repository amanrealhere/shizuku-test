package ws;

import su.AbstractC9529c;

/* JADX INFO: renamed from: ws.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11466b0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f44402H;

    /* JADX INFO: renamed from: e */
    public C11478h0 f44403e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f44404f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C11478h0 f44405s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11466b0(C11478h0 c11478h0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f44405s = c11478h0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f44404f = obj;
        this.f44402H |= Integer.MIN_VALUE;
        return this.f44405s.m20710g(this);
    }
}
