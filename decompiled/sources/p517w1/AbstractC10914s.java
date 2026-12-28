package p517w1;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p274l1.C6518c;

/* JADX INFO: renamed from: w1.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10914s {

    /* JADX INFO: renamed from: a */
    public static final StackTraceElement[] f43499a = new StackTraceElement[0];

    /* JADX INFO: renamed from: a */
    public static final boolean m20301a(C10909n c10909n) {
        return !c10909n.f43477h && c10909n.f43473d;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m20302b(C10909n c10909n) {
        return c10909n.f43477h && !c10909n.f43473d;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m20303c(C10909n c10909n, long j11) {
        long j12 = c10909n.f43472c;
        float fM14522d = C6518c.m14522d(j12);
        float fM14523e = C6518c.m14523e(j12);
        return fM14522d < 0.0f || fM14522d > ((float) ((int) (j11 >> 32))) || fM14523e < 0.0f || fM14523e > ((float) ((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white)));
    }

    /* JADX INFO: renamed from: d */
    public static final long m20304d(C10909n c10909n, boolean z9) {
        long jM14525g = C6518c.m14525g(c10909n.f43472c, c10909n.f43476g);
        if (z9 || !c10909n.m20300b()) {
            return jM14525g;
        }
        return 0L;
    }
}
