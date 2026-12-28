package p578y9;

import android.content.res.Configuration;
import java.lang.reflect.Method;
import p545x9.AbstractC11804m6;

/* JADX INFO: renamed from: y9.ze */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12758ze {
    /* JADX INFO: renamed from: a */
    public static boolean m22258a(Configuration configuration) {
        Method methodM21105d = AbstractC11804m6.m21105d(Configuration.class, "semIsPopOver", new Class[0]);
        Object objM21109h = methodM21105d != null ? AbstractC11804m6.m21109h(configuration, methodM21105d, new Object[0]) : null;
        if (objM21109h instanceof Boolean) {
            return ((Boolean) objM21109h).booleanValue();
        }
        return false;
    }
}
