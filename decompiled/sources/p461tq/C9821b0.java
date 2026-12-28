package p461tq;

import su.AbstractC9529c;

/* JADX INFO: renamed from: tq.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9821b0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f40288H;

    /* JADX INFO: renamed from: e */
    public C9833f0 f40289e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f40290f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C9833f0 f40291s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9821b0(C9833f0 c9833f0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f40291s = c9833f0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f40290f = obj;
        this.f40288H |= Integer.MIN_VALUE;
        return this.f40291s.m19054a(null, null, this);
    }
}
