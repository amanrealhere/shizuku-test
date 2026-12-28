package com.google.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.d5 */
/* JADX INFO: loaded from: classes.dex */
public class C1795d5 {

    /* JADX INFO: renamed from: b */
    public static volatile C1795d5 f7506b;

    /* JADX INFO: renamed from: c */
    public static final C1795d5 f7507c = new C1795d5(0);

    /* JADX INFO: renamed from: a */
    public final Map f7508a;

    public C1795d5() {
        this.f7508a = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public static C1795d5 m3988a() {
        C1795d5 c1795d5;
        C2062z8 c2062z8 = C2062z8.f8351c;
        C1795d5 c1795d6 = f7506b;
        if (c1795d6 != null) {
            return c1795d6;
        }
        synchronized (C1795d5.class) {
            try {
                c1795d5 = f7506b;
                if (c1795d5 == null) {
                    Class cls = AbstractC1771b5.f7447a;
                    C1795d5 c1795d7 = null;
                    if (cls != null) {
                        try {
                            c1795d7 = (C1795d5) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    c1795d5 = c1795d7 != null ? c1795d7 : f7507c;
                    f7506b = c1795d5;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c1795d5;
    }

    public C1795d5(C1795d5 c1795d5) {
        if (c1795d5 == f7507c) {
            this.f7508a = Collections.EMPTY_MAP;
        } else {
            this.f7508a = Collections.unmodifiableMap(c1795d5.f7508a);
        }
    }

    public C1795d5(int i11) {
        this.f7508a = Collections.EMPTY_MAP;
    }
}
