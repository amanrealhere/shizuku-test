package p578y9;

import android.view.HapticFeedbackConstants;
import java.lang.reflect.Method;
import p545x9.AbstractC11804m6;

/* JADX INFO: renamed from: y9.hb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12433hb {
    /* JADX INFO: renamed from: a */
    public static int m21947a(int i11) {
        Method methodM21105d = AbstractC11804m6.m21105d(HapticFeedbackConstants.class, "hidden_semGetVibrationIndex", Integer.TYPE);
        if (methodM21105d == null) {
            return -1;
        }
        Object objM21109h = AbstractC11804m6.m21109h(null, methodM21105d, Integer.valueOf(i11));
        if (objM21109h instanceof Integer) {
            return ((Integer) objM21109h).intValue();
        }
        return -1;
    }
}
