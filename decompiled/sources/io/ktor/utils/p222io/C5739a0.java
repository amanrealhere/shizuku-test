package io.ktor.utils.p222io;

import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5739a0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C5743c0 f26022H;

    /* JADX INFO: renamed from: L */
    public int f26023L;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26024e;

    /* JADX INFO: renamed from: f */
    public int f26025f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f26026s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5739a0(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26022H = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26026s = obj;
        this.f26023L |= Integer.MIN_VALUE;
        return this.f26022H.m13338u0(0, this);
    }
}
