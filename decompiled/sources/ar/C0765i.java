package ar;

import su.AbstractC9529c;

/* JADX INFO: renamed from: ar.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C0765i extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C0768l f3705H;

    /* JADX INFO: renamed from: L */
    public int f3706L;

    /* JADX INFO: renamed from: e */
    public C0768l f3707e;

    /* JADX INFO: renamed from: f */
    public long f3708f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f3709s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0765i(C0768l c0768l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f3705H = c0768l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3709s = obj;
        this.f3706L |= Integer.MIN_VALUE;
        return this.f3705H.m2293f(this);
    }
}
