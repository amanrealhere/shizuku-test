package p129ew;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.Collection;
import kotlin.jvm.internal.AbstractC6405j;
import mw.C7381i;
import mw.EnumC7380h;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: ew.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C4326m {

    /* JADX INFO: renamed from: a */
    public final C7381i f21612a;

    /* JADX INFO: renamed from: b */
    public final Collection f21613b;

    /* JADX INFO: renamed from: c */
    public final boolean f21614c;

    /* JADX INFO: renamed from: d */
    public final boolean f21615d;

    public C4326m(C7381i c7381i, Collection collection, int i11) {
        this(c7381i, collection, c7381i.f30985a == EnumC7380h.NOT_NULL, (i11 & 8) == 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4326m)) {
            return false;
        }
        C4326m c4326m = (C4326m) obj;
        return AbstractC6405j.m14274b(this.f21612a, c4326m.f21612a) && AbstractC6405j.m14274b(this.f21613b, c4326m.f21613b) && this.f21614c == c4326m.f21614c && this.f21615d == c4326m.f21615d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f21615d) + AbstractC0073a.m151c((this.f21613b.hashCode() + (this.f21612a.hashCode() * 31)) * 31, 31, this.f21614c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JavaDefaultQualifiers(nullabilityQualifier=");
        sb2.append(this.f21612a);
        sb2.append(", qualifierApplicabilityTypes=");
        sb2.append(this.f21613b);
        sb2.append(", definitelyNotNull=");
        sb2.append(this.f21614c);
        sb2.append(", preferQualifierOverBound=");
        return AbstractC2834b.m8497n(sb2, this.f21615d, ')');
    }

    public C4326m(C7381i c7381i, Collection qualifierApplicabilityTypes, boolean z9, boolean z11) {
        AbstractC6405j.m14278f(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        this.f21612a = c7381i;
        this.f21613b = qualifierApplicabilityTypes;
        this.f21614c = z9;
        this.f21615d = z11;
    }
}
