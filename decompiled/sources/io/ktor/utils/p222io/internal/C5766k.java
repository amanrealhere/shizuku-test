package io.ktor.utils.p222io.internal;

/* JADX INFO: renamed from: io.ktor.utils.io.internal.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C5766k extends AbstractC5772q {

    /* JADX INFO: renamed from: c */
    public final C5767l f26128c;

    public C5766k(C5767l c5767l) {
        super(c5767l.f26139a, c5767l.f26140b);
        this.f26128c = c5767l;
    }

    @Override // io.ktor.utils.p222io.internal.AbstractC5772q
    /* JADX INFO: renamed from: a */
    public final boolean mo13355a() {
        return true;
    }

    @Override // io.ktor.utils.p222io.internal.AbstractC5772q
    /* JADX INFO: renamed from: d */
    public final AbstractC5772q mo13356d() {
        return this.f26128c.f26132f;
    }

    @Override // io.ktor.utils.p222io.internal.AbstractC5772q
    /* JADX INFO: renamed from: e */
    public final AbstractC5772q mo13357e() {
        return this.f26128c.f26133g;
    }

    public final String toString() {
        return "IDLE(with buffer)";
    }
}
