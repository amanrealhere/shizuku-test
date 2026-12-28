package p012ab;

/* JADX INFO: renamed from: ab.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0191c {

    /* JADX INFO: renamed from: a */
    public final int f561a;

    /* JADX INFO: renamed from: a */
    public static String m463a(int i11) {
        return "FloatingPaneState(state=" + i11 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0191c) {
            return this.f561a == ((C0191c) obj).f561a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f561a);
    }

    public final String toString() {
        return m463a(this.f561a);
    }
}
