package p204hz;

import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC10952a2;

/* JADX INFO: renamed from: hz.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5539a extends AbstractC10952a2 {

    /* JADX INFO: renamed from: a */
    public final C5540b f25409a;

    public C5539a(C5540b trustRootIndex) {
        AbstractC6405j.m14278f(trustRootIndex, "trustRootIndex");
        this.f25409a = trustRootIndex;
    }

    @Override // p522w9.AbstractC10952a2
    /* JADX INFO: renamed from: a */
    public final List mo11862a(String hostname, List chain) throws SSLPeerUnverifiedException {
        AbstractC6405j.m14278f(chain, "chain");
        AbstractC6405j.m14278f(hostname, "hostname");
        ArrayDeque arrayDeque = new ArrayDeque(chain);
        ArrayList arrayList = new ArrayList();
        Object objRemoveFirst = arrayDeque.removeFirst();
        AbstractC6405j.m14277e(objRemoveFirst, "queue.removeFirst()");
        arrayList.add(objRemoveFirst);
        int i11 = 0;
        boolean z9 = false;
        while (i11 < 9) {
            Object obj = arrayList.get(arrayList.size() - 1);
            AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) obj;
            C5540b c5540b = this.f25409a;
            c5540b.getClass();
            Set set = (Set) c5540b.f25410a.get(x509Certificate.getIssuerX500Principal());
            X509Certificate x509Certificate2 = null;
            Object obj2 = null;
            if (set != null) {
                for (Object obj3 : set) {
                    try {
                        x509Certificate.verify(((X509Certificate) obj3).getPublicKey());
                        obj2 = obj3;
                        break;
                    } catch (Exception unused) {
                    }
                }
                x509Certificate2 = (X509Certificate) obj2;
            }
            if (x509Certificate2 != null) {
                if (arrayList.size() > 1 || !x509Certificate.equals(x509Certificate2)) {
                    arrayList.add(x509Certificate2);
                }
                if (AbstractC6405j.m14274b(x509Certificate2.getIssuerDN(), x509Certificate2.getSubjectDN())) {
                    try {
                        x509Certificate2.verify(x509Certificate2.getPublicKey());
                        return arrayList;
                    } catch (GeneralSecurityException unused2) {
                    }
                }
                z9 = true;
                i11++;
                z9 = z9;
            } else {
                Iterator it = arrayDeque.iterator();
                AbstractC6405j.m14277e(it, "queue.iterator()");
                while (true) {
                    if (!it.hasNext()) {
                        if (!z9) {
                            throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate);
                        }
                        return arrayList;
                    }
                    Object next = it.next();
                    AbstractC6405j.m14276d(next, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    X509Certificate x509Certificate3 = (X509Certificate) next;
                    if (AbstractC6405j.m14274b(x509Certificate.getIssuerDN(), x509Certificate3.getSubjectDN())) {
                        try {
                            x509Certificate.verify(x509Certificate3.getPublicKey());
                            it.remove();
                            arrayList.add(x509Certificate3);
                            break;
                        } catch (GeneralSecurityException unused3) {
                            continue;
                        }
                    }
                }
                i11++;
                z9 = z9;
            }
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C5539a) && AbstractC6405j.m14274b(((C5539a) obj).f25409a, this.f25409a);
    }

    public final int hashCode() {
        return this.f25409a.hashCode();
    }
}
