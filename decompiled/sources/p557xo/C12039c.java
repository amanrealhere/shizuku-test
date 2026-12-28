package p557xo;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: xo.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C12039c {

    /* JADX INFO: renamed from: a */
    public final String f45848a;

    /* JADX INFO: renamed from: b */
    public final String f45849b;

    /* JADX INFO: renamed from: c */
    public final Map f45850c;

    public C12039c(String str, String str2, LinkedHashMap linkedHashMap) {
        this.f45848a = str;
        this.f45849b = str2;
        this.f45850c = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12039c)) {
            return false;
        }
        C12039c c12039c = (C12039c) obj;
        return AbstractC6405j.m14274b(this.f45848a, c12039c.f45848a) && AbstractC6405j.m14274b(this.f45849b, c12039c.f45849b) && AbstractC6405j.m14274b(this.f45850c, c12039c.f45850c);
    }

    public final int hashCode() {
        String str = this.f45848a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f45849b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map map = this.f45850c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM17555p = AbstractC8471a.m17555p("Function(name=", this.f45848a, ", arguments=", this.f45849b, ", extraFields=");
        sbM17555p.append(this.f45850c);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
