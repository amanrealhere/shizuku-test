package p545x9;

/* JADX INFO: renamed from: x9.d6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11696d6 {
    /* JADX INFO: renamed from: a */
    public static void m20974a(Class cls, Object obj) {
        if (obj != null) {
            return;
        }
        throw new IllegalStateException(cls.getCanonicalName() + " must be set");
    }

    /* JADX INFO: renamed from: b */
    public static void m20975b(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
    }
}
