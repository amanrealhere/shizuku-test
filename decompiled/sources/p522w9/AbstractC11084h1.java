package p522w9;

import kotlin.jvm.internal.AbstractC6405j;
import p606z6.EnumC13024a;

/* JADX INFO: renamed from: w9.h1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11084h1 {
    /* JADX INFO: renamed from: a */
    public static long m20395a(boolean z9, int i11, EnumC13024a backoffPolicy, long j11, long j12, int i12, boolean z11, long j13, long j14, long j15, long j16) {
        AbstractC6405j.m14278f(backoffPolicy, "backoffPolicy");
        if (j16 != Long.MAX_VALUE && z11) {
            if (i12 != 0) {
                long j17 = j12 + 900000;
                if (j16 < j17) {
                    return j17;
                }
            }
            return j16;
        }
        if (z9) {
            long jScalb = backoffPolicy == EnumC13024a.LINEAR ? j11 * ((long) i11) : (long) Math.scalb(j11, i11 - 1);
            if (jScalb > 18000000) {
                jScalb = 18000000;
            }
            return j12 + jScalb;
        }
        if (z11) {
            long j18 = i12 == 0 ? j12 + j13 : j12 + j15;
            return (j14 == j15 || i12 != 0) ? j18 : (j15 - j14) + j18;
        }
        if (j12 == -1) {
            return Long.MAX_VALUE;
        }
        return j12 + j13;
    }
}
