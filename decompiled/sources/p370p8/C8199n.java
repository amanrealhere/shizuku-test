package p370p8;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;

/* JADX INFO: renamed from: p8.n */
/* JADX INFO: loaded from: classes.dex */
public final class C8199n extends AbstractC8207v {

    /* JADX INFO: renamed from: a */
    public final EnumC8206u f34633a;

    /* JADX INFO: renamed from: b */
    public final EnumC8205t f34634b;

    public C8199n(EnumC8206u enumC8206u, EnumC8205t enumC8205t) {
        this.f34633a = enumC8206u;
        this.f34634b = enumC8205t;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC8207v) {
            AbstractC8207v abstractC8207v = (AbstractC8207v) obj;
            EnumC8206u enumC8206u = this.f34633a;
            if (enumC8206u != null ? enumC8206u.equals(((C8199n) abstractC8207v).f34633a) : ((C8199n) abstractC8207v).f34633a == null) {
                EnumC8205t enumC8205t = this.f34634b;
                if (enumC8205t != null ? enumC8205t.equals(((C8199n) abstractC8207v).f34634b) : ((C8199n) abstractC8207v).f34634b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        EnumC8206u enumC8206u = this.f34633a;
        int iHashCode = ((enumC8206u == null ? 0 : enumC8206u.hashCode()) ^ 1000003) * 1000003;
        EnumC8205t enumC8205t = this.f34634b;
        return iHashCode ^ (enumC8205t != null ? enumC8205t.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f34633a + ", mobileSubtype=" + this.f34634b + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }
}
