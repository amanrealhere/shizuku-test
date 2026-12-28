package p578y9;

import com.samsung.android.lib.episode.EternalContract;
import p475ub.C10353n;

/* JADX INFO: renamed from: y9.a1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12297a1 {
    /* JADX INFO: renamed from: a */
    public static boolean m21835a(C10353n c10353n) throws InterruptedException {
        long j11;
        if ((System.nanoTime() - c10353n.f41519d) / 1000000 > 900000) {
            j11 = -1;
        } else {
            double d11 = c10353n.f41517b;
            double dRandom = Math.random();
            double d12 = c10353n.f41516a;
            double d13 = d11 * d12;
            double d14 = d12 - d13;
            int i11 = (int) (((((d13 + d12) - d14) + 1.0d) * dRandom) + d14);
            double d15 = EternalContract.ONEUI_6_0_0;
            double d16 = c10353n.f41518c;
            if (d12 >= d15 / d16) {
                c10353n.f41516a = EternalContract.ONEUI_6_0_0;
            } else {
                c10353n.f41516a = (int) (d12 * d16);
            }
            j11 = i11;
        }
        if (j11 == -1) {
            return false;
        }
        Thread.sleep(j11);
        return true;
    }
}
