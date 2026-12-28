package com.sec.spac.core.data.local;

import p115e8.C4208e;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C3402y extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f19072e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4208e f19073f;

    /* JADX INFO: renamed from: s */
    public int f19074s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3402y(C4208e c4208e, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19073f = c4208e;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19072e = obj;
        this.f19074s |= Integer.MIN_VALUE;
        return this.f19073f.m11679z(this);
    }
}
