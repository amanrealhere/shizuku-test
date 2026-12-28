package p593yq;

import kotlinx.coroutines.CoroutineScope;
import su.AbstractC9529c;

/* JADX INFO: renamed from: yq.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C12839s extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f47510H;

    /* JADX INFO: renamed from: e */
    public CoroutineScope f47511e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f47512f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C12846z f47513s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12839s(C12846z c12846z, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f47513s = c12846z;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f47512f = obj;
        this.f47510H |= Integer.MIN_VALUE;
        return this.f47513s.m22341h(null, this);
    }
}
