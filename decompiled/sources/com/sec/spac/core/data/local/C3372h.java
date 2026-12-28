package com.sec.spac.core.data.local;

import p403qr.C8642l;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C3372h extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f18964H;

    /* JADX INFO: renamed from: e */
    public long f18965e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f18966f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C8642l f18967s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3372h(C8642l c8642l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f18967s = c8642l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f18966f = obj;
        this.f18964H |= Integer.MIN_VALUE;
        return this.f18967s.m17803v(0L, 0, 0L, 0L, this);
    }
}
