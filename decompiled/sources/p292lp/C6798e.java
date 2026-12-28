package p292lp;

import su.AbstractC9529c;

/* JADX INFO: renamed from: lp.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C6798e extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f29586e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C6800f f29587f;

    /* JADX INFO: renamed from: s */
    public int f29588s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6798e(C6800f c6800f, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f29587f = c6800f;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f29586e = obj;
        this.f29588s |= Integer.MIN_VALUE;
        return this.f29587f.m14986e(null, null, null, this);
    }
}
