package h20;

import java.security.spec.AlgorithmParameterSpec;
import p410qz.C8783q;
import tz.AbstractC9931d;
import tz.C9932e;
import tz.C9933f;
import tz.InterfaceC9928a;

/* JADX INFO: renamed from: h20.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C5292i implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: a */
    public final C5294k f24530a;

    /* JADX INFO: renamed from: b */
    public final String f24531b;

    /* JADX INFO: renamed from: c */
    public final String f24532c;

    /* JADX INFO: renamed from: d */
    public final String f24533d;

    public C5292i(C5294k c5294k) {
        this.f24530a = c5294k;
        this.f24532c = InterfaceC9928a.f40647o.m18019E();
        this.f24533d = null;
    }

    /* JADX INFO: renamed from: a */
    public static C5292i m12757a(C9933f c9933f) {
        C8783q c8783q = c9933f.f40670c;
        C8783q c8783q2 = c9933f.f40669b;
        C8783q c8783q3 = c9933f.f40668a;
        if (c8783q != null) {
            return new C5292i(c8783q3.m18019E(), c8783q2.m18019E(), c9933f.f40670c.m18019E());
        }
        return c8783q2 != null ? new C5292i(c8783q3.m18019E(), c8783q2.m18019E(), null) : new C5292i(c8783q3.m18019E(), null, null);
    }

    public final boolean equals(Object obj) {
        Object obj2;
        String str;
        if (obj instanceof C5292i) {
            C5292i c5292i = (C5292i) obj;
            if (this.f24530a.equals(c5292i.f24530a) && ((str = this.f24532c) == (obj2 = c5292i.f24532c) || (str != null && str.equals(obj2)))) {
                Object obj3 = c5292i.f24533d;
                String str2 = this.f24533d;
                if (str2 == obj3) {
                    return true;
                }
                if (str2 != null && str2.equals(obj3)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f24530a.hashCode() ^ this.f24532c.hashCode();
        String str = this.f24533d;
        return (str != null ? str.hashCode() : 0) ^ iHashCode;
    }

    public C5292i(String str, String str2, String str3) {
        C8783q c8783qM18016L = C8783q.m18016L(str);
        if (c8783qM18016L == null && (c8783qM18016L = (C8783q) AbstractC9931d.f40663a.get(str)) != null) {
            str = c8783qM18016L.m18019E();
        }
        C9932e c9932e = c8783qM18016L != null ? (C9932e) AbstractC9931d.f40664b.get(c8783qM18016L) : null;
        if (c9932e == null) {
            throw new IllegalArgumentException("no key parameter set for passed in name/OID.");
        }
        this.f24530a = new C5294k(c9932e.f40665a.m17998C(), c9932e.f40666b.m17998C(), c9932e.f40667c.m17998C());
        this.f24531b = str;
        this.f24532c = str2;
        this.f24533d = str3;
    }
}
