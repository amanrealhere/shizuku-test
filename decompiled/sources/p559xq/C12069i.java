package p559xq;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xq.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C12069i {

    /* JADX INFO: renamed from: a */
    public final C12070j f45948a;

    public C12069i(C12070j c12070j) {
        this.f45948a = c12070j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12069i) && AbstractC6405j.m14274b(this.f45948a, ((C12069i) obj).f45948a);
    }

    public final int hashCode() {
        return Boolean.hashCode(true);
    }

    public final String toString() {
        return "InterceptorConfig(loggingInterceptor=" + this.f45948a + ")";
    }
}
