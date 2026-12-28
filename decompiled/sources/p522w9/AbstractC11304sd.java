package p522w9;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;

/* JADX INFO: renamed from: w9.sd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11304sd {
    /* JADX INFO: renamed from: a */
    public static final long m20561a(float f11, float f12) {
        return (((long) Float.floatToRawIntBits(f12)) & SeslTokenColorPrimitives.basic_token_gray_white) | (Float.floatToRawIntBits(f11) << 32);
    }

    /* JADX INFO: renamed from: b */
    public static final long m20562b(long j11) {
        if (j11 != 9205357640488583168L) {
            return AbstractC11247pd.m20526a(Float.intBitsToFloat((int) (j11 >> 32)) / 2.0f, Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white)) / 2.0f);
        }
        throw new IllegalStateException("Size is unspecified");
    }
}
