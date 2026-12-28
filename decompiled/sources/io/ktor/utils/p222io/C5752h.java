package io.ktor.utils.p222io;

import java.nio.ByteBuffer;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C5752h extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C5743c0 f26091H;

    /* JADX INFO: renamed from: L */
    public int f26092L;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26093e;

    /* JADX INFO: renamed from: f */
    public ByteBuffer f26094f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f26095s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5752h(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26091H = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26095s = obj;
        this.f26092L |= Integer.MIN_VALUE;
        return this.f26091H.m13284H(null, this);
    }
}
