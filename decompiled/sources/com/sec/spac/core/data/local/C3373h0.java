package com.sec.spac.core.data.local;

import a10.C0009b;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3373h0 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f18968e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0009b f18969f;

    /* JADX INFO: renamed from: s */
    public int f18970s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3373h0(C0009b c0009b, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f18969f = c0009b;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f18968e = obj;
        this.f18970s |= Integer.MIN_VALUE;
        return this.f18969f.m34c(null, this);
    }
}
