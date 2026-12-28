package com.sec.spac.core.data.local;

import a10.C0009b;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3371g0 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f18961e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0009b f18962f;

    /* JADX INFO: renamed from: s */
    public int f18963s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3371g0(C0009b c0009b, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f18962f = c0009b;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f18961e = obj;
        this.f18963s |= Integer.MIN_VALUE;
        return this.f18962f.m41k(this);
    }
}
