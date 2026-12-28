package p187h7;

import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: h7.k */
/* JADX INFO: loaded from: classes.dex */
public final class C5342k {

    /* JADX INFO: renamed from: a */
    public final String f24739a;

    /* JADX INFO: renamed from: b */
    public final int f24740b;

    public C5342k(String workSpecId, int i11) {
        AbstractC6405j.m14278f(workSpecId, "workSpecId");
        this.f24739a = workSpecId;
        this.f24740b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5342k)) {
            return false;
        }
        C5342k c5342k = (C5342k) obj;
        return AbstractC6405j.m14274b(this.f24739a, c5342k.f24739a) && this.f24740b == c5342k.f24740b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f24740b) + (this.f24739a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WorkGenerationalId(workSpecId=");
        sb2.append(this.f24739a);
        sb2.append(", generation=");
        return AbstractC0073a.m166r(sb2, this.f24740b, ')');
    }
}
