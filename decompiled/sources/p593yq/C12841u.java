package p593yq;

import kotlinx.coroutines.CoroutineScope;
import p021ay.C0919r;
import su.AbstractC9529c;

/* JADX INFO: renamed from: yq.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C12841u extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f47517H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C12846z f47518L;

    /* JADX INFO: renamed from: M */
    public int f47519M;

    /* JADX INFO: renamed from: e */
    public Object f47520e;

    /* JADX INFO: renamed from: f */
    public CoroutineScope f47521f;

    /* JADX INFO: renamed from: s */
    public C0919r f47522s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12841u(C12846z c12846z, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f47518L = c12846z;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f47517H = obj;
        this.f47519M |= Integer.MIN_VALUE;
        return this.f47518L.m22343j(null, this);
    }
}
