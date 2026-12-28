package com.sec.spac.core.data.local;

import p115e8.C4208e;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3297a0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f18806H;

    /* JADX INFO: renamed from: e */
    public long f18807e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f18808f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4208e f18809s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3297a0(C4208e c4208e, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f18809s = c4208e;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f18808f = obj;
        this.f18806H |= Integer.MIN_VALUE;
        return this.f18809s.m11652F(0L, this);
    }
}
