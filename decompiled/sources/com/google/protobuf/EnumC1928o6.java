package com.google.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.protobuf.o6 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1928o6 {
    private static final /* synthetic */ EnumC1928o6[] $VALUES;
    public static final EnumC1928o6 BUILD_MESSAGE_INFO;
    public static final EnumC1928o6 GET_DEFAULT_INSTANCE;
    public static final EnumC1928o6 GET_MEMOIZED_IS_INITIALIZED;
    public static final EnumC1928o6 GET_PARSER;
    public static final EnumC1928o6 NEW_BUILDER;
    public static final EnumC1928o6 NEW_MUTABLE_INSTANCE;
    public static final EnumC1928o6 SET_MEMOIZED_IS_INITIALIZED;

    static {
        EnumC1928o6 enumC1928o6 = new EnumC1928o6("GET_MEMOIZED_IS_INITIALIZED", 0);
        GET_MEMOIZED_IS_INITIALIZED = enumC1928o6;
        EnumC1928o6 enumC1928o7 = new EnumC1928o6("SET_MEMOIZED_IS_INITIALIZED", 1);
        SET_MEMOIZED_IS_INITIALIZED = enumC1928o7;
        EnumC1928o6 enumC1928o8 = new EnumC1928o6("BUILD_MESSAGE_INFO", 2);
        BUILD_MESSAGE_INFO = enumC1928o8;
        EnumC1928o6 enumC1928o9 = new EnumC1928o6("NEW_MUTABLE_INSTANCE", 3);
        NEW_MUTABLE_INSTANCE = enumC1928o9;
        EnumC1928o6 enumC1928o10 = new EnumC1928o6("NEW_BUILDER", 4);
        NEW_BUILDER = enumC1928o10;
        EnumC1928o6 enumC1928o11 = new EnumC1928o6("GET_DEFAULT_INSTANCE", 5);
        GET_DEFAULT_INSTANCE = enumC1928o11;
        EnumC1928o6 enumC1928o12 = new EnumC1928o6("GET_PARSER", 6);
        GET_PARSER = enumC1928o12;
        $VALUES = new EnumC1928o6[]{enumC1928o6, enumC1928o7, enumC1928o8, enumC1928o9, enumC1928o10, enumC1928o11, enumC1928o12};
    }

    public static EnumC1928o6 valueOf(String name) {
        return (EnumC1928o6) Enum.valueOf(EnumC1928o6.class, name);
    }

    public static EnumC1928o6[] values() {
        return (EnumC1928o6[]) $VALUES.clone();
    }
}
