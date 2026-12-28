package io.ktor.utils.p222io.internal;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: io.ktor.utils.io.internal.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C5767l extends AbstractC5772q {

    /* JADX INFO: renamed from: c */
    public final ByteBuffer f26129c;

    /* JADX INFO: renamed from: d */
    public final ByteBuffer f26130d;

    /* JADX INFO: renamed from: e */
    public final C5766k f26131e;

    /* JADX INFO: renamed from: f */
    public final C5768m f26132f;

    /* JADX INFO: renamed from: g */
    public final C5771p f26133g;

    /* JADX INFO: renamed from: h */
    public final C5769n f26134h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5767l(ByteBuffer backingBuffer, int i11) {
        super(backingBuffer, new C5774s(backingBuffer.capacity() - i11));
        AbstractC6405j.m14278f(backingBuffer, "backingBuffer");
        if (backingBuffer.position() != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (backingBuffer.limit() != backingBuffer.capacity()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        ByteBuffer byteBufferDuplicate = backingBuffer.duplicate();
        AbstractC6405j.m14277e(byteBufferDuplicate, "backingBuffer.duplicate()");
        this.f26129c = byteBufferDuplicate;
        ByteBuffer byteBufferDuplicate2 = backingBuffer.duplicate();
        AbstractC6405j.m14277e(byteBufferDuplicate2, "backingBuffer.duplicate()");
        this.f26130d = byteBufferDuplicate2;
        this.f26131e = new C5766k(this);
        this.f26132f = new C5768m(this);
        this.f26133g = new C5771p(this);
        this.f26134h = new C5769n(this);
    }

    @Override // io.ktor.utils.p222io.internal.AbstractC5772q
    /* JADX INFO: renamed from: a */
    public final boolean mo13355a() {
        throw new IllegalStateException("Not available for initial state");
    }

    @Override // io.ktor.utils.p222io.internal.AbstractC5772q
    /* JADX INFO: renamed from: b */
    public final ByteBuffer mo13358b() {
        return this.f26130d;
    }

    @Override // io.ktor.utils.p222io.internal.AbstractC5772q
    /* JADX INFO: renamed from: c */
    public final ByteBuffer mo13359c() {
        return this.f26129c;
    }

    @Override // io.ktor.utils.p222io.internal.AbstractC5772q
    /* JADX INFO: renamed from: d */
    public final AbstractC5772q mo13356d() {
        return this.f26132f;
    }

    @Override // io.ktor.utils.p222io.internal.AbstractC5772q
    /* JADX INFO: renamed from: e */
    public final AbstractC5772q mo13357e() {
        return this.f26133g;
    }

    public final String toString() {
        return "Initial";
    }
}
