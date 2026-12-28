package com.sec.spac.core.data.local;

import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.r0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3393r0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f19046H;

    /* JADX INFO: renamed from: e */
    public String f19047e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f19048f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C3397t0 f19049s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3393r0(C3397t0 c3397t0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19049s = c3397t0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19048f = obj;
        this.f19046H |= Integer.MIN_VALUE;
        return this.f19049s.m10192b(null, this);
    }
}
