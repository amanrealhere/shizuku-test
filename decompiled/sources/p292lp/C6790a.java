package p292lp;

import mu.C7339v;
import p321nd.C7539a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: lp.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6790a extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f29541H;

    /* JADX INFO: renamed from: e */
    public C7339v f29542e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f29543f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C7539a f29544s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6790a(C7539a c7539a, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f29544s = c7539a;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f29543f = obj;
        this.f29541H |= Integer.MIN_VALUE;
        return this.f29544s.m16073b(null, 0, this);
    }
}
