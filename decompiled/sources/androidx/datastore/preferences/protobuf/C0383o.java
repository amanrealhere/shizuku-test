package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0383o {

    /* JADX INFO: renamed from: a */
    public static volatile C0383o f1702a;

    /* JADX INFO: renamed from: b */
    public static final C0383o f1703b;

    static {
        C0383o c0383o = new C0383o();
        Map map = Collections.EMPTY_MAP;
        f1703b = c0383o;
    }

    /* JADX INFO: renamed from: a */
    public static C0383o m1158a() {
        C0383o c0383o;
        C0342a1 c0342a1 = C0342a1.f1611c;
        C0383o c0383o2 = f1702a;
        if (c0383o2 != null) {
            return c0383o2;
        }
        synchronized (C0383o.class) {
            try {
                c0383o = f1702a;
                if (c0383o == null) {
                    Class cls = AbstractC0380n.f1699a;
                    C0383o c0383o3 = null;
                    if (cls != null) {
                        try {
                            c0383o3 = (C0383o) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    c0383o = c0383o3 != null ? c0383o3 : f1703b;
                    f1702a = c0383o;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c0383o;
    }
}
