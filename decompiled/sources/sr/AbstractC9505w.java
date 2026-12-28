package sr;

import io.grpc.okhttp.internal.AbstractC5708n;
import io.grpc.okhttp.internal.C5696b;
import io.grpc.okhttp.internal.C5697c;
import io.grpc.okhttp.internal.EnumC5706l;
import java.net.Socket;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import p257k3.AbstractC6317a;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: sr.w */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9505w {

    /* JADX INFO: renamed from: a */
    public static final List f39095a = Collections.unmodifiableList(Arrays.asList(EnumC5706l.HTTP_2));

    /* JADX INFO: renamed from: a */
    public static SSLSocket m18665a(SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, Socket socket, String str, int i11, C5697c c5697c) throws SSLPeerUnverifiedException {
        AbstractC12580pf.m22112i(sSLSocketFactory, "sslSocketFactory");
        AbstractC12580pf.m22112i(socket, "socket");
        AbstractC12580pf.m22112i(c5697c, "spec");
        SSLSocket sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(socket, str, i11, true);
        String[] strArr = c5697c.f25858b;
        String[] strArr2 = strArr != null ? (String[]) AbstractC5708n.m13252a(strArr, sSLSocket.getEnabledCipherSuites()) : null;
        String[] strArr3 = (String[]) AbstractC5708n.m13252a(c5697c.f25859c, sSLSocket.getEnabledProtocols());
        C5696b c5696b = new C5696b(c5697c);
        if (!c5696b.f25852a) {
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }
        if (strArr2 == null) {
            c5696b.f25853b = null;
        } else {
            c5696b.f25853b = (String[]) strArr2.clone();
        }
        if (!c5696b.f25852a) {
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
        if (strArr3 == null) {
            c5696b.f25854c = null;
        } else {
            c5696b.f25854c = (String[]) strArr3.clone();
        }
        C5697c c5697c2 = new C5697c(c5696b);
        sSLSocket.setEnabledProtocols(c5697c2.f25859c);
        String[] strArr4 = c5697c2.f25858b;
        if (strArr4 != null) {
            sSLSocket.setEnabledCipherSuites(strArr4);
        }
        C9502t c9502t = C9502t.f39092c;
        boolean z9 = c5697c.f25860d;
        List list = f39095a;
        String strMo18663d = c9502t.mo18663d(sSLSocket, str, z9 ? list : null);
        AbstractC12580pf.m22116m("Only " + list + " are supported, but negotiated protocol is %s", strMo18663d, list.contains(EnumC5706l.m13251a(strMo18663d)));
        if (hostnameVerifier.verify((str.startsWith("[") && str.endsWith("]")) ? AbstractC6317a.m14162f(1, 1, str) : str, sSLSocket.getSession())) {
            return sSLSocket;
        }
        throw new SSLPeerUnverifiedException("Cannot verify hostname: ".concat(str));
    }
}
