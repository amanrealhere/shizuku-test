package com.sec.spac.core.data.local;

import p403qr.C8642l;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C3366e extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f18941H;

    /* JADX INFO: renamed from: e */
    public String f18942e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f18943f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C8642l f18944s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3366e(C8642l c8642l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f18944s = c8642l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f18943f = obj;
        this.f18941H |= Integer.MIN_VALUE;
        return this.f18944s.m17794N(null, this);
    }
}
