package p557xo;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: xo.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C12041e {

    /* JADX INFO: renamed from: a */
    public final String f45856a;

    /* JADX INFO: renamed from: b */
    public final String f45857b;

    /* JADX INFO: renamed from: c */
    public final String f45858c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f45859d;

    /* JADX INFO: renamed from: e */
    public final Map f45860e;

    public C12041e(String str, String str2, String str3, ArrayList arrayList, LinkedHashMap linkedHashMap) {
        this.f45856a = str;
        this.f45857b = str2;
        this.f45858c = str3;
        this.f45859d = arrayList;
        this.f45860e = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12041e)) {
            return false;
        }
        C12041e c12041e = (C12041e) obj;
        return AbstractC6405j.m14274b(this.f45856a, c12041e.f45856a) && AbstractC6405j.m14274b(this.f45857b, c12041e.f45857b) && AbstractC6405j.m14274b(this.f45858c, c12041e.f45858c) && this.f45859d.equals(c12041e.f45859d) && AbstractC6405j.m14274b(this.f45860e, c12041e.f45860e);
    }

    public final int hashCode() {
        String str = this.f45856a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f45857b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f45858c;
        int iHashCode3 = (this.f45859d.hashCode() + ((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        Map map = this.f45860e;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM17555p = AbstractC8471a.m17555p("Delta(role=", this.f45856a, ", content=", this.f45857b, ", refusal=");
        sbM17555p.append(this.f45858c);
        sbM17555p.append(", toolCalls=");
        sbM17555p.append(this.f45859d);
        sbM17555p.append(", extraFields=");
        sbM17555p.append(this.f45860e);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
