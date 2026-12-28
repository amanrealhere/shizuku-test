package p430rr;

import java.io.IOException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import p004a3.AbstractC0073a;
import p403qr.C8607a0;
import p403qr.InterfaceC8656p1;
import p609zb.InterfaceC13084k;

/* JADX INFO: renamed from: rr.b4 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8984b4 implements InterfaceC8656p1 {

    /* JADX INFO: renamed from: c */
    public static final Logger f37340c = Logger.getLogger(C8984b4.class.getName());

    /* JADX INFO: renamed from: d */
    public static final C9035j f37341d = new C9035j(16);

    /* JADX INFO: renamed from: e */
    public static final C9035j f37342e = new C9035j(17);

    /* JADX INFO: renamed from: a */
    public final InterfaceC13084k f37343a;

    /* JADX INFO: renamed from: b */
    public final C9035j f37344b;

    public C8984b4() {
        C9035j c9035j = f37342e;
        c9035j.getClass();
        this.f37343a = c9035j;
        C9035j c9035j2 = f37341d;
        c9035j2.getClass();
        this.f37344b = c9035j2;
    }

    @Override // p403qr.InterfaceC8656p1
    /* JADX INFO: renamed from: a */
    public final C8607a0 mo17820a(InetSocketAddress inetSocketAddress) throws IOException {
        URL url;
        C8607a0 c8607a0;
        if (inetSocketAddress != null) {
            Logger logger = f37340c;
            try {
                URI uri = new URI("https", null, inetSocketAddress.getHostString(), inetSocketAddress.getPort(), null, null, null);
                ProxySelector proxySelector = (ProxySelector) this.f37343a.get();
                if (proxySelector == null) {
                    logger.log(Level.FINE, "proxy selector is null, so continuing without proxy lookup");
                    return null;
                }
                List<Proxy> listSelect = proxySelector.select(uri);
                if (listSelect == null || listSelect.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder("ProxySelector ");
                    sb2.append(proxySelector.getClass().getName());
                    sb2.append(" returned ");
                    throw new IOException(AbstractC0073a.m167s(sb2, listSelect == null ? "null" : "an empty list", ", which violates the java.net.ProxySelector#select(URI) contract"));
                }
                if (listSelect.size() > 1) {
                    logger.warning("More than 1 proxy detected, gRPC will select the first one");
                }
                Proxy proxy = listSelect.get(0);
                if (proxy.type() != Proxy.Type.DIRECT) {
                    InetSocketAddress inetSocketAddress2 = (InetSocketAddress) proxy.address();
                    String hostString = inetSocketAddress2.getHostString();
                    InetAddress address = inetSocketAddress2.getAddress();
                    int port = inetSocketAddress2.getPort();
                    this.f37344b.getClass();
                    try {
                        url = new URL("https", hostString, port, "");
                    } catch (MalformedURLException unused) {
                        logger.log(Level.WARNING, "failed to create URL for Authenticator: {0} {1}", new Object[]{"https", hostString});
                        url = null;
                    }
                    PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostString, address, port, "https", "", null, url, Authenticator.RequestorType.PROXY);
                    if (inetSocketAddress2.isUnresolved()) {
                        inetSocketAddress2 = new InetSocketAddress(InetAddress.getByName(inetSocketAddress2.getHostName()), inetSocketAddress2.getPort());
                    }
                    int i11 = C8607a0.f36292f;
                    Map map = Collections.EMPTY_MAP;
                    if (passwordAuthenticationRequestPasswordAuthentication == null) {
                        c8607a0 = new C8607a0(inetSocketAddress2, inetSocketAddress, null, null);
                    } else {
                        c8607a0 = new C8607a0(inetSocketAddress2, inetSocketAddress, passwordAuthenticationRequestPasswordAuthentication.getUserName(), passwordAuthenticationRequestPasswordAuthentication.getPassword() != null ? new String(passwordAuthenticationRequestPasswordAuthentication.getPassword()) : null);
                    }
                    return c8607a0;
                }
            } catch (URISyntaxException e2) {
                logger.log(Level.WARNING, "Failed to construct URI for proxy lookup, proceeding without proxy", (Throwable) e2);
                return null;
            }
        }
        return null;
    }
}
