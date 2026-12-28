package ar;

import su.AbstractC9529c;

/* JADX INFO: renamed from: ar.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C0767k extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f3716H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f3717L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C0768l f3718M;

    /* JADX INFO: renamed from: Q */
    public int f3719Q;

    /* JADX INFO: renamed from: e */
    public C0768l f3720e;

    /* JADX INFO: renamed from: f */
    public boolean f3721f;

    /* JADX INFO: renamed from: s */
    public long f3722s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0767k(C0768l c0768l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f3718M = c0768l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3717L = obj;
        this.f3719Q |= Integer.MIN_VALUE;
        return this.f3718M.m2288a(null, this);
    }
}
