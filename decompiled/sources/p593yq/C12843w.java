package p593yq;

import kotlinx.coroutines.sync.Mutex;
import su.AbstractC9529c;

/* JADX INFO: renamed from: yq.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C12843w extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f47526H;

    /* JADX INFO: renamed from: e */
    public Mutex f47527e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f47528f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C12846z f47529s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12843w(C12846z c12846z, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f47529s = c12846z;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f47528f = obj;
        this.f47526H |= Integer.MIN_VALUE;
        return this.f47529s.m22346m(this);
    }
}
