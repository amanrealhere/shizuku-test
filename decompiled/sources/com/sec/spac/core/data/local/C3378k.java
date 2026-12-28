package com.sec.spac.core.data.local;

import p403qr.C8642l;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C3378k extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C8642l f18989H;

    /* JADX INFO: renamed from: L */
    public int f18990L;

    /* JADX INFO: renamed from: e */
    public String f18991e;

    /* JADX INFO: renamed from: f */
    public String f18992f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f18993s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3378k(C8642l c8642l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f18989H = c8642l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f18993s = obj;
        this.f18990L |= Integer.MIN_VALUE;
        return this.f18989H.m17783C(null, null, 0L, 0, 0L, 0L, this);
    }
}
