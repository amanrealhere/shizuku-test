package p342oc;

/* JADX INFO: renamed from: oc.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7868p extends AbstractC7874v {

    /* JADX INFO: renamed from: a */
    public final C7873u f32737a;

    /* JADX INFO: renamed from: b */
    public final C7870r f32738b;

    public AbstractC7868p(C7873u c7873u, C7870r c7870r) {
        if (c7873u == null) {
            throw new NullPointerException("definingClass == null");
        }
        this.f32737a = c7873u;
        this.f32738b = c7870r;
    }

    @Override // p392qc.InterfaceC8568i
    /* JADX INFO: renamed from: a */
    public final String mo13896a() {
        return this.f32737a.f32748a.mo13896a() + '.' + this.f32738b.mo13896a();
    }

    public final boolean equals(Object obj) {
        if (obj != null && getClass() == obj.getClass()) {
            AbstractC7868p abstractC7868p = (AbstractC7868p) obj;
            if (this.f32737a.equals(abstractC7868p.f32737a) && this.f32738b.equals(abstractC7868p.f32738b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f32738b.hashCode() ^ (this.f32737a.hashCode() * 31);
    }

    public final String toString() {
        return mo16606e() + '{' + mo13896a() + '}';
    }
}
