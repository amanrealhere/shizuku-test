package com.sec.spac.core.data.local;

import p115e8.C4206c;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C3401x extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f19069e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4206c f19070f;

    /* JADX INFO: renamed from: s */
    public int f19071s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3401x(C4206c c4206c, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19070f = c4206c;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19069e = obj;
        this.f19071s |= Integer.MIN_VALUE;
        return this.f19070f.m11597C(null, this);
    }
}
