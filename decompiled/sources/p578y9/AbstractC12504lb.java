package p578y9;

import java.lang.reflect.Method;
import p545x9.AbstractC11804m6;

/* JADX INFO: renamed from: y9.lb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12504lb {
    /* JADX INFO: renamed from: a */
    public static boolean m22017a() {
        Object objM21109h;
        Method methodM21108g = AbstractC11804m6.m21108g("com.samsung.android.view.SemWindowManager", "isTableMode", new Class[0]);
        if (methodM21108g == null) {
            return false;
        }
        Method methodM21108g2 = AbstractC11804m6.m21108g("com.samsung.android.view.SemWindowManager", "getInstance", new Class[0]);
        Object obj = null;
        if (methodM21108g2 != null && (objM21109h = AbstractC11804m6.m21109h(null, methodM21108g2, new Object[0])) != null && objM21109h.getClass().getName().equals("com.samsung.android.view.SemWindowManager")) {
            obj = objM21109h;
        }
        Object objM21109h2 = AbstractC11804m6.m21109h(obj, methodM21108g, new Object[0]);
        if (objM21109h2 instanceof Boolean) {
            return ((Boolean) objM21109h2).booleanValue();
        }
        return false;
    }
}
