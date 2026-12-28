package androidx.datastore.preferences.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0416z {
    private static final /* synthetic */ EnumC0416z[] $VALUES;
    public static final EnumC0416z BUILD_MESSAGE_INFO;
    public static final EnumC0416z GET_DEFAULT_INSTANCE;
    public static final EnumC0416z GET_MEMOIZED_IS_INITIALIZED;
    public static final EnumC0416z GET_PARSER;
    public static final EnumC0416z NEW_BUILDER;
    public static final EnumC0416z NEW_MUTABLE_INSTANCE;
    public static final EnumC0416z SET_MEMOIZED_IS_INITIALIZED;

    static {
        EnumC0416z enumC0416z = new EnumC0416z("GET_MEMOIZED_IS_INITIALIZED", 0);
        GET_MEMOIZED_IS_INITIALIZED = enumC0416z;
        EnumC0416z enumC0416z2 = new EnumC0416z("SET_MEMOIZED_IS_INITIALIZED", 1);
        SET_MEMOIZED_IS_INITIALIZED = enumC0416z2;
        EnumC0416z enumC0416z3 = new EnumC0416z("BUILD_MESSAGE_INFO", 2);
        BUILD_MESSAGE_INFO = enumC0416z3;
        EnumC0416z enumC0416z4 = new EnumC0416z("NEW_MUTABLE_INSTANCE", 3);
        NEW_MUTABLE_INSTANCE = enumC0416z4;
        EnumC0416z enumC0416z5 = new EnumC0416z("NEW_BUILDER", 4);
        NEW_BUILDER = enumC0416z5;
        EnumC0416z enumC0416z6 = new EnumC0416z("GET_DEFAULT_INSTANCE", 5);
        GET_DEFAULT_INSTANCE = enumC0416z6;
        EnumC0416z enumC0416z7 = new EnumC0416z("GET_PARSER", 6);
        GET_PARSER = enumC0416z7;
        $VALUES = new EnumC0416z[]{enumC0416z, enumC0416z2, enumC0416z3, enumC0416z4, enumC0416z5, enumC0416z6, enumC0416z7};
    }

    public static EnumC0416z valueOf(String name) {
        return (EnumC0416z) Enum.valueOf(EnumC0416z.class, name);
    }

    public static EnumC0416z[] values() {
        return (EnumC0416z[]) $VALUES.clone();
    }
}
