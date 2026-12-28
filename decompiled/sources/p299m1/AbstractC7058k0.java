package p299m1;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;

/* JADX INFO: renamed from: m1.k0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7058k0 {

    /* JADX INFO: renamed from: a */
    public static final long f30200a = (((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(0.5f)) & SeslTokenColorPrimitives.basic_token_gray_white);

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f30201b = 0;

    /* JADX INFO: renamed from: a */
    public static final boolean m15296a(long j11, long j12) {
        return j11 == j12;
    }

    /* JADX INFO: renamed from: b */
    public static final float m15297b(long j11) {
        return Float.intBitsToFloat((int) (j11 >> 32));
    }

    /* JADX INFO: renamed from: c */
    public static final float m15298c(long j11) {
        return Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white));
    }

    /* JADX INFO: renamed from: d */
    public static String m15299d(long j11) {
        return "TransformOrigin(packedValue=" + j11 + ')';
    }
}
