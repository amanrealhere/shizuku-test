package aq;

import su.AbstractC9529c;

/* JADX INFO: renamed from: aq.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C0739i extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C0745o f3554H;

    /* JADX INFO: renamed from: L */
    public int f3555L;

    /* JADX INFO: renamed from: e */
    public C0745o f3556e;

    /* JADX INFO: renamed from: f */
    public Object f3557f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f3558s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0739i(C0745o c0745o, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f3554H = c0745o;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3558s = obj;
        this.f3555L |= Integer.MIN_VALUE;
        return this.f3554H.m2271c(null, null, null, null, null, this);
    }
}
