package p200hv;

/* JADX INFO: renamed from: hv.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C5479h extends C5477f {

    /* JADX INFO: renamed from: d */
    public static final C5479h f25229d = new C5479h(1, 0, 1);

    @Override // p200hv.C5477f
    public final boolean equals(Object obj) {
        if (!(obj instanceof C5479h)) {
            return false;
        }
        if (isEmpty() && ((C5479h) obj).isEmpty()) {
            return true;
        }
        C5479h c5479h = (C5479h) obj;
        return this.f25222a == c5479h.f25222a && this.f25223b == c5479h.f25223b;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m13017f(int i11) {
        return this.f25222a <= i11 && i11 <= this.f25223b;
    }

    @Override // p200hv.C5477f
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f25222a * 31) + this.f25223b;
    }

    @Override // p200hv.C5477f
    public final boolean isEmpty() {
        return this.f25222a > this.f25223b;
    }

    @Override // p200hv.C5477f
    public final String toString() {
        return this.f25222a + ".." + this.f25223b;
    }
}
