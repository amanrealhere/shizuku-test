package p135f1;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: f1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C4510c {

    /* JADX INFO: renamed from: a */
    public final float f22159a;

    public C4510c(float f11) {
        this.f22159a = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4510c) && Float.compare(this.f22159a, ((C4510c) obj).f22159a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f22159a);
    }

    public final String toString() {
        return AbstractC0073a.m165q(new StringBuilder("Vertical(bias="), this.f22159a, ')');
    }
}
