package p467u2;

/* JADX INFO: renamed from: u2.n */
/* JADX INFO: loaded from: classes.dex */
public final class C10013n {

    /* JADX INFO: renamed from: c */
    public static final C10013n f40952c = new C10013n(2, false);

    /* JADX INFO: renamed from: d */
    public static final C10013n f40953d = new C10013n(1, true);

    /* JADX INFO: renamed from: a */
    public final int f40954a;

    /* JADX INFO: renamed from: b */
    public final boolean f40955b;

    public C10013n(int i11, boolean z9) {
        this.f40954a = i11;
        this.f40955b = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10013n)) {
            return false;
        }
        C10013n c10013n = (C10013n) obj;
        return this.f40954a == c10013n.f40954a && this.f40955b == c10013n.f40955b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f40955b) + (Integer.hashCode(this.f40954a) * 31);
    }

    public final String toString() {
        if (equals(f40952c)) {
            return "TextMotion.Static";
        }
        return equals(f40953d) ? "TextMotion.Animated" : "Invalid";
    }
}
