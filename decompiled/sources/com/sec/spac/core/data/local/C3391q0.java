package com.sec.spac.core.data.local;

import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.q0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3391q0 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f19040e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C3397t0 f19041f;

    /* JADX INFO: renamed from: s */
    public int f19042s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3391q0(C3397t0 c3397t0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19041f = c3397t0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19040e = obj;
        this.f19042s |= Integer.MIN_VALUE;
        return this.f19041f.m10194d(this);
    }
}
