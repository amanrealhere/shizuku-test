package com.sec.spac.core.data.local;

import p403qr.C8642l;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3377j0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f18985H;

    /* JADX INFO: renamed from: e */
    public int f18986e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f18987f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C8642l f18988s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3377j0(C8642l c8642l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f18988s = c8642l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f18987f = obj;
        this.f18985H |= Integer.MIN_VALUE;
        return this.f18988s.m17802r(0, this);
    }
}
