package p513vy;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import mu.AbstractC7333p;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: vy.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C10879r {

    /* JADX INFO: renamed from: a */
    public final EnumC10872k0 f43316a;

    /* JADX INFO: renamed from: b */
    public final C10867i f43317b;

    /* JADX INFO: renamed from: c */
    public final List f43318c;

    /* JADX INFO: renamed from: d */
    public final C6866o f43319d;

    public C10879r(EnumC10872k0 tlsVersion, C10867i c10867i, List list, Function0 function0) {
        AbstractC6405j.m14278f(tlsVersion, "tlsVersion");
        this.f43316a = tlsVersion;
        this.f43317b = c10867i;
        this.f43318c = list;
        this.f43319d = AbstractC11248pe.m20529b(new C10878q(function0));
    }

    /* JADX INFO: renamed from: a */
    public final List m20259a() {
        return (List) this.f43319d.getValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10879r)) {
            return false;
        }
        C10879r c10879r = (C10879r) obj;
        return c10879r.f43316a == this.f43316a && AbstractC6405j.m14274b(c10879r.f43317b, this.f43317b) && AbstractC6405j.m14274b(c10879r.m20259a(), m20259a()) && AbstractC6405j.m14274b(c10879r.f43318c, this.f43318c);
    }

    public final int hashCode() {
        return this.f43318c.hashCode() + ((m20259a().hashCode() + ((this.f43317b.hashCode() + ((this.f43316a.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String type;
        String type2;
        List<Certificate> listM20259a = m20259a();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM20259a, 10));
        for (Certificate certificate : listM20259a) {
            if (certificate instanceof X509Certificate) {
                type2 = ((X509Certificate) certificate).getSubjectDN().toString();
            } else {
                type2 = certificate.getType();
                AbstractC6405j.m14277e(type2, "type");
            }
            arrayList.add(type2);
        }
        String string = arrayList.toString();
        StringBuilder sb2 = new StringBuilder("Handshake{tlsVersion=");
        sb2.append(this.f43316a);
        sb2.append(" cipherSuite=");
        sb2.append(this.f43317b);
        sb2.append(" peerCertificates=");
        sb2.append(string);
        sb2.append(" localCertificates=");
        List<Certificate> list = this.f43318c;
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(list, 10));
        for (Certificate certificate2 : list) {
            if (certificate2 instanceof X509Certificate) {
                type = ((X509Certificate) certificate2).getSubjectDN().toString();
            } else {
                type = certificate2.getType();
                AbstractC6405j.m14277e(type, "type");
            }
            arrayList2.add(type);
        }
        sb2.append(arrayList2);
        sb2.append('}');
        return sb2.toString();
    }
}
