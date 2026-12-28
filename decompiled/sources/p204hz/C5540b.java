package p204hz;

import java.security.cert.X509Certificate;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: hz.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5540b {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f25410a;

    public C5540b(X509Certificate... caCerts) {
        AbstractC6405j.m14278f(caCerts, "caCerts");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (X509Certificate x509Certificate : caCerts) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            AbstractC6405j.m14277e(subjectX500Principal, "caCert.subjectX500Principal");
            Object linkedHashSet = linkedHashMap.get(subjectX500Principal);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                linkedHashMap.put(subjectX500Principal, linkedHashSet);
            }
            ((Set) linkedHashSet).add(x509Certificate);
        }
        this.f25410a = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C5540b) && AbstractC6405j.m14274b(((C5540b) obj).f25410a, this.f25410a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f25410a.hashCode();
    }
}
