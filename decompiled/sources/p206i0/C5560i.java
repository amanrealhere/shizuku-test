package p206i0;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: i0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C5560i {

    /* JADX INFO: renamed from: a */
    public final int f25465a;

    /* JADX INFO: renamed from: b */
    public final int f25466b;

    public C5560i(int i11, int i12) {
        this.f25465a = i11;
        this.f25466b = i12;
        if (i11 < 0) {
            throw new IllegalArgumentException("negative start index");
        }
        if (i12 < i11) {
            throw new IllegalArgumentException("end index greater than start");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5560i)) {
            return false;
        }
        C5560i c5560i = (C5560i) obj;
        return this.f25465a == c5560i.f25465a && this.f25466b == c5560i.f25466b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f25466b) + (Integer.hashCode(this.f25465a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Interval(start=");
        sb2.append(this.f25465a);
        sb2.append(", end=");
        return AbstractC0073a.m166r(sb2, this.f25466b, ')');
    }
}
