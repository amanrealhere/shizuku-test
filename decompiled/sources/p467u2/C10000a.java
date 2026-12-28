package p467u2;

/* JADX INFO: renamed from: u2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10000a {

    /* JADX INFO: renamed from: a */
    public final float f40931a;

    public final boolean equals(Object obj) {
        if (obj instanceof C10000a) {
            return Float.compare(this.f40931a, ((C10000a) obj).f40931a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f40931a);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.f40931a + ')';
    }
}
