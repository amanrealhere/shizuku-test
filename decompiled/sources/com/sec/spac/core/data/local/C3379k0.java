package com.sec.spac.core.data.local;

import p403qr.C8642l;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3379k0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f18994H;

    /* JADX INFO: renamed from: e */
    public long f18995e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f18996f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C8642l f18997s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3379k0(C8642l c8642l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f18997s = c8642l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f18996f = obj;
        this.f18994H |= Integer.MIN_VALUE;
        return this.f18997s.m17804w(0L, this);
    }
}
