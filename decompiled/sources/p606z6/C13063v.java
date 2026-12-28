package p606z6;

/* JADX INFO: renamed from: z6.v */
/* JADX INFO: loaded from: classes.dex */
public final class C13063v extends AbstractC13064w {

    /* JADX INFO: renamed from: a */
    public final C13038h f48225a;

    public C13063v(C13038h c13038h) {
        this.f48225a = c13038h;
    }

    @Override // p606z6.AbstractC13064w
    /* JADX INFO: renamed from: a */
    public final C13038h mo22544a() {
        return this.f48225a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C13063v.class != obj.getClass()) {
            return false;
        }
        return this.f48225a.equals(((C13063v) obj).f48225a);
    }

    public final int hashCode() {
        return this.f48225a.hashCode() + (C13063v.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Success {mOutputData=" + this.f48225a + '}';
    }
}
