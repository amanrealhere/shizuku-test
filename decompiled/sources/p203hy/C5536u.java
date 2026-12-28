package p203hy;

import kotlin.jvm.internal.AbstractC6405j;
import p405qu.InterfaceC8702f;

/* JADX INFO: renamed from: hy.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C5536u implements InterfaceC8702f {

    /* JADX INFO: renamed from: a */
    public final ThreadLocal f25402a;

    public C5536u(ThreadLocal threadLocal) {
        this.f25402a = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5536u) && AbstractC6405j.m14274b(this.f25402a, ((C5536u) obj).f25402a);
    }

    public final int hashCode() {
        return this.f25402a.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f25402a + ')';
    }
}
