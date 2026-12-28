package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0347c {

    /* JADX INFO: renamed from: a */
    public static final Class f1618a;

    /* JADX INFO: renamed from: b */
    public static final boolean f1619b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f1618a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f1619b = cls2 != null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m901a() {
        return (f1618a == null || f1619b) ? false : true;
    }
}
