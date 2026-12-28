package dz;

import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import org.conscrypt.Conscrypt;
import p513vy.EnumC10856c0;

/* JADX INFO: renamed from: dz.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4084g extends C4090m {

    /* JADX INFO: renamed from: d */
    public static final boolean f20973d;

    /* JADX INFO: renamed from: c */
    public final Provider f20974c;

    static {
        boolean z9 = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, AbstractC4082e.class.getClassLoader());
            if (Conscrypt.isAvailable() && AbstractC4082e.m11526a()) {
                z9 = true;
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        f20973d = z9;
    }

    public C4084g() {
        Provider providerNewProvider = Conscrypt.newProvider();
        AbstractC6405j.m14277e(providerNewProvider, "newProvider()");
        this.f20974c = providerNewProvider;
    }

    @Override // dz.C4090m
    /* JADX INFO: renamed from: d */
    public final void mo11520d(SSLSocket sSLSocket, String str, List protocols) {
        AbstractC6405j.m14278f(protocols, "protocols");
        if (Conscrypt.isConscrypt(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            ArrayList arrayList = new ArrayList();
            for (Object obj : protocols) {
                if (((EnumC10856c0) obj) != EnumC10856c0.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((EnumC10856c0) it.next()).toString());
            }
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) arrayList2.toArray(new String[0]));
        }
    }

    @Override // dz.C4090m
    /* JADX INFO: renamed from: e */
    public final String mo11521e(SSLSocket sSLSocket) {
        if (Conscrypt.isConscrypt(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // dz.C4090m
    /* JADX INFO: renamed from: h */
    public final SSLContext mo11524h() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS", this.f20974c);
        AbstractC6405j.m14277e(sSLContext, "getInstance(\"TLS\", provider)");
        return sSLContext;
    }

    @Override // dz.C4090m
    /* JADX INFO: renamed from: i */
    public final SSLSocketFactory mo11527i(X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, KeyManagementException {
        SSLContext sSLContextMo11524h = mo11524h();
        sSLContextMo11524h.init(null, new TrustManager[]{x509TrustManager}, null);
        SSLSocketFactory socketFactory = sSLContextMo11524h.getSocketFactory();
        AbstractC6405j.m14277e(socketFactory, "newSSLContext().apply {\n…null)\n    }.socketFactory");
        return socketFactory;
    }

    @Override // dz.C4090m
    /* JADX INFO: renamed from: j */
    public final X509TrustManager mo11525j() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        AbstractC6405j.m14275c(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                AbstractC6405j.m14276d(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
                Conscrypt.setHostnameVerifier(x509TrustManager, C4083f.f20972a);
                return x509TrustManager;
            }
        }
        String string = Arrays.toString(trustManagers);
        AbstractC6405j.m14277e(string, "toString(this)");
        throw new IllegalStateException("Unexpected default trust managers: ".concat(string).toString());
    }
}
