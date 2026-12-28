package ar;

import su.AbstractC9529c;

/* JADX INFO: renamed from: ar.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C0762f extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f3691H;

    /* JADX INFO: renamed from: e */
    public C0768l f3692e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f3693f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0768l f3694s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0762f(C0768l c0768l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f3694s = c0768l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3693f = obj;
        this.f3691H |= Integer.MIN_VALUE;
        return this.f3694s.m2290c(this);
    }
}
