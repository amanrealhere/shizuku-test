package com.sec.spac.core.infra.storage;

import kotlin.jvm.functions.Function1;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.infra.storage.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C3412i extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C3417n f19093H;

    /* JADX INFO: renamed from: L */
    public int f19094L;

    /* JADX INFO: renamed from: e */
    public C3417n f19095e;

    /* JADX INFO: renamed from: f */
    public Function1 f19096f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f19097s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3412i(C3417n c3417n, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f19093H = c3417n;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f19097s = obj;
        this.f19094L |= Integer.MIN_VALUE;
        return this.f19093H.m10394c(null, this);
    }
}
