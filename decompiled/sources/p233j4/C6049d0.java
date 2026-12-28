package p233j4;

import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6049d0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f27006H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C6052e0 f27007L;

    /* JADX INFO: renamed from: M */
    public int f27008M;

    /* JADX INFO: renamed from: e */
    public Object f27009e;

    /* JADX INFO: renamed from: f */
    public Object f27010f;

    /* JADX INFO: renamed from: s */
    public C6058g0 f27011s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6049d0(C6052e0 c6052e0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f27007L = c6052e0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f27006H = obj;
        this.f27008M |= Integer.MIN_VALUE;
        return this.f27007L.m13858b(null, this);
    }
}
