package com.sec.spac.core.data.local;

import su.AbstractC9529c;
import tm.C9809a;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C3394s extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f19050e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C9809a f19051f;

    /* JADX INFO: renamed from: s */
    public int f19052s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3394s(C9809a c9809a, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19051f = c9809a;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19050e = obj;
        this.f19052s |= Integer.MIN_VALUE;
        return this.f19051f.m19044r(this);
    }
}
