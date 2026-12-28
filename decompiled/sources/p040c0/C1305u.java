package p040c0;

/* JADX INFO: renamed from: c0.u */
/* JADX INFO: loaded from: classes.dex */
public final class C1305u {

    /* JADX INFO: renamed from: a */
    public double f5395a;

    /* JADX INFO: renamed from: b */
    public double f5396b;

    public C1305u(double d11, double d12) {
        this.f5395a = d11;
        this.f5396b = d12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1305u)) {
            return false;
        }
        C1305u c1305u = (C1305u) obj;
        return Double.compare(this.f5395a, c1305u.f5395a) == 0 && Double.compare(this.f5396b, c1305u.f5396b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f5396b) + (Double.hashCode(this.f5395a) * 31);
    }

    public final String toString() {
        return "ComplexDouble(_real=" + this.f5395a + ", _imaginary=" + this.f5396b + ')';
    }
}
