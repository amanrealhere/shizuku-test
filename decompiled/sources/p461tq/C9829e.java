package p461tq;

import p302m4.C7154f;
import su.AbstractC9529c;

/* JADX INFO: renamed from: tq.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C9829e extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f40313H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C9844k f40314L;

    /* JADX INFO: renamed from: M */
    public int f40315M;

    /* JADX INFO: renamed from: e */
    public Object f40316e;

    /* JADX INFO: renamed from: f */
    public C7154f f40317f;

    /* JADX INFO: renamed from: s */
    public long f40318s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9829e(C9844k c9844k, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f40314L = c9844k;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f40313H = obj;
        this.f40315M |= Integer.MIN_VALUE;
        return this.f40314L.m19066a(null, null, 0L, this);
    }
}
