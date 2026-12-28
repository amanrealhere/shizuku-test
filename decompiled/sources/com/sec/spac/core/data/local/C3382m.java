package com.sec.spac.core.data.local;

import p403qr.C8642l;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C3382m extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C8642l f19005H;

    /* JADX INFO: renamed from: L */
    public int f19006L;

    /* JADX INFO: renamed from: e */
    public String f19007e;

    /* JADX INFO: renamed from: f */
    public String f19008f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f19009s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3382m(C8642l c8642l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19005H = c8642l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19009s = obj;
        this.f19006L |= Integer.MIN_VALUE;
        return this.f19005H.m17784D(null, null, 0L, this);
    }
}
