package com.sec.spac.core.data.local;

import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.s0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3395s0 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f19053e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C3397t0 f19054f;

    /* JADX INFO: renamed from: s */
    public int f19055s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3395s0(C3397t0 c3397t0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19054f = c3397t0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19053e = obj;
        this.f19055s |= Integer.MIN_VALUE;
        return this.f19054f.m10191a(null, this);
    }
}
