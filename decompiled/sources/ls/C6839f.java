package ls;

import su.AbstractC9529c;

/* JADX INFO: renamed from: ls.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C6839f extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C6842i f29781H;

    /* JADX INFO: renamed from: L */
    public int f29782L;

    /* JADX INFO: renamed from: e */
    public Object f29783e;

    /* JADX INFO: renamed from: f */
    public Object f29784f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f29785s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6839f(C6842i c6842i, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f29781H = c6842i;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f29785s = obj;
        this.f29782L |= Integer.MIN_VALUE;
        return this.f29781H.m15018b(null, this);
    }
}
