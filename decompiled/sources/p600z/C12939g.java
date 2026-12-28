package p600z;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;

/* JADX INFO: renamed from: z.g */
/* JADX INFO: loaded from: classes.dex */
public final class C12939g {

    /* JADX INFO: renamed from: a */
    public final long f47859a;

    /* JADX INFO: renamed from: a */
    public static long m22436a(float f11, float f12) {
        return (((long) Float.floatToRawIntBits(f12)) & SeslTokenColorPrimitives.basic_token_gray_white) | (Float.floatToRawIntBits(f11) << 32);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C12939g) {
            return this.f47859a == ((C12939g) obj).f47859a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f47859a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        long j11 = this.f47859a;
        sb2.append(Float.intBitsToFloat((int) (j11 >> 32)));
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white)));
        sb2.append(')');
        return sb2.toString();
    }
}
