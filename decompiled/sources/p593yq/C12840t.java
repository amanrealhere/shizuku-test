package p593yq;

import su.AbstractC9529c;

/* JADX INFO: renamed from: yq.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C12840t extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f47514e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C12846z f47515f;

    /* JADX INFO: renamed from: s */
    public int f47516s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12840t(C12846z c12846z, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f47515f = c12846z;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f47514e = obj;
        this.f47516s |= Integer.MIN_VALUE;
        return this.f47515f.m22342i(this);
    }
}
