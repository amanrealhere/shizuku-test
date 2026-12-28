package p509vt;

/* JADX INFO: renamed from: vt.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10805b {

    /* JADX INFO: renamed from: a */
    public static final C10804a f43109a;

    static {
        Object obj;
        Class<?> cls;
        C10804a c10804a;
        try {
            cls = Class.forName("io.perfmark.impl.SecretPerfMarkImpl$PerfMarkImpl");
            obj = null;
        } catch (Throwable th2) {
            obj = th2;
            cls = null;
        }
        if (cls != null) {
            try {
                c10804a = (C10804a) cls.asSubclass(C10804a.class).getConstructor(C10806c.class).newInstance(C10804a.f43107a);
            } catch (Throwable th3) {
                obj = th3;
                c10804a = null;
            }
        } else {
            c10804a = null;
        }
        if (c10804a != null) {
            f43109a = c10804a;
        } else {
            f43109a = new C10804a();
        }
        if (obj != null) {
            try {
                if (Boolean.getBoolean("io.perfmark.PerfMark.debug")) {
                    Class<?> cls2 = Class.forName("java.util.logging.Logger");
                    Object objInvoke = cls2.getMethod("getLogger", String.class).invoke(null, AbstractC10805b.class.getName());
                    Class<?> cls3 = Class.forName("java.util.logging.Level");
                    cls2.getMethod("log", cls3, String.class, Throwable.class).invoke(objInvoke, cls3.getField("FINE").get(null), "Error during PerfMark.<clinit>", obj);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m20140a() {
        f43109a.getClass();
    }

    /* JADX INFO: renamed from: b */
    public static void m20141b() {
        f43109a.getClass();
    }

    /* JADX INFO: renamed from: c */
    public static void m20142c() {
        f43109a.getClass();
    }
}
