package com.sec.spac.core.data.local;

import su.AbstractC9529c;
import tm.C9809a;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C3398u extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f19060e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C9809a f19061f;

    /* JADX INFO: renamed from: s */
    public int f19062s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3398u(C9809a c9809a, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19061f = c9809a;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19060e = obj;
        this.f19062s |= Integer.MIN_VALUE;
        return this.f19061f.m19043k(null, this);
    }
}
