package p342oc;

/* JADX INFO: renamed from: oc.r */
/* JADX INFO: loaded from: classes.dex */
public final class C7870r extends AbstractC7853a {

    /* JADX INFO: renamed from: a */
    public final C7872t f32741a;

    /* JADX INFO: renamed from: b */
    public final C7872t f32742b;

    static {
        new C7870r(new C7872t("TYPE"), new C7872t("Ljava/lang/Class;"));
    }

    public C7870r(C7872t c7872t, C7872t c7872t2) {
        this.f32741a = c7872t;
        this.f32742b = c7872t2;
    }

    @Override // p392qc.InterfaceC8568i
    /* JADX INFO: renamed from: a */
    public final String mo13896a() {
        return this.f32741a.mo13896a() + ':' + this.f32742b.mo13896a();
    }

    @Override // p342oc.AbstractC7853a
    /* JADX INFO: renamed from: d */
    public final int mo16605d(AbstractC7853a abstractC7853a) {
        C7870r c7870r = (C7870r) abstractC7853a;
        int iCompareTo = this.f32741a.compareTo(c7870r.f32741a);
        return iCompareTo != 0 ? iCompareTo : this.f32742b.compareTo(c7870r.f32742b);
    }

    @Override // p342oc.AbstractC7853a
    /* JADX INFO: renamed from: e */
    public final String mo16606e() {
        return "nat";
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7870r)) {
            return false;
        }
        C7870r c7870r = (C7870r) obj;
        return this.f32741a.equals(c7870r.f32741a) && this.f32742b.equals(c7870r.f32742b);
    }

    public final int hashCode() {
        return this.f32742b.f32744a.hashCode() ^ (this.f32741a.f32744a.hashCode() * 31);
    }

    public final String toString() {
        return "nat{" + mo13896a() + '}';
    }
}
