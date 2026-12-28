package p292lp;

import su.AbstractC9529c;

/* JADX INFO: renamed from: lp.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C6796d extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f29579e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C6800f f29580f;

    /* JADX INFO: renamed from: s */
    public int f29581s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6796d(C6800f c6800f, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f29580f = c6800f;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f29579e = obj;
        this.f29581s |= Integer.MIN_VALUE;
        return this.f29580f.m14984c(null, null, this);
    }
}
