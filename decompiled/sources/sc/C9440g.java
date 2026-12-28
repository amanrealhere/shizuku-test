package sc;

/* JADX INFO: renamed from: sc.g */
/* JADX INFO: loaded from: classes.dex */
public final class C9440g {

    /* JADX INFO: renamed from: a */
    public final Class f38851a;

    /* JADX INFO: renamed from: b */
    public final boolean f38852b;

    public C9440g(Class cls, boolean z9) {
        this.f38851a = cls;
        this.f38852b = z9;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C9440g) {
            C9440g c9440g = (C9440g) obj;
            if (c9440g.f38851a.equals(this.f38851a) && c9440g.f38852b == this.f38852b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f38852b).hashCode() ^ ((this.f38851a.hashCode() ^ 1000003) * 1000003);
    }
}
