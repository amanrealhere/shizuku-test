package p023b0;

/* JADX INFO: renamed from: b0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0962f {

    /* JADX INFO: renamed from: a */
    public float f4039a;

    /* JADX INFO: renamed from: b */
    public float f4040b;

    /* JADX INFO: renamed from: a */
    public C0961e m2502a(float f11) {
        double dM2503b = m2503b(f11);
        double d11 = AbstractC0963g.f4041a;
        double d12 = d11 - 1.0d;
        return new C0961e(f11, (float) (Math.exp((d11 / d12) * dM2503b) * ((double) (this.f4039a * this.f4040b))), (long) (Math.exp(dM2503b / d12) * 1000.0d));
    }

    /* JADX INFO: renamed from: b */
    public double m2503b(float f11) {
        float[] fArr = AbstractC0958b.f4032a;
        return Math.log(((double) (Math.abs(f11) * 0.35f)) / ((double) (this.f4039a * this.f4040b)));
    }
}
