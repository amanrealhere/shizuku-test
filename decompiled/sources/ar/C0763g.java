package ar;

import su.AbstractC9529c;

/* JADX INFO: renamed from: ar.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C0763g extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f3695H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C0768l f3696L;

    /* JADX INFO: renamed from: M */
    public int f3697M;

    /* JADX INFO: renamed from: e */
    public C0768l f3698e;

    /* JADX INFO: renamed from: f */
    public boolean f3699f;

    /* JADX INFO: renamed from: s */
    public long f3700s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0763g(C0768l c0768l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f3696L = c0768l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3695H = obj;
        this.f3697M |= Integer.MIN_VALUE;
        return this.f3696L.m2291d(this);
    }
}
