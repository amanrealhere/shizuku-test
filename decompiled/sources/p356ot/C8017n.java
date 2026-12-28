package p356ot;

import p021ay.InterfaceC0931v;

/* JADX INFO: renamed from: ot.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C8017n extends Exception implements InterfaceC0931v {

    /* JADX INFO: renamed from: a */
    public final long f33956a;

    public C8017n(long j11) {
        this.f33956a = j11;
    }

    @Override // p021ay.InterfaceC0931v
    /* JADX INFO: renamed from: a */
    public final Throwable mo2332a() {
        C8017n c8017n = new C8017n(this.f33956a);
        c8017n.initCause(this);
        return c8017n;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Frame is too big: " + this.f33956a;
    }
}
