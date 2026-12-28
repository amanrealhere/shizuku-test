package p012ab;

/* JADX INFO: renamed from: ab.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0190b {

    /* JADX INFO: renamed from: a */
    public final int f560a;

    /* JADX INFO: renamed from: a */
    public static String m462a(int i11) {
        return "FloatingPaneMode(type=" + i11 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0190b) {
            return this.f560a == ((C0190b) obj).f560a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f560a);
    }

    public final String toString() {
        return m462a(this.f560a);
    }
}
