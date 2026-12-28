package p593yq;

import kotlinx.coroutines.CoroutineScope;
import su.AbstractC9529c;

/* JADX INFO: renamed from: yq.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C12838r extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C12846z f47505H;

    /* JADX INFO: renamed from: L */
    public int f47506L;

    /* JADX INFO: renamed from: e */
    public C12846z f47507e;

    /* JADX INFO: renamed from: f */
    public CoroutineScope f47508f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f47509s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12838r(C12846z c12846z, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f47505H = c12846z;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f47509s = obj;
        this.f47506L |= Integer.MIN_VALUE;
        return this.f47505H.m22339e(null, this);
    }
}
