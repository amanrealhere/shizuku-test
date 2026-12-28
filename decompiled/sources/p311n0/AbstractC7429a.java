package p311n0;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;

/* JADX INFO: renamed from: n0.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7429a {

    /* JADX INFO: renamed from: a */
    public static final long f31069a = m15954a(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f31070b = 0;

    /* JADX INFO: renamed from: a */
    public static long m15954a(float f11, float f12) {
        return (((long) Float.floatToRawIntBits(f12)) & SeslTokenColorPrimitives.basic_token_gray_white) | (Float.floatToRawIntBits(f11) << 32);
    }
}
