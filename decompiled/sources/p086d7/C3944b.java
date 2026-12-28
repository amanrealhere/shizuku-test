package p086d7;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: d7.b */
/* JADX INFO: loaded from: classes.dex */
public final class C3944b extends AbstractC3945c {

    /* JADX INFO: renamed from: a */
    public final int f20554a;

    public C3944b(int i11) {
        this.f20554a = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3944b) && this.f20554a == ((C3944b) obj).f20554a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f20554a);
    }

    public final String toString() {
        return AbstractC0073a.m166r(new StringBuilder("ConstraintsNotMet(reason="), this.f20554a, ')');
    }
}
