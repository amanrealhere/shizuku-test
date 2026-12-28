package p233j4;

import my.C7414b;
import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6096z0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C6044b1 f27175H;

    /* JADX INFO: renamed from: L */
    public int f27176L;

    /* JADX INFO: renamed from: e */
    public Object f27177e;

    /* JADX INFO: renamed from: f */
    public C7414b f27178f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f27179s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6096z0(C6044b1 c6044b1, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f27175H = c6044b1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f27179s = obj;
        this.f27176L |= Integer.MIN_VALUE;
        return this.f27175H.mo13853c(null, this);
    }
}
