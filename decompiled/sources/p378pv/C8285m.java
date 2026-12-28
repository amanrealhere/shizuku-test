package p378pv;

import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: pv.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C8285m {

    /* JADX INFO: renamed from: a */
    public final AbstractC8284l f34863a;

    /* JADX INFO: renamed from: b */
    public final int f34864b;

    public C8285m(AbstractC8284l abstractC8284l, int i11) {
        this.f34863a = abstractC8284l;
        this.f34864b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8285m)) {
            return false;
        }
        C8285m c8285m = (C8285m) obj;
        return AbstractC6405j.m14274b(this.f34863a, c8285m.f34863a) && this.f34864b == c8285m.f34864b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f34864b) + (this.f34863a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KindWithArity(kind=");
        sb2.append(this.f34863a);
        sb2.append(", arity=");
        return AbstractC0073a.m166r(sb2, this.f34864b, ')');
    }
}
