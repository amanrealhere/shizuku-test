package p312n1;

import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;

/* JADX INFO: renamed from: n1.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7439b {

    /* JADX INFO: renamed from: a */
    public static final long f31133a;

    /* JADX INFO: renamed from: b */
    public static final long f31134b;

    /* JADX INFO: renamed from: c */
    public static final long f31135c;

    /* JADX INFO: renamed from: d */
    public static final long f31136d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f31137e = 0;

    static {
        long j11 = 3;
        long j12 = j11 << 32;
        f31133a = (((long) 0) & SeslTokenColorPrimitives.basic_token_gray_white) | j12;
        f31134b = (((long) 1) & SeslTokenColorPrimitives.basic_token_gray_white) | j12;
        f31135c = j12 | (((long) 2) & SeslTokenColorPrimitives.basic_token_gray_white);
        f31136d = (j11 & SeslTokenColorPrimitives.basic_token_gray_white) | (((long) 4) << 32);
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m15964a(long j11, long j12) {
        return j11 == j12;
    }

    /* JADX INFO: renamed from: b */
    public static String m15965b(long j11) {
        if (m15964a(j11, f31133a)) {
            return "Rgb";
        }
        if (m15964a(j11, f31134b)) {
            return "Xyz";
        }
        if (m15964a(j11, f31135c)) {
            return "Lab";
        }
        return m15964a(j11, f31136d) ? "Cmyk" : C2paManifestList.UNKNOWN_VALUE;
    }
}
