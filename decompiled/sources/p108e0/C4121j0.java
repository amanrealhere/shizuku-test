package p108e0;

import su.AbstractC9529c;

/* JADX INFO: renamed from: e0.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4121j0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f21092H;

    /* JADX INFO: renamed from: e */
    public C4127l0 f21093e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f21094f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4127l0 f21095s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4121j0(C4127l0 c4127l0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f21095s = c4127l0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f21094f = obj;
        this.f21092H |= Integer.MIN_VALUE;
        return this.f21095s.m11557a(this);
    }
}
