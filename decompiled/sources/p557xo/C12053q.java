package p557xo;

/* JADX INFO: renamed from: xo.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C12053q extends AbstractC12055s {

    /* JADX INFO: renamed from: a */
    public final C12052p f45897a;

    /* JADX INFO: renamed from: b */
    public final EnumC12057u f45898b = EnumC12057u.SYSTEM;

    public C12053q(C12052p c12052p) {
        this.f45897a = c12052p;
    }

    @Override // p557xo.AbstractC12055s
    /* JADX INFO: renamed from: a */
    public final EnumC12057u mo21478a() {
        return this.f45898b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12053q) && this.f45897a.equals(((C12053q) obj).f45897a);
    }

    public final int hashCode() {
        return this.f45897a.hashCode() * 961;
    }

    public final String toString() {
        return "System(content=" + this.f45897a + ", name=null, extraFields=null)";
    }
}
