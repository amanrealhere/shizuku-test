package p355os;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: os.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C7997u {

    /* JADX INFO: renamed from: b */
    public static final C7997u f33902b;

    /* JADX INFO: renamed from: c */
    public static final C7997u f33903c;

    /* JADX INFO: renamed from: d */
    public static final C7997u f33904d;

    /* JADX INFO: renamed from: e */
    public static final List f33905e;

    /* JADX INFO: renamed from: a */
    public final String f33906a;

    static {
        C7997u c7997u = new C7997u("GET");
        f33902b = c7997u;
        C7997u c7997u2 = new C7997u("POST");
        f33903c = c7997u2;
        C7997u c7997u3 = new C7997u("PUT");
        C7997u c7997u4 = new C7997u("PATCH");
        C7997u c7997u5 = new C7997u("DELETE");
        C7997u c7997u6 = new C7997u("HEAD");
        f33904d = c7997u6;
        f33905e = AbstractC7333p.m15780j(c7997u, c7997u2, c7997u3, c7997u4, c7997u5, c7997u6, new C7997u("OPTIONS"));
    }

    public C7997u(String str) {
        this.f33906a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7997u) && AbstractC6405j.m14274b(this.f33906a, ((C7997u) obj).f33906a);
    }

    public final int hashCode() {
        return this.f33906a.hashCode();
    }

    public final String toString() {
        return AbstractC8471a.m17550k(new StringBuilder("HttpMethod(value="), this.f33906a, ')');
    }
}
