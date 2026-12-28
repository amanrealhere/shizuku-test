package ar;

import su.AbstractC9529c;

/* JADX INFO: renamed from: ar.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C0764h extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f3701H;

    /* JADX INFO: renamed from: e */
    public C0768l f3702e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f3703f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0768l f3704s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0764h(C0768l c0768l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f3704s = c0768l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3703f = obj;
        this.f3701H |= Integer.MIN_VALUE;
        return this.f3704s.m2292e(this);
    }
}
