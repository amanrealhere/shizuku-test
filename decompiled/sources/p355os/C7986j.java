package p355os;

import java.util.Locale;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: os.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C7986j {

    /* JADX INFO: renamed from: a */
    public final String f33891a;

    /* JADX INFO: renamed from: b */
    public final String f33892b;

    public C7986j(String name, String value) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(value, "value");
        this.f33891a = name;
        this.f33892b = value;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7986j)) {
            return false;
        }
        C7986j c7986j = (C7986j) obj;
        return AbstractC12172v.m21687h(c7986j.f33891a, this.f33891a, true) && AbstractC12172v.m21687h(c7986j.f33892b, this.f33892b, true);
    }

    public final int hashCode() {
        Locale locale = Locale.ROOT;
        String lowerCase = this.f33891a.toLowerCase(locale);
        AbstractC6405j.m14277e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.f33892b.toLowerCase(locale);
        AbstractC6405j.m14277e(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase2.hashCode() + (iHashCode * 31) + iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HeaderValueParam(name=");
        sb2.append(this.f33891a);
        sb2.append(", value=");
        return AbstractC0073a.m167s(sb2, this.f33892b, ", escapeValue=false)");
    }
}
