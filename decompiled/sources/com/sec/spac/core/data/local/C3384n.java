package com.sec.spac.core.data.local;

import p403qr.C8642l;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C3384n extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f19014H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C8642l f19015L;

    /* JADX INFO: renamed from: M */
    public int f19016M;

    /* JADX INFO: renamed from: e */
    public String f19017e;

    /* JADX INFO: renamed from: f */
    public String f19018f;

    /* JADX INFO: renamed from: s */
    public int f19019s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3384n(C8642l c8642l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19015L = c8642l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19014H = obj;
        this.f19016M |= Integer.MIN_VALUE;
        return this.f19015L.m17792L(null, null, 0L, 0, 0L, 0L, this);
    }
}
