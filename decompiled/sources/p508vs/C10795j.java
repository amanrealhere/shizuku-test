package p508vs;

import java.net.InetSocketAddress;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: vs.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C10795j {

    /* JADX INFO: renamed from: a */
    public final InetSocketAddress f43088a;

    public C10795j(String hostname, int i11) {
        AbstractC6405j.m14278f(hostname, "hostname");
        this.f43088a = new InetSocketAddress(hostname, i11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C10795j.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type io.ktor.network.sockets.InetSocketAddress");
        return AbstractC6405j.m14274b(this.f43088a, ((C10795j) obj).f43088a);
    }

    public final int hashCode() {
        return this.f43088a.hashCode();
    }

    public final String toString() {
        String string = this.f43088a.toString();
        AbstractC6405j.m14277e(string, "address.toString()");
        return string;
    }
}
