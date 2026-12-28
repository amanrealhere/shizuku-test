package io.ktor.utils.p222io;

import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C5802p extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C5743c0 f26236H;

    /* JADX INFO: renamed from: L */
    public int f26237L;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26238e;

    /* JADX INFO: renamed from: f */
    public int f26239f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f26240s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5802p(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26236H = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26240s = obj;
        this.f26237L |= Integer.MIN_VALUE;
        return this.f26236H.m13296T(0, this);
    }
}
