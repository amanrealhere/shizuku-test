package p474u9;

import com.google.protobuf.EnumC1814f0;

/* JADX INFO: renamed from: u9.u8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10278u8 {
    /* JADX INFO: renamed from: a */
    public static int m19544a(long j11) {
        if (j11 > 2147483647L) {
            return EnumC1814f0.EDITION_MAX_VALUE;
        }
        if (j11 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j11;
    }
}
