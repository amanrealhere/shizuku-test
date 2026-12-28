package com.sec.spac.core.infra.storage;

import my.C7414b;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.infra.storage.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C3416m extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Object f19110H;

    /* JADX INFO: renamed from: L */
    public C7414b f19111L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f19112M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C3417n f19113Q;

    /* JADX INFO: renamed from: X */
    public int f19114X;

    /* JADX INFO: renamed from: e */
    public Object f19115e;

    /* JADX INFO: renamed from: f */
    public Object f19116f;

    /* JADX INFO: renamed from: s */
    public Object f19117s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3416m(C3417n c3417n, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19113Q = c3417n;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19112M = obj;
        this.f19114X |= Integer.MIN_VALUE;
        return this.f19113Q.m10401j(this);
    }
}
