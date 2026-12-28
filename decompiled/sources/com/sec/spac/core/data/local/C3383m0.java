package com.sec.spac.core.data.local;

import p403qr.C8642l;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.m0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3383m0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f19010H;

    /* JADX INFO: renamed from: e */
    public String f19011e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f19012f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C8642l f19013s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3383m0(C8642l c8642l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19013s = c8642l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19012f = obj;
        this.f19010H |= Integer.MIN_VALUE;
        return this.f19013s.m17781A(null, 0L, null, null, null, this);
    }
}
