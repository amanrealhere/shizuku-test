package io.ktor.utils.p222io;

import java.nio.ByteBuffer;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C5794l extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f26199H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C5743c0 f26200L;

    /* JADX INFO: renamed from: M */
    public int f26201M;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26202e;

    /* JADX INFO: renamed from: f */
    public ByteBuffer f26203f;

    /* JADX INFO: renamed from: s */
    public int f26204s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5794l(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26200L = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26199H = obj;
        this.f26201M |= Integer.MIN_VALUE;
        return this.f26200L.m13289M(null, 0, this);
    }
}
