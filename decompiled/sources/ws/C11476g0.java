package ws;

import su.AbstractC9529c;

/* JADX INFO: renamed from: ws.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11476g0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f44442H;

    /* JADX INFO: renamed from: e */
    public C11492o0 f44443e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f44444f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C11478h0 f44445s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11476g0(C11478h0 c11478h0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f44445s = c11478h0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f44444f = obj;
        this.f44442H |= Integer.MIN_VALUE;
        return this.f44445s.m20714k(null, null, this);
    }
}
