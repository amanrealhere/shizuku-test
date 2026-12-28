package p430rr;

import io.grpc.internal.DnsNameResolverProvider;
import java.net.URI;
import p403qr.AbstractC8641k1;
import p403qr.C8632h1;
import p578y9.AbstractC12580pf;
import p609zb.C13083j;

/* JADX INFO: renamed from: rr.t5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9111t5 implements InterfaceC9118u5 {

    /* JADX INFO: renamed from: a */
    public final URI f37744a;

    public C9111t5(URI uri) {
        uri.getClass();
        this.f37744a = uri;
    }

    @Override // p430rr.InterfaceC9118u5
    /* JADX INFO: renamed from: a */
    public final C9120v0 mo18407a(AbstractC8641k1 abstractC8641k1, C8632h1 c8632h1) {
        ((DnsNameResolverProvider) abstractC8641k1).getClass();
        URI uri = this.f37744a;
        if (!"dns".equals(uri.getScheme())) {
            return null;
        }
        String path = uri.getPath();
        AbstractC12580pf.m22112i(path, "targetPath");
        AbstractC12580pf.m22110g(path.startsWith("/"), "the path component (%s) of the target (%s) must start with '/'", path, uri);
        String strSubstring = path.substring(1);
        uri.getAuthority();
        return new C9120v0(strSubstring, c8632h1, AbstractC9023h1.f37440p, new C13083j(), DnsNameResolverProvider.f25850a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9111t5)) {
            return false;
        }
        return this.f37744a.equals(((C9111t5) obj).f37744a);
    }

    public final int hashCode() {
        return this.f37744a.hashCode();
    }

    public final String toString() {
        return this.f37744a.toString();
    }
}
