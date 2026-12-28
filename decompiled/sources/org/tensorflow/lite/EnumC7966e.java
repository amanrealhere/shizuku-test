package org.tensorflow.lite;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: org.tensorflow.lite.e */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC7966e {
    private static final /* synthetic */ EnumC7966e[] $VALUES;
    public static final EnumC7966e FROM_APPLICATION_ONLY;
    public static final EnumC7966e FROM_SYSTEM_ONLY;
    public static final EnumC7966e PREFER_SYSTEM_OVER_APPLICATION;

    static {
        EnumC7966e enumC7966e = new EnumC7966e("FROM_APPLICATION_ONLY", 0);
        FROM_APPLICATION_ONLY = enumC7966e;
        EnumC7966e enumC7966e2 = new EnumC7966e("FROM_SYSTEM_ONLY", 1);
        FROM_SYSTEM_ONLY = enumC7966e2;
        EnumC7966e enumC7966e3 = new EnumC7966e("PREFER_SYSTEM_OVER_APPLICATION", 2);
        PREFER_SYSTEM_OVER_APPLICATION = enumC7966e3;
        $VALUES = new EnumC7966e[]{enumC7966e, enumC7966e2, enumC7966e3};
    }

    public static EnumC7966e valueOf(String name) {
        return (EnumC7966e) Enum.valueOf(EnumC7966e.class, name);
    }

    public static EnumC7966e[] values() {
        return (EnumC7966e[]) $VALUES.clone();
    }
}
