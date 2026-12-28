package com.sec.spac.core.data.local;

import p403qr.C8642l;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C3368f extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C8642l f18948H;

    /* JADX INFO: renamed from: L */
    public int f18949L;

    /* JADX INFO: renamed from: e */
    public String f18950e;

    /* JADX INFO: renamed from: f */
    public String f18951f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f18952s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3368f(C8642l c8642l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f18948H = c8642l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f18952s = obj;
        this.f18949L |= Integer.MIN_VALUE;
        return this.f18948H.m17785E(null, null, this);
    }
}
