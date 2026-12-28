package io.ktor.utils.p222io;

import io.ktor.utils.p222io.internal.C5774s;
import java.nio.ByteBuffer;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C5817y extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public ByteBuffer f26311H;

    /* JADX INFO: renamed from: L */
    public int f26312L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f26313M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C5743c0 f26314Q;

    /* JADX INFO: renamed from: X */
    public int f26315X;

    /* JADX INFO: renamed from: e */
    public short f26316e;

    /* JADX INFO: renamed from: f */
    public C5774s f26317f;

    /* JADX INFO: renamed from: s */
    public C5743c0 f26318s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5817y(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26314Q = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26313M = obj;
        this.f26315X |= Integer.MIN_VALUE;
        return C5743c0.m13275t0(this.f26314Q, (short) 0, this);
    }
}
