package p545x9;

import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: x9.n8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11818n8 {
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    /* JADX INFO: renamed from: a */
    public static String m21123a(String str) {
        Object objM21109h;
        if (Build.VERSION.SDK_INT >= 37) {
            Method methodM21106e = AbstractC11804m6.m21106e("com.samsung.sesl.feature.SemFloatingFeature", "hidden_getString", String.class, String.class);
            if (methodM21106e != null) {
                objM21109h = AbstractC11804m6.m21109h(null, methodM21106e, str, null);
            } else {
                objM21109h = null;
            }
        } else {
            Method methodM21106e2 = AbstractC11804m6.m21106e("com.samsung.sesl.feature.SemFloatingFeature", "hidden_getString", String.class, String.class);
            if (methodM21106e2 != null) {
                objM21109h = AbstractC11804m6.m21109h(null, methodM21106e2, str, null);
            } else {
                objM21109h = null;
            }
        }
        if (objM21109h instanceof String) {
            return (String) objM21109h;
        }
        return null;
    }
}
