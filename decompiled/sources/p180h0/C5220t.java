package p180h0;

import p079d0.EnumC3670s0;
import su.AbstractC9529c;
import su.AbstractC9534h;

/* JADX INFO: renamed from: h0.t */
/* JADX INFO: loaded from: classes.dex */
public final class C5220t extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f24378H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C5222v f24379L;

    /* JADX INFO: renamed from: M */
    public int f24380M;

    /* JADX INFO: renamed from: e */
    public C5222v f24381e;

    /* JADX INFO: renamed from: f */
    public EnumC3670s0 f24382f;

    /* JADX INFO: renamed from: s */
    public AbstractC9534h f24383s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5220t(C5222v c5222v, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f24379L = c5222v;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f24378H = obj;
        this.f24380M |= Integer.MIN_VALUE;
        return this.f24379L.mo10866f(null, null, this);
    }
}
