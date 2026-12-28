package p363p0;

import su.AbstractC9529c;

/* JADX INFO: renamed from: p0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C8081g extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f34167H;

    /* JADX INFO: renamed from: e */
    public C8084j f34168e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f34169f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C8084j f34170s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8081g(C8084j c8084j, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f34170s = c8084j;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f34169f = obj;
        this.f34167H |= Integer.MIN_VALUE;
        return this.f34170s.m17169a(this);
    }
}
