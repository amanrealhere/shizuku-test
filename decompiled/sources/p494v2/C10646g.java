package p494v2;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: v2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C10646g {

    /* JADX INFO: renamed from: a */
    public final long f42522a;

    /* JADX INFO: renamed from: a */
    public static final boolean m19971a(long j11, long j12) {
        return j11 == j12;
    }

    /* JADX INFO: renamed from: b */
    public static final long m19972b(long j11, long j12) {
        return (((long) (((int) (j11 >> 32)) - ((int) (j12 >> 32)))) << 32) | (((long) (((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white)) - ((int) (j12 & SeslTokenColorPrimitives.basic_token_gray_white)))) & SeslTokenColorPrimitives.basic_token_gray_white);
    }

    /* JADX INFO: renamed from: c */
    public static final long m19973c(long j11, long j12) {
        return (((long) (((int) (j11 >> 32)) + ((int) (j12 >> 32)))) << 32) | (((long) (((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white)) + ((int) (j12 & SeslTokenColorPrimitives.basic_token_gray_white)))) & SeslTokenColorPrimitives.basic_token_gray_white);
    }

    /* JADX INFO: renamed from: d */
    public static String m19974d(long j11) {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append((int) (j11 >> 32));
        sb2.append(ArcCommonLog.TAG_COMMA);
        return AbstractC0073a.m166r(sb2, (int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white), ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10646g) {
            return this.f42522a == ((C10646g) obj).f42522a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f42522a);
    }

    public final String toString() {
        return m19974d(this.f42522a);
    }
}
