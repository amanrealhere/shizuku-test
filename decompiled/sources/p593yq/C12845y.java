package p593yq;

import kotlinx.coroutines.CoroutineScope;
import su.AbstractC9529c;

/* JADX INFO: renamed from: yq.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C12845y extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C12846z f47534H;

    /* JADX INFO: renamed from: L */
    public int f47535L;

    /* JADX INFO: renamed from: e */
    public C12846z f47536e;

    /* JADX INFO: renamed from: f */
    public CoroutineScope f47537f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f47538s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12845y(C12846z c12846z, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f47534H = c12846z;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f47538s = obj;
        this.f47535L |= Integer.MIN_VALUE;
        return this.f47534H.m22345l(null, this);
    }
}
