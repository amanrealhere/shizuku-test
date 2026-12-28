package p578y9;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;

/* JADX INFO: renamed from: y9.ia */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12450ia {
    /* JADX INFO: renamed from: a */
    public static final long m21957a(float f11, float f12) {
        return (((long) Float.floatToRawIntBits(f12)) & SeslTokenColorPrimitives.basic_token_gray_white) | (Float.floatToRawIntBits(f11) << 32);
    }
}
