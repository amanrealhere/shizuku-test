package p522w9;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p274l1.AbstractC6516a;

/* JADX INFO: renamed from: w9.nd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11209nd {
    /* JADX INFO: renamed from: a */
    public static final long m20504a(float f11, float f12) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f12)) & SeslTokenColorPrimitives.basic_token_gray_white) | (Float.floatToRawIntBits(f11) << 32);
        int i11 = AbstractC6516a.f28591b;
        return jFloatToRawIntBits;
    }
}
