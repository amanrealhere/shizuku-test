package com.sec.spac.core.infra.storage;

import my.C7414b;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.infra.storage.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C3411h extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C3417n f19088H;

    /* JADX INFO: renamed from: L */
    public int f19089L;

    /* JADX INFO: renamed from: e */
    public Object f19090e;

    /* JADX INFO: renamed from: f */
    public C7414b f19091f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f19092s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3411h(C3417n c3417n, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19088H = c3417n;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19092s = obj;
        this.f19089L |= Integer.MIN_VALUE;
        return this.f19088H.m10393b(null, this);
    }
}
