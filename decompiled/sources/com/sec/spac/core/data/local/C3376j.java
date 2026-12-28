package com.sec.spac.core.data.local;

import p403qr.C8642l;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C3376j extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C8642l f18980H;

    /* JADX INFO: renamed from: L */
    public int f18981L;

    /* JADX INFO: renamed from: e */
    public String f18982e;

    /* JADX INFO: renamed from: f */
    public String f18983f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f18984s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3376j(C8642l c8642l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f18980H = c8642l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f18984s = obj;
        this.f18981L |= Integer.MIN_VALUE;
        return this.f18980H.m17807z(null, 0L, null, 0, this);
    }
}
