package p539x1;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: x1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C11599a {

    /* JADX INFO: renamed from: a */
    public long f44915a;

    /* JADX INFO: renamed from: b */
    public float f44916b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11599a)) {
            return false;
        }
        C11599a c11599a = (C11599a) obj;
        return this.f44915a == c11599a.f44915a && Float.compare(this.f44916b, c11599a.f44916b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f44916b) + (Long.hashCode(this.f44915a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DataPointAtTime(time=");
        sb2.append(this.f44915a);
        sb2.append(", dataPoint=");
        return AbstractC0073a.m165q(sb2, this.f44916b, ')');
    }
}
