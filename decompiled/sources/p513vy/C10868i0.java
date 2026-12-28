package p513vy;

import java.net.InetSocketAddress;
import java.net.Proxy;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: vy.i0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10868i0 {

    /* JADX INFO: renamed from: a */
    public final C10851a f43281a;

    /* JADX INFO: renamed from: b */
    public final Proxy f43282b;

    /* JADX INFO: renamed from: c */
    public final InetSocketAddress f43283c;

    public C10868i0(C10851a c10851a, Proxy proxy, InetSocketAddress socketAddress) {
        AbstractC6405j.m14278f(socketAddress, "socketAddress");
        this.f43281a = c10851a;
        this.f43282b = proxy;
        this.f43283c = socketAddress;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10868i0)) {
            return false;
        }
        C10868i0 c10868i0 = (C10868i0) obj;
        return AbstractC6405j.m14274b(c10868i0.f43281a, this.f43281a) && AbstractC6405j.m14274b(c10868i0.f43282b, this.f43282b) && AbstractC6405j.m14274b(c10868i0.f43283c, this.f43283c);
    }

    public final int hashCode() {
        return this.f43283c.hashCode() + ((this.f43282b.hashCode() + ((this.f43281a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.f43283c + '}';
    }
}
