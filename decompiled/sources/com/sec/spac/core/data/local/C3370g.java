package com.sec.spac.core.data.local;

import p403qr.C8642l;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C3370g extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C8642l f18956H;

    /* JADX INFO: renamed from: L */
    public int f18957L;

    /* JADX INFO: renamed from: e */
    public String f18958e;

    /* JADX INFO: renamed from: f */
    public String f18959f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f18960s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3370g(C8642l c8642l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f18956H = c8642l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f18960s = obj;
        this.f18957L |= Integer.MIN_VALUE;
        return this.f18956H.m17793M(null, null, this);
    }
}
