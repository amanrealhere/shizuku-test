package p493v1;

import su.AbstractC9529c;

/* JADX INFO: renamed from: v1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C10637d extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C10638e f42500H;

    /* JADX INFO: renamed from: L */
    public int f42501L;

    /* JADX INFO: renamed from: e */
    public C10638e f42502e;

    /* JADX INFO: renamed from: f */
    public long f42503f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f42504s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10637d(C10638e c10638e, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f42500H = c10638e;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f42504s = obj;
        this.f42501L |= Integer.MIN_VALUE;
        return this.f42500H.m19956y0(0L, this);
    }
}
