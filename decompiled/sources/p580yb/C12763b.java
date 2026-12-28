package p580yb;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: renamed from: yb.b */
/* JADX INFO: loaded from: classes.dex */
public final class C12763b implements Serializable {

    /* JADX INFO: renamed from: a */
    public final String f47200a;

    /* JADX INFO: renamed from: b */
    public final String f47201b;

    /* JADX INFO: renamed from: c */
    public final String f47202c;

    /* JADX INFO: renamed from: d */
    public final Map f47203d;

    public C12763b(String str, String str2, String str3, Map map) {
        this.f47200a = str;
        this.f47201b = str2;
        this.f47202c = str3;
        this.f47203d = map;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C12763b) {
            C12763b c12763b = (C12763b) obj;
            String str = c12763b.f47202c;
            String str2 = c12763b.f47201b;
            String str3 = c12763b.f47200a;
            String str4 = this.f47200a;
            if (str4 != null ? str4.equals(str3) : str3 == null) {
                String str5 = this.f47201b;
                if (str5 != null ? str5.equals(str2) : str2 == null) {
                    String str6 = this.f47202c;
                    if (str6 != null ? str6.equals(str) : str == null) {
                        if (this.f47203d.equals(c12763b.f47203d)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f47200a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f47201b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f47202c;
        return this.f47203d.hashCode() ^ (((str3 != null ? str3.hashCode() : 0) ^ iHashCode2) * 1000003);
    }

    public final String toString() {
        return "JwtClaims{audience=" + this.f47200a + ", issuer=" + this.f47201b + ", subject=" + this.f47202c + ", additionalClaims=" + this.f47203d + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
