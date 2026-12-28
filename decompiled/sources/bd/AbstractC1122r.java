package bd;

import java.lang.reflect.AccessibleObject;

/* JADX INFO: renamed from: bd.r */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1122r {

    /* JADX INFO: renamed from: a */
    public static final AbstractC1122r f4982a;

    static {
        AbstractC1122r c1120p;
        if (AbstractC1113i.f4954a >= 9) {
            try {
                c1120p = new C1120p(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
            } catch (NoSuchMethodException unused) {
                c1120p = null;
            }
        } else {
            c1120p = null;
        }
        if (c1120p == null) {
            c1120p = new C1121q();
        }
        f4982a = c1120p;
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo2796a(Object obj, AccessibleObject accessibleObject);
}
