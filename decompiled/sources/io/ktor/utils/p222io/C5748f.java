package io.ktor.utils.p222io;

import kotlin.jvm.internal.C6413r;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5748f extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f26077H;

    /* JADX INFO: renamed from: e */
    public C6413r f26078e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f26079f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C5743c0 f26080s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5748f(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26080s = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26079f = obj;
        this.f26077H |= Integer.MIN_VALUE;
        return C5743c0.m13277y(this.f26080s, null, 0L, 0L, 0L, this);
    }
}
