package io.ktor.utils.p222io;

import mt.C7308b;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C5754i extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C5743c0 f26097H;

    /* JADX INFO: renamed from: L */
    public int f26098L;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26099e;

    /* JADX INFO: renamed from: f */
    public C7308b f26100f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f26101s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5754i(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26097H = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26101s = obj;
        this.f26098L |= Integer.MIN_VALUE;
        return this.f26097H.m13285I(null, this);
    }
}
