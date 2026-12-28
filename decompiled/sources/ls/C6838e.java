package ls;

import su.AbstractC9529c;

/* JADX INFO: renamed from: ls.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C6838e extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f29778e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C6842i f29779f;

    /* JADX INFO: renamed from: s */
    public int f29780s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6838e(C6842i c6842i, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f29779f = c6842i;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f29778e = obj;
        this.f29780s |= Integer.MIN_VALUE;
        return this.f29779f.m15017a(null, this);
    }
}
