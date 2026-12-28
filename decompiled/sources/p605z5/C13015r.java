package p605z5;

import su.AbstractC9529c;

/* JADX INFO: renamed from: z5.r */
/* JADX INFO: loaded from: classes.dex */
public final class C13015r extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f48119e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C13017t f48120f;

    /* JADX INFO: renamed from: s */
    public int f48121s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13015r(C13017t c13017t, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f48120f = c13017t;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f48119e = obj;
        this.f48121s |= Integer.MIN_VALUE;
        return this.f48120f.m22525a(this);
    }
}
