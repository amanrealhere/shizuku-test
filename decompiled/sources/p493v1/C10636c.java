package p493v1;

import su.AbstractC9529c;

/* JADX INFO: renamed from: v1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C10636c extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f42494H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C10638e f42495L;

    /* JADX INFO: renamed from: M */
    public int f42496M;

    /* JADX INFO: renamed from: e */
    public C10638e f42497e;

    /* JADX INFO: renamed from: f */
    public long f42498f;

    /* JADX INFO: renamed from: s */
    public long f42499s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10636c(C10638e c10638e, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f42495L = c10638e;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f42494H = obj;
        this.f42496M |= Integer.MIN_VALUE;
        return this.f42495L.m19954w0(0L, 0L, this);
    }
}
