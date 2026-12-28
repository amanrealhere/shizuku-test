package p494v2;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;

/* JADX INFO: renamed from: v2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C10645f {

    /* JADX INFO: renamed from: a */
    public final long f42521a;

    public final boolean equals(Object obj) {
        if (obj instanceof C10645f) {
            return this.f42521a == ((C10645f) obj).f42521a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f42521a);
    }

    public final String toString() {
        long j11 = this.f42521a;
        if (j11 == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) C10644e.m19970b(Float.intBitsToFloat((int) (j11 >> 32)))) + ArcCommonLog.TAG_COMMA + ((Object) C10644e.m19970b(Float.intBitsToFloat((int) (SeslTokenColorPrimitives.basic_token_gray_white & j11)))) + ')';
    }
}
