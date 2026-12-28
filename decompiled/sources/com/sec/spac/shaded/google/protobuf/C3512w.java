package com.sec.spac.shaded.google.protobuf;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C3512w {

    /* JADX INFO: renamed from: a */
    public static volatile C3512w f19280a;

    /* JADX INFO: renamed from: b */
    public static final C3512w f19281b;

    static {
        C3512w c3512w = new C3512w();
        Map map = Collections.EMPTY_MAP;
        f19281b = c3512w;
    }

    /* JADX INFO: renamed from: a */
    public static C3512w m10748a() {
        C3512w c3512w;
        Class cls = AbstractC3434c.f19168a;
        C3512w c3512w2 = f19280a;
        if (c3512w2 != null) {
            return c3512w2;
        }
        synchronized (C3512w.class) {
            try {
                c3512w = f19280a;
                if (c3512w == null) {
                    Class cls2 = AbstractC3506u.f19277a;
                    C3512w c3512w3 = null;
                    if (cls2 != null) {
                        try {
                            c3512w3 = (C3512w) cls2.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    c3512w = c3512w3 != null ? c3512w3 : f19281b;
                    f19280a = c3512w;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c3512w;
    }
}
