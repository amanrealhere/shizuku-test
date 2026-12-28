package androidx.datastore.preferences.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0417z0 {
    private static final /* synthetic */ EnumC0417z0[] $VALUES;
    public static final EnumC0417z0 EDITIONS;
    public static final EnumC0417z0 PROTO2;
    public static final EnumC0417z0 PROTO3;

    static {
        EnumC0417z0 enumC0417z0 = new EnumC0417z0("PROTO2", 0);
        PROTO2 = enumC0417z0;
        EnumC0417z0 enumC0417z1 = new EnumC0417z0("PROTO3", 1);
        PROTO3 = enumC0417z1;
        EnumC0417z0 enumC0417z2 = new EnumC0417z0("EDITIONS", 2);
        EDITIONS = enumC0417z2;
        $VALUES = new EnumC0417z0[]{enumC0417z0, enumC0417z1, enumC0417z2};
    }

    public static EnumC0417z0 valueOf(String name) {
        return (EnumC0417z0) Enum.valueOf(EnumC0417z0.class, name);
    }

    public static EnumC0417z0[] values() {
        return (EnumC0417z0[]) $VALUES.clone();
    }
}
