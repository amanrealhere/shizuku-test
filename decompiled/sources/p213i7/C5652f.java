package p213i7;

import android.net.NetworkRequest;
import kotlin.jvm.internal.AbstractC6405j;
import p606z6.C13066y;

/* JADX INFO: renamed from: i7.f */
/* JADX INFO: loaded from: classes.dex */
public final class C5652f {

    /* JADX INFO: renamed from: b */
    public static final String f25754b;

    /* JADX INFO: renamed from: a */
    public final Object f25755a;

    static {
        String strM22548g = C13066y.m22548g("NetworkRequestCompat");
        AbstractC6405j.m14277e(strM22548g, "tagWithPrefix(...)");
        f25754b = strM22548g;
    }

    public C5652f(NetworkRequest networkRequest) {
        this.f25755a = networkRequest;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5652f) && AbstractC6405j.m14274b(this.f25755a, ((C5652f) obj).f25755a);
    }

    public final int hashCode() {
        Object obj = this.f25755a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "NetworkRequestCompat(wrapped=" + this.f25755a + ')';
    }
}
