package p578y9;

/* JADX INFO: renamed from: y9.y9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12736y9 {
    /* JADX INFO: renamed from: a */
    public static float m22242a(float f11, float f12, float f13, float f14, float f15) {
        float f16 = f15 * f15;
        float f17 = f16 * f15;
        float f18 = -f11;
        float f19 = (f18 + f13) * f15;
        return ((((((f12 * 3.0f) + f18) - (f13 * 3.0f)) + f14) * f17) + ((((4.0f * f13) + ((f11 * 2.0f) - (5.0f * f12))) - f14) * f16) + f19 + (f12 * 2.0f)) * 0.5f;
    }

    /* JADX INFO: renamed from: b */
    public static float m22243b(float f11) {
        if (f11 < 0.0f) {
            return 0.0f;
        }
        if (f11 > 1.0f) {
            return 1.0f;
        }
        return f11;
    }

    /* JADX INFO: renamed from: c */
    public static float m22244c(float f11) {
        return f11 <= 0.0031308f ? f11 * 12.92f : (((float) Math.pow(f11, 0.4166666666666667d)) * 1.055f) - 0.055f;
    }

    /* JADX INFO: renamed from: d */
    public static float m22245d(float f11) {
        return f11 <= 0.04045f ? f11 / 12.92f : (float) Math.pow((f11 + 0.055f) / 1.055f, 2.4d);
    }
}
