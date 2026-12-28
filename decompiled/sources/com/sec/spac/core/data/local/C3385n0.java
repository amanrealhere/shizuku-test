package com.sec.spac.core.data.local;

import p403qr.C8642l;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3385n0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f19020H;

    /* JADX INFO: renamed from: e */
    public String f19021e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f19022f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C8642l f19023s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3385n0(C8642l c8642l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19023s = c8642l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19022f = obj;
        this.f19020H |= Integer.MIN_VALUE;
        return this.f19023s.m17782B(null, 0L, null, this);
    }
}
