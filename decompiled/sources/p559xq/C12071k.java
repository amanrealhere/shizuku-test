package p559xq;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xq.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C12071k {

    /* JADX INFO: renamed from: a */
    public final List f45949a;

    /* JADX INFO: renamed from: b */
    public final C12072l f45950b;

    public C12071k(List list, C12072l c12072l) {
        this.f45949a = list;
        this.f45950b = c12072l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12071k)) {
            return false;
        }
        C12071k c12071k = (C12071k) obj;
        return AbstractC6405j.m14274b(this.f45949a, c12071k.f45949a) && AbstractC6405j.m14274b(this.f45950b, c12071k.f45950b);
    }

    public final int hashCode() {
        return this.f45950b.hashCode() + (this.f45949a.hashCode() * 31);
    }

    public final String toString() {
        return "MethodConfig(name=" + this.f45949a + ", retryPolicy=" + this.f45950b + ")";
    }
}
