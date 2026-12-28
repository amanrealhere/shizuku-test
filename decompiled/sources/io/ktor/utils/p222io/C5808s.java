package io.ktor.utils.p222io;

import kotlin.jvm.functions.Function1;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C5808s extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f26269H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C5743c0 f26270L;

    /* JADX INFO: renamed from: M */
    public int f26271M;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26272e;

    /* JADX INFO: renamed from: f */
    public Function1 f26273f;

    /* JADX INFO: renamed from: s */
    public int f26274s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5808s(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26270L = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26269H = obj;
        this.f26271M |= Integer.MIN_VALUE;
        return C5743c0.m13273h0(this.f26270L, 0, null, this);
    }
}
