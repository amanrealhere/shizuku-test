package p040c0;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;

/* JADX INFO: renamed from: c0.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1284j0 {

    /* JADX INFO: renamed from: a */
    public float f5308a;

    /* JADX INFO: renamed from: b */
    public double f5309b;

    /* JADX INFO: renamed from: c */
    public boolean f5310c;

    /* JADX INFO: renamed from: a */
    public final long m3022a(float f11, float f12, long j11) {
        if (!this.f5310c) {
            if (this.f5308a == Float.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            this.f5310c = true;
        }
        float f13 = f11 - this.f5308a;
        double d11 = j11 / 1000.0d;
        double d12 = this.f5309b;
        double d13 = f13;
        double d14 = (d12 * d13) + ((double) f12);
        double d15 = (d14 * d11) + d13;
        double dExp = Math.exp((-d12) * d11) * d15;
        double dExp2 = Math.exp((-this.f5309b) * d11) * d15;
        double d16 = -this.f5309b;
        return (((long) Float.floatToRawIntBits((float) ((Math.exp(d16 * d11) * d14) + (dExp2 * d16)))) & SeslTokenColorPrimitives.basic_token_gray_white) | (Float.floatToRawIntBits((float) (dExp + ((double) this.f5308a))) << 32);
    }
}
