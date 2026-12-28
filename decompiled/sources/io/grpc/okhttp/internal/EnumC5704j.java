package io.grpc.okhttp.internal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: io.grpc.okhttp.internal.j */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC5704j {
    private static final /* synthetic */ EnumC5704j[] $VALUES;
    public static final EnumC5704j ALPN_AND_NPN;
    public static final EnumC5704j NONE;
    public static final EnumC5704j NPN;

    static {
        EnumC5704j enumC5704j = new EnumC5704j("ALPN_AND_NPN", 0);
        ALPN_AND_NPN = enumC5704j;
        EnumC5704j enumC5704j2 = new EnumC5704j("NPN", 1);
        NPN = enumC5704j2;
        EnumC5704j enumC5704j3 = new EnumC5704j("NONE", 2);
        NONE = enumC5704j3;
        $VALUES = new EnumC5704j[]{enumC5704j, enumC5704j2, enumC5704j3};
    }

    public static EnumC5704j valueOf(String str) {
        return (EnumC5704j) Enum.valueOf(EnumC5704j.class, str);
    }

    public static EnumC5704j[] values() {
        return (EnumC5704j[]) $VALUES.clone();
    }
}
