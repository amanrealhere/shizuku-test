package p545x9;

import android.content.res.Configuration;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: x9.a8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11662a8 {
    /* JADX INFO: renamed from: a */
    public static boolean m20949a(Configuration configuration) {
        Method methodM21105d = AbstractC11804m6.m21105d(Configuration.class, "hidden_semDesktopModeEnabled", new Class[0]);
        Object objM21109h = methodM21105d != null ? AbstractC11804m6.m21109h(configuration, methodM21105d, new Object[0]) : null;
        int iIntValue = objM21109h instanceof Integer ? ((Integer) objM21109h).intValue() : -1;
        Method methodM21105d2 = AbstractC11804m6.m21105d(Configuration.class, "hidden_SEM_DESKTOP_MODE_ENABLED", new Class[0]);
        Object objM21109h2 = methodM21105d2 != null ? AbstractC11804m6.m21109h(null, methodM21105d2, new Object[0]) : null;
        return iIntValue == (objM21109h2 instanceof Integer ? ((Integer) objM21109h2).intValue() : 0);
    }
}
