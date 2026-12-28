package p319n8;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: n8.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7514b {

    /* JADX INFO: renamed from: a */
    public final String f31382a;

    public C7514b(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f31382a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7514b)) {
            return false;
        }
        return this.f31382a.equals(((C7514b) obj).f31382a);
    }

    public final int hashCode() {
        return this.f31382a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return AbstractC0073a.m167s(new StringBuilder("Encoding{name=\""), this.f31382a, "\"}");
    }
}
