package p489uw;

import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12674v1;

/* JADX INFO: renamed from: uw.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10468a {

    /* JADX INFO: renamed from: a */
    public final C10470c f41878a;

    /* JADX INFO: renamed from: b */
    public final C10473f f41879b;

    static {
        C10473f c10473f = AbstractC10475h.f41901f;
        C10470c c10470c = C10470c.f41883c;
        AbstractC12674v1.m22197a(c10473f);
    }

    public C10468a(C10470c packageName, C10473f c10473f) {
        AbstractC6405j.m14278f(packageName, "packageName");
        this.f41878a = packageName;
        this.f41879b = c10473f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10468a)) {
            return false;
        }
        C10468a c10468a = (C10468a) obj;
        return AbstractC6405j.m14274b(this.f41878a, c10468a.f41878a) && this.f41879b.equals(c10468a.f41879b);
    }

    public final int hashCode() {
        return this.f41879b.hashCode() + ((this.f41878a.hashCode() + 527) * 961);
    }

    public final String toString() {
        return AbstractC12172v.m21692m(this.f41878a.f41884a.f41887a, '.', '/') + "/" + this.f41879b;
    }
}
