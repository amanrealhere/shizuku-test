package p578y9;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p494v2.C10651l;
import p494v2.C10652m;

/* JADX INFO: renamed from: y9.ha */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12432ha {
    /* JADX INFO: renamed from: a */
    public static final long m21943a(double d11) {
        return m21946d(4294967296L, (float) d11);
    }

    /* JADX INFO: renamed from: b */
    public static final long m21944b(int i11) {
        return m21946d(4294967296L, i11);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m21945c(long j11) {
        C10652m[] c10652mArr = C10651l.f42530b;
        return (j11 & 1095216660480L) == 0;
    }

    /* JADX INFO: renamed from: d */
    public static final long m21946d(long j11, float f11) {
        long jFloatToIntBits = j11 | (((long) Float.floatToIntBits(f11)) & SeslTokenColorPrimitives.basic_token_gray_white);
        C10652m[] c10652mArr = C10651l.f42530b;
        return jFloatToIntBits;
    }
}
