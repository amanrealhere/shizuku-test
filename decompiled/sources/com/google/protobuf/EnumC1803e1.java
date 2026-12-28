package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.e1 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1803e1 implements InterfaceC1762a9 {
    ENUM_TYPE_UNKNOWN(0),
    OPEN(1),
    CLOSED(2);

    public static final int CLOSED_VALUE = 2;
    public static final int ENUM_TYPE_UNKNOWN_VALUE = 0;
    public static final int OPEN_VALUE = 1;
    private static final EnumC1803e1[] VALUES;
    private static final InterfaceC2000u6 internalValueMap;
    private final int value;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, EnumC1803e1.class.getName());
        internalValueMap = new C2035x5(6);
        VALUES = values();
    }

    EnumC1803e1(int i11) {
        this.value = i11;
    }

    /* JADX INFO: renamed from: b */
    public static EnumC1803e1 m4001b(int i11) {
        if (i11 == 0) {
            return ENUM_TYPE_UNKNOWN;
        }
        if (i11 == 1) {
            return OPEN;
        }
        if (i11 != 2) {
            return null;
        }
        return CLOSED;
    }

    @Override // com.google.protobuf.InterfaceC1988t6
    /* JADX INFO: renamed from: a */
    public final int mo3888a() {
        return this.value;
    }
}
