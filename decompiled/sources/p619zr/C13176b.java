package p619zr;

import su.AbstractC9529c;

/* JADX INFO: renamed from: zr.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C13176b extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f48395e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C13177c f48396f;

    /* JADX INFO: renamed from: s */
    public int f48397s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13176b(C13177c c13177c, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f48396f = c13177c;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f48395e = obj;
        this.f48397s |= Integer.MIN_VALUE;
        return this.f48396f.m22663a(null, this);
    }
}
