package p489uw;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: uw.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C10470c {

    /* JADX INFO: renamed from: c */
    public static final C10470c f41883c = new C10470c("");

    /* JADX INFO: renamed from: a */
    public final C10471d f41884a;

    /* JADX INFO: renamed from: b */
    public transient C10470c f41885b;

    public C10470c(String fqName) {
        AbstractC6405j.m14278f(fqName, "fqName");
        this.f41884a = new C10471d(fqName, this);
    }

    /* JADX INFO: renamed from: a */
    public final C10470c m19760a(C10473f name) {
        AbstractC6405j.m14278f(name, "name");
        return new C10470c(this.f41884a.m19763a(name), this);
    }

    /* JADX INFO: renamed from: b */
    public final C10470c m19761b() {
        C10470c c10470c = this.f41885b;
        if (c10470c != null) {
            return c10470c;
        }
        C10471d c10471d = this.f41884a;
        if (c10471d.m19765c()) {
            throw new IllegalStateException("root");
        }
        C10470c c10470c2 = new C10470c(c10471d.m19767e());
        this.f41885b = c10470c2;
        return c10470c2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10470c) {
            return AbstractC6405j.m14274b(this.f41884a, ((C10470c) obj).f41884a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f41884a.f41887a.hashCode();
    }

    public final String toString() {
        return this.f41884a.toString();
    }

    public C10470c(C10471d c10471d) {
        this.f41884a = c10471d;
    }

    public C10470c(C10471d c10471d, C10470c c10470c) {
        this.f41884a = c10471d;
        this.f41885b = c10470c;
    }
}
