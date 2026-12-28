package com.sec.spac.shaded.google.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3451g0 {
    private static final /* synthetic */ EnumC3451g0[] $VALUES;
    public static final EnumC3451g0 BUILD_MESSAGE_INFO;
    public static final EnumC3451g0 GET_DEFAULT_INSTANCE;
    public static final EnumC3451g0 GET_MEMOIZED_IS_INITIALIZED;
    public static final EnumC3451g0 GET_PARSER;
    public static final EnumC3451g0 NEW_BUILDER;
    public static final EnumC3451g0 NEW_MUTABLE_INSTANCE;
    public static final EnumC3451g0 SET_MEMOIZED_IS_INITIALIZED;

    static {
        EnumC3451g0 enumC3451g0 = new EnumC3451g0("GET_MEMOIZED_IS_INITIALIZED", 0);
        GET_MEMOIZED_IS_INITIALIZED = enumC3451g0;
        EnumC3451g0 enumC3451g1 = new EnumC3451g0("SET_MEMOIZED_IS_INITIALIZED", 1);
        SET_MEMOIZED_IS_INITIALIZED = enumC3451g1;
        EnumC3451g0 enumC3451g2 = new EnumC3451g0("BUILD_MESSAGE_INFO", 2);
        BUILD_MESSAGE_INFO = enumC3451g2;
        EnumC3451g0 enumC3451g3 = new EnumC3451g0("NEW_MUTABLE_INSTANCE", 3);
        NEW_MUTABLE_INSTANCE = enumC3451g3;
        EnumC3451g0 enumC3451g4 = new EnumC3451g0("NEW_BUILDER", 4);
        NEW_BUILDER = enumC3451g4;
        EnumC3451g0 enumC3451g5 = new EnumC3451g0("GET_DEFAULT_INSTANCE", 5);
        GET_DEFAULT_INSTANCE = enumC3451g5;
        EnumC3451g0 enumC3451g6 = new EnumC3451g0("GET_PARSER", 6);
        GET_PARSER = enumC3451g6;
        $VALUES = new EnumC3451g0[]{enumC3451g0, enumC3451g1, enumC3451g2, enumC3451g3, enumC3451g4, enumC3451g5, enumC3451g6};
    }

    public static EnumC3451g0 valueOf(String name) {
        return (EnumC3451g0) Enum.valueOf(EnumC3451g0.class, name);
    }

    public static EnumC3451g0[] values() {
        return (EnumC3451g0[]) $VALUES.clone();
    }
}
