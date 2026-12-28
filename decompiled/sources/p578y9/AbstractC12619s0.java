package p578y9;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p600z.C12939g;

/* JADX INFO: renamed from: y9.s0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12619s0 {
    /* JADX INFO: renamed from: a */
    public static final long m22145a(long j11, float f11) {
        return C12939g.m22436a(m22148d(j11) / f11, m22149e(j11) / f11);
    }

    /* JADX INFO: renamed from: b */
    public static final float m22146b(long j11, long j12) {
        return (m22149e(j12) * m22149e(j11)) + (m22148d(j12) * m22148d(j11));
    }

    /* JADX INFO: renamed from: c */
    public static final float m22147c(long j11) {
        return (float) Math.sqrt((m22149e(j11) * m22149e(j11)) + (m22148d(j11) * m22148d(j11)));
    }

    /* JADX INFO: renamed from: d */
    public static final float m22148d(long j11) {
        return Float.intBitsToFloat((int) (j11 >> 32));
    }

    /* JADX INFO: renamed from: e */
    public static final float m22149e(long j11) {
        return Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white));
    }

    /* JADX INFO: renamed from: f */
    public static final long m22150f(long j11, long j12) {
        return C12939g.m22436a(m22148d(j11) - m22148d(j12), m22149e(j11) - m22149e(j12));
    }

    /* JADX INFO: renamed from: g */
    public static final long m22151g(long j11, long j12) {
        return C12939g.m22436a(m22148d(j12) + m22148d(j11), m22149e(j12) + m22149e(j11));
    }

    /* JADX INFO: renamed from: h */
    public static final long m22152h(long j11, float f11) {
        return C12939g.m22436a(m22148d(j11) * f11, m22149e(j11) * f11);
    }
}
