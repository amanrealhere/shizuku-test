package p494v2;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;

/* JADX INFO: renamed from: v2.n */
/* JADX INFO: loaded from: classes.dex */
public final class C10653n {

    /* JADX INFO: renamed from: a */
    public final long f42534a;

    /* JADX INFO: renamed from: a */
    public static long m19984a(float f11, float f12, int i11, long j11) {
        if ((i11 & 1) != 0) {
            f11 = Float.intBitsToFloat((int) (j11 >> 32));
        }
        if ((i11 & 2) != 0) {
            f12 = Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white));
        }
        return (((long) Float.floatToRawIntBits(f12)) & SeslTokenColorPrimitives.basic_token_gray_white) | (Float.floatToRawIntBits(f11) << 32);
    }

    /* JADX INFO: renamed from: b */
    public static final float m19985b(long j11) {
        return Float.intBitsToFloat((int) (j11 >> 32));
    }

    /* JADX INFO: renamed from: c */
    public static final float m19986c(long j11) {
        return Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white));
    }

    /* JADX INFO: renamed from: d */
    public static final long m19987d(long j11, long j12) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32)) - Float.intBitsToFloat((int) (j12 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white)) - Float.intBitsToFloat((int) (j12 & SeslTokenColorPrimitives.basic_token_gray_white));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & SeslTokenColorPrimitives.basic_token_gray_white);
    }

    /* JADX INFO: renamed from: e */
    public static final long m19988e(long j11, long j12) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat((int) (j11 >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j12 & SeslTokenColorPrimitives.basic_token_gray_white)) + Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white)))) & SeslTokenColorPrimitives.basic_token_gray_white) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    /* JADX INFO: renamed from: f */
    public static final long m19989f(long j11, float f11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32)) * f11;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white)) * f11;
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & SeslTokenColorPrimitives.basic_token_gray_white);
    }

    /* JADX INFO: renamed from: g */
    public static String m19990g(long j11) {
        return "(" + m19985b(j11) + ArcCommonLog.TAG_COMMA + m19986c(j11) + ") px/sec";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10653n) {
            return this.f42534a == ((C10653n) obj).f42534a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f42534a);
    }

    public final String toString() {
        return m19990g(this.f42534a);
    }
}
