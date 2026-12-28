package p606z6;

/* JADX INFO: renamed from: z6.t */
/* JADX INFO: loaded from: classes.dex */
public final class C13061t extends AbstractC13064w {

    /* JADX INFO: renamed from: a */
    public final C13038h f48224a;

    public C13061t(C13038h c13038h) {
        this.f48224a = c13038h;
    }

    @Override // p606z6.AbstractC13064w
    /* JADX INFO: renamed from: a */
    public final C13038h mo22544a() {
        return this.f48224a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C13061t.class != obj.getClass()) {
            return false;
        }
        return this.f48224a.equals(((C13061t) obj).f48224a);
    }

    public final int hashCode() {
        return this.f48224a.hashCode() + (C13061t.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Failure {mOutputData=" + this.f48224a + '}';
    }

    public C13061t() {
        this(C13038h.f48185b);
    }
}
