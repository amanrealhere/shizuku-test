package io.ktor.utils.p222io;

import io.ktor.utils.p222io.internal.C5774s;
import java.nio.ByteBuffer;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C5810t extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public ByteBuffer f26275H;

    /* JADX INFO: renamed from: L */
    public int f26276L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f26277M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C5743c0 f26278Q;

    /* JADX INFO: renamed from: X */
    public int f26279X;

    /* JADX INFO: renamed from: e */
    public byte f26280e;

    /* JADX INFO: renamed from: f */
    public C5774s f26281f;

    /* JADX INFO: renamed from: s */
    public C5743c0 f26282s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5810t(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26278Q = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26277M = obj;
        this.f26279X |= Integer.MIN_VALUE;
        return C5743c0.m13274l0(this.f26278Q, (byte) 0, this);
    }
}
