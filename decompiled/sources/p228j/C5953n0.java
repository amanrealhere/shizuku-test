package p228j;

/* JADX INFO: renamed from: j.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5953n0 {

    /* JADX INFO: renamed from: d */
    public static C5953n0 f26738d;

    /* JADX INFO: renamed from: a */
    public long f26739a;

    /* JADX INFO: renamed from: b */
    public long f26740b;

    /* JADX INFO: renamed from: c */
    public int f26741c;

    /* JADX INFO: renamed from: a */
    public final void m13643a(double d11, double d12, long j11) {
        float f11 = (j11 - 946728000000L) / 8.64E7f;
        float f12 = (0.01720197f * f11) + 6.24006f;
        double d13 = f12;
        double dSin = (Math.sin(f12 * 3.0f) * 5.236000106378924E-6d) + (Math.sin(2.0f * f12) * 3.4906598739326E-4d) + (Math.sin(d13) * 0.03341960161924362d) + d13 + 1.796593063d + 3.141592653589793d;
        double d14 = (-d12) / 360.0d;
        double dSin2 = (Math.sin(2.0d * dSin) * (-0.0069d)) + (Math.sin(d13) * 0.0053d) + ((double) (Math.round(((double) (f11 - 9.0E-4f)) - d14) + 9.0E-4f)) + d14;
        double dAsin = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(dSin));
        double d15 = 0.01745329238474369d * d11;
        double dSin3 = (Math.sin(-0.10471975803375244d) - (Math.sin(dAsin) * Math.sin(d15))) / (Math.cos(dAsin) * Math.cos(d15));
        if (dSin3 >= 1.0d) {
            this.f26741c = 1;
            this.f26739a = -1L;
            this.f26740b = -1L;
        } else {
            if (dSin3 <= -1.0d) {
                this.f26741c = 0;
                this.f26739a = -1L;
                this.f26740b = -1L;
                return;
            }
            double dAcos = (float) (Math.acos(dSin3) / 6.283185307179586d);
            this.f26739a = Math.round((dSin2 + dAcos) * 8.64E7d) + 946728000000L;
            long jRound = Math.round((dSin2 - dAcos) * 8.64E7d) + 946728000000L;
            this.f26740b = jRound;
            if (jRound >= j11 || this.f26739a <= j11) {
                this.f26741c = 1;
            } else {
                this.f26741c = 0;
            }
        }
    }
}
