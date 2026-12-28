package androidx.datastore.preferences.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a2 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0343a2 {
    private static final /* synthetic */ EnumC0343a2[] $VALUES;
    public static final EnumC0343a2 ASCENDING;
    public static final EnumC0343a2 DESCENDING;

    static {
        EnumC0343a2 enumC0343a2 = new EnumC0343a2("ASCENDING", 0);
        ASCENDING = enumC0343a2;
        EnumC0343a2 enumC0343a3 = new EnumC0343a2("DESCENDING", 1);
        DESCENDING = enumC0343a3;
        $VALUES = new EnumC0343a2[]{enumC0343a2, enumC0343a3};
    }

    public static EnumC0343a2 valueOf(String name) {
        return (EnumC0343a2) Enum.valueOf(EnumC0343a2.class, name);
    }

    public static EnumC0343a2[] values() {
        return (EnumC0343a2[]) $VALUES.clone();
    }
}
