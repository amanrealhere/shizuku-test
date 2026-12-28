package io.ktor.client.engine.cio;

import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.client.engine.cio.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C5722j extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f25939e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C5726n f25940f;

    /* JADX INFO: renamed from: s */
    public int f25941s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5722j(C5726n c5726n, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f25940f = c5726n;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f25939e = obj;
        this.f25941s |= Integer.MIN_VALUE;
        return this.f25940f.m13265e(null, null, this);
    }
}
