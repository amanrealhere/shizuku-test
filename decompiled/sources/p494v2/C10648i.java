package p494v2;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;

/* JADX INFO: renamed from: v2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C10648i {

    /* JADX INFO: renamed from: a */
    public final long f42528a;

    /* JADX INFO: renamed from: a */
    public static final boolean m19975a(long j11, long j12) {
        return j11 == j12;
    }

    /* JADX INFO: renamed from: b */
    public static String m19976b(long j11) {
        return ((int) (j11 >> 32)) + " x " + ((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10648i) {
            return this.f42528a == ((C10648i) obj).f42528a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f42528a);
    }

    public final String toString() {
        return m19976b(this.f42528a);
    }
}
