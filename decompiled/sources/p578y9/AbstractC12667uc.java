package p578y9;

/* JADX INFO: renamed from: y9.uc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12667uc {
    /* JADX INFO: renamed from: a */
    public static final float m22181a(float f11) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f11)) & 8589934591L) / ((long) 3))) + 709952852);
        float f12 = fIntBitsToFloat - ((fIntBitsToFloat - (f11 / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f12 - ((f12 - (f11 / (f12 * f12))) * 0.33333334f);
    }

    /* JADX INFO: renamed from: b */
    public static final float m22182b(float f11, float f12, float f13) {
        return (f13 * f12) + ((1 - f13) * f11);
    }
}
