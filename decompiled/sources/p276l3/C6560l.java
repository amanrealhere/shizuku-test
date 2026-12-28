package p276l3;

/* JADX INFO: renamed from: l3.l */
/* JADX INFO: loaded from: classes.dex */
public final class C6560l {

    /* JADX INFO: renamed from: k */
    public static final C6560l f28708k;

    /* JADX INFO: renamed from: a */
    public final float f28709a;

    /* JADX INFO: renamed from: b */
    public final float f28710b;

    /* JADX INFO: renamed from: c */
    public final float f28711c;

    /* JADX INFO: renamed from: d */
    public final float f28712d;

    /* JADX INFO: renamed from: e */
    public final float f28713e;

    /* JADX INFO: renamed from: f */
    public final float f28714f;

    /* JADX INFO: renamed from: g */
    public final float[] f28715g;

    /* JADX INFO: renamed from: h */
    public final float f28716h;

    /* JADX INFO: renamed from: i */
    public final float f28717i;

    /* JADX INFO: renamed from: j */
    public final float f28718j;

    static {
        float fM14608m = (float) ((((double) AbstractC6550b.m14608m()) * 63.66197723675813d) / 100.0d);
        float[] fArr = AbstractC6550b.f28685c;
        float f11 = fArr[0];
        float[][] fArr2 = AbstractC6550b.f28683a;
        float[] fArr3 = fArr2[0];
        float f12 = fArr3[0] * f11;
        float f13 = fArr[1];
        float f14 = (fArr3[1] * f13) + f12;
        float f15 = fArr[2];
        float f16 = (fArr3[2] * f15) + f14;
        float[] fArr4 = fArr2[1];
        float f17 = (fArr4[2] * f15) + (fArr4[1] * f13) + (fArr4[0] * f11);
        float[] fArr5 = fArr2[2];
        float f18 = (f15 * fArr5[2]) + (f13 * fArr5[1]) + (f11 * fArr5[0]);
        float f19 = ((double) 1.0f) >= 0.9d ? 0.69f : 0.655f;
        float fExp = (1.0f - (((float) Math.exp(((-fM14608m) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d11 = fExp;
        if (d11 > 1.0d) {
            fExp = 1.0f;
        } else if (d11 < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f16) * fExp) + 1.0f) - fExp, (((100.0f / f17) * fExp) + 1.0f) - fExp, (((100.0f / f18) * fExp) + 1.0f) - fExp};
        float f21 = 1.0f / ((5.0f * fM14608m) + 1.0f);
        float f22 = f21 * f21 * f21 * f21;
        float f23 = 1.0f - f22;
        float fCbrt = (0.1f * f23 * f23 * ((float) Math.cbrt(((double) fM14608m) * 5.0d))) + (f22 * fM14608m);
        float fM14608m2 = AbstractC6550b.m14608m() / fArr[1];
        double d12 = fM14608m2;
        float fSqrt = ((float) Math.sqrt(d12)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d12, 0.2d));
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * fCbrt) * f16)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f17)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f18)) / 100.0d, 0.42d)};
        float f24 = fArr7[0];
        float f25 = (f24 * 400.0f) / (f24 + 27.13f);
        float f26 = fArr7[1];
        float f27 = (f26 * 400.0f) / (f26 + 27.13f);
        float f28 = fArr7[2];
        float[] fArr8 = {f25, f27, (400.0f * f28) / (f28 + 27.13f)};
        f28708k = new C6560l(fM14608m2, ((fArr8[2] * 0.05f) + (fArr8[0] * 2.0f) + fArr8[1]) * fPow, fPow, fPow, f19, 1.0f, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    public C6560l(float f11, float f12, float f13, float f14, float f15, float f16, float[] fArr, float f17, float f18, float f19) {
        this.f28714f = f11;
        this.f28709a = f12;
        this.f28710b = f13;
        this.f28711c = f14;
        this.f28712d = f15;
        this.f28713e = f16;
        this.f28715g = fArr;
        this.f28716h = f17;
        this.f28717i = f18;
        this.f28718j = f19;
    }
}
