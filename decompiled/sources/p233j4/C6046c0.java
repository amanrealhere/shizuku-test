package p233j4;

import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6046c0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C6052e0 f26998H;

    /* JADX INFO: renamed from: L */
    public int f26999L;

    /* JADX INFO: renamed from: e */
    public boolean f27000e;

    /* JADX INFO: renamed from: f */
    public C6040a0 f27001f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f27002s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6046c0(C6052e0 c6052e0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26998H = c6052e0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f27002s = obj;
        this.f26999L |= Integer.MIN_VALUE;
        return this.f26998H.m13857a(null, this);
    }
}
