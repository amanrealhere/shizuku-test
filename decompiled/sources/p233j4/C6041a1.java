package p233j4;

import my.C7414b;
import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.a1 */
/* JADX INFO: loaded from: classes.dex */
public final class C6041a1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C6044b1 f26985H;

    /* JADX INFO: renamed from: L */
    public int f26986L;

    /* JADX INFO: renamed from: e */
    public C7414b f26987e;

    /* JADX INFO: renamed from: f */
    public boolean f26988f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f26989s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6041a1(C6044b1 c6044b1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26985H = c6044b1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26989s = obj;
        this.f26986L |= Integer.MIN_VALUE;
        return this.f26985H.mo13852b(null, this);
    }
}
