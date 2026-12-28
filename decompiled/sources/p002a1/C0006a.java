package p002a1;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: a1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0006a {

    /* JADX INFO: renamed from: a */
    public int f30a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0006a) && this.f30a == ((C0006a) obj).f30a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f30a);
    }

    public final String toString() {
        return AbstractC0073a.m166r(new StringBuilder("DeltaCounter(count="), this.f30a, ')');
    }
}
