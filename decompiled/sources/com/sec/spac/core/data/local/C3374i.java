package com.sec.spac.core.data.local;

import p403qr.C8642l;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C3374i extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f18971H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C8642l f18972L;

    /* JADX INFO: renamed from: M */
    public int f18973M;

    /* JADX INFO: renamed from: e */
    public String f18974e;

    /* JADX INFO: renamed from: f */
    public long f18975f;

    /* JADX INFO: renamed from: s */
    public int f18976s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3374i(C8642l c8642l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f18972L = c8642l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f18971H = obj;
        this.f18973M |= Integer.MIN_VALUE;
        return this.f18972L.m17806y(null, 0L, 0, this);
    }
}
