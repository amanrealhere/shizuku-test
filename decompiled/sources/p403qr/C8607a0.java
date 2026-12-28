package p403qr;

import androidx.fragment.app.C0468m0;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: qr.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8607a0 extends SocketAddress {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f36292f = 0;

    /* JADX INFO: renamed from: a */
    public final InetSocketAddress f36293a;

    /* JADX INFO: renamed from: b */
    public final InetSocketAddress f36294b;

    /* JADX INFO: renamed from: c */
    public final Map f36295c;

    /* JADX INFO: renamed from: d */
    public final String f36296d;

    /* JADX INFO: renamed from: e */
    public final String f36297e;

    public C8607a0(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, String str, String str2) {
        Map map = Collections.EMPTY_MAP;
        AbstractC12580pf.m22112i(inetSocketAddress2, "targetAddress");
        AbstractC12580pf.m22116m("The proxy address %s is not resolved", inetSocketAddress, !inetSocketAddress.isUnresolved());
        this.f36293a = inetSocketAddress;
        this.f36294b = inetSocketAddress2;
        this.f36295c = map;
        this.f36296d = str;
        this.f36297e = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8607a0)) {
            return false;
        }
        C8607a0 c8607a0 = (C8607a0) obj;
        return Objects.equals(this.f36293a, c8607a0.f36293a) && Objects.equals(this.f36294b, c8607a0.f36294b) && Objects.equals(this.f36295c, c8607a0.f36295c) && Objects.equals(this.f36296d, c8607a0.f36296d) && Objects.equals(this.f36297e, c8607a0.f36297e);
    }

    public final int hashCode() {
        return Objects.hash(this.f36293a, this.f36294b, this.f36296d, this.f36297e, this.f36295c);
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f36293a, "proxyAddr");
        c0468m0M22073b.m1372j(this.f36294b, "targetAddr");
        c0468m0M22073b.m1372j(this.f36295c, Contract.HEADERS);
        c0468m0M22073b.m1372j(this.f36296d, "username");
        c0468m0M22073b.m1374l("hasPassword", this.f36297e != null);
        return c0468m0M22073b.toString();
    }
}
