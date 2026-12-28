package p312n1;

/* JADX INFO: renamed from: n1.s */
/* JADX INFO: loaded from: classes.dex */
public final class C7456s {

    /* JADX INFO: renamed from: a */
    public final double f31204a;

    /* JADX INFO: renamed from: b */
    public final double f31205b;

    /* JADX INFO: renamed from: c */
    public final double f31206c;

    /* JADX INFO: renamed from: d */
    public final double f31207d;

    /* JADX INFO: renamed from: e */
    public final double f31208e;

    /* JADX INFO: renamed from: f */
    public final double f31209f;

    /* JADX INFO: renamed from: g */
    public final double f31210g;

    public /* synthetic */ C7456s(double d11, double d12, double d13, double d14, double d15) {
        this(d11, d12, d13, d14, d15, 0.0d, 0.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7456s)) {
            return false;
        }
        C7456s c7456s = (C7456s) obj;
        return Double.compare(this.f31204a, c7456s.f31204a) == 0 && Double.compare(this.f31205b, c7456s.f31205b) == 0 && Double.compare(this.f31206c, c7456s.f31206c) == 0 && Double.compare(this.f31207d, c7456s.f31207d) == 0 && Double.compare(this.f31208e, c7456s.f31208e) == 0 && Double.compare(this.f31209f, c7456s.f31209f) == 0 && Double.compare(this.f31210g, c7456s.f31210g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f31210g) + ((Double.hashCode(this.f31209f) + ((Double.hashCode(this.f31208e) + ((Double.hashCode(this.f31207d) + ((Double.hashCode(this.f31206c) + ((Double.hashCode(this.f31205b) + (Double.hashCode(this.f31204a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.f31204a + ", a=" + this.f31205b + ", b=" + this.f31206c + ", c=" + this.f31207d + ", d=" + this.f31208e + ", e=" + this.f31209f + ", f=" + this.f31210g + ')';
    }

    public C7456s(double d11, double d12, double d13, double d14, double d15, double d16, double d17) {
        this.f31204a = d11;
        this.f31205b = d12;
        this.f31206c = d13;
        this.f31207d = d14;
        this.f31208e = d15;
        this.f31209f = d16;
        this.f31210g = d17;
        if (Double.isNaN(d12) || Double.isNaN(d13) || Double.isNaN(d14) || Double.isNaN(d15) || Double.isNaN(d16) || Double.isNaN(d17) || Double.isNaN(d11)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d15 < 0.0d || d15 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d15);
        }
        if (d15 == 0.0d && (d12 == 0.0d || d11 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d15 >= 1.0d && d14 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d12 == 0.0d || d11 == 0.0d) && d14 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d14 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d12 < 0.0d || d11 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }
}
