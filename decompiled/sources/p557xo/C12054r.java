package p557xo;

/* JADX INFO: renamed from: xo.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C12054r extends AbstractC12055s {

    /* JADX INFO: renamed from: a */
    public final C12051o f45899a;

    /* JADX INFO: renamed from: b */
    public final EnumC12057u f45900b = EnumC12057u.USER;

    public C12054r(C12051o c12051o) {
        this.f45899a = c12051o;
    }

    @Override // p557xo.AbstractC12055s
    /* JADX INFO: renamed from: a */
    public final EnumC12057u mo21478a() {
        return this.f45900b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12054r) && this.f45899a.equals(((C12054r) obj).f45899a);
    }

    public final int hashCode() {
        return this.f45899a.f45896a.hashCode() * 961;
    }

    public final String toString() {
        return "User(content=" + this.f45899a + ", name=null, extraFields=null)";
    }
}
