package p494v2;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p578y9.AbstractC12432ha;

/* JADX INFO: renamed from: v2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C10651l {

    /* JADX INFO: renamed from: b */
    public static final C10652m[] f42530b = {new C10652m(0), new C10652m(4294967296L), new C10652m(8589934592L)};

    /* JADX INFO: renamed from: c */
    public static final long f42531c = AbstractC12432ha.m21946d(0, Float.NaN);

    /* JADX INFO: renamed from: a */
    public final long f42532a;

    /* JADX INFO: renamed from: a */
    public static final boolean m19979a(long j11, long j12) {
        return j11 == j12;
    }

    /* JADX INFO: renamed from: b */
    public static final long m19980b(long j11) {
        return f42530b[(int) ((j11 & 1095216660480L) >>> 32)].f42533a;
    }

    /* JADX INFO: renamed from: c */
    public static final float m19981c(long j11) {
        return Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white));
    }

    /* JADX INFO: renamed from: d */
    public static String m19982d(long j11) {
        long jM19980b = m19980b(j11);
        if (C10652m.m19983a(jM19980b, 0L)) {
            return "Unspecified";
        }
        if (C10652m.m19983a(jM19980b, 4294967296L)) {
            return m19981c(j11) + ".sp";
        }
        if (!C10652m.m19983a(jM19980b, 8589934592L)) {
            return "Invalid";
        }
        return m19981c(j11) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10651l) {
            return this.f42532a == ((C10651l) obj).f42532a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f42532a);
    }

    public final String toString() {
        return m19982d(this.f42532a);
    }
}
