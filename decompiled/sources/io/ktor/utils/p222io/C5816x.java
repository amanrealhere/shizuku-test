package io.ktor.utils.p222io;

import lt.C6846d;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C5816x extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C5743c0 f26306H;

    /* JADX INFO: renamed from: L */
    public int f26307L;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26308e;

    /* JADX INFO: renamed from: f */
    public C6846d f26309f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f26310s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5816x(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26306H = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26310s = obj;
        this.f26307L |= Integer.MIN_VALUE;
        return this.f26306H.m13335s0(null, this);
    }
}
