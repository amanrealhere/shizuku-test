package p274l1;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p522w9.AbstractC11228od;

/* JADX INFO: renamed from: l1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C6518c {

    /* JADX INFO: renamed from: a */
    public final long f28596a;

    /* JADX INFO: renamed from: a */
    public static long m14519a(int i11, long j11) {
        return (((long) Float.floatToRawIntBits((i11 & 1) != 0 ? Float.intBitsToFloat((int) (j11 >> 32)) : 0.0f)) << 32) | (((long) Float.floatToRawIntBits((i11 & 2) != 0 ? Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white)) : 0.0f)) & SeslTokenColorPrimitives.basic_token_gray_white);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m14520b(long j11, long j12) {
        return j11 == j12;
    }

    /* JADX INFO: renamed from: c */
    public static final float m14521c(long j11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white));
        return (float) Math.sqrt((fIntBitsToFloat2 * fIntBitsToFloat2) + (fIntBitsToFloat * fIntBitsToFloat));
    }

    /* JADX INFO: renamed from: d */
    public static final float m14522d(long j11) {
        return Float.intBitsToFloat((int) (j11 >> 32));
    }

    /* JADX INFO: renamed from: e */
    public static final float m14523e(long j11) {
        return Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white));
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m14524f(long j11) {
        long j12 = j11 & 9223372034707292159L;
        return (((~j12) & (j12 - 9187343246269874177L)) & (-9223372034707292160L)) == -9223372034707292160L;
    }

    /* JADX INFO: renamed from: g */
    public static final long m14525g(long j11, long j12) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32)) - Float.intBitsToFloat((int) (j12 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white)) - Float.intBitsToFloat((int) (j12 & SeslTokenColorPrimitives.basic_token_gray_white));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & SeslTokenColorPrimitives.basic_token_gray_white);
    }

    /* JADX INFO: renamed from: h */
    public static final long m14526h(long j11, long j12) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat((int) (j11 >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j12 & SeslTokenColorPrimitives.basic_token_gray_white)) + Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white)))) & SeslTokenColorPrimitives.basic_token_gray_white) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    /* JADX INFO: renamed from: i */
    public static final long m14527i(long j11, float f11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32)) * f11;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white)) * f11;
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & SeslTokenColorPrimitives.basic_token_gray_white);
    }

    /* JADX INFO: renamed from: j */
    public static String m14528j(long j11) {
        if ((9223372034707292159L & j11) == 9205357640488583168L) {
            return "Offset.Unspecified";
        }
        return "Offset(" + AbstractC11228od.m20517a(m14522d(j11)) + ArcCommonLog.TAG_COMMA + AbstractC11228od.m20517a(m14523e(j11)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6518c) {
            return this.f28596a == ((C6518c) obj).f28596a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f28596a);
    }

    public final String toString() {
        return m14528j(this.f28596a);
    }
}
