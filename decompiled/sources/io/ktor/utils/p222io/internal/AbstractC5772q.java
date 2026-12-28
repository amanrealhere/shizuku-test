package io.ktor.utils.p222io.internal;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: io.ktor.utils.io.internal.q */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5772q {

    /* JADX INFO: renamed from: a */
    public final ByteBuffer f26139a;

    /* JADX INFO: renamed from: b */
    public final C5774s f26140b;

    public AbstractC5772q(ByteBuffer byteBuffer, C5774s c5774s) {
        this.f26139a = byteBuffer;
        this.f26140b = c5774s;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo13355a() {
        return this instanceof C5765j;
    }

    /* JADX INFO: renamed from: b */
    public ByteBuffer mo13358b() {
        throw new IllegalStateException(("read buffer is not available in state " + this).toString());
    }

    /* JADX INFO: renamed from: c */
    public ByteBuffer mo13359c() {
        throw new IllegalStateException(("write buffer is not available in state " + this).toString());
    }

    /* JADX INFO: renamed from: d */
    public AbstractC5772q mo13356d() {
        throw new IllegalStateException(("ByteChannel[state: " + this + "] Concurrent reading is not supported").toString());
    }

    /* JADX INFO: renamed from: e */
    public AbstractC5772q mo13357e() {
        throw new IllegalStateException(("ByteChannel[state: " + this + "] Concurrent writing is not supported").toString());
    }

    /* JADX INFO: renamed from: f */
    public AbstractC5772q mo13360f() {
        throw new IllegalStateException(("Unable to stop reading in state " + this).toString());
    }

    /* JADX INFO: renamed from: g */
    public AbstractC5772q mo13361g() {
        throw new IllegalStateException(("Unable to stop writing in state " + this).toString());
    }
}
