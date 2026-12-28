package p593yq;

import su.AbstractC9529c;

/* JADX INFO: renamed from: yq.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C12823c extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f47420e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C12832l f47421f;

    /* JADX INFO: renamed from: s */
    public int f47422s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12823c(C12832l c12832l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f47421f = c12832l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f47420e = obj;
        this.f47422s |= Integer.MIN_VALUE;
        return this.f47421f.m22331t(this);
    }
}
