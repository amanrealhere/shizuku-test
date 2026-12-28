package sr;

import io.grpc.okhttp.internal.C5705k;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import p430rr.AbstractC9023h1;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: sr.t */
/* JADX INFO: loaded from: classes2.dex */
public class C9502t {

    /* JADX INFO: renamed from: b */
    public static final Logger f39091b;

    /* JADX INFO: renamed from: c */
    public static final C9502t f39092c;

    /* JADX INFO: renamed from: a */
    public final C5705k f39093a;

    static {
        C9502t c9502t;
        Logger logger = Logger.getLogger(C9502t.class.getName());
        f39091b = logger;
        C5705k c5705k = C5705k.f25884d;
        ClassLoader classLoader = C9502t.class.getClassLoader();
        try {
            classLoader.loadClass("com.android.org.conscrypt.OpenSSLSocketImpl");
        } catch (ClassNotFoundException e2) {
            logger.log(Level.FINE, "Unable to find Conscrypt. Skipping", (Throwable) e2);
            try {
                classLoader.loadClass("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");
            } catch (ClassNotFoundException e11) {
                logger.log(Level.FINE, "Unable to find any OpenSSLSocketImpl. Skipping", (Throwable) e11);
                c9502t = new C9502t(c5705k);
            }
        }
        c9502t = new C9501s(c5705k);
        f39092c = c9502t;
    }

    public C9502t(C5705k c5705k) {
        AbstractC12580pf.m22112i(c5705k, "platform");
        this.f39093a = c5705k;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m18664c(String str) {
        if (str.contains("_")) {
            return false;
        }
        try {
            AbstractC12580pf.m22106c("Userinfo must not be present on authority: '%s'", str, AbstractC9023h1.m18314a(str).getAuthority().indexOf(64) == -1);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo18661a(SSLSocket sSLSocket, String str, List list) {
        this.f39093a.mo13247c(sSLSocket, str, list);
    }

    /* JADX INFO: renamed from: b */
    public String mo18662b(SSLSocket sSLSocket) {
        return this.f39093a.mo13248d(sSLSocket);
    }

    /* JADX INFO: renamed from: d */
    public String mo18663d(SSLSocket sSLSocket, String str, List list) {
        C5705k c5705k = this.f39093a;
        if (list != null) {
            mo18661a(sSLSocket, str, list);
        }
        try {
            sSLSocket.startHandshake();
            String strMo18662b = mo18662b(sSLSocket);
            if (strMo18662b != null) {
                c5705k.mo13246a(sSLSocket);
                return strMo18662b;
            }
            throw new RuntimeException("TLS ALPN negotiation failed with protocols: " + list);
        } catch (Throwable th2) {
            c5705k.mo13246a(sSLSocket);
            throw th2;
        }
    }
}
