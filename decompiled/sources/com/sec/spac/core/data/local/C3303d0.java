package com.sec.spac.core.data.local;

import p115e8.C4208e;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3303d0 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f18834e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4208e f18835f;

    /* JADX INFO: renamed from: s */
    public int f18836s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3303d0(C4208e c4208e, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f18835f = c4208e;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f18834e = obj;
        this.f18836s |= Integer.MIN_VALUE;
        return this.f18835f.m11678y(null, this);
    }
}
