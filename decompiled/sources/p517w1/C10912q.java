package p517w1;

/* JADX INFO: renamed from: w1.q */
/* JADX INFO: loaded from: classes.dex */
public final class C10912q {

    /* JADX INFO: renamed from: a */
    public final int f43497a;

    public final boolean equals(Object obj) {
        if (obj instanceof C10912q) {
            return this.f43497a == ((C10912q) obj).f43497a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f43497a);
    }

    public final String toString() {
        return "PointerKeyboardModifiers(packedValue=" + this.f43497a + ')';
    }
}
