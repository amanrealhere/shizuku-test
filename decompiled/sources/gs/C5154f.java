package gs;

import p355os.C7983g0;
import su.AbstractC9529c;

/* JADX INFO: renamed from: gs.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5154f extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f24129H;

    /* JADX INFO: renamed from: e */
    public C7983g0 f24130e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f24131f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C5155g f24132s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5154f(C5155g c5155g, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f24132s = c5155g;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f24131f = obj;
        this.f24129H |= Integer.MIN_VALUE;
        return this.f24132s.m12617b(null, null, null, null, null, this);
    }
}
