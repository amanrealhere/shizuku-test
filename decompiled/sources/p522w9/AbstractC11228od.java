package p522w9;

/* JADX INFO: renamed from: w9.od */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11228od {
    /* JADX INFO: renamed from: a */
    public static final String m20517a(float f11) {
        if (Float.isNaN(f11)) {
            return "NaN";
        }
        if (Float.isInfinite(f11)) {
            return f11 < 0.0f ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f12 = f11 * fPow;
        int i11 = (int) f12;
        if (f12 - i11 >= 0.5f) {
            i11++;
        }
        float f13 = i11 / fPow;
        return iMax > 0 ? String.valueOf(f13) : String.valueOf((int) f13);
    }
}
