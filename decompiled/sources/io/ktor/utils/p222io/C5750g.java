package io.ktor.utils.p222io;

import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5750g extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f26082H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f26083L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C5743c0 f26084M;

    /* JADX INFO: renamed from: Q */
    public int f26085Q;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26086e;

    /* JADX INFO: renamed from: f */
    public byte[] f26087f;

    /* JADX INFO: renamed from: s */
    public int f26088s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5750g(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26084M = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26083L = obj;
        this.f26085Q |= Integer.MIN_VALUE;
        return this.f26084M.m13286J(null, 0, 0, this);
    }
}
