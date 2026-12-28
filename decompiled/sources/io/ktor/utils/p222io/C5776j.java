package io.ktor.utils.p222io;

import kotlin.jvm.functions.Function1;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C5776j extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f26148H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C5743c0 f26149L;

    /* JADX INFO: renamed from: M */
    public int f26150M;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26151e;

    /* JADX INFO: renamed from: f */
    public Function1 f26152f;

    /* JADX INFO: renamed from: s */
    public int f26153s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5776j(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26149L = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26148H = obj;
        this.f26150M |= Integer.MIN_VALUE;
        return this.f26149L.m13287K(0, null, this);
    }
}
