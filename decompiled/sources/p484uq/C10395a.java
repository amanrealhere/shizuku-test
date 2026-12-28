package p484uq;

import com.google.gson.JsonElement;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p376pp.C8245d;
import p566xx.AbstractC12165o;
import p610zc.C13113q;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: uq.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10395a {

    /* JADX INFO: renamed from: a */
    public final String f41624a;

    /* JADX INFO: renamed from: b */
    public final List f41625b;

    /* JADX INFO: renamed from: c */
    public final String f41626c;

    public C10395a(String str, List list, String str2) {
        this.f41624a = str;
        this.f41625b = list;
        this.f41626c = str2;
    }

    /* JADX INFO: renamed from: a */
    public final C10396b m19636a(C13113q signatureObj) {
        JsonElement jsonElementM22587A;
        String strMo3828t;
        String strMo3828t2;
        JsonElement jsonElementM22587A2;
        AbstractC6405j.m14278f(signatureObj, "signatureObj");
        JsonElement jsonElementM22587A3 = signatureObj.m22587A("verifier");
        C13113q c13113qM3825q = jsonElementM22587A3 != null ? jsonElementM22587A3.m3825q() : null;
        C13113q c13113qM3825q2 = (c13113qM3825q == null || (jsonElementM22587A2 = c13113qM3825q.m22587A("publicKey")) == null) ? null : jsonElementM22587A2.m3825q();
        if (c13113qM3825q2 != null && (jsonElementM22587A = c13113qM3825q2.m22587A("rawBytes")) != null && (strMo3828t = jsonElementM22587A.mo3828t()) != null) {
            if (AbstractC12165o.m21648C(strMo3828t)) {
                strMo3828t = null;
            }
            if (strMo3828t != null) {
                JsonElement jsonElementM22587A4 = signatureObj.m22587A("content");
                if (jsonElementM22587A4 != null && (strMo3828t2 = jsonElementM22587A4.mo3828t()) != null) {
                    String str = AbstractC12165o.m21648C(strMo3828t2) ? null : strMo3828t2;
                    if (str != null) {
                        return new C10396b(this.f41624a, strMo3828t, str, this.f41626c);
                    }
                }
                throw new C8245d("Missing spec.dsseV002 signature content", 880100, 0);
            }
        }
        throw new C8245d("Missing spec.dsseV002 signature verifier publicKey rawBytes", 880100, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10395a)) {
            return false;
        }
        C10395a c10395a = (C10395a) obj;
        return AbstractC6405j.m14274b(this.f41624a, c10395a.f41624a) && AbstractC6405j.m14274b(this.f41625b, c10395a.f41625b) && AbstractC6405j.m14274b(this.f41626c, c10395a.f41626c);
    }

    public final int hashCode() {
        return this.f41626c.hashCode() + AbstractC8471a.m17541b(this.f41624a.hashCode() * 31, 31, this.f41625b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BodyStructuralDetails(payloadHash=");
        sb2.append(this.f41624a);
        sb2.append(", signatureCandidates=");
        sb2.append(this.f41625b);
        sb2.append(", payloadType=");
        return AbstractC0073a.m167s(sb2, this.f41626c, ")");
    }
}
