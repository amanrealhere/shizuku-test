package p522w9;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;

/* JADX INFO: renamed from: w9.pd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11247pd {
    /* JADX INFO: renamed from: a */
    public static final long m20526a(float f11, float f12) {
        return (((long) Float.floatToRawIntBits(f12)) & SeslTokenColorPrimitives.basic_token_gray_white) | (Float.floatToRawIntBits(f11) << 32);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m20527b(long j11) {
        return (j11 & 9223372034707292159L) == 9205357640488583168L;
    }
}
