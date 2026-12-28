package com.sec.spac.core.infra.storage;

import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.infra.storage.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C3415l extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f19106H;

    /* JADX INFO: renamed from: e */
    public C3417n f19107e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f19108f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C3417n f19109s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3415l(C3417n c3417n, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19109s = c3417n;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19108f = obj;
        this.f19106H |= Integer.MIN_VALUE;
        return this.f19109s.m10399h(this);
    }
}
