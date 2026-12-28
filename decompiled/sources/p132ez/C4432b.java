package p132ez;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC10952a2;

/* JADX INFO: renamed from: ez.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4432b extends AbstractC10952a2 {

    /* JADX INFO: renamed from: a */
    public final X509TrustManager f21949a;

    /* JADX INFO: renamed from: b */
    public final X509TrustManagerExtensions f21950b;

    public C4432b(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        this.f21949a = x509TrustManager;
        this.f21950b = x509TrustManagerExtensions;
    }

    @Override // p522w9.AbstractC10952a2
    /* JADX INFO: renamed from: a */
    public final List mo11862a(String hostname, List chain) throws SSLPeerUnverifiedException {
        AbstractC6405j.m14278f(chain, "chain");
        AbstractC6405j.m14278f(hostname, "hostname");
        try {
            List<X509Certificate> listCheckServerTrusted = this.f21950b.checkServerTrusted((X509Certificate[]) chain.toArray(new X509Certificate[0]), "RSA", hostname);
            AbstractC6405j.m14277e(listCheckServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return listCheckServerTrusted;
        } catch (CertificateException e2) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e2.getMessage());
            sSLPeerUnverifiedException.initCause(e2);
            throw sSLPeerUnverifiedException;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C4432b) && ((C4432b) obj).f21949a == this.f21949a;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f21949a);
    }
}
