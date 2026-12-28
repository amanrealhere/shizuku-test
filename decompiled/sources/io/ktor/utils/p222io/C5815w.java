package io.ktor.utils.p222io;

import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C5815w extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f26299H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f26300L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C5743c0 f26301M;

    /* JADX INFO: renamed from: Q */
    public int f26302Q;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26303e;

    /* JADX INFO: renamed from: f */
    public byte[] f26304f;

    /* JADX INFO: renamed from: s */
    public int f26305s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5815w(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26301M = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26300L = obj;
        this.f26302Q |= Integer.MIN_VALUE;
        return this.f26301M.m13331q0(null, 0, 0, this);
    }
}
