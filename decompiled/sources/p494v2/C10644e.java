package p494v2;

/* JADX INFO: renamed from: v2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C10644e implements Comparable {

    /* JADX INFO: renamed from: a */
    public final float f42520a;

    /* JADX INFO: renamed from: a */
    public static final boolean m19969a(float f11, float f12) {
        return Float.compare(f11, f12) == 0;
    }

    /* JADX INFO: renamed from: b */
    public static String m19970b(float f11) {
        if (Float.isNaN(f11)) {
            return "Dp.Unspecified";
        }
        return f11 + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.f42520a, ((C10644e) obj).f42520a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10644e) {
            return Float.compare(this.f42520a, ((C10644e) obj).f42520a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f42520a);
    }

    public final String toString() {
        return m19970b(this.f42520a);
    }
}
