package p593yq;

import kotlinx.coroutines.CoroutineScope;
import su.AbstractC9529c;

/* JADX INFO: renamed from: yq.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C12837q extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C12846z f47500H;

    /* JADX INFO: renamed from: L */
    public int f47501L;

    /* JADX INFO: renamed from: e */
    public C12846z f47502e;

    /* JADX INFO: renamed from: f */
    public CoroutineScope f47503f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f47504s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12837q(C12846z c12846z, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f47500H = c12846z;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f47504s = obj;
        this.f47501L |= Integer.MIN_VALUE;
        return this.f47500H.m22337c(null, this);
    }
}
