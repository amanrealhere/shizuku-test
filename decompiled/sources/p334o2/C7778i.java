package p334o2;

/* JADX INFO: renamed from: o2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C7778i {

    /* JADX INFO: renamed from: a */
    public final int f32538a;

    public final boolean equals(Object obj) {
        if (obj instanceof C7778i) {
            return this.f32538a == ((C7778i) obj).f32538a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f32538a);
    }

    public final String toString() {
        int i11 = this.f32538a;
        if (i11 == 0) {
            return "Normal";
        }
        return i11 == 1 ? "Italic" : "Invalid";
    }
}
