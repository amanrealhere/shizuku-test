package p009a8;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import p044c4.C1531b;

/* JADX INFO: renamed from: a8.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0175j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f504a;

    /* JADX INFO: renamed from: b */
    public String f505b;

    /* JADX INFO: renamed from: c */
    public String f506c;

    /* JADX INFO: renamed from: a */
    public String m408a(String str) {
        String str2 = this.f506c;
        return str2 == null ? str : str2.concat(str);
    }

    public boolean equals(Object obj) {
        switch (this.f504a) {
            case 0:
                if (!(obj instanceof C1531b)) {
                    return false;
                }
                C1531b c1531b = (C1531b) obj;
                Object obj2 = c1531b.f6231a;
                String str = this.f505b;
                if (obj2 != str && (obj2 == null || !obj2.equals(str))) {
                    return false;
                }
                Object obj3 = c1531b.f6232b;
                String str2 = this.f506c;
                return obj3 == str2 || (obj3 != null && obj3.equals(str2));
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        switch (this.f504a) {
            case 0:
                String str = this.f505b;
                int iHashCode = str == null ? 0 : str.hashCode();
                String str2 = this.f506c;
                return iHashCode ^ (str2 != null ? str2.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.f504a) {
            case 0:
                return "Pair{" + ((Object) this.f505b) + " " + ((Object) this.f506c) + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
            default:
                return super.toString();
        }
    }

    public C0175j(String str, String str2, int i11) {
        this.f504a = i11;
        switch (i11) {
            case 2:
                str.getClass();
                this.f505b = str;
                str2.getClass();
                this.f506c = str2;
                return;
            default:
                Object[] objArr = {str, 23};
                if (!(str.length() <= 23)) {
                    throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
                }
                this.f505b = str;
                this.f506c = (str2 == null || str2.length() <= 0) ? null : str2;
                return;
        }
    }

    public C0175j(String str) {
        this.f504a = 2;
        str.getClass();
        this.f505b = str;
        this.f506c = str;
    }
}
