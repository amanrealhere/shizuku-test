package com.sec.spac.core.data.local;

import p115e8.C4208e;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C3403z extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f19075H;

    /* JADX INFO: renamed from: e */
    public long f19076e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f19077f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4208e f19078s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3403z(C4208e c4208e, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19078s = c4208e;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19077f = obj;
        this.f19075H |= Integer.MIN_VALUE;
        return this.f19078s.m11677x(0L, this);
    }
}
