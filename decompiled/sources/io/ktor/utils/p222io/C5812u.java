package io.ktor.utils.p222io;

import java.nio.ByteBuffer;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C5812u extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C5743c0 f26286H;

    /* JADX INFO: renamed from: L */
    public int f26287L;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26288e;

    /* JADX INFO: renamed from: f */
    public ByteBuffer f26289f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f26290s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5812u(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26286H = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26290s = obj;
        this.f26287L |= Integer.MIN_VALUE;
        return this.f26286H.m13327o0(null, this);
    }
}
