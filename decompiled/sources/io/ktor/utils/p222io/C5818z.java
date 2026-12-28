package io.ktor.utils.p222io;

import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C5818z extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f26319H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f26320L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C5743c0 f26321M;

    /* JADX INFO: renamed from: Q */
    public int f26322Q;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26323e;

    /* JADX INFO: renamed from: f */
    public byte[] f26324f;

    /* JADX INFO: renamed from: s */
    public int f26325s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5818z(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26321M = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26320L = obj;
        this.f26322Q |= Integer.MIN_VALUE;
        return this.f26321M.m13340v0(null, 0, 0, this);
    }
}
