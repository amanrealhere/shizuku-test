package p467u2;

/* JADX INFO: renamed from: u2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C10008i {

    /* JADX INFO: renamed from: a */
    public final int f40944a;

    /* JADX INFO: renamed from: a */
    public static String m19284a(int i11) {
        if (i11 == 1) {
            return "Ltr";
        }
        if (i11 == 2) {
            return "Rtl";
        }
        if (i11 == 3) {
            return "Content";
        }
        if (i11 == 4) {
            return "ContentOrLtr";
        }
        if (i11 == 5) {
            return "ContentOrRtl";
        }
        return i11 == Integer.MIN_VALUE ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10008i) {
            return this.f40944a == ((C10008i) obj).f40944a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f40944a);
    }

    public final String toString() {
        return m19284a(this.f40944a);
    }
}
