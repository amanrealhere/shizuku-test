package p555xm;

import java.security.KeyStore;
import java.security.cert.X509Certificate;
import java.util.Enumeration;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import p334o2.C7783n;
import p474u9.AbstractC10217o7;

/* JADX INFO: renamed from: xm.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12034a {

    /* JADX INFO: renamed from: a */
    public static final C7783n f45834a;

    static {
        C7783n c7783n = new C7783n();
        try {
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(null, null);
            KeyStore keyStore2 = KeyStore.getInstance("AndroidCAStore");
            keyStore2.load(null, null);
            Enumeration<String> enumerationAliases = keyStore2.aliases();
            while (enumerationAliases.hasMoreElements()) {
                String strNextElement = enumerationAliases.nextElement();
                X509Certificate x509Certificate = (X509Certificate) keyStore2.getCertificate(strNextElement);
                if (strNextElement.startsWith("system:")) {
                    keyStore.setCertificateEntry(strNextElement, x509Certificate);
                }
            }
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(keyStore);
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            c7783n.f32546a = sSLContext;
            sSLContext.init(null, trustManagerFactory.getTrustManagers(), null);
            AbstractC10217o7.m19478d("pinning success");
        } catch (Exception e2) {
            AbstractC10217o7.m19482h("pinning fail : " + e2.getMessage());
        }
        f45834a = c7783n;
    }
}
