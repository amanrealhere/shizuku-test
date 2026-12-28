package p557xo;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xo.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C12042f {

    /* JADX INFO: renamed from: a */
    public final String f45861a;

    /* JADX INFO: renamed from: b */
    public final Map f45862b;

    public C12042f(String str, LinkedHashMap linkedHashMap) {
        this.f45861a = str;
        this.f45862b = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12042f)) {
            return false;
        }
        C12042f c12042f = (C12042f) obj;
        return AbstractC6405j.m14274b(this.f45861a, c12042f.f45861a) && AbstractC6405j.m14274b(this.f45862b, c12042f.f45862b);
    }

    public final int hashCode() {
        String str = this.f45861a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map map = this.f45862b;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "Metadata(weightVersion=" + this.f45861a + ", extraFields=" + this.f45862b + ")";
    }
}
