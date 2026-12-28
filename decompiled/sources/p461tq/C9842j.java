package p461tq;

import p233j4.InterfaceC6057g;
import su.AbstractC9529c;

/* JADX INFO: renamed from: tq.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C9842j extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f40369H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C9844k f40370L;

    /* JADX INFO: renamed from: M */
    public int f40371M;

    /* JADX INFO: renamed from: e */
    public C9844k f40372e;

    /* JADX INFO: renamed from: f */
    public InterfaceC6057g f40373f;

    /* JADX INFO: renamed from: s */
    public String f40374s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9842j(C9844k c9844k, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f40370L = c9844k;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f40369H = obj;
        this.f40371M |= Integer.MIN_VALUE;
        return this.f40370L.m19068c(null, null, this);
    }
}
