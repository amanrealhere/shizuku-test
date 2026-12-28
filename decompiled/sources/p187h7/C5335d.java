package p187h7;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: h7.d */
/* JADX INFO: loaded from: classes.dex */
public final class C5335d {

    /* JADX INFO: renamed from: a */
    public final String f24723a;

    /* JADX INFO: renamed from: b */
    public final Long f24724b;

    public C5335d(String str, Long l11) {
        this.f24723a = str;
        this.f24724b = l11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5335d)) {
            return false;
        }
        C5335d c5335d = (C5335d) obj;
        return AbstractC6405j.m14274b(this.f24723a, c5335d.f24723a) && AbstractC6405j.m14274b(this.f24724b, c5335d.f24724b);
    }

    public final int hashCode() {
        int iHashCode = this.f24723a.hashCode() * 31;
        Long l11 = this.f24724b;
        return iHashCode + (l11 == null ? 0 : l11.hashCode());
    }

    public final String toString() {
        return "Preference(key=" + this.f24723a + ", value=" + this.f24724b + ')';
    }
}
