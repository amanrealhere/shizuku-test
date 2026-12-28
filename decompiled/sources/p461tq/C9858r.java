package p461tq;

import su.AbstractC9529c;

/* JADX INFO: renamed from: tq.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C9858r extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f40423e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C9868w f40424f;

    /* JADX INFO: renamed from: s */
    public int f40425s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9858r(C9868w c9868w, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f40424f = c9868w;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f40423e = obj;
        this.f40425s |= Integer.MIN_VALUE;
        return this.f40424f.m19079a(null, null, this);
    }
}
