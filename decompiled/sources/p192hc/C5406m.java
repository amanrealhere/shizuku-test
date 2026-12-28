package p192hc;

import p342oc.C7860h;
import p342oc.C7870r;
import p342oc.C7872t;

/* JADX INFO: renamed from: hc.m */
/* JADX INFO: loaded from: classes.dex */
public final class C5406m {

    /* JADX INFO: renamed from: a */
    public final C5410q f25042a;

    /* JADX INFO: renamed from: b */
    public final String f25043b;

    /* JADX INFO: renamed from: c */
    public final C7860h f25044c;

    public C5406m(C5410q c5410q, C5410q c5410q2, String str) {
        if (c5410q2 == null) {
            throw null;
        }
        this.f25042a = c5410q;
        this.f25043b = str;
        this.f25044c = new C7860h(c5410q.f25074c, new C7870r(new C7872t(str), new C7872t(c5410q2.f25072a)));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5406m)) {
            return false;
        }
        C5406m c5406m = (C5406m) obj;
        return c5406m.f25042a.equals(this.f25042a) && c5406m.f25043b.equals(this.f25043b);
    }

    public final int hashCode() {
        return (this.f25043b.hashCode() * 37) + this.f25042a.f25072a.hashCode();
    }

    public final String toString() {
        return this.f25042a + "." + this.f25043b;
    }
}
