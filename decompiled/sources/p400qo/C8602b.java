package p400qo;

import su.AbstractC9529c;

/* JADX INFO: renamed from: qo.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8602b extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f36277H;

    /* JADX INFO: renamed from: e */
    public C8603c f36278e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f36279f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C8603c f36280s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8602b(C8603c c8603c, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f36280s = c8603c;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f36279f = obj;
        this.f36277H |= Integer.MIN_VALUE;
        return this.f36280s.m17679a(null, this);
    }
}
