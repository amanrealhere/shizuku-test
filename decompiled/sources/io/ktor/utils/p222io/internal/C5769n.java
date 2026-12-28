package io.ktor.utils.p222io.internal;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: io.ktor.utils.io.internal.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C5769n extends AbstractC5772q {

    /* JADX INFO: renamed from: c */
    public final C5767l f26136c;

    public C5769n(C5767l c5767l) {
        super(c5767l.f26139a, c5767l.f26140b);
        this.f26136c = c5767l;
    }

    @Override // io.ktor.utils.p222io.internal.AbstractC5772q
    /* JADX INFO: renamed from: b */
    public final ByteBuffer mo13358b() {
        return this.f26136c.f26130d;
    }

    @Override // io.ktor.utils.p222io.internal.AbstractC5772q
    /* JADX INFO: renamed from: c */
    public final ByteBuffer mo13359c() {
        return this.f26136c.f26129c;
    }

    @Override // io.ktor.utils.p222io.internal.AbstractC5772q
    /* JADX INFO: renamed from: f */
    public final AbstractC5772q mo13360f() {
        return this.f26136c.f26133g;
    }

    @Override // io.ktor.utils.p222io.internal.AbstractC5772q
    /* JADX INFO: renamed from: g */
    public final AbstractC5772q mo13361g() {
        return this.f26136c.f26132f;
    }

    public final String toString() {
        return "Reading+Writing";
    }
}
