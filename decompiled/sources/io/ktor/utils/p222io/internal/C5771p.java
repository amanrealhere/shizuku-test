package io.ktor.utils.p222io.internal;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: io.ktor.utils.io.internal.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C5771p extends AbstractC5772q {

    /* JADX INFO: renamed from: c */
    public final C5767l f26138c;

    public C5771p(C5767l c5767l) {
        super(c5767l.f26139a, c5767l.f26140b);
        this.f26138c = c5767l;
    }

    @Override // io.ktor.utils.p222io.internal.AbstractC5772q
    /* JADX INFO: renamed from: c */
    public final ByteBuffer mo13359c() {
        return this.f26138c.f26129c;
    }

    @Override // io.ktor.utils.p222io.internal.AbstractC5772q
    /* JADX INFO: renamed from: d */
    public final AbstractC5772q mo13356d() {
        return this.f26138c.f26134h;
    }

    @Override // io.ktor.utils.p222io.internal.AbstractC5772q
    /* JADX INFO: renamed from: g */
    public final AbstractC5772q mo13361g() {
        return this.f26138c.f26131e;
    }

    public final String toString() {
        return "Writing";
    }
}
