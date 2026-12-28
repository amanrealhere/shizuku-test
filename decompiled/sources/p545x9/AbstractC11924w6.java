package p545x9;

import java.util.ServiceConfigurationError;

/* JADX INFO: renamed from: x9.w6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11924w6 {
    /* JADX INFO: renamed from: a */
    public static Object m21311a(Class cls, Class cls2) {
        try {
            return cls.asSubclass(cls2).getConstructor(null).newInstance(null);
        } catch (Exception e2) {
            throw new ServiceConfigurationError("Provider " + cls.getName() + " could not be instantiated.", e2);
        }
    }
}
