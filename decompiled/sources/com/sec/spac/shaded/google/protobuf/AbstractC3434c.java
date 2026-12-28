package com.sec.spac.shaded.google.protobuf;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3434c {

    /* JADX INFO: renamed from: a */
    public static final Class f19168a;

    /* JADX INFO: renamed from: b */
    public static final boolean f19169b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f19168a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f19169b = cls2 != null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m10446a() {
        return (f19168a == null || f19169b) ? false : true;
    }
}
