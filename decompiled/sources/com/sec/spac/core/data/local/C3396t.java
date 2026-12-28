package com.sec.spac.core.data.local;

import su.AbstractC9529c;
import tm.C9809a;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C3396t extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f19056e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C9809a f19057f;

    /* JADX INFO: renamed from: s */
    public int f19058s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3396t(C9809a c9809a, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19057f = c9809a;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19056e = obj;
        this.f19058s |= Integer.MIN_VALUE;
        return this.f19057f.m19046x(this);
    }
}
