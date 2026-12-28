package p467u2;

/* JADX INFO: renamed from: u2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C10006g {

    /* JADX INFO: renamed from: a */
    public final int f40940a;

    /* JADX INFO: renamed from: a */
    public static String m19283a(int i11) {
        if (i11 == 1) {
            return "Left";
        }
        if (i11 == 2) {
            return "Right";
        }
        if (i11 == 3) {
            return "Center";
        }
        if (i11 == 4) {
            return "Justify";
        }
        if (i11 == 5) {
            return "Start";
        }
        if (i11 == 6) {
            return "End";
        }
        return i11 == Integer.MIN_VALUE ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10006g) {
            return this.f40940a == ((C10006g) obj).f40940a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f40940a);
    }

    public final String toString() {
        return m19283a(this.f40940a);
    }
}
