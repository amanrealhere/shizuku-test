package p079d0;

import p299m1.C7056j0;
import p494v2.C10644e;

/* JADX INFO: renamed from: d0.p */
/* JADX INFO: loaded from: classes.dex */
public final class C3663p {

    /* JADX INFO: renamed from: a */
    public final float f19709a;

    /* JADX INFO: renamed from: b */
    public final C7056j0 f19710b;

    public C3663p(float f11, C7056j0 c7056j0) {
        this.f19709a = f11;
        this.f19710b = c7056j0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3663p)) {
            return false;
        }
        C3663p c3663p = (C3663p) obj;
        return C10644e.m19969a(this.f19709a, c3663p.f19709a) && this.f19710b.equals(c3663p.f19710b);
    }

    public final int hashCode() {
        return this.f19710b.hashCode() + (Float.hashCode(this.f19709a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ((Object) C10644e.m19970b(this.f19709a)) + ", brush=" + this.f19710b + ')';
    }
}
