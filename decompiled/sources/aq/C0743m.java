package aq;

import su.AbstractC9529c;

/* JADX INFO: renamed from: aq.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C0743m extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C0745o f3575H;

    /* JADX INFO: renamed from: L */
    public int f3576L;

    /* JADX INFO: renamed from: e */
    public C0745o f3577e;

    /* JADX INFO: renamed from: f */
    public String f3578f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f3579s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0743m(C0745o c0745o, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f3575H = c0745o;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3579s = obj;
        this.f3576L |= Integer.MIN_VALUE;
        return this.f3575H.m2287u(this);
    }
}
