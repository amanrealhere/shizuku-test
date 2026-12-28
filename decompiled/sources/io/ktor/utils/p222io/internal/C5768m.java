package io.ktor.utils.p222io.internal;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: io.ktor.utils.io.internal.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C5768m extends AbstractC5772q {

    /* JADX INFO: renamed from: c */
    public final C5767l f26135c;

    public C5768m(C5767l c5767l) {
        super(c5767l.f26139a, c5767l.f26140b);
        this.f26135c = c5767l;
    }

    @Override // io.ktor.utils.p222io.internal.AbstractC5772q
    /* JADX INFO: renamed from: b */
    public final ByteBuffer mo13358b() {
        return this.f26135c.f26130d;
    }

    @Override // io.ktor.utils.p222io.internal.AbstractC5772q
    /* JADX INFO: renamed from: e */
    public final AbstractC5772q mo13357e() {
        return this.f26135c.f26134h;
    }

    @Override // io.ktor.utils.p222io.internal.AbstractC5772q
    /* JADX INFO: renamed from: f */
    public final AbstractC5772q mo13360f() {
        return this.f26135c.f26131e;
    }

    public final String toString() {
        return "Reading";
    }
}
