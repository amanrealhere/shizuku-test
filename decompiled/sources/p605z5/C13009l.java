package p605z5;

import su.AbstractC9529c;

/* JADX INFO: renamed from: z5.l */
/* JADX INFO: loaded from: classes.dex */
public final class C13009l extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f48097H;

    /* JADX INFO: renamed from: e */
    public int f48098e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f48099f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C13012o f48100s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13009l(C13012o c13012o, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f48100s = c13012o;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f48099f = obj;
        this.f48097H |= Integer.MIN_VALUE;
        return this.f48100s.m22524e(null, null, this);
    }
}
