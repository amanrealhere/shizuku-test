package p356ot;

import su.AbstractC9529c;

/* JADX INFO: renamed from: ot.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C8024u extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f33964H;

    /* JADX INFO: renamed from: e */
    public C8027x f33965e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f33966f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C8027x f33967s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8024u(C8027x c8027x, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f33967s = c8027x;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f33966f = obj;
        this.f33964H |= Integer.MIN_VALUE;
        return this.f33967s.m17064b(this);
    }
}
