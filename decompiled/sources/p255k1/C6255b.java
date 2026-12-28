package p255k1;

/* JADX INFO: renamed from: k1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C6255b {

    /* JADX INFO: renamed from: a */
    public final int f27702a;

    /* JADX INFO: renamed from: a */
    public static String m14078a(int i11) {
        if (i11 == 1) {
            return "Next";
        }
        if (i11 == 2) {
            return "Previous";
        }
        if (i11 == 3) {
            return "Left";
        }
        if (i11 == 4) {
            return "Right";
        }
        if (i11 == 5) {
            return "Up";
        }
        if (i11 == 6) {
            return "Down";
        }
        if (i11 == 7) {
            return "Enter";
        }
        return i11 == 8 ? "Exit" : "Invalid FocusDirection";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6255b) {
            return this.f27702a == ((C6255b) obj).f27702a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f27702a);
    }

    public final String toString() {
        return m14078a(this.f27702a);
    }
}
