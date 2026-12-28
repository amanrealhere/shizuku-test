package p292lp;

import su.AbstractC9529c;

/* JADX INFO: renamed from: lp.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6794c extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f29567e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C6800f f29568f;

    /* JADX INFO: renamed from: s */
    public int f29569s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6794c(C6800f c6800f, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f29568f = c6800f;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f29567e = obj;
        this.f29569s |= Integer.MIN_VALUE;
        return this.f29568f.m14985d(null, null, null, this);
    }
}
