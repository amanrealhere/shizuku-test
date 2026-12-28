package com.sec.spac.core.data.local;

import p403qr.C8642l;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C3300c extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f18823e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C8642l f18824f;

    /* JADX INFO: renamed from: s */
    public int f18825s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3300c(C8642l c8642l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f18824f = c8642l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f18823e = obj;
        this.f18825s |= Integer.MIN_VALUE;
        return this.f18824f.m17788H(this);
    }
}
