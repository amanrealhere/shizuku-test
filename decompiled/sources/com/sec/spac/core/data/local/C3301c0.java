package com.sec.spac.core.data.local;

import p115e8.C4208e;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3301c0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f18826H;

    /* JADX INFO: renamed from: e */
    public long f18827e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f18828f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4208e f18829s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3301c0(C4208e c4208e, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f18829s = c4208e;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f18828f = obj;
        this.f18826H |= Integer.MIN_VALUE;
        return this.f18829s.m11660P(0L, this);
    }
}
