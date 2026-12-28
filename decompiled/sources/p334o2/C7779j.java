package p334o2;

/* JADX INFO: renamed from: o2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C7779j {

    /* JADX INFO: renamed from: a */
    public final int f32539a;

    public final boolean equals(Object obj) {
        if (obj instanceof C7779j) {
            return this.f32539a == ((C7779j) obj).f32539a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f32539a);
    }

    public final String toString() {
        int i11 = this.f32539a;
        if (i11 == 0) {
            return "None";
        }
        if (i11 == 1) {
            return "All";
        }
        if (i11 == 2) {
            return "Weight";
        }
        return i11 == 3 ? "Style" : "Invalid";
    }
}
