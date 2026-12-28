package p451t1;

/* JADX INFO: renamed from: t1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C9700a {

    /* JADX INFO: renamed from: a */
    public final int f40028a;

    public final boolean equals(Object obj) {
        if (obj instanceof C9700a) {
            return this.f40028a == ((C9700a) obj).f40028a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f40028a);
    }

    public final String toString() {
        int i11 = this.f40028a;
        if (i11 == 1) {
            return "Touch";
        }
        return i11 == 2 ? "Keyboard" : "Error";
    }
}
