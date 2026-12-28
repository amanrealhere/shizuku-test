package p388q7;

/* JADX INFO: renamed from: q7.f */
/* JADX INFO: loaded from: classes.dex */
public final class C8528f extends C8536n {

    /* JADX INFO: renamed from: e */
    public final double f36107e;

    public C8528f(double d11) {
        super(EnumC8537o.IEEE_754_DOUBLE_PRECISION_FLOAT);
        this.f36107e = d11;
    }

    @Override // p388q7.C8536n, p388q7.AbstractC8527e
    public final boolean equals(Object obj) {
        if (obj instanceof C8528f) {
            C8528f c8528f = (C8528f) obj;
            if (super.equals(obj) && this.f36107e == c8528f.f36107e) {
                return true;
            }
        }
        return false;
    }

    @Override // p388q7.C8536n, p388q7.AbstractC8527e
    public final int hashCode() {
        return Double.valueOf(this.f36107e).hashCode() ^ super.hashCode();
    }

    @Override // p388q7.C8536n
    public final String toString() {
        return String.valueOf(this.f36107e);
    }
}
