package com.sec.spac.shaded.google.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.v */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3509v {
    private static final /* synthetic */ EnumC3509v[] $VALUES;
    public static final EnumC3509v EAGER;
    public static final EnumC3509v LAZY_VERIFY_ON_ACCESS;

    static {
        EnumC3509v enumC3509v = new EnumC3509v("EAGER", 0);
        EAGER = enumC3509v;
        EnumC3509v enumC3509v2 = new EnumC3509v("LAZY_VERIFY_ON_ACCESS", 1);
        LAZY_VERIFY_ON_ACCESS = enumC3509v2;
        $VALUES = new EnumC3509v[]{enumC3509v, enumC3509v2};
    }

    public static EnumC3509v valueOf(String name) {
        return (EnumC3509v) Enum.valueOf(EnumC3509v.class, name);
    }

    public static EnumC3509v[] values() {
        return (EnumC3509v[]) $VALUES.clone();
    }
}
