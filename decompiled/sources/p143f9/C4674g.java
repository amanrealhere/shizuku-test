package p143f9;

/* JADX INFO: renamed from: f9.g */
/* JADX INFO: loaded from: classes.dex */
public final class C4674g {

    /* JADX INFO: renamed from: a */
    public final Object f22886a;

    /* JADX INFO: renamed from: b */
    public final String f22887b;

    public C4674g(Object obj, String str) {
        this.f22886a = obj;
        this.f22887b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4674g)) {
            return false;
        }
        C4674g c4674g = (C4674g) obj;
        return this.f22886a == c4674g.f22886a && this.f22887b.equals(c4674g.f22887b);
    }

    public final int hashCode() {
        return this.f22887b.hashCode() + (System.identityHashCode(this.f22886a) * 31);
    }
}
