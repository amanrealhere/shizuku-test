package us;

import su.AbstractC9529c;

/* JADX INFO: renamed from: us.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C10402b extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C10404d f41643H;

    /* JADX INFO: renamed from: L */
    public int f41644L;

    /* JADX INFO: renamed from: e */
    public C10404d f41645e;

    /* JADX INFO: renamed from: f */
    public C10411k f41646f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f41647s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10402b(C10404d c10404d, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f41643H = c10404d;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f41647s = obj;
        this.f41644L |= Integer.MIN_VALUE;
        return this.f41643H.m19659y(null, this);
    }
}
