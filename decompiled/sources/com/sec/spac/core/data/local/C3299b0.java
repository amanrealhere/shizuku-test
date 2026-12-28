package com.sec.spac.core.data.local;

import p115e8.C4208e;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3299b0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f18819H;

    /* JADX INFO: renamed from: e */
    public long f18820e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f18821f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4208e f18822s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3299b0(C4208e c4208e, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f18822s = c4208e;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f18821f = obj;
        this.f18819H |= Integer.MIN_VALUE;
        return this.f18822s.m11656K(0L, this);
    }
}
