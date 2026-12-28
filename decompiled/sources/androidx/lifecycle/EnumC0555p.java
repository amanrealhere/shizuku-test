package androidx.lifecycle;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.lifecycle.p */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0555p {
    private static final /* synthetic */ EnumC0555p[] $VALUES;
    public static final EnumC0555p CREATED;
    public static final EnumC0555p DESTROYED;
    public static final EnumC0555p INITIALIZED;
    public static final EnumC0555p RESUMED;
    public static final EnumC0555p STARTED;

    static {
        EnumC0555p enumC0555p = new EnumC0555p("DESTROYED", 0);
        DESTROYED = enumC0555p;
        EnumC0555p enumC0555p2 = new EnumC0555p("INITIALIZED", 1);
        INITIALIZED = enumC0555p2;
        EnumC0555p enumC0555p3 = new EnumC0555p("CREATED", 2);
        CREATED = enumC0555p3;
        EnumC0555p enumC0555p4 = new EnumC0555p("STARTED", 3);
        STARTED = enumC0555p4;
        EnumC0555p enumC0555p5 = new EnumC0555p("RESUMED", 4);
        RESUMED = enumC0555p5;
        $VALUES = new EnumC0555p[]{enumC0555p, enumC0555p2, enumC0555p3, enumC0555p4, enumC0555p5};
    }

    public static EnumC0555p valueOf(String str) {
        return (EnumC0555p) Enum.valueOf(EnumC0555p.class, str);
    }

    public static EnumC0555p[] values() {
        return (EnumC0555p[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1509a(EnumC0555p state) {
        AbstractC6405j.m14278f(state, "state");
        return compareTo(state) >= 0;
    }
}
