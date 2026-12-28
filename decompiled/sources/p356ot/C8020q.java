package p356ot;

import kotlin.jvm.internal.AbstractC6405j;
import p021ay.InterfaceC0931v;

/* JADX INFO: renamed from: ot.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C8020q extends Exception implements InterfaceC0931v {

    /* JADX INFO: renamed from: a */
    public final String f33957a;

    public C8020q(String violation) {
        AbstractC6405j.m14278f(violation, "violation");
        this.f33957a = violation;
    }

    @Override // p021ay.InterfaceC0931v
    /* JADX INFO: renamed from: a */
    public final Throwable mo2332a() {
        C8020q c8020q = new C8020q(this.f33957a);
        c8020q.initCause(this);
        return c8020q;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Received illegal frame: " + this.f33957a;
    }
}
