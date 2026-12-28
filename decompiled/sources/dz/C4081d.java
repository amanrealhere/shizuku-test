package dz;

import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.AbstractC6405j;
import org.bouncycastle.jsse.provider.BouncyCastleJsseProvider;

/* JADX INFO: renamed from: dz.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4081d extends C4090m {

    /* JADX INFO: renamed from: d */
    public static final boolean f20970d;

    /* JADX INFO: renamed from: c */
    public final Provider f20971c = new BouncyCastleJsseProvider();

    static {
        boolean z9 = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, AbstractC4080c.class.getClassLoader());
            z9 = true;
        } catch (ClassNotFoundException unused) {
        }
        f20970d = z9;
    }

    @Override // dz.C4090m
    /* JADX INFO: renamed from: d */
    public final void mo11520d(SSLSocket sSLSocket, String str, List protocols) {
        AbstractC6405j.m14278f(protocols, "protocols");
    }

    @Override // dz.C4090m
    /* JADX INFO: renamed from: e */
    public final String mo11521e(SSLSocket sSLSocket) {
        return null;
    }

    @Override // dz.C4090m
    /* JADX INFO: renamed from: h */
    public final SSLContext mo11524h() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS", this.f20971c);
        AbstractC6405j.m14277e(sSLContext, "getInstance(\"TLS\", provider)");
        return sSLContext;
    }

    @Override // dz.C4090m
    /* JADX INFO: renamed from: j */
    public final X509TrustManager mo11525j() throws NoSuchAlgorithmException, KeyStoreException, NoSuchProviderException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("PKIX", "BCJSSE");
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        AbstractC6405j.m14275c(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                AbstractC6405j.m14276d(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (X509TrustManager) trustManager;
            }
        }
        String string = Arrays.toString(trustManagers);
        AbstractC6405j.m14277e(string, "toString(this)");
        throw new IllegalStateException("Unexpected default trust managers: ".concat(string).toString());
    }
}
