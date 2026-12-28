package io.ktor.utils.p222io;

import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C5792k extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C5743c0 f26194H;

    /* JADX INFO: renamed from: L */
    public int f26195L;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26196e;

    /* JADX INFO: renamed from: f */
    public int f26197f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f26198s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5792k(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26194H = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26198s = obj;
        this.f26195L |= Integer.MIN_VALUE;
        return this.f26194H.m13288L(this);
    }
}
