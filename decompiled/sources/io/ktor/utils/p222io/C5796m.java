package io.ktor.utils.p222io;

import java.nio.ByteBuffer;
import lt.C6845c;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C5796m extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f26207H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f26208L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C5743c0 f26209M;

    /* JADX INFO: renamed from: Q */
    public int f26210Q;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26211e;

    /* JADX INFO: renamed from: f */
    public C6845c f26212f;

    /* JADX INFO: renamed from: s */
    public ByteBuffer f26213s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5796m(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26209M = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26208L = obj;
        this.f26210Q |= Integer.MIN_VALUE;
        return this.f26209M.m13291O(0, null, null, this);
    }
}
