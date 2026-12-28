package p233j4;

import my.C7414b;
import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.p */
/* JADX INFO: loaded from: classes.dex */
public final class C6075p extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f27092H;

    /* JADX INFO: renamed from: e */
    public C7414b f27093e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f27094f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C6093y f27095s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6075p(C6093y c6093y, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f27095s = c6093y;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f27094f = obj;
        this.f27092H |= Integer.MIN_VALUE;
        return C6093y.m13865b(this.f27095s, this);
    }
}
