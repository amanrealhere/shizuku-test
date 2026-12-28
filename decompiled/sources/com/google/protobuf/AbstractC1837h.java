package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1837h {

    /* JADX INFO: renamed from: a */
    public static final Class f7598a;

    /* JADX INFO: renamed from: b */
    public static final boolean f7599b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f7598a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f7599b = cls2 != null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4065a() {
        return (f7598a == null || f7599b) ? false : true;
    }
}
